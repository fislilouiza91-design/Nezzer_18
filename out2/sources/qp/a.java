package qp;

import android.net.Uri;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.inject.RaxPreInjectServiceImpl;
import com.aliexpress.adc.adapter.inject.ReactPreInjectServiceImpl;
import com.aliexpress.adc.adapter.inject.pojo.InjectFilterRequest;
import com.aliexpress.adc.adapter.inject.pojo.InjectFilterResult;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.android.aeflash.health.HealthWatcher;
import com.aliexpress.android.aeflash.health.q;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rp.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nPreloadInjectManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreloadInjectManager.kt\ncom/aliexpress/adc/adapter/inject/PreloadInjectManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,128:1\n215#2,2:129\n*S KotlinDebug\n*F\n+ 1 PreloadInjectManager.kt\ncom/aliexpress/adc/adapter/inject/PreloadInjectManager\n*L\n65#1:129,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final LinkedHashMap b;

    /* JADX INFO: renamed from: qp.a$a, reason: collision with other inner class name */
    public static final class C0189a implements q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.aeflash.health.q
        @NotNull
        public final String getBizName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "372853317") ? (String) iSurgeon.surgeon$dispatch("372853317", new Object[]{this}) : "PreloadInjectManager";
        }

        @Override // com.aliexpress.android.aeflash.health.q
        public final int getCacheSize() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1623267369") ? ((Integer) iSurgeon.surgeon$dispatch("1623267369", new Object[]{this})).intValue() : a.a();
        }

        @Override // com.aliexpress.android.aeflash.health.q
        public final int getMaxSize() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "452256007")) {
                return ((Integer) iSurgeon.surgeon$dispatch("452256007", new Object[]{this})).intValue();
            }
            return 10485760;
        }

        @Override // com.aliexpress.android.aeflash.health.q
        public final void onTrimMemory(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2089728478")) {
                iSurgeon.surgeon$dispatch("-2089728478", new Object[]{this, Integer.valueOf(i)});
            }
        }
    }

    static {
        if (AdcConfigManager.a.e("enable_adc_health_check", true)) {
            HealthWatcher.a.z(new C0189a());
        }
        ReactPreInjectServiceImpl reactPreInjectServiceImpl = new ReactPreInjectServiceImpl();
        RaxPreInjectServiceImpl raxPreInjectServiceImpl = new RaxPreInjectServiceImpl();
        b = i0.k(new Pair[]{new Pair("react", reactPreInjectServiceImpl), new Pair("campaign-react", reactPreInjectServiceImpl), new Pair("upr", raxPreInjectServiceImpl), new Pair("campaign-rax", raxPreInjectServiceImpl)});
    }

    public static final int a() {
        int cacheSize = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2110962349")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2110962349", new Object[]{a})).intValue();
        }
        try {
            Iterator it = b.entrySet().iterator();
            while (it.hasNext()) {
                cacheSize += ((b) ((Map.Entry) it.next()).getValue()).getCacheSize();
            }
            Result.constructor-impl(l.a);
            return cacheSize;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return cacheSize;
        }
    }

    @Nullable
    public final InjectFilterResult b(@NotNull View view, @NotNull InjectFilterRequest injectFilterRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1917325283")) {
            return (InjectFilterResult) iSurgeon.surgeon$dispatch("1917325283", new Object[]{this, view, injectFilterRequest});
        }
        i.f(view, "view");
        if ((view instanceof WVUCWebView) && ((WVUCWebView) view).getUCExtension() == null) {
            return null;
        }
        Object tag = view.getTag(2131366693);
        if (tag == null) {
            tag = InitSecurityBridge.BLANK_STRING;
        }
        b bVar = (b) b.get(tag);
        if (bVar != null) {
            return bVar.b(view, injectFilterRequest);
        }
        return null;
    }

    public final void c(@NotNull Uri uri, @NotNull as.g gVar, @NotNull rp.g gVar2) {
        String strJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-973770095")) {
            iSurgeon.surgeon$dispatch("-973770095", new Object[]{this, uri, gVar, gVar2});
            return;
        }
        i.f(uri, "uri");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2068412310")) {
            strJ = (String) iSurgeon2.surgeon$dispatch("-2068412310", new Object[]{this, uri});
        } else {
            strJ = er.a.a.j(uri);
            if (strJ == null) {
                strJ = InitSecurityBridge.BLANK_STRING;
            }
        }
        b bVar = (b) b.get(strJ);
        if (bVar != null) {
            bVar.c(uri, gVar, gVar2);
        } else {
            gVar2.onResult(false);
        }
    }

    public final void d(@NotNull Uri uri) {
        String strJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "81310006")) {
            iSurgeon.surgeon$dispatch("81310006", new Object[]{this, uri});
            return;
        }
        i.f(uri, "uri");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2068412310")) {
            strJ = (String) iSurgeon2.surgeon$dispatch("-2068412310", new Object[]{this, uri});
        } else {
            strJ = er.a.a.j(uri);
            if (strJ == null) {
                strJ = InitSecurityBridge.BLANK_STRING;
            }
        }
        b bVar = (b) b.get(strJ);
        if (bVar != null) {
            bVar.a(uri);
        }
    }
}
