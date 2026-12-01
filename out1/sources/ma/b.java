package ma;

import com.alibaba.aliexpress.android.search.core.p4p.P4PInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.l;
import d61.e;
import d61.f;
import java.util.HashMap;
import java.util.Properties;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ HashMap f14697a;

        public a(HashMap map) {
            this.f14697a = map;
        }

        public final Object run(f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1711374228")) {
                return iSurgeon.surgeon$dispatch("1711374228", new Object[]{this, bVar});
            }
            i.g("Product_P4P_Exposure_Event", this.f14697a);
            return null;
        }
    }

    /* JADX INFO: renamed from: ma.b$b, reason: collision with other inner class name */
    public class C0160b implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Properties f14698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f14699b;

        public C0160b(String str, Properties properties) {
            this.f14698a = properties;
            this.f14699b = str;
        }

        public final void onBusinessResult(BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "215514452")) {
                iSurgeon.surgeon$dispatch("215514452", new Object[]{this, businessResult});
                return;
            }
            Properties properties = this.f14698a;
            if (businessResult == null) {
                i.d("p4pClickFail", properties);
                q9.a.a().b(this.f14699b);
            } else {
                if (businessResult.isSuccessful()) {
                    i.d("p4pClickSuccess", properties);
                    return;
                }
                if (businessResult.getException() != null && businessResult.getException().getMessage() != null) {
                    properties.put("error", businessResult.getException().getMessage());
                }
                i.d("p4pClickFail", properties);
            }
        }
    }

    public class c implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Properties f14700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f14701b;

        public c(String str, Properties properties) {
            this.f14700a = properties;
            this.f14701b = str;
        }

        public final void onBusinessResult(BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-268160875")) {
                iSurgeon.surgeon$dispatch("-268160875", new Object[]{this, businessResult});
                return;
            }
            Properties properties = this.f14700a;
            if (businessResult == null) {
                i.d("troiClickFail", properties);
                q9.a.a().b(this.f14701b);
            } else {
                if (businessResult.isSuccessful()) {
                    i.d("troiClickSuccess", properties);
                    return;
                }
                if (businessResult.getException() != null && businessResult.getException().getMessage() != null) {
                    properties.put("error", businessResult.getException().getMessage());
                }
                i.d("troiClickFail", properties);
            }
        }
    }

    public static void a(P4PInfo p4PInfo, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998413082")) {
            iSurgeon.surgeon$dispatch("-998413082", new Object[]{p4PInfo, Long.valueOf(j10)});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("session_id", p4PInfo.sessionId);
            map.put("item_id", String.valueOf(j10));
            map.put("utdid", ne.a.c(com.aidc.immortal.a.f6247a));
            if (ya.a.f17282a.a()) {
                e.b().b(new a(map));
            } else {
                i.g("Product_P4P_Exposure_Event", map);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, ma.c, va0.a] */
    public static void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1806103007")) {
            iSurgeon.surgeon$dispatch("1806103007", new Object[]{str});
            return;
        }
        if (str == null) {
            i.d("SearchP4P_URLEmpty", null);
            return;
        }
        l.e("P4PHelper", "p4p item click ".concat(str), new Object[0]);
        try {
            Properties properties = new Properties();
            properties.put("url", str);
            properties.put("did", ne.a.c(com.aidc.immortal.a.f6247a));
            i.d("p4pClick", properties);
            ?? cVar = new ma.c(null);
            cVar.setCustomUrl(str);
            fb0.a.a().executeTask(hc.f.e(1208).k(cVar).g(new C0160b(str, properties)).l(null).f());
        } catch (Exception unused) {
            l.c("P4PHelper", "p4pError", new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, ma.c, va0.a] */
    public static void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1429205037")) {
            iSurgeon.surgeon$dispatch("-1429205037", new Object[]{str});
            return;
        }
        if (str == null) {
            i.d("Search_Troi_URLEmpty", null);
            return;
        }
        l.e("P4PHelper", "troi item click ".concat(str), new Object[0]);
        try {
            Properties properties = new Properties();
            properties.put("url", str);
            properties.put("did", ne.a.c(com.aidc.immortal.a.f6247a));
            i.d("troiClick", properties);
            ?? cVar = new ma.c(null);
            cVar.setCustomUrl(str);
            fb0.a.a().executeTask(hc.f.e(1208).k(cVar).g(new c(str, properties)).l(null).f());
        } catch (Exception unused) {
            l.c("P4PHelper", "troiError", new Object[0]);
        }
    }
}
