package ja0;

import aj1.j;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.module.traffic.service.ITrafficService;
import com.ut.mini.UTAnalytics;
import d61.e;
import ha0.f;
import ha0.g;
import java.util.HashMap;
import java.util.Map;
import ka0.d;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public HashMap a;
    public String b;
    public HashMap c;

    public final class a implements f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // ha0.f
        public final void a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Map<String, ? extends Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-199745139")) {
                iSurgeon.surgeon$dispatch("-199745139", new Object[]{this, str, str2, num, map});
            } else {
                ga0.a.a.b(b.this.b, "business_item_click_trace_temp_failed", num, map);
            }
        }

        @Override // ha0.f
        public final void b(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Map<String, ? extends Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-710813379")) {
                iSurgeon.surgeon$dispatch("-710813379", new Object[]{this, str, str2, num, map});
                return;
            }
            ga0.a aVar = ga0.a.a;
            b bVar = b.this;
            aVar.b(bVar.b, "business_item_click_trace_final_fail", num, map);
            b.a(bVar, "fail");
        }

        @Override // ha0.f
        public final void c(@Nullable Object obj, @Nullable Integer num, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1317770278")) {
                iSurgeon.surgeon$dispatch("1317770278", new Object[]{this, str, obj, num});
                return;
            }
            b bVar = b.this;
            ga0.a.a.b(bVar.b, "business_item_click_trace_success", num, null);
            b.a(bVar, "success");
        }
    }

    /* JADX INFO: renamed from: ja0.b$b, reason: collision with other inner class name */
    public static final class C0148b<T> implements d61.f.a<l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0148b() {
        }

        public final Object run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "949354539")) {
                iSurgeon.surgeon$dispatch("949354539", new Object[]{this, bVar});
            } else {
                String strN = ib0.a.c().n("affiliateParameter", InitSecurityBridge.BLANK_STRING);
                ITrafficService serviceInstance = c.getServiceInstance(ITrafficService.class);
                d.a aVar = new d.a("mtop.aliexpress.traffic.trace.recomItemClick");
                b bVar2 = b.this;
                aVar.a("afTraceInfo", bVar2.b);
                i.b(serviceInstance, "service");
                aVar.a("adid", serviceInstance.getWrappedAdID());
                aVar.a("affiliateParameter", strN);
                HashMap map = bVar2.c;
                if (map != null) {
                    aVar.a("extra", JSON.toJSONString(map));
                }
                aVar.c();
                d dVar = new d(aVar);
                dVar.i(bVar2.new a());
                g.a().b(dVar);
                b.a(bVar2, "send");
                UTAnalytics uTAnalytics = UTAnalytics.getInstance();
                i.b(uTAnalytics, "UTAnalytics.getInstance()");
                uTAnalytics.getDefaultTracker().updateNextPageUtparam(new JSONObject(bVar2.a).toString());
                ga0.a.a.b(bVar2.b, "business_item_click_trace_start", 0, null);
            }
            return l.a;
        }
    }

    public static final void a(b bVar, String str) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101862735")) {
            iSurgeon.surgeon$dispatch("-2101862735", new Object[]{bVar, str});
            return;
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("mtopApi", "mtop.aliexpress.traffic.trace.recomItemClick", INoCaptchaComponent.status, str);
        mapA.put("sceneCode", "GBAdCpsClick");
        mapA.put(PhotoPickerActivity.BIZ_CODE, "AETrafficTraceRecomItemClick");
        j.e("AEUGMtopEvent", mapA);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1016583204")) {
            iSurgeon.surgeon$dispatch("1016583204", new Object[]{this});
        } else {
            e.b().b(new C0148b());
        }
    }
}
