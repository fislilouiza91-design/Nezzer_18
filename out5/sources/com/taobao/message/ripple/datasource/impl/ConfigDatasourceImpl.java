package com.taobao.message.ripple.datasource.impl;

import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import androidx.appcompat.graphics.drawable.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.orm_common.constant.ConfigModelKey;
import com.taobao.message.orm_common.model.ConfigModel;
import com.taobao.message.ripple.datasource.ConfigDatasource;
import com.taobao.message.ripple.db.dao.ConfigDaoWrapper;
import com.taobao.message.ripple.network.getconfig.MtopImSettingServiceGetSettingsRequest;
import com.taobao.message.ripple.network.getconfig.MtopImSettingServiceGetSettingsResponseData;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ConfigDatasourceImpl implements ConfigDatasource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "ConfigDatasourceImpl";
    private static final long VALID_TIME = 86400000;
    private ConfigDaoWrapper configDaoWrapper;
    private String mIdentifier;
    private int mUpdateVersion;

    public ConfigDatasourceImpl(String str, int i) {
        this.mIdentifier = str;
        this.configDaoWrapper = new ConfigDaoWrapper(str);
        this.mUpdateVersion = i;
    }

    private boolean isValid(ConfigModel configModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2099813396")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2099813396", new Object[]{this, configModel})).booleanValue();
        }
        return configModel != null && TimeStamp.getCurrentTimeStamp() - configModel.getCacheTime() < 86400000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ConfigModel setRelation(String str, String str2, String str3, int i, String str4, String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-531680059")) {
            return (ConfigModel) iSurgeon.surgeon$dispatch("-531680059", new Object[]{this, str, str2, str3, Integer.valueOf(i), str4, str5});
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        ConfigModel config = getConfig(str, str2, str3, str4, i);
        if (config == null) {
            config = new ConfigModel();
            config.setSettingType(str);
            config.setType(str2);
            config.setVersion(i);
            config.setSubType(str3);
            config.setCountry(str4);
            config.setContent(str5);
            addConfig(config);
        } else {
            config.recordStoreChange("content", str5);
            updateConfig(config);
        }
        MessageLog.d(TAG, new Object[]{"setRelation:", config});
        return config;
    }

    @Override // com.taobao.message.ripple.datasource.ConfigDatasource
    public boolean addConfig(ConfigModel configModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501181915")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1501181915", new Object[]{this, configModel})).booleanValue();
        }
        if (configModel == null) {
            return false;
        }
        configModel.setCacheTime(TimeStamp.getCurrentTimeStamp());
        configModel.setUpdateVersion(this.mUpdateVersion);
        configModel.setCountry(configModel.getCountry() + "_" + ConfigManager.getInstance().getMultiLanguageProvider().getCurrentLanguage());
        return this.configDaoWrapper.add(configModel, null);
    }

    @Override // com.taobao.message.ripple.datasource.ConfigDatasource
    public ConfigModel getConfig(String str, String str2, String str3, String str4, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798116769")) {
            return (ConfigModel) iSurgeon.surgeon$dispatch("1798116769", new Object[]{this, str, str2, str3, str4, Integer.valueOf(i)});
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            MessageLog.e(TAG, "getConfigFromDB error param");
            return null;
        }
        ConfigModel configModel = new ConfigModel();
        configModel.setSettingType(str);
        configModel.setType(str2);
        configModel.setSubType(str3);
        StringBuilder sbB = v.b(str4, "_");
        sbB.append(ConfigManager.getInstance().getMultiLanguageProvider().getCurrentLanguage());
        configModel.setCountry(sbB.toString());
        configModel.setVersion(i);
        configModel.setUpdateVersion(this.mUpdateVersion);
        List<ConfigModel> listQuery = this.configDaoWrapper.query(configModel, 1, null);
        if (listQuery == null || listQuery.size() != 1) {
            return null;
        }
        return listQuery.get(0);
    }

    @Override // com.taobao.message.ripple.datasource.ConfigDatasource
    public boolean updateConfig(ConfigModel configModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "217745967")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("217745967", new Object[]{this, configModel})).booleanValue();
        }
        if (configModel == null) {
            return false;
        }
        configModel.recordStoreChange(ConfigModelKey.CACHETIME, Long.valueOf(TimeStamp.getCurrentTimeStamp()));
        configModel.recordStoreChange(ConfigModelKey.UPDATEVERSION, Integer.valueOf(this.mUpdateVersion));
        return this.configDaoWrapper.update(configModel, null);
    }

    @Override // com.taobao.message.ripple.datasource.ConfigDatasource
    public void getConfig(final String str, final String str2, final String str3, final String str4, final int i, final GetResultListener<ConfigModel, Object> getResultListener) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8393898")) {
            iSurgeon.surgeon$dispatch("8393898", new Object[]{this, str, str2, str3, str4, Integer.valueOf(i), getResultListener});
            return;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            MessageLog.e(TAG, "getConfig error param");
            if (getResultListener != null) {
                getResultListener.onError((String) null, "error param", (Object) null);
            }
        }
        ConfigModel config = getConfig(str, str2, str3, str4, i);
        if (isValid(config)) {
            if (getResultListener != null) {
                getResultListener.onSuccess(config, (Object) null);
                return;
            }
            return;
        }
        String str5 = (String) a.b("get_confing_setting");
        if (TextUtils.isEmpty(str5)) {
            if (Env.isDebug()) {
                throw new IllegalArgumentException("get_confing_setting api not registered");
            }
            return;
        }
        MtopImSettingServiceGetSettingsRequest mtopImSettingServiceGetSettingsRequest = new MtopImSettingServiceGetSettingsRequest();
        mtopImSettingServiceGetSettingsRequest.setAPI_NAME(str5);
        mtopImSettingServiceGetSettingsRequest.setSettingType(str);
        try {
            mtopImSettingServiceGetSettingsRequest.setSubtype(Integer.parseInt(str3));
            mtopImSettingServiceGetSettingsRequest.setType(Integer.parseInt(str2));
            mtopImSettingServiceGetSettingsRequest.setVersion(i);
            ConnectionAdapterManager.instance().getConnection(1).asyncRequest(mtopImSettingServiceGetSettingsRequest.toRequestMap(), new IResultListener() { // from class: com.taobao.message.ripple.datasource.impl.ConfigDatasourceImpl.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onResult(int i2, Map<String, Object> map) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1391074157")) {
                        iSurgeon2.surgeon$dispatch("1391074157", new Object[]{this, Integer.valueOf(i2), map});
                        return;
                    }
                    if (200 != i2) {
                        GetResultListener getResultListener2 = getResultListener;
                        if (getResultListener2 != null) {
                            getResultListener2.onError((String) null, "Error:", (Object) null);
                            return;
                        }
                        return;
                    }
                    if (map != null && !map.isEmpty()) {
                        String str6 = (String) map.get("responseData");
                        if (!TextUtils.isEmpty(str6)) {
                            try {
                                MtopImSettingServiceGetSettingsResponseData mtopImSettingServiceGetSettingsResponseData = (MtopImSettingServiceGetSettingsResponseData) JSON.parseObject(str6, MtopImSettingServiceGetSettingsResponseData.class);
                                if (mtopImSettingServiceGetSettingsResponseData != null && !TextUtils.isEmpty(mtopImSettingServiceGetSettingsResponseData.result)) {
                                    ConfigModel relation = ConfigDatasourceImpl.this.setRelation(str, str2, str3, i, str4, mtopImSettingServiceGetSettingsResponseData.result);
                                    GetResultListener getResultListener3 = getResultListener;
                                    if (getResultListener3 != null) {
                                        getResultListener3.onSuccess(relation, (Object) null);
                                        return;
                                    }
                                    return;
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                GetResultListener getResultListener4 = getResultListener;
                                if (getResultListener4 != null) {
                                    getResultListener4.onError((String) null, e.toString(), (Object) null);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    GetResultListener getResultListener5 = getResultListener;
                    if (getResultListener5 != null) {
                        getResultListener5.onError((String) null, "Error: return data empty", (Object) null);
                    }
                }
            });
        } catch (Exception e) {
            if (Env.isDebug()) {
                throw e;
            }
        }
    }
}
