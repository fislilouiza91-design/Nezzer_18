package cs;

import android.net.Uri;
import as.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.systemwebview.net.interceptor.MainHtmlInterceptor;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.offlineresource.ResourceCacheInterceptor;
import ds.a;
import ds.d;
import ds.e;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nInterceptRequestHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterceptRequestHandler.kt\ncom/aliexpress/adc/webview/impl/InterceptRequestHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1855#2,2:97\n1855#2,2:99\n*S KotlinDebug\n*F\n+ 1 InterceptRequestHandler.kt\ncom/aliexpress/adc/webview/impl/InterceptRequestHandler\n*L\n63#1:97,2\n83#1:99,2\n*E\n"})
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList<e> a;
    public boolean b;

    @NotNull
    public final kotlin.e c;

    @NotNull
    public final kotlin.e d;

    public c(@Nullable ResourceCacheInterceptor resourceCacheInterceptor) {
        ArrayList<e> arrayList = new ArrayList<>();
        this.a = arrayList;
        this.c = f.b(new kv1.a<ds.a>() { // from class: com.aliexpress.adc.webview.impl.InterceptRequestHandler$cdnDocumentInterceptor$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final a m51invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1604256030") ? (a) iSurgeon.surgeon$dispatch("-1604256030", new Object[]{this}) : new a();
            }
        });
        this.d = f.b(new kv1.a<MainHtmlInterceptor>() { // from class: com.aliexpress.adc.webview.impl.InterceptRequestHandler$systemMainHtmlInterceptor$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final MainHtmlInterceptor m52invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-338847992") ? (MainHtmlInterceptor) iSurgeon.surgeon$dispatch("-338847992", new Object[]{this}) : new MainHtmlInterceptor();
            }
        });
        arrayList.add(new d());
        if (resourceCacheInterceptor != null) {
            arrayList.add(resourceCacheInterceptor);
        }
    }

    public final void a(@NotNull g gVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1020471103")) {
            iSurgeon.surgeon$dispatch("-1020471103", new Object[]{this, gVar, str});
            return;
        }
        i.f(gVar, "view");
        Iterator<e> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(gVar, str);
        }
    }

    @Nullable
    public final as.f b(@NotNull g gVar, @Nullable as.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189439140")) {
            return (as.f) iSurgeon.surgeon$dispatch("189439140", new Object[]{this, gVar, eVar});
        }
        i.f(gVar, "view");
        if (eVar == null) {
            return null;
        }
        if (!this.b) {
            this.b = true;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-625472012")) {
                iSurgeon2.surgeon$dispatch("-625472012", new Object[]{this, gVar});
            } else {
                gVar.addPerformance("adcHtmlParserStartTime", String.valueOf(System.currentTimeMillis()), false);
            }
        }
        String string = eVar.getUrl().toString();
        i.e(string, "request.url.toString()");
        if (eVar.isForMainFrame()) {
            AdcConfigManager adcConfigManager = AdcConfigManager.a;
            if (adcConfigManager.e("enable_temp_enable_opt_snp", true)) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "554913000")) {
                    return (as.f) iSurgeon3.surgeon$dispatch("554913000", new Object[]{this, gVar, string, eVar});
                }
                if (adcConfigManager.e("enable_resistant", true)) {
                    Uri url = eVar.getUrl();
                    i.e(url, "request.url");
                    if (er.a.J(url)) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        ds.a aVar = InstrumentAPI.support(iSurgeon4, "1093656492") ? (ds.a) iSurgeon4.surgeon$dispatch("1093656492", new Object[]{this}) : (ds.a) this.c.getValue();
                        String string2 = eVar.getUrl().toString();
                        i.e(string2, "request.url.toString()");
                        return aVar.b(gVar, string2, eVar);
                    }
                }
                if (gVar.isUCWeb()) {
                    return null;
                }
                ISurgeon iSurgeon5 = $surgeonFlag;
                return (InstrumentAPI.support(iSurgeon5, "-2106544992") ? (MainHtmlInterceptor) iSurgeon5.surgeon$dispatch("-2106544992", new Object[]{this}) : (MainHtmlInterceptor) this.d.getValue()).b(gVar, string, eVar);
            }
        }
        for (e eVar2 : this.a) {
            String string3 = eVar.getUrl().toString();
            i.e(string3, "request.url.toString()");
            as.f fVarB = eVar2.b(gVar, string3, eVar);
            if (fVarB != null) {
                return fVarB;
            }
        }
        return null;
    }
}
