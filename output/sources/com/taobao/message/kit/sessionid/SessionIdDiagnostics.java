package com.taobao.message.kit.sessionid;

import android.app.Application;
import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.MailingAddress;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.UTTrackProvider;
import com.taobao.message.kit.util.Env;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.io.File;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class SessionIdDiagnostics {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final Sink DEFAULT = new Sink() { // from class: com.taobao.message.kit.sessionid.SessionIdDiagnostics.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.taobao.message.kit.sessionid.SessionIdDiagnostics.Sink
        public void log(Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-538301588")) {
                iSurgeon.surgeon$dispatch("-538301588", new Object[]{this, map});
                return;
            }
            try {
                StoreHolder.STORE.record(map);
            } catch (Throwable unused) {
            }
            if (Log.isLoggable(SessionIdDiagnostics.TAG, 3)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                if (!linkedHashMap.containsKey("说明")) {
                    linkedHashMap.put("说明", SessionIdDiagnostics.explain(map.get("step"), map.get("result"), map.get(TLogEventConst.PARAM_UPLOAD_REASON)));
                }
                linkedHashMap.put("thread", Thread.currentThread().getName());
                System.out.println("IMFlowLog " + linkedHashMap);
            }
        }

        @Override // com.taobao.message.kit.sessionid.SessionIdDiagnostics.Sink
        public void track(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1536782633")) {
                iSurgeon.surgeon$dispatch("1536782633", new Object[]{this, str, map});
                return;
            }
            UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
            if (utTrackProvider != null) {
                utTrackProvider.commitCustomEvent(SessionIdDiagnostics.UT_PAGE, str, map);
            }
        }
    };
    private static final String TAG = "IMFlowLog";
    public static final String UT_PAGE = "Page_IM_Migration";

    public interface Sink {
        void log(Map<String, String> map);

        void track(String str, Map<String, String> map);
    }

    public static final class StoreHolder {
        private static final SessionIdDiagnosticStore STORE = new SessionIdDiagnosticStore(new SessionIdDiagnosticStore.Backend() { // from class: com.taobao.message.kit.sessionid.SessionIdDiagnostics.StoreHolder.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.kit.sessionid.SessionIdDiagnosticStore.Backend
            public File directory() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-755454380")) {
                    return (File) iSurgeon.surgeon$dispatch("-755454380", new Object[]{this});
                }
                Application application = Env.getApplication();
                if (application == null) {
                    return null;
                }
                return new File(application.getFilesDir(), "im-diagnostics");
            }

            @Override // com.taobao.message.kit.sessionid.SessionIdDiagnosticStore.Backend
            public void track(Map<String, String> map) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1459210774")) {
                    iSurgeon.surgeon$dispatch("-1459210774", new Object[]{this, map});
                    return;
                }
                UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
                if (utTrackProvider != null) {
                    utTrackProvider.commitCustomEvent(SessionIdDiagnostics.UT_PAGE, "IM_StartupDiagnostic", map);
                }
            }
        });

        private StoreHolder() {
        }
    }

    private SessionIdDiagnostics() {
    }

    public static String accountScope(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "816871203")) {
            return (String) iSurgeon.surgeon$dispatch("816871203", new Object[]{str});
        }
        if (str == null || str.length() == 0) {
            return "EMPTY";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes("UTF-8"));
            StringBuilder sb2 = new StringBuilder();
            for (int i12 = 0; i12 < 8; i12++) {
                sb2.append(Character.forDigit((bArrDigest[i12] >>> 4) & 15, 16));
                sb2.append(Character.forDigit(bArrDigest[i12] & 15, 16));
            }
            return sb2.toString();
        } catch (Exception unused) {
            return "UNAVAILABLE";
        }
    }

    public static void detail(String str, String str2, String str3, Object... objArr) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-60901558")) {
            iSurgeon.surgeon$dispatch("-60901558", new Object[]{str, str2, str3, objArr});
            return;
        }
        try {
            if (SessionIdDiagnosticStore.isKeyNode(str, str2) || Log.isLoggable(TAG, 3)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("step", str);
                linkedHashMap.put("result", str2);
                linkedHashMap.put("说明", str3);
                while (objArr != null) {
                    int i13 = i12 + 1;
                    if (i13 >= objArr.length) {
                        break;
                    }
                    linkedHashMap.put(String.valueOf(objArr[i12]), String.valueOf(objArr[i13]));
                    i12 += 2;
                }
                DEFAULT.log(linkedHashMap);
            }
        } catch (Throwable unused) {
        }
    }

    public static void elapsed(String str, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-742228346")) {
            iSurgeon.surgeon$dispatch("-742228346", new Object[]{str, Long.valueOf(j12)});
            return;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("step", str);
            linkedHashMap.put("result", "SUCCESS");
            linkedHashMap.put("durationMs", String.valueOf(Math.max(0L, (System.nanoTime() - j12) / 1000000)));
            try {
                DEFAULT.log(linkedHashMap);
            } catch (Throwable unused) {
            }
            DEFAULT.track("IM_SessionIdPageLoad", linkedHashMap);
        } catch (Throwable unused2) {
        }
    }

    public static void emit(Sink sink, String str, String str2, Exception exc, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1106008530")) {
            iSurgeon.surgeon$dispatch("-1106008530", new Object[]{sink, str, str2, exc, Boolean.valueOf(z12)});
            return;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("logVersion", "2");
            linkedHashMap.put("step", str);
            linkedHashMap.put("result", str2);
            linkedHashMap.put("critical", String.valueOf(z12));
            linkedHashMap.put("exceptionType", exc == null ? "" : exc.getClass().getSimpleName());
            Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
            try {
                sink.log(mapUnmodifiableMap);
            } catch (Throwable unused) {
            }
            try {
                sink.track("IM_SessionIdFlow", mapUnmodifiableMap);
            } catch (Throwable unused2) {
            }
            if (exc != null || MailingAddress.ADDRESS_STATUS_ERROR.equals(str2)) {
                sink.track("IM_SessionIdException", mapUnmodifiableMap);
            }
        } catch (Throwable unused3) {
        }
    }

    public static void exception(String str, Exception exc, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "463336217")) {
            iSurgeon.surgeon$dispatch("463336217", new Object[]{str, exc, Boolean.valueOf(z12)});
        } else {
            emit(DEFAULT, str, MailingAddress.ADDRESS_STATUS_ERROR, exc, z12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String explain(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-537767287")) {
            return (String) iSurgeon.surgeon$dispatch("-537767287", new Object[]{str, str2, str3});
        }
        if ("DATASET_ALREADY_INITIALIZED".equals(str3)) {
            return "当前目标数据集已初始化，复用已有表，不重复重建";
        }
        if ("ORIGINAL_PLAIN_DATASET".equals(str3)) {
            return "原明文数据集，跳过升级，继续原初始化";
        }
        if ("NO_PENDING_HINT".equals(str3)) {
            return "没有待补拉意图，本次不额外发送请求";
        }
        if ("IN_FLIGHT".equals(str3)) {
            return "已有补拉正在执行，本次不重复调度";
        }
        if (MailingAddress.ADDRESS_STATUS_ERROR.equals(str2)) {
            return "该步骤失败，查看异常类型及后续重试日志";
        }
        if ("SKIPPED".equals(str2)) {
            return "该步骤未执行，查看 reason 和 nextAction";
        }
        if ("policy_local_force_cipher".equals(str)) {
            return "本地快捷开关采用密文策略";
        }
        if (str != null && str.startsWith("policy_read")) {
            return "启动策略读取结果，AVAILABLE 不等于已完成升级";
        }
        if ("account_startup".equals(str)) {
            return "READY 表示当前账号链路可用，需结合采用模式判断是否密文";
        }
        if ("startup_available".equals(str)) {
            return "初始化完成，通知等待中的业务入口";
        }
        if ("startup_local_prepare".equals(str)) {
            return "表准备及本轮 reset 完成";
        }
        if ("table_prepare".equals(str)) {
            return "数据库目标表准备结果";
        }
        if ("sync_reset".equals(str)) {
            return "同步位点重置结果";
        }
        if ("store_complete".equals(str)) {
            return "本轮数据集初始化完成状态已保存";
        }
        if ("startup_root".equals(str)) {
            return "原列表初始化流程完成结果";
        }
        if ("request_protocol".equals(str)) {
            return "按实际请求参数选择协议，尚不代表请求成功";
        }
        if (str != null && str.contains("discard")) {
            return "数据被拒绝，未进入本次正常消费或写入";
        }
        if (str == null || !str.startsWith("catchup")) {
            return (str == null || !str.startsWith("response")) ? "链路节点执行结果" : "服务端响应字段兼容或解析结果";
        }
        return "补拉调度或执行结果，非逐条消息落库证明";
    }

    public static void record(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-13531139")) {
            iSurgeon.surgeon$dispatch("-13531139", new Object[]{str, str2});
        } else {
            emit(DEFAULT, str, str2, null, false);
        }
    }

    public static void skipped(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1384426786")) {
            iSurgeon.surgeon$dispatch("-1384426786", new Object[]{str, str2, str3});
            return;
        }
        try {
            if (SessionIdDiagnosticStore.isKeyNode(str, "SKIPPED") || Log.isLoggable(TAG, 3)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("step", str);
                linkedHashMap.put("result", "SKIPPED");
                linkedHashMap.put(TLogEventConst.PARAM_UPLOAD_REASON, str2);
                linkedHashMap.put("nextAction", str3);
                DEFAULT.log(Collections.unmodifiableMap(linkedHashMap));
            }
        } catch (Throwable unused) {
        }
    }
}
