package wo1;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdFormat;
import com.taobao.message.kit.sessionid.SessionIdPolicy;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AtomicLong g = new AtomicLong();
    public final long a = g.incrementAndGet();
    public final long b = System.nanoTime();
    public String c = GrsBaseInfo.CountryCodeSource.UNKNOWN;
    public String d = "ORIGINAL";
    public String e = GrsBaseInfo.CountryCodeSource.UNKNOWN;
    public String f = GrsBaseInfo.CountryCodeSource.UNKNOWN;

    public class a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ b61.b a;

        public a(b61.b bVar) {
            this.a = bVar;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002d  */
        /* JADX WARN: Code duplicated, block: B:16:0x0042  */
        /* JADX WARN: Code duplicated, block: B:17:0x0045 A[Catch: Exception -> 0x002a, TryCatch #0 {Exception -> 0x002a, blocks: (B:8:0x0021, B:14:0x002f, B:19:0x004d, B:23:0x0056, B:17:0x0045), top: B:30:0x0021 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0055  */
        public final void onBusinessResult(BusinessResult businessResult) {
            String str;
            Object objValueOf;
            boolean z;
            f fVar = f.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1902537063")) {
                iSurgeon.surgeon$dispatch("1902537063", new Object[]{this, businessResult});
                return;
            }
            if (businessResult != null) {
                try {
                    if (businessResult.isSuccessful()) {
                        str = "SUCCESS";
                    } else {
                        str = "ERROR";
                    }
                    Long lValueOf = Long.valueOf(fVar.a);
                    String str2 = fVar.c;
                    String str3 = fVar.d;
                    String strB = f.b();
                    if (businessResult == null) {
                        objValueOf = "NULL_RESULT";
                    } else {
                        objValueOf = Integer.valueOf(businessResult.mResultCode);
                    }
                    if (businessResult != null || businessResult.getData() == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    SessionIdDiagnostics.detail("network_result", str, "请求业务回调结果；成功不等于后续数据已入库", new Object[]{"requestId", lValueOf, "api", str2, "requestMode", str3, "currentDataset", strB, "code", objValueOf, "hasData", Boolean.valueOf(z), "durationMs", Long.valueOf((System.nanoTime() - fVar.b) / 1000000)});
                } catch (Exception e) {
                    SessionIdDiagnostics.exception("network_trace_result", e, false);
                }
            } else {
                str = "ERROR";
                Long lValueOf2 = Long.valueOf(fVar.a);
                String str4 = fVar.c;
                String str5 = fVar.d;
                String strB2 = f.b();
                if (businessResult == null) {
                    objValueOf = "NULL_RESULT";
                } else {
                    objValueOf = Integer.valueOf(businessResult.mResultCode);
                }
                if (businessResult != null) {
                    z = false;
                } else {
                    z = false;
                }
                SessionIdDiagnostics.detail("network_result", str, "请求业务回调结果；成功不等于后续数据已入库", new Object[]{"requestId", lValueOf2, "api", str4, "requestMode", str5, "currentDataset", strB2, "code", objValueOf, "hasData", Boolean.valueOf(z), "durationMs", Long.valueOf((System.nanoTime() - fVar.b) / 1000000)});
            }
            b61.b bVar = this.a;
            if (bVar != null) {
                bVar.onBusinessResult(businessResult);
            }
        }
    }

    public static f a(GdmOceanNetScene<?> gdmOceanNetScene, h hVar) {
        SessionIdPolicy.Mode mode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-117576825")) {
            return (f) iSurgeon.surgeon$dispatch("-117576825", new Object[]{gdmOceanNetScene, hVar});
        }
        f fVar = new f();
        try {
            fVar.c = gdmOceanNetScene.getApiName();
            fVar.d = (hVar == null || (mode = hVar.a) == null) ? "ORIGINAL_OR_UNKNOWN" : mode.name();
            Map mapB = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) gdmOceanNetScene).rr.a.b();
            Long lValueOf = Long.valueOf(fVar.a);
            String str = fVar.c;
            String str2 = fVar.d;
            String strB = b();
            Object objKeySet = mapB == null ? "[]" : mapB.keySet();
            String str3 = null;
            String strC = c(mapB == null ? null : (String) mapB.get("sessionId"));
            if (mapB != null) {
                str3 = (String) mapB.get(EventConstants.EVENT_KEY_SESSION_VIEW_ID);
            }
            SessionIdDiagnostics.detail("network_start", "START", "请求发起；参数仅记录字段名和 ID 格式，不打印消息正文", new Object[]{"requestId", lValueOf, "api", str, "requestMode", str2, "currentDataset", strB, "paramKeys", objKeySet, "sessionId", strC, EventConstants.EVENT_KEY_SESSION_VIEW_ID, c(str3), "imMessagesLength", Integer.valueOf((mapB == null || mapB.get("imMessages") == null) ? 0 : ((String) mapB.get("imMessages")).length()), "cipherHeader", Boolean.valueOf(hVar != null && hVar.a == SessionIdPolicy.Mode.CIPHER)});
            return fVar;
        } catch (Exception e) {
            SessionIdDiagnostics.exception("network_trace_start", e, false);
            return fVar;
        }
    }

    public static String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "847242891")) {
            return (String) iSurgeon.surgeon$dispatch("847242891", new Object[0]);
        }
        if (!SessionIdSwitch.isEnabled()) {
            return "PLAIN";
        }
        try {
            SessionIdPolicy.Mode modeModeFor = SessionIdSyncDataFilter.modeFor(ConfigManager.getInstance().getLoginAdapter().getIdentifier());
            return modeModeFor == null ? "UNMANAGED" : modeModeFor.toString();
        } catch (Exception unused) {
            return GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
    }

    public static String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445045700")) {
            return (String) iSurgeon.surgeon$dispatch("1445045700", new Object[]{str});
        }
        if (str == null || str.length() == 0) {
            return "EMPTY";
        }
        return SessionIdFormat.classify(str) + "(length=" + str.length() + ")";
    }

    public final void d(Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010685186")) {
            iSurgeon.surgeon$dispatch("-2010685186", new Object[]{this, exc});
        } else {
            SessionIdDiagnostics.detail("network_parse", "ERROR", "响应解析失败，继续原异常处理", new Object[]{"requestId", Long.valueOf(this.a), "api", this.c, "requestMode", this.d, "parser", this.e, "converter", this.f});
        }
    }

    public final <T> T e(T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089375562")) {
            return (T) iSurgeon.surgeon$dispatch("2089375562", new Object[]{this, t});
        }
        SessionIdDiagnostics.detail("network_parse", t == null ? "EMPTY" : "SUCCESS", "响应解析完成；这里只确认解析对象，尚未确认写入数据库", new Object[]{"requestId", Long.valueOf(this.a), "api", this.c, "requestMode", this.d, "currentDataset", b(), "parser", this.e, "converter", this.f, "parsedType", t == null ? "null" : t.getClass().getName()});
        return t;
    }

    public final void f(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1443492690")) {
            iSurgeon.surgeon$dispatch("1443492690", new Object[]{this, str, str2});
        } else {
            this.e = str;
            this.f = str2;
        }
    }

    public final b61.b g(b61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "57342147") ? (b61.b) iSurgeon.surgeon$dispatch("57342147", new Object[]{this, bVar}) : new a(bVar);
    }
}
