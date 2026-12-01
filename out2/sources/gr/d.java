package gr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.ManifestManager;
import com.aliexpress.adc.manifest.provider.AdcManifestProvider;
import com.aliexpress.adc.prefetch.html.k;
import com.aliexpress.android.placeorder.types.DialogData;
import dr.f;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends er.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1606535441")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1606535441", new Object[]{this, str})).booleanValue();
            }
            i.f(str, DialogData.ActionBtn.ACTION_URL);
            AdcConfigManager adcConfigManager = AdcConfigManager.a;
            if (!adcConfigManager.e("enable_ssr_prefetch_v2", true)) {
                return false;
            }
            try {
                Pattern patternCompile = Pattern.compile(adcConfigManager.h("main_doc_prefetch_url_regex", null));
                i.e(patternCompile, "compile(ssrPrefetchRule)");
                Matcher matcher = patternCompile.matcher(str);
                i.e(matcher, "pattern.matcher(url)");
                return matcher.find();
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return false;
            }
        }
    }

    @Override // er.d
    public final boolean a(@NotNull dr.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1601105595")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1601105595", new Object[]{this, gVar})).booleanValue();
        }
        if (gVar.h() || gVar.j() || gVar.n() || er.a.a.e(gVar.e()) || !er.a.q(gVar.e()) || !this.a.a(gVar.f()) || (!gVar.o() && (gVar.o() || AdcManifestProvider.a.a(gVar.e())))) {
            return false;
        }
        return gVar.k();
    }

    @Override // er.d
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-947918259") ? (String) iSurgeon.surgeon$dispatch("-947918259", new Object[]{this}) : "htmlPrefetch";
    }

    @Override // er.d
    public final void c(@NotNull dr.g gVar, @NotNull f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2567680")) {
            iSurgeon.surgeon$dispatch("2567680", new Object[]{this, gVar, fVar});
            return;
        }
        k.a.c(gVar.e());
        if (fVar.e() == -1) {
            Uri uriE = gVar.e();
            String strF = gVar.f();
            int iK = ManifestManager.c.b().k(uriE, strF);
            jq.c cVarA = jq.a.a(strF, uriE, iK, !gVar.h());
            fVar.i(iK);
            fVar.f(cVarA.c());
        }
    }
}
