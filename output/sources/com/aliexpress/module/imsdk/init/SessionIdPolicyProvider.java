package com.aliexpress.module.imsdk.init;

import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.MailingAddress;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdPolicy;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class SessionIdPolicyProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String CACHE_REQUEST_KEY = "requestKeySp_v2";
    private static final String CACHE_REQUEST_VALUE = "requestValueSp_v2";
    public static final String FORCE_CIPHER_ENABLED = "forceCipherEnabled";
    public static final String LOCAL_PREFERENCES = "im_sessionid_local";
    public static final String ORANGE_NAMESPACE = "android_msg_session_config_v2";
    private static final String PREPARE_FAILURE_PREFERENCES = "im_sessionid_prepare_failure";
    public static final String REMOTE_PREFERENCES = "im_sessionid_security_v2";
    public static final String ROLLBACK_KEY = "rollbackSessionId_ae_v2";
    private static final Object CACHE_LOCK = new Object();
    private static final AtomicBoolean LISTENER_REGISTERED = new AtomicBoolean();
    private static final OConfigListener CONFIG_LISTENER = new OConfigListener() { // from class: com.aliexpress.module.imsdk.init.SessionIdPolicyProvider.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.orange.OConfigListener
        public void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1281735409")) {
                iSurgeon.surgeon$dispatch("-1281735409", new Object[]{this, str, map});
                return;
            }
            try {
                SessionIdDiagnostics.detail("policy_listener_callback", "RECEIVED", "收到 Orange 更新通知，配置正文需重新读取", OfficialTabModelKey.NAMESPACE, str);
                if (SessionIdPolicyProvider.ORANGE_NAMESPACE.equals(str)) {
                    SessionIdPolicyProvider.readOrangeSnapshot("ORANGE_LISTENER");
                }
            } catch (Exception e12) {
                SessionIdDiagnostics.exception("policy_listener_read", e12, false);
            }
        }
    };

    /* JADX INFO: renamed from: com.aliexpress.module.imsdk.init.SessionIdPolicyProvider$2, reason: invalid class name */
    public class AnonymousClass2 implements ConfigReader {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ Map val$cached;

        public AnonymousClass2(Map map) {
            this.val$cached = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Map lambda$read$0() throws Exception {
            return SessionIdPolicyProvider.readOrangeSnapshot("ORANGE_SNAPSHOT");
        }

        @Override // com.aliexpress.module.imsdk.init.SessionIdPolicyProvider.ConfigReader
        public Map<String, String> read() throws Exception {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1393988524") ? (Map) iSurgeon.surgeon$dispatch("-1393988524", new Object[]{this}) : SessionIdPolicyProvider.readCacheFirst(this.val$cached, new a());
        }
    }

    public interface ConfigReader {
        Map<String, String> read() throws Exception;
    }

    public static Map<String, String> cachedPolicy(Map<String, ?> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-968149877")) {
            return (Map) iSurgeon.surgeon$dispatch("-968149877", new Object[]{map});
        }
        if (map != null && (map.containsKey(ROLLBACK_KEY) || map.containsKey(CACHE_REQUEST_KEY) || map.containsKey(CACHE_REQUEST_VALUE))) {
            HashMap map2 = new HashMap();
            String[] strArr = {ROLLBACK_KEY, CACHE_REQUEST_KEY, CACHE_REQUEST_VALUE};
            String[] strArr2 = {ROLLBACK_KEY, SessionIdPolicy.REQUEST_KEY, SessionIdPolicy.REQUEST_VALUE};
            for (int i12 = 0; i12 < 3; i12++) {
                Object obj = map.get(strArr[i12]);
                if (obj != null && !(obj instanceof String)) {
                    return null;
                }
                map2.put(strArr2[i12], (String) obj);
            }
            if (validRemotePolicy(map2)) {
                return map2;
            }
        }
        return null;
    }

    private static void logConfig(String str, Map<String, String> map) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-887717734")) {
            iSurgeon.surgeon$dispatch("-887717734", new Object[]{str, map});
            return;
        }
        String str3 = null;
        if (map == null) {
            str2 = null;
        } else {
            try {
                str2 = map.get(ROLLBACK_KEY);
            } catch (Throwable unused) {
                return;
            }
        }
        String strLogValue = logValue(str2);
        String strLogValue2 = logValue(map == null ? null : map.get(SessionIdPolicy.REQUEST_KEY));
        if (map != null) {
            str3 = map.get(SessionIdPolicy.REQUEST_VALUE);
        }
        SessionIdDiagnostics.detail("policy_config_read", "SUCCESS", "已读取配置；null 为缺失，空串为显式空值，是否采用看 policy_priority 和 legacy_startup_policy", OfficialTabModelKey.NAMESPACE, ORANGE_NAMESPACE, FirebaseAnalytics.Param.ORIGIN, str, "rollbackKey", ROLLBACK_KEY, "rollbackValue", strLogValue, "requestKeyConfig", SessionIdPolicy.REQUEST_KEY, "requestKeyValue", strLogValue2, "requestValueConfig", SessionIdPolicy.REQUEST_VALUE, "requestValueValue", logValue(str3));
    }

    private static String logValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1874132800")) {
            return (String) iSurgeon.surgeon$dispatch("-1874132800", new Object[]{str});
        }
        return str == null ? "<missing>" : str.substring(0, Math.min(str.length(), 128)).replace('\n', ' ').replace('\r', ' ');
    }

    public static Map<String, String> parseRemoteSnapshot(Map<String, ?> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367675600")) {
            return (Map) iSurgeon.surgeon$dispatch("-1367675600", new Object[]{map});
        }
        if (map == null) {
            return null;
        }
        try {
            HashMap map2 = new HashMap();
            String[] strArr = {ROLLBACK_KEY, SessionIdPolicy.REQUEST_KEY, SessionIdPolicy.REQUEST_VALUE};
            for (int i12 = 0; i12 < 3; i12++) {
                String str = strArr[i12];
                Object obj = map.get(str);
                if (obj != null && !(obj instanceof String)) {
                    return null;
                }
                if (map.containsKey(str)) {
                    map2.put(str, (String) obj);
                }
            }
            return map2;
        } catch (Exception unused) {
            return null;
        }
    }

    private static SharedPreferences preferences(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1989842547") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-1989842547", new Object[]{str}) : com.aidc.immortal.a.f8351a.getSharedPreferences(str, 0);
    }

    public static SessionIdPolicy prepareFailurePolicy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1417360442")) {
            return (SessionIdPolicy) iSurgeon.surgeon$dispatch("-1417360442", new Object[0]);
        }
        HashMap map = new HashMap();
        map.put("targetMode", "PLAIN");
        return SessionIdPolicy.fromLocal(map);
    }

    public static Map<String, String> readCacheFirst(Map<String, String> map, ConfigReader configReader) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63066953")) {
            return (Map) iSurgeon.surgeon$dispatch("63066953", new Object[]{map, configReader});
        }
        if (map != null) {
            logConfig("V2_CACHE_FIRST", map);
            return new HashMap(map);
        }
        SessionIdDiagnostics.detail("policy_cache_read", "MISS", "SP 没有有效 v2 配置，回退 Orange 当前快照", OfficialTabModelKey.NAMESPACE, ORANGE_NAMESPACE, "preferences", REMOTE_PREFERENCES);
        Map<String, String> map2 = configReader.read();
        return map2 == null ? new HashMap() : map2;
    }

    private static Map<String, String> readCachedPolicy() {
        Map<String, String> mapCachedPolicy;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-439378482")) {
            return (Map) iSurgeon.surgeon$dispatch("-439378482", new Object[0]);
        }
        try {
            synchronized (CACHE_LOCK) {
                mapCachedPolicy = cachedPolicy(preferences(REMOTE_PREFERENCES).getAll());
            }
            return mapCachedPolicy;
        } catch (Exception e12) {
            SessionIdDiagnostics.exception("policy_cache_read", e12, false);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, String> readOrangeSnapshot(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2102317574")) {
            return (Map) iSurgeon.surgeon$dispatch("-2102317574", new Object[]{str});
        }
        synchronized (CACHE_LOCK) {
            try {
                SessionIdDiagnostics.detail("policy_config_read", "START", "读取 Orange 当前快照，不等待网络下发", OfficialTabModelKey.NAMESPACE, ORANGE_NAMESPACE, FirebaseAnalytics.Param.ORIGIN, str);
                Map<String, String> configs = OrangeConfig.getInstance().getConfigs(ORANGE_NAMESPACE);
                if (configs == null) {
                    logConfig("DEFAULT_EMPTY", null);
                    SessionIdDiagnostics.detail("policy_cache", "SKIPPED", "Orange 暂无快照，保留已有 SP", OfficialTabModelKey.NAMESPACE, ORANGE_NAMESPACE, FirebaseAnalytics.Param.ORIGIN, str, TLogEventConst.PARAM_UPLOAD_REASON, "SNAPSHOT_MISSING");
                    return null;
                }
                Map<String, String> remoteSnapshot = parseRemoteSnapshot(configs);
                if (remoteSnapshot == null) {
                    SessionIdDiagnostics.detail("policy_cache", "SKIPPED", "Orange 配置字段类型非法，保留已有 SP", OfficialTabModelKey.NAMESPACE, ORANGE_NAMESPACE, FirebaseAnalytics.Param.ORIGIN, str, TLogEventConst.PARAM_UPLOAD_REASON, "INVALID_VALUE_TYPE");
                    throw new IllegalArgumentException();
                }
                logConfig(str, remoteSnapshot);
                if (!validRemotePolicy(remoteSnapshot)) {
                    SessionIdDiagnostics.detail("policy_cache", "SKIPPED", "配置不完整或无效，保留最后一次有效 SP", OfficialTabModelKey.NAMESPACE, ORANGE_NAMESPACE, FirebaseAnalytics.Param.ORIGIN, str, TLogEventConst.PARAM_UPLOAD_REASON, "INVALID_CONFIG");
                    return remoteSnapshot;
                }
                try {
                    SessionIdDiagnostics.detail("policy_cache", "START", "保存 v2 配置到 SP，当前已采用策略保持不变", OfficialTabModelKey.NAMESPACE, ORANGE_NAMESPACE, FirebaseAnalytics.Param.ORIGIN, str, "preferences", REMOTE_PREFERENCES);
                    SessionIdDiagnostics.detail("policy_cache", preferences(REMOTE_PREFERENCES).edit().putString(ROLLBACK_KEY, valueOrEmpty(remoteSnapshot.get(ROLLBACK_KEY))).putString(CACHE_REQUEST_KEY, valueOrEmpty(remoteSnapshot.get(SessionIdPolicy.REQUEST_KEY))).putString(CACHE_REQUEST_VALUE, valueOrEmpty(remoteSnapshot.get(SessionIdPolicy.REQUEST_VALUE))).commit() ? "SUCCESS" : MailingAddress.ADDRESS_STATUS_ERROR, "v2 配置 SP commit 返回结果", OfficialTabModelKey.NAMESPACE, ORANGE_NAMESPACE, FirebaseAnalytics.Param.ORIGIN, str, "preferences", REMOTE_PREFERENCES);
                } catch (Exception e12) {
                    SessionIdDiagnostics.exception("policy_cache", e12, false);
                }
                return remoteSnapshot;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void registerOrangeListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960404962")) {
            iSurgeon.surgeon$dispatch("-960404962", new Object[0]);
            return;
        }
        if (LISTENER_REGISTERED.compareAndSet(false, true)) {
            SessionIdDiagnostics.detail("policy_listener_register", "START", "注册 v2 配置监听，仅更新下一轮启动缓存", OfficialTabModelKey.NAMESPACE, ORANGE_NAMESPACE);
            try {
                OrangeConfig.getInstance().registerListener(new String[]{ORANGE_NAMESPACE}, CONFIG_LISTENER, true);
                SessionIdDiagnostics.detail("policy_listener_register", "SUCCESS", "Orange 监听注册调用已返回，不代表配置已下发", OfficialTabModelKey.NAMESPACE, ORANGE_NAMESPACE);
            } catch (Exception e12) {
                LISTENER_REGISTERED.set(false);
                SessionIdDiagnostics.exception("policy_listener_register", e12, false);
            }
        }
    }

    public static boolean rememberPrepareFailure(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1689451167")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1689451167", new Object[]{str})).booleanValue();
        }
        try {
            boolean zCommit = preferences(PREPARE_FAILURE_PREFERENCES).edit().putBoolean(str, true).commit();
            SessionIdDiagnostics.record("policy_prepare_failure_save", zCommit ? "SUCCESS" : MailingAddress.ADDRESS_STATUS_ERROR);
            return zCommit;
        } catch (Exception e12) {
            SessionIdDiagnostics.exception("policy_prepare_failure_save", e12, true);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    public static SessionIdPolicy resolveSwitchPolicy(Map<String, ?> map, ConfigReader configReader) {
        boolean z12;
        SessionIdPolicy sessionIdPolicyFromOrange;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1131819030")) {
            return (SessionIdPolicy) iSurgeon.surgeon$dispatch("-1131819030", new Object[]{map, configReader});
        }
        SessionIdPolicy.Source source = SessionIdPolicy.Source.ORANGE;
        if (map != null) {
            try {
                if (map.containsKey(FORCE_CIPHER_ENABLED)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            } catch (Exception e12) {
                SessionIdDiagnostics.exception("policy_read_" + source.name(), e12, true);
                return SessionIdPolicy.error(source);
            }
        } else {
            z12 = false;
        }
        boolean z13 = z12 && Boolean.TRUE.equals(map.get(FORCE_CIPHER_ENABLED));
        if (z12 || SessionIdPolicy.usesLocalOverride(map)) {
            source = SessionIdPolicy.Source.LOCAL;
        }
        Map<String, String> map2 = configReader.read();
        SessionIdDiagnostics.detail("policy_priority", "CHECK", "优先级：回滚 > 本地快捷开关 > 本地 override > Orange；本次启动采用后不实时切换", "hasLocalSwitch", Boolean.valueOf(z12), "forceCipher", Boolean.valueOf(z13));
        if (map2 != null && Boolean.parseBoolean(map2.get(ROLLBACK_KEY))) {
            SessionIdDiagnostics.record("policy_rollback_v2", "PLAIN");
            return SessionIdPolicy.fromOrange(new HashMap());
        }
        if (z12) {
            HashMap map3 = new HashMap();
            map3.put("targetMode", z13 ? "CIPHER" : "PLAIN");
            map3.put("requestKey", "x-sec-version");
            map3.put("requestValue", "0");
            SessionIdDiagnostics.record(z13 ? "policy_local_force_cipher" : "policy_local_force_plain", z13 ? "CIPHER" : "PLAIN");
            return SessionIdPolicy.fromLocal(map3);
        }
        if (source == SessionIdPolicy.Source.LOCAL) {
            sessionIdPolicyFromOrange = SessionIdPolicy.fromLocal(map);
        } else {
            if (map2 == null) {
                map2 = new HashMap<>();
            }
            sessionIdPolicyFromOrange = SessionIdPolicy.fromOrange(map2);
        }
        SessionIdDiagnostics.record("policy_read_" + source.name(), sessionIdPolicyFromOrange.status.name());
        return sessionIdPolicyFromOrange;
    }

    public static boolean validRemotePolicy(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-373124234")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-373124234", new Object[]{map})).booleanValue();
        }
        return map != null && (Boolean.parseBoolean(map.get(ROLLBACK_KEY)) || SessionIdPolicy.fromOrange(map).status == SessionIdPolicy.Status.AVAILABLE);
    }

    private static String valueOrEmpty(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2018652332")) {
            return (String) iSurgeon.surgeon$dispatch("2018652332", new Object[]{str});
        }
        return str == null ? "" : str;
    }

    public SessionIdPolicy readPolicy(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198613553")) {
            return (SessionIdPolicy) iSurgeon.surgeon$dispatch("-1198613553", new Object[]{this, str});
        }
        try {
            if (preferences(PREPARE_FAILURE_PREFERENCES).getBoolean(str, false)) {
                SessionIdDiagnostics.record("policy_prepare_failure", "PLAIN");
                return prepareFailurePolicy();
            }
        } catch (Exception e12) {
            SessionIdDiagnostics.exception("policy_prepare_failure_read", e12, false);
        }
        return readPolicy();
    }

    public SessionIdPolicy readPolicy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-940382311")) {
            return (SessionIdPolicy) iSurgeon.surgeon$dispatch("-940382311", new Object[]{this});
        }
        try {
            Map<String, ?> all = preferences(LOCAL_PREFERENCES).getAll();
            Map<String, String> cachedPolicy = readCachedPolicy();
            registerOrangeListener();
            return resolveSwitchPolicy(all, new AnonymousClass2(cachedPolicy));
        } catch (Exception e12) {
            SessionIdDiagnostics.exception("policy_read", e12, true);
            return SessionIdPolicy.error(SessionIdPolicy.Source.LOCAL);
        }
    }
}
