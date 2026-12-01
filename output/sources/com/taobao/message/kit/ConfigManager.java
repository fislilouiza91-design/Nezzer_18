package com.taobao.message.kit;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.provider.ConfigParamProvider;
import com.taobao.message.kit.provider.ConfigurableInfoProvider;
import com.taobao.message.kit.provider.DefaultTimeOutScheduleProvider;
import com.taobao.message.kit.provider.DefaultTimeProvider;
import com.taobao.message.kit.provider.EnvParamsProvider;
import com.taobao.message.kit.provider.FileSyncProvider;
import com.taobao.message.kit.provider.KVStoreProvider;
import com.taobao.message.kit.provider.Language;
import com.taobao.message.kit.provider.LogProvider;
import com.taobao.message.kit.provider.LoginProvider;
import com.taobao.message.kit.provider.MessageUTTrackProvider;
import com.taobao.message.kit.provider.MonitorProvider;
import com.taobao.message.kit.provider.MsgUIParamsProvider;
import com.taobao.message.kit.provider.MultiLanguageProvider;
import com.taobao.message.kit.provider.NotificationTrackProvider;
import com.taobao.message.kit.provider.PinYinProvider;
import com.taobao.message.kit.provider.TimeOutScheduleProvider;
import com.taobao.message.kit.provider.TimeProvider;
import com.taobao.message.kit.provider.UTTrackProvider;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ConfigManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private EnvParamsProvider envParamsProvider;
    private Locale localLanguage;
    private LogProvider logAdapter;
    private LoginProvider loginAdapter;
    private ConfigParamProvider mConfigParamProvider;
    private ConfigurableInfoProvider mConfigurableInfoProvider;
    private FileSyncProvider mFileSyncProvider;
    private KVStoreProvider mKvStoreProvider;
    private NotificationTrackProvider mNotificationTrackProvider;
    private KVStoreProvider mOpenKVStoreProvider;
    private MessageUTTrackProvider messageUTTrackProvider;
    private MonitorProvider monitorAdapter;
    private MsgUIParamsProvider msgUIParamsProvider;
    private MultiLanguageProvider multiLanguageProvider;
    private PinYinProvider pinYinAdapter;
    private TimeOutScheduleProvider timeOutScheduleProvider;
    private TimeProvider timeProvider;
    private UTTrackProvider utTrackProvider;
    private int envType = 0;
    private Map<String, String> configStringMap = new HashMap();

    public static class SingletonHolder {
        private static ConfigManager instance = new ConfigManager();

        private SingletonHolder() {
        }
    }

    public static ConfigManager getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1794286182") ? (ConfigManager) iSurgeon.surgeon$dispatch("-1794286182", new Object[0]) : SingletonHolder.instance;
    }

    public void check() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "875698071")) {
            iSurgeon.surgeon$dispatch("875698071", new Object[]{this});
            return;
        }
        if (this.logAdapter == null) {
            throw new RuntimeException("logAdapter is null");
        }
        if (this.pinYinAdapter == null) {
            throw new RuntimeException("pinYinAdapter is null");
        }
        if (this.envParamsProvider == null) {
            throw new RuntimeException("envProvider is null");
        }
        if (this.loginAdapter == null) {
            throw new RuntimeException("loginAdapter is null");
        }
        if (this.mFileSyncProvider == null) {
            throw new RuntimeException("FileSyncProvider is null");
        }
        if (this.timeOutScheduleProvider == null) {
            this.timeOutScheduleProvider = new DefaultTimeOutScheduleProvider();
        }
        if (this.timeProvider == null) {
            this.timeProvider = new DefaultTimeProvider();
        }
        if (this.multiLanguageProvider == null) {
            this.multiLanguageProvider = new MultiLanguageProvider() { // from class: com.taobao.message.kit.ConfigManager.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.kit.provider.MultiLanguageProvider
                public String getCurLanguageCode() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1842927663")) {
                        return (String) iSurgeon2.surgeon$dispatch("-1842927663", new Object[]{this});
                    }
                    return null;
                }

                @Override // com.taobao.message.kit.provider.MultiLanguageProvider
                public Language getCurrentLanguage() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "616466976") ? (Language) iSurgeon2.surgeon$dispatch("616466976", new Object[]{this}) : Language.EN;
                }

                @Override // com.taobao.message.kit.provider.MultiLanguageProvider
                public String getString(String str, String str2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "559057767") ? (String) iSurgeon2.surgeon$dispatch("559057767", new Object[]{this, str, str2}) : str2;
                }
            };
        }
    }

    public String getConfig(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "589480783") ? (String) iSurgeon.surgeon$dispatch("589480783", new Object[]{this, str}) : this.configStringMap.get(str);
    }

    public ConfigParamProvider getConfigParamProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-928693148") ? (ConfigParamProvider) iSurgeon.surgeon$dispatch("-928693148", new Object[]{this}) : this.mConfigParamProvider;
    }

    public Map<String, String> getConfigParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "741257974")) {
            return (Map) iSurgeon.surgeon$dispatch("741257974", new Object[]{this});
        }
        ConfigParamProvider configParamProvider = this.mConfigParamProvider;
        if (configParamProvider == null || configParamProvider.getConfigParams() == null) {
            return null;
        }
        return this.mConfigParamProvider.getConfigParams();
    }

    public ConfigurableInfoProvider getConfigurableInfoProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "830653010") ? (ConfigurableInfoProvider) iSurgeon.surgeon$dispatch("830653010", new Object[]{this}) : this.mConfigurableInfoProvider;
    }

    public EnvParamsProvider getEnvParamsProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "833410516") ? (EnvParamsProvider) iSurgeon.surgeon$dispatch("833410516", new Object[]{this}) : this.envParamsProvider;
    }

    public int getEnvType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "538560589") ? ((Integer) iSurgeon.surgeon$dispatch("538560589", new Object[]{this})).intValue() : this.envType;
    }

    public FileSyncProvider getFileSyncProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1567028398") ? (FileSyncProvider) iSurgeon.surgeon$dispatch("-1567028398", new Object[]{this}) : this.mFileSyncProvider;
    }

    public KVStoreProvider getKvStoreProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1486333614") ? (KVStoreProvider) iSurgeon.surgeon$dispatch("1486333614", new Object[]{this}) : this.mKvStoreProvider;
    }

    public Locale getLocalLanguage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-447565427") ? (Locale) iSurgeon.surgeon$dispatch("-447565427", new Object[]{this}) : this.localLanguage;
    }

    public LogProvider getLogAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-560970428") ? (LogProvider) iSurgeon.surgeon$dispatch("-560970428", new Object[]{this}) : this.logAdapter;
    }

    public LoginProvider getLoginAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1153886052") ? (LoginProvider) iSurgeon.surgeon$dispatch("1153886052", new Object[]{this}) : this.loginAdapter;
    }

    public MessageUTTrackProvider getMessageUTTrackProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1966765230") ? (MessageUTTrackProvider) iSurgeon.surgeon$dispatch("-1966765230", new Object[]{this}) : this.messageUTTrackProvider;
    }

    public MonitorProvider getMonitorAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1504374148") ? (MonitorProvider) iSurgeon.surgeon$dispatch("1504374148", new Object[]{this}) : this.monitorAdapter;
    }

    public MsgUIParamsProvider getMsgUIParamsProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1359151556") ? (MsgUIParamsProvider) iSurgeon.surgeon$dispatch("1359151556", new Object[]{this}) : this.msgUIParamsProvider;
    }

    public MultiLanguageProvider getMultiLanguageProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1149720856") ? (MultiLanguageProvider) iSurgeon.surgeon$dispatch("1149720856", new Object[]{this}) : this.multiLanguageProvider;
    }

    public NotificationTrackProvider getNotificationTrackProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1342226694") ? (NotificationTrackProvider) iSurgeon.surgeon$dispatch("-1342226694", new Object[]{this}) : this.mNotificationTrackProvider;
    }

    public KVStoreProvider getOpenKVStoreProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1869010824") ? (KVStoreProvider) iSurgeon.surgeon$dispatch("-1869010824", new Object[]{this}) : this.mOpenKVStoreProvider;
    }

    public PinYinProvider getPinYinAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-567462874") ? (PinYinProvider) iSurgeon.surgeon$dispatch("-567462874", new Object[]{this}) : this.pinYinAdapter;
    }

    public TimeOutScheduleProvider getTimeOutScheduleProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-422454710") ? (TimeOutScheduleProvider) iSurgeon.surgeon$dispatch("-422454710", new Object[]{this}) : this.timeOutScheduleProvider;
    }

    public TimeProvider getTimeProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-597031022") ? (TimeProvider) iSurgeon.surgeon$dispatch("-597031022", new Object[]{this}) : this.timeProvider;
    }

    public UTTrackProvider getUtTrackProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1265433154") ? (UTTrackProvider) iSurgeon.surgeon$dispatch("1265433154", new Object[]{this}) : this.utTrackProvider;
    }

    public void setConfig(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1686780049")) {
            iSurgeon.surgeon$dispatch("-1686780049", new Object[]{this, str, str2});
        } else {
            this.configStringMap.put(str, str2);
        }
    }

    public void setConfigParamProvider(ConfigParamProvider configParamProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "347834622")) {
            iSurgeon.surgeon$dispatch("347834622", new Object[]{this, configParamProvider});
        } else {
            this.mConfigParamProvider = configParamProvider;
        }
    }

    public void setConfigurableInfoProvider(ConfigurableInfoProvider configurableInfoProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184082546")) {
            iSurgeon.surgeon$dispatch("1184082546", new Object[]{this, configurableInfoProvider});
        } else {
            this.mConfigurableInfoProvider = configurableInfoProvider;
        }
    }

    public void setEnvParamsProvider(EnvParamsProvider envParamsProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2486398")) {
            iSurgeon.surgeon$dispatch("2486398", new Object[]{this, envParamsProvider});
        } else {
            this.envParamsProvider = envParamsProvider;
        }
    }

    public void setEnvType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038770013")) {
            iSurgeon.surgeon$dispatch("2038770013", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.envType = i12;
        }
    }

    public void setFileUploadProvider(FileSyncProvider fileSyncProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1788358036")) {
            iSurgeon.surgeon$dispatch("-1788358036", new Object[]{this, fileSyncProvider});
        } else {
            this.mFileSyncProvider = fileSyncProvider;
        }
    }

    public void setKvStoreProvider(KVStoreProvider kVStoreProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821399938")) {
            iSurgeon.surgeon$dispatch("-821399938", new Object[]{this, kVStoreProvider});
        } else {
            this.mKvStoreProvider = kVStoreProvider;
        }
    }

    public void setLocalLanguage(Locale locale) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1483730369")) {
            iSurgeon.surgeon$dispatch("-1483730369", new Object[]{this, locale});
        } else {
            this.localLanguage = locale;
        }
    }

    public void setLogAdapter(LogProvider logProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272244644")) {
            iSurgeon.surgeon$dispatch("1272244644", new Object[]{this, logProvider});
        } else {
            this.logAdapter = logProvider;
        }
    }

    public void setLoginAdapter(LoginProvider loginProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711479194")) {
            iSurgeon.surgeon$dispatch("1711479194", new Object[]{this, loginProvider});
        } else {
            this.loginAdapter = loginProvider;
        }
    }

    public void setMessageUTTrackProvider(MessageUTTrackProvider messageUTTrackProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038407562")) {
            iSurgeon.surgeon$dispatch("-1038407562", new Object[]{this, messageUTTrackProvider});
        } else {
            this.messageUTTrackProvider = messageUTTrackProvider;
        }
    }

    public void setMonitorAdapter(MonitorProvider monitorProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1609075064")) {
            iSurgeon.surgeon$dispatch("1609075064", new Object[]{this, monitorProvider});
        } else {
            this.monitorAdapter = monitorProvider;
        }
    }

    public void setMsgUIParamsProvider(MsgUIParamsProvider msgUIParamsProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2066814718")) {
            iSurgeon.surgeon$dispatch("2066814718", new Object[]{this, msgUIParamsProvider});
        } else {
            this.msgUIParamsProvider = msgUIParamsProvider;
        }
    }

    public void setMultiLanguageProvider(MultiLanguageProvider multiLanguageProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66217666")) {
            iSurgeon.surgeon$dispatch("-66217666", new Object[]{this, multiLanguageProvider});
        } else {
            this.multiLanguageProvider = multiLanguageProvider;
        }
    }

    public void setNotificationTrackProvider(NotificationTrackProvider notificationTrackProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1649653406")) {
            iSurgeon.surgeon$dispatch("1649653406", new Object[]{this, notificationTrackProvider});
        } else {
            this.mNotificationTrackProvider = notificationTrackProvider;
        }
    }

    public void setOpenKVStoreProvider(KVStoreProvider kVStoreProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "704662516")) {
            iSurgeon.surgeon$dispatch("704662516", new Object[]{this, kVStoreProvider});
        } else {
            this.mOpenKVStoreProvider = kVStoreProvider;
        }
    }

    public void setPinYinAdapter(PinYinProvider pinYinProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561991474")) {
            iSurgeon.surgeon$dispatch("561991474", new Object[]{this, pinYinProvider});
        } else {
            this.pinYinAdapter = pinYinProvider;
        }
    }

    public void setTimeOutScheduleProvider(TimeOutScheduleProvider timeOutScheduleProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1430096734")) {
            iSurgeon.surgeon$dispatch("1430096734", new Object[]{this, timeOutScheduleProvider});
        } else {
            this.timeOutScheduleProvider = timeOutScheduleProvider;
        }
    }

    public void setTimeProvider(TimeProvider timeProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1717425638")) {
            iSurgeon.surgeon$dispatch("1717425638", new Object[]{this, timeProvider});
        } else {
            this.timeProvider = timeProvider;
        }
    }

    public void setUtTrackProvider(UTTrackProvider uTTrackProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1393376190")) {
            iSurgeon.surgeon$dispatch("1393376190", new Object[]{this, uTTrackProvider});
        } else {
            this.utTrackProvider = uTTrackProvider;
        }
    }
}
