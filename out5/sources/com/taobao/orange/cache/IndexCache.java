package com.taobao.orange.cache;

import android.text.TextUtils;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.candidate.MultiAnalyze;
import com.taobao.orange.model.CandidateDO;
import com.taobao.orange.model.IndexDO;
import com.taobao.orange.model.NameSpaceDO;
import com.taobao.orange.util.FileUtil;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeMonitor;
import com.taobao.orange.util.OrangeUtils;
import com.taobao.orange.util.SPUtil;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import com.taobao.tlog.adapter.TLogConfigSwitchReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IndexCache {
    public static final String INDEX_STORE_NAME = "orange.index";
    private static final String TAG = "IndexCache";
    private final Set<String> PRESET_CONFIGS = new HashSet();
    private volatile IndexDO mIndex = new IndexDO();
    public Map<String, Set<String>> candidateNamespace = new HashMap();

    private void checkIndexIntact(IndexDO indexDO) {
        String str;
        int i;
        List<NameSpaceDO> list = indexDO.mergedNamespaces;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = indexDO.mergedNamespaces.size();
        if (size <= 100) {
            str = "0_100";
        } else if (size <= 200) {
            str = "100_200";
        } else if (size <= 300) {
            str = "200_300";
        } else if (size <= 400) {
            str = "300_400";
        } else {
            str = size <= 500 ? "400_500" : null;
        }
        if (!TextUtils.isEmpty(str)) {
            OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_INDEX_NAMESPACE_SIZE_COUNTS, str, 1.0d);
        }
        if (!((Boolean) SPUtil.getFromSharePreference(GlobalOrange.context, OConstant.SYSKEY_INDEX_CHECK_ENABLE, Boolean.TRUE)).booleanValue() || (i = indexDO.totalCnt) <= 0 || size >= i || !GlobalOrange.isTaobaoPackage) {
            return;
        }
        GlobalOrange.indexExceptionCheck = true;
        OLog.e(TAG, "checkIndexIntact", "mergedNamespaces", Integer.valueOf(size), "totalCnt", Integer.valueOf(indexDO.totalCnt));
    }

    private List<String> diffCache(IndexDO indexDO) {
        OLog.e(TAG, "diffCache", "diff index, baseVersion = " + indexDO.baseVersion);
        ArrayList arrayList = new ArrayList();
        reloadAllNameSpaces();
        Map<String, NameSpaceDO> mergedNamespaceMap = formatMergedNamespaceMap(this.mIndex.mergedNamespaces);
        Map<String, NameSpaceDO> mergedNamespaceMap2 = formatMergedNamespaceMap(indexDO.mergedNamespaces);
        List<String> list = indexDO.offlineNamespaces;
        if (list != null && list.size() > 0) {
            Iterator<String> it = indexDO.offlineNamespaces.iterator();
            while (it.hasNext()) {
                mergedNamespaceMap.remove(it.next());
            }
            arrayList.addAll(indexDO.offlineNamespaces);
        }
        for (Map.Entry<String, NameSpaceDO> entry : mergedNamespaceMap2.entrySet()) {
            NameSpaceDO nameSpaceDO = mergedNamespaceMap.get(entry.getKey());
            NameSpaceDO value = entry.getValue();
            if (nameSpaceDO == null) {
                value.hasChanged = true;
            } else {
                boolean zEquals = value.equals(nameSpaceDO);
                boolean z = !zEquals;
                if (!zEquals && OLog.isPrintLog(2)) {
                    OLog.i(TAG, "diffCache", "compare change NameSpaceDO", OrangeUtils.formatNamespaceDO(value));
                }
                value.hasChanged = z;
            }
        }
        for (Map.Entry<String, NameSpaceDO> entry2 : mergedNamespaceMap.entrySet()) {
            if (!mergedNamespaceMap2.containsKey(entry2.getKey())) {
                mergedNamespaceMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        indexDO.mergedNamespaces.clear();
        indexDO.mergedNamespaces.addAll(new ArrayList(mergedNamespaceMap2.values()));
        int size = indexDO.mergedNamespaces.size();
        if (GlobalOrange.indexExceptionCheck && size >= this.mIndex.totalCnt) {
            GlobalOrange.indexExceptionCheck = false;
            OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_INDEX_EXCEPTION_RECOVERY_COUNTS, String.valueOf(size), 1.0d);
            OLog.e(TAG, "[diffCache]indexExceptionCheck success.", "mergedNamespaces", Integer.valueOf(size));
        }
        this.candidateNamespace = getCandidateNamespace(indexDO);
        this.mIndex = indexDO;
        updateOrangeHeader();
        if (GlobalOrange.channelMemoryOptimize) {
            final IndexDO indexDO2 = new IndexDO(this.mIndex);
            clearNotUsedNameSpaces();
            OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.cache.IndexCache.3
                @Override // java.lang.Runnable
                public void run() {
                    List<NameSpaceDO> list2 = indexDO2.mergedNamespaces;
                    int size2 = list2 != null ? list2.size() : 0;
                    int i = indexDO2.totalCnt;
                    if (i > 0 && size2 < i) {
                        OLog.e(IndexCache.TAG, "skip persistObject index.", "size", Integer.valueOf(size2));
                    } else {
                        OLog.e(IndexCache.TAG, "persistObject index", "size", Integer.valueOf(size2));
                        FileUtil.persistObject(indexDO2, IndexCache.INDEX_STORE_NAME);
                    }
                }
            });
        } else {
            OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.cache.IndexCache.4
                @Override // java.lang.Runnable
                public void run() {
                    FileUtil.persistObject(IndexCache.this.mIndex, IndexCache.INDEX_STORE_NAME);
                }
            });
        }
        OLog.e(TAG, "diffCache", "success");
        return arrayList;
    }

    private Map<String, NameSpaceDO> formatMergedNamespaceMap(List<NameSpaceDO> list) {
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            for (NameSpaceDO nameSpaceDO : list) {
                map.put(nameSpaceDO.name, nameSpaceDO);
            }
        }
        return map;
    }

    private Map<String, Set<String>> getCandidateNamespace(IndexDO indexDO) {
        if (indexDO == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (NameSpaceDO nameSpaceDO : indexDO.mergedNamespaces) {
            List<CandidateDO> list = nameSpaceDO.candidates;
            if (list != null && !list.isEmpty()) {
                Iterator<CandidateDO> it = nameSpaceDO.candidates.iterator();
                while (it.hasNext()) {
                    for (String str : MultiAnalyze.complie(it.next().match, false).getKeySet()) {
                        Set hashSet = (Set) map.get(str);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            map.put(str, hashSet);
                        }
                        hashSet.add(nameSpaceDO.name);
                    }
                }
            }
        }
        if (OLog.isPrintLog(1)) {
            OLog.d(TAG, "getCandidateNamespace", MtopConnection.KEY_RESULT, map);
        }
        return map;
    }

    private void presetConfigs() {
        if (GlobalOrange.channelMemoryOptimize) {
            this.PRESET_CONFIGS.add(OConstant.ORANGE);
            this.PRESET_CONFIGS.add("ap_stat");
            this.PRESET_CONFIGS.add("ap_alarm");
            this.PRESET_CONFIGS.add("ap_counter");
            this.PRESET_CONFIGS.add("ap_realtime");
            this.PRESET_CONFIGS.add("utap_system");
            this.PRESET_CONFIGS.add("ut_bussiness");
            this.PRESET_CONFIGS.add("ut_sample");
            this.PRESET_CONFIGS.add("networkSdk");
            this.PRESET_CONFIGS.add("networkflow");
            this.PRESET_CONFIGS.add("tnet4Android_sdk");
            this.PRESET_CONFIGS.add("network_diagnosis");
            this.PRESET_CONFIGS.add("amdc");
            this.PRESET_CONFIGS.add("adaemon");
            this.PRESET_CONFIGS.add("keepalive");
            this.PRESET_CONFIGS.add("securityguard_orange_namespace");
            this.PRESET_CONFIGS.add("tlog_switch");
            this.PRESET_CONFIGS.add(TLogConfigSwitchReceiver.REMOTE_DEBUGER_ANDROID);
        }
    }

    private void updateOrangeHeader() {
        StringBuilder sb = new StringBuilder("appKey=");
        sb.append(GlobalOrange.appKey);
        sb.append("&appVersion=");
        sb.append(GlobalOrange.appVersion);
        sb.append("&clientAppIndexVersion=");
        sb.append(getAppIndexVersion());
        OLog.i(TAG, "updateOrangeHeader", "reqOrangeHeaderDiff", sb.toString());
        GlobalOrange.reqOrangeHeaderDiff = sb.toString();
        sb.append("&clientVersionIndexVersion=");
        sb.append(getVersionIndexVersion());
        OLog.i(TAG, "updateOrangeHeader", "reqOrangeHeader", sb.toString());
        GlobalOrange.reqOrangeHeader = sb.toString();
    }

    public List<String> cache(IndexDO indexDO) {
        if (GlobalOrange.indexDiff > 0) {
            if (!TextUtils.isEmpty(indexDO.baseVersion) && !"0".equals(indexDO.baseVersion)) {
                return diffCache(indexDO);
            }
            OLog.e(TAG, "cache", "baseVersion is empty");
        }
        reloadAllNameSpaces();
        Map<String, NameSpaceDO> mergedNamespaceMap = formatMergedNamespaceMap(this.mIndex.mergedNamespaces);
        Map<String, NameSpaceDO> mergedNamespaceMap2 = formatMergedNamespaceMap(indexDO.mergedNamespaces);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(mergedNamespaceMap.keySet());
        arrayList.removeAll(mergedNamespaceMap2.keySet());
        for (Map.Entry<String, NameSpaceDO> entry : mergedNamespaceMap2.entrySet()) {
            NameSpaceDO nameSpaceDO = mergedNamespaceMap.get(entry.getKey());
            NameSpaceDO value = entry.getValue();
            if (nameSpaceDO == null) {
                value.hasChanged = true;
            } else {
                boolean zEquals = value.equals(nameSpaceDO);
                boolean z = !zEquals;
                if (!zEquals && OLog.isPrintLog(2)) {
                    OLog.i(TAG, "cache", "compare change NameSpaceDO", OrangeUtils.formatNamespaceDO(value));
                }
                value.hasChanged = z;
            }
        }
        int size = indexDO.mergedNamespaces.size();
        if (GlobalOrange.indexExceptionCheck && size >= this.mIndex.totalCnt) {
            GlobalOrange.indexExceptionCheck = false;
            OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_INDEX_EXCEPTION_RECOVERY_COUNTS, String.valueOf(size), 1.0d);
            OLog.e(TAG, "[cache]indexExceptionCheck success.", "mergedNamespaces", Integer.valueOf(size));
        }
        this.candidateNamespace = getCandidateNamespace(indexDO);
        this.mIndex = indexDO;
        updateOrangeHeader();
        if (!GlobalOrange.channelMemoryOptimize) {
            OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.cache.IndexCache.2
                @Override // java.lang.Runnable
                public void run() {
                    FileUtil.persistObject(IndexCache.this.mIndex, IndexCache.INDEX_STORE_NAME);
                }
            });
            return arrayList;
        }
        final IndexDO indexDO2 = new IndexDO(this.mIndex);
        clearNotUsedNameSpaces();
        OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.cache.IndexCache.1
            @Override // java.lang.Runnable
            public void run() {
                List<NameSpaceDO> list = indexDO2.mergedNamespaces;
                int size2 = list != null ? list.size() : 0;
                int i = indexDO2.totalCnt;
                if (i > 0 && size2 < i) {
                    OLog.e(IndexCache.TAG, "skip persistObject index.", "size", Integer.valueOf(size2));
                } else {
                    OLog.e(IndexCache.TAG, "persistObject index", "size", Integer.valueOf(size2));
                    FileUtil.persistObject(indexDO2, IndexCache.INDEX_STORE_NAME);
                }
            }
        });
        return arrayList;
    }

    public void clearNotUsedNameSpaces() {
        if (GlobalOrange.channelMemoryOptimize) {
            Set<String> setFromSharePreference = SPUtil.getSetFromSharePreference(GlobalOrange.context, OConstant.SP_KEY_USED_LIST, new HashSet());
            setFromSharePreference.add(OConstant.ORANGE);
            setFromSharePreference.addAll(SPUtil.getSetFromSharePreference(GlobalOrange.context, OConstant.SYSKEY_CHANNEL_CONFIGS, this.PRESET_CONFIGS));
            OLog.e(TAG, "clearNotUsedNameSpaces", "usedConfigs", setFromSharePreference.toString());
            ArrayList arrayList = new ArrayList();
            for (NameSpaceDO nameSpaceDO : this.mIndex.mergedNamespaces) {
                if (setFromSharePreference.contains(nameSpaceDO.name)) {
                    arrayList.add(nameSpaceDO);
                }
            }
            this.mIndex.mergedNamespaces.clear();
            this.mIndex.mergedNamespaces.addAll(arrayList);
        }
    }

    public Set<NameSpaceDO> getAllNameSpaces() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.mIndex.mergedNamespaces);
        return hashSet;
    }

    public String getAppIndexVersion() {
        return this.mIndex.appIndexVersion == null ? "0" : this.mIndex.appIndexVersion;
    }

    public String getCdnUrl() {
        if (TextUtils.isEmpty(this.mIndex.cdn)) {
            return null;
        }
        return GlobalOrange.schema + "://" + this.mIndex.cdn;
    }

    public Set<NameSpaceDO> getHighInitNameSpaces() {
        HashSet hashSet = new HashSet();
        for (NameSpaceDO nameSpaceDO : this.mIndex.mergedNamespaces) {
            if (nameSpaceDO.highLazy.intValue() == 0) {
                hashSet.add(nameSpaceDO);
            }
        }
        return hashSet;
    }

    public IndexDO getIndex() {
        return this.mIndex;
    }

    public NameSpaceDO getNameSpace(String str) {
        long jNanoTime = System.nanoTime();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (NameSpaceDO nameSpaceDO : this.mIndex.mergedNamespaces) {
            if (str.equals(nameSpaceDO.name)) {
                OLog.d(TAG, "time (getNameSpace)", "time: " + String.valueOf((System.nanoTime() - jNanoTime) / 1000));
                return nameSpaceDO;
            }
        }
        OLog.d(TAG, "time (getNameSpace)", "time: " + String.valueOf((System.nanoTime() - jNanoTime) / 1000));
        return null;
    }

    public Set<NameSpaceDO> getNotHighInitNameSpaces() {
        HashSet hashSet = new HashSet();
        for (NameSpaceDO nameSpaceDO : this.mIndex.mergedNamespaces) {
            if (nameSpaceDO.highLazy.intValue() != 0) {
                hashSet.add(nameSpaceDO);
            }
        }
        return hashSet;
    }

    public Set<NameSpaceDO> getUpdateNameSpaces(Set<String> set) {
        HashSet hashSet = new HashSet();
        for (NameSpaceDO nameSpaceDO : this.mIndex.mergedNamespaces) {
            if (nameSpaceDO.hasChanged) {
                if (NameSpaceDO.LEVEL_HIGH.equals(nameSpaceDO.loadLevel)) {
                    hashSet.add(nameSpaceDO);
                } else if (set != null && set.contains(nameSpaceDO.name)) {
                    hashSet.add(nameSpaceDO);
                }
            }
        }
        return hashSet;
    }

    public Set<NameSpaceDO> getUpdateNameSpacesByUsedList(Set<String> set) {
        Set<String> setFromSharePreference = SPUtil.getSetFromSharePreference(GlobalOrange.context, OConstant.SP_KEY_USED_LIST, new HashSet());
        setFromSharePreference.add(OConstant.ORANGE);
        HashSet hashSet = new HashSet();
        for (NameSpaceDO nameSpaceDO : this.mIndex.mergedNamespaces) {
            if (nameSpaceDO.hasChanged && (setFromSharePreference.contains(nameSpaceDO.name) || (set != null && set.contains(nameSpaceDO.name)))) {
                hashSet.add(nameSpaceDO);
            }
        }
        return hashSet;
    }

    public String getVersionIndexVersion() {
        return this.mIndex.versionIndexVersion == null ? "0" : this.mIndex.versionIndexVersion;
    }

    public void load() {
        IndexDO indexDO = (IndexDO) FileUtil.restoreObject(INDEX_STORE_NAME);
        if (indexDO != null) {
            if (OLog.isPrintLog(2)) {
                OLog.i(TAG, "load", "indexDO", OrangeUtils.formatIndexDO(indexDO));
            }
            checkIndexIntact(indexDO);
            this.candidateNamespace = getCandidateNamespace(indexDO);
            this.mIndex = indexDO;
        } else {
            OLog.w(TAG, "load fail", new Object[0]);
            try {
                FileUtil.clearCacheFile();
            } catch (Throwable th) {
                OLog.e(TAG, "load clean cache exception", th, new Object[0]);
            }
        }
        updateOrangeHeader();
        presetConfigs();
    }

    public synchronized void reloadAllNameSpaces() {
        if (GlobalOrange.channelMemoryOptimize) {
            OLog.e(TAG, "reloadAllNameSpaces", new Object[0]);
            IndexDO indexDO = (IndexDO) FileUtil.restoreObject(INDEX_STORE_NAME);
            if (indexDO != null) {
                this.mIndex.mergedNamespaces = indexDO.mergedNamespaces;
            }
        }
    }
}
