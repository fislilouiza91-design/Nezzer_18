package ia0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.business.cpm.AdModel;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import ha0.f;
import ha0.g;
import java.util.Map;
import ka0.d;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public AdModel a;

    public final class a implements f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // ha0.f
        public final void a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Map<String, ? extends Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1061270913")) {
                iSurgeon.surgeon$dispatch("1061270913", new Object[]{this, str, str2, num, map});
            } else {
                ga0.a.a.a(b.this.a, "business_ad_cpm_click_temp_failed", num);
            }
        }

        @Override // ha0.f
        public final void b(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Map<String, ? extends Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-274021431")) {
                iSurgeon.surgeon$dispatch("-274021431", new Object[]{this, str, str2, num, map});
            } else {
                ga0.a.a.a(b.this.a, "business_ad_cpm_click_final_failed", num);
            }
        }

        @Override // ha0.f
        public final void c(@Nullable Object obj, @Nullable Integer num, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "588905754")) {
                iSurgeon.surgeon$dispatch("588905754", new Object[]{this, str, obj, num});
            } else {
                ga0.a.a.a(b.this.a, "business_ad_cpm_click_success", num);
            }
        }
    }

    public final void a(@NotNull AdModel adModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "368442898")) {
            iSurgeon.surgeon$dispatch("368442898", new Object[]{this, adModel});
            return;
        }
        i.g(adModel, "adModel");
        this.a = adModel;
        d.a aVar = new d.a("mtop.ae.ad.expose.click");
        aVar.b(adModel.getEurlParamMap());
        aVar.a("displayFrame", adModel.getDisplayFrame());
        aVar.a("cachedStatus", adModel.getCachedStatus());
        aVar.c();
        d dVar = new d(aVar);
        dVar.i(new a());
        g.a().b(dVar);
        UTAnalytics uTAnalytics = UTAnalytics.getInstance();
        i.b(uTAnalytics, "UTAnalytics.getInstance()");
        UTTracker defaultTracker = uTAnalytics.getDefaultTracker();
        JSONObject nextPageTrace = adModel.getNextPageTrace();
        defaultTracker.updateNextPageUtparam(nextPageTrace != null ? nextPageTrace.toString() : null);
        ga0.a.a.a(this.a, "business_ad_cpm_click_start", 0);
    }
}
