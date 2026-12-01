package com.taobao.orange.cache;

import android.text.TextUtils;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.orange.ConfigCenter;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.model.ConfigDO;
import com.taobao.orange.model.CustomConfigDO;
import com.taobao.orange.model.NameSpaceDO;
import com.taobao.orange.util.FileUtil;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeMonitor;
import com.taobao.orange.util.OrangeUtils;
import com.taobao.orange.util.SPUtil;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ConfigCache {
    private static final String TAG = "ConfigCache";
    private Map<String, ConfigDO> mConfigMap = new ConcurrentHashMap();
    private AtomicInteger mPendingUsedListToSave = new AtomicInteger(0);

    private ConfigDO restoreConfig(NameSpaceDO nameSpaceDO) {
        ConfigDO configDO = (ConfigDO) FileUtil.restoreObject(nameSpaceDO.name);
        if (configDO == null) {
            return null;
        }
        if (OLog.isPrintLog(1)) {
            if (configDO.candidate == null) {
                OLog.d(TAG, "restoreConfig", configDO);
                return configDO;
            }
            OLog.d(TAG, "restoreAbConfig", configDO);
        }
        return configDO;
    }

    private ConfigDO restoreConfigLocked(String str) {
        ConfigDO configDO = (ConfigDO) FileUtil.restoreObjectLocked(str);
        if (configDO == null) {
            return null;
        }
        if (OLog.isPrintLog(1)) {
            if (configDO.candidate == null) {
                OLog.d(TAG, "restoreConfigLocked", configDO);
                return configDO;
            }
            OLog.d(TAG, "restoreAbConfigLocked", configDO);
        }
        return configDO;
    }

    private void updateUsedNamespacesListToLocal() {
        this.mPendingUsedListToSave.incrementAndGet();
        OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.cache.ConfigCache.2
            @Override // java.lang.Runnable
            public void run() {
                if (ConfigCache.this.mPendingUsedListToSave.getAndSet(0) > 0) {
                    HashSet hashSet = new HashSet(ConfigCache.this.mConfigMap.keySet());
                    SPUtil.saveSetToSharePreference(GlobalOrange.context, OConstant.SP_KEY_USED_LIST, hashSet);
                    OLog.e(ConfigCache.TAG, "save used list success, size", Integer.valueOf(hashSet.size()));
                }
            }
        });
    }

    public void cache(final ConfigDO configDO) {
        this.mConfigMap.put(configDO.name, configDO);
        ConfigCenter.getInstance().notifyListeners(configDO.name, configDO.getCurVersion(), false);
        if (ConfigCenter.getInstance().isAfterIdle.get()) {
            OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.cache.ConfigCache.1
                @Override // java.lang.Runnable
                public void run() {
                    ConfigDO configDO2 = configDO;
                    FileUtil.persistObject(configDO2, configDO2.name);
                }
            });
        } else {
            configDO.persisted = false;
        }
    }

    public void cacheAndUpdateUsedNamespaceFilterToLocal(ConfigDO configDO) {
        cache(configDO);
        updateUsedNamespacesListToLocal();
    }

    public Map<String, ConfigDO> getConfigMap() {
        return this.mConfigMap;
    }

    public <T> T getConfigObj(String str) {
        ConfigDO configDO = this.mConfigMap.get(str);
        T t = null;
        if (configDO != null) {
            if (NameSpaceDO.TYPE_STANDARD.equals(configDO.type)) {
                t = (T) configDO.content;
            } else if (NameSpaceDO.TYPE_CUSTOM.equals(configDO.type)) {
                t = (T) ((CustomConfigDO) configDO).stringContent;
            } else {
                OLog.e(TAG, "getConfigs fail unsupport type", new Object[0]);
            }
            if (!configDO.monitored) {
                configDO.monitored = true;
                OrangeMonitor.commitConfigMonitor(OConstant.POINT_CONFIG_USE, configDO.name, configDO.version);
                if (GlobalOrange.channelMemoryOptimize) {
                    OrangeMonitor.commitChannelConfigMonitor(OConstant.POINT_CHANNEL_CONFIG_USE, configDO.name);
                }
            }
        }
        return t;
    }

    public Set<NameSpaceDO> load(Set<NameSpaceDO> set) {
        HashSet hashSet = new HashSet();
        if (set == null || set.isEmpty()) {
            OLog.w(TAG, "load config cache empty", new Object[0]);
            return null;
        }
        for (NameSpaceDO nameSpaceDO : set) {
            ConfigDO configDORestoreConfig = restoreConfig(nameSpaceDO);
            if (configDORestoreConfig != null) {
                configDORestoreConfig.persisted = true;
                this.mConfigMap.put(configDORestoreConfig.name, configDORestoreConfig);
                ConfigCenter.getInstance().removeFail(configDORestoreConfig.name);
                ConfigCenter.getInstance().notifyListeners(configDORestoreConfig.name, configDORestoreConfig.getCurVersion(), true);
                if (configDORestoreConfig.candidate == null && OrangeUtils.parseLong(nameSpaceDO.version) > OrangeUtils.parseLong(configDORestoreConfig.version)) {
                    hashSet.add(nameSpaceDO);
                    OLog.d(TAG, "load not match as version", OfficialTabModelKey.NAME, nameSpaceDO.name);
                }
                if (nameSpaceDO.candidates == null && configDORestoreConfig.candidate != null && OrangeUtils.parseLong(nameSpaceDO.version) > OrangeUtils.parseLong(configDORestoreConfig.getCurVersion())) {
                    hashSet.add(nameSpaceDO);
                    OLog.e(TAG, "load not match as version", OfficialTabModelKey.NAME, nameSpaceDO.name, "local_version", configDORestoreConfig.getCurVersion(), "namespace_version", nameSpaceDO.version);
                    OrangeMonitor.commitCount(OConstant.POINT_EXT_CFG_CHECK, OConstant.POINT_CONFIG_MISS_CHECK_COUNTS, nameSpaceDO.name, 1.0d);
                }
            } else if (NameSpaceDO.LEVEL_HIGH.equals(nameSpaceDO.loadLevel)) {
                hashSet.add(nameSpaceDO);
            }
        }
        return hashSet;
    }

    public Set<NameSpaceDO> loadByUseNamespacesFilter(Set<NameSpaceDO> set) {
        ConfigDO configDORestoreConfigLocked;
        HashSet hashSet = new HashSet();
        if (set == null || set.isEmpty()) {
            OLog.w(TAG, "load config cache empty", new Object[0]);
            return null;
        }
        Set<String> setFromSharePreference = SPUtil.getSetFromSharePreference(GlobalOrange.context, OConstant.SP_KEY_USED_LIST, new HashSet());
        setFromSharePreference.add(OConstant.ORANGE);
        for (NameSpaceDO nameSpaceDO : set) {
            if (setFromSharePreference.contains(nameSpaceDO.name) && (configDORestoreConfigLocked = restoreConfigLocked(nameSpaceDO.name)) != null) {
                configDORestoreConfigLocked.persisted = true;
                this.mConfigMap.put(configDORestoreConfigLocked.name, configDORestoreConfigLocked);
                ConfigCenter.getInstance().removeFail(configDORestoreConfigLocked.name);
                ConfigCenter.getInstance().notifyListeners(configDORestoreConfigLocked.name, configDORestoreConfigLocked.getCurVersion(), true);
                if (configDORestoreConfigLocked.candidate == null && OrangeUtils.parseLong(nameSpaceDO.version) > OrangeUtils.parseLong(configDORestoreConfigLocked.version)) {
                    hashSet.add(nameSpaceDO);
                    OLog.d(TAG, "load not match as version", OfficialTabModelKey.NAME, nameSpaceDO.name);
                }
                if (nameSpaceDO.candidates == null && configDORestoreConfigLocked.candidate != null && OrangeUtils.parseLong(nameSpaceDO.version) > OrangeUtils.parseLong(configDORestoreConfigLocked.getCurVersion())) {
                    hashSet.add(nameSpaceDO);
                    OLog.e(TAG, "load not match as version", OfficialTabModelKey.NAME, nameSpaceDO.name, "local_version", configDORestoreConfigLocked.getCurVersion(), "namespace_version", nameSpaceDO.version);
                    OrangeMonitor.commitCount(OConstant.POINT_EXT_CFG_CHECK, OConstant.POINT_CONFIG_MISS_CHECK_COUNTS, nameSpaceDO.name, 1.0d);
                }
            }
        }
        return hashSet;
    }

    public void remove(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        FileUtil.deleteConfigFile(str);
    }
}
