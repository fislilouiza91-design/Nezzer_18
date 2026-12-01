package rq;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.prerender.f;
import com.aliexpress.adc.adapter.prerender.q;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.j;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import cr.g;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public static final ConcurrentHashMap<Integer, Uri> c = new ConcurrentHashMap<>();

    @NotNull
    public static String d = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public static final AtomicInteger e = new AtomicInteger(0);

    @NotNull
    public final g a = new g();

    @SourceDebugExtension({"SMAP\nHomeEmbedSceneHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeEmbedSceneHelper.kt\ncom/aliexpress/adc/module/biz/HomeEmbedSceneHelper$Companion\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,219:1\n215#2,2:220\n*S KotlinDebug\n*F\n+ 1 HomeEmbedSceneHelper.kt\ncom/aliexpress/adc/module/biz/HomeEmbedSceneHelper$Companion\n*L\n75#1:220,2\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final void a(int i, Uri uri) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2046995970")) {
                iSurgeon.surgeon$dispatch("-2046995970", new Object[]{d.b, Integer.valueOf(i), uri});
                return;
            }
            d.c.put(Integer.valueOf(i), uri);
            if (j.a.f()) {
                com.aliexpress.adc.utils.d.e("addTabInfo, index = " + i + ", uri = " + uri);
            }
        }

        public final int b(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-240382936")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-240382936", new Object[]{this, jSONObject})).intValue();
            }
            int i = -1;
            if (jSONObject != null) {
                try {
                    String string = jSONObject.getString("tabIndex");
                    if (string != null) {
                        i = Integer.parseInt(string);
                    }
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                    return i;
                }
            }
            Result.constructor-impl(l.a);
            return i;
        }

        public final void c(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-41485944")) {
                iSurgeon.surgeon$dispatch("-41485944", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            com.aliexpress.adc.config.e eVar = com.aliexpress.adc.config.e.d;
            if (eVar.t()) {
                com.aliexpress.adc.utils.d.e("processTabSnapshotPrefetch, index = " + i);
                int iE = eVar.e(1, "embed_tab_cdn_html_prefetch_size");
                int i2 = i - iE;
                int i3 = iE + i;
                int i4 = Integer.parseInt("1");
                if (i2 < i4) {
                    i2 = i4;
                }
                for (Map.Entry<Integer, Uri> entry : d.c.entrySet()) {
                    int iIntValue = entry.getKey().intValue();
                    Uri value = entry.getValue();
                    if (iIntValue != i && iIntValue >= i2 && iIntValue <= i3) {
                        if (j.a.f()) {
                            com.aliexpress.adc.utils.d.e("HomeEmbedSceneHelper startPrefetchTabPage, index = " + iIntValue + ", uri = " + value);
                        }
                        com.aliexpress.adc.prefetch.html.j.a.k(value);
                    }
                }
            }
        }
    }

    public d() {
        EventCenter.b().e(new rq.a(), new EventType[]{EventType.build("adc_page_re_prerender_event", 267395088)});
        EventCenter.b().e(new b(), new EventType[]{EventType.build("adc_prerender_error_event", 267399184)});
    }

    public static void a(dr.g gVar, JSONObject jSONObject, d dVar) {
        boolean zA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-991228628")) {
            iSurgeon.surgeon$dispatch("-991228628", new Object[]{gVar, jSONObject, dVar});
            return;
        }
        i.f(dVar, "this$0");
        try {
            String strF = gVar.f();
            a.a(b.b(jSONObject), gVar.e());
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-421683162")) {
                zA = ((Boolean) iSurgeon2.surgeon$dispatch("-421683162", new Object[]{dVar, jSONObject})).booleanValue();
            } else {
                zA = i.a(jSONObject != null ? jSONObject.getString("tabIndex") : null, "1");
            }
            if (zA) {
                f fVar = f.a;
                boolean zC = fVar.c(gVar.a());
                com.aliexpress.adc.utils.d.c("HomeEmbed", "enableTabPreRender = " + zC + " , url = " + strF);
                if (zC) {
                    d = gVar.f();
                    fVar.f(gVar.f());
                    return;
                }
                q.a.b(gVar.a(), strF);
            }
            boolean zG = dVar.g(gVar);
            com.aliexpress.adc.utils.d.c("HomeEmbed", "enableDataPrefetch = " + zG + ", url = " + strF);
            if (zG) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-462014567")) {
                    iSurgeon3.surgeon$dispatch("-462014567", new Object[]{dVar, gVar});
                } else {
                    String strF2 = gVar.f();
                    dVar.a.b(new g.a(strF2, new com.aliexpress.android.aeflash.utils.g(strF2, 2)));
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void b(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1849851540")) {
            iSurgeon.surgeon$dispatch("-1849851540", new Object[]{eventBean});
            return;
        }
        try {
            if (com.aliexpress.adc.config.d.d.q()) {
                Object obj = eventBean.object;
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject != null) {
                    String string = jSONObject.getString("pageUrl");
                    if (!TextUtils.isEmpty(string)) {
                        f fVar = f.a;
                        Uri uri = Uri.parse(string);
                        i.e(uri, "parse(url)");
                        if (fVar.c(er.a.g(uri))) {
                            com.aliexpress.adc.utils.d.c("HomeEmbed", "pageDestroy, startPreRender , url = " + string);
                            i.e(string, DialogData.ActionBtn.ACTION_URL);
                            fVar.f(string);
                        }
                    }
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void c(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1482955240")) {
            iSurgeon.surgeon$dispatch("1482955240", new Object[]{eventBean});
            return;
        }
        try {
            if (!TextUtils.isEmpty(d)) {
                StringBuilder sb = new StringBuilder("retry prepender , currentRetryCount = ");
                AtomicInteger atomicInteger = e;
                sb.append(atomicInteger.get());
                sb.append(", maxCount = 2");
                com.aliexpress.adc.utils.d.p(sb.toString());
                if (atomicInteger.get() <= 2) {
                    TaskUtil.f(new com.aliexpress.sky.user.ui.d(eventBean, 1), "HomeEmbed");
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-643015804")) {
            iSurgeon.surgeon$dispatch("-643015804", new Object[0]);
        } else {
            f.a.f(d);
        }
    }

    public static void e(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "310084283")) {
            iSurgeon.surgeon$dispatch("310084283", new Object[]{eventBean});
            return;
        }
        com.aliexpress.adc.config.d dVar = com.aliexpress.adc.config.d.d;
        if (dVar.c("enable_retry_prerender_when_error", true)) {
            Object obj = eventBean.object;
            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject == null) {
                return;
            }
            String string = jSONObject.getString("pageUrl");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            f fVar = f.a;
            Uri uri = Uri.parse(string);
            i.e(uri, "parse(url)");
            if (fVar.c(er.a.g(uri))) {
                com.aliexpress.adc.utils.d.p("retry prepender , url = " + d);
                if (dVar.c("enable_retry_prerender_when_error_delay", true)) {
                    com.aliexpress.adc.cache.j.a.b(1500L, new c());
                } else {
                    fVar.f(d);
                }
                e.getAndIncrement();
            }
        }
    }

    public static void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658958559")) {
            iSurgeon.surgeon$dispatch("1658958559", new Object[]{str});
            return;
        }
        i.f(str, "$url");
        com.aliexpress.adc.utils.d.c("HomeEmbed", "processDataPrefetch, url: ".concat(str));
        long jF = AdcConfigManager.a.f(600, "default_prefetch_expire_time");
        cr.e eVarC = ir.c.a().c();
        if (eVarC != null) {
            eVarC.c(Long.valueOf(jF), str);
        }
    }

    public final boolean g(dr.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1081653639")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1081653639", new Object[]{this, gVar})).booleanValue();
        }
        try {
            if (gVar.m() && er.a.a.s(gVar.f()) && AdcConfigManager.a.e("enable_data_prefetches_v2", true)) {
                Result.constructor-impl(l.a);
                return true;
            }
            return false;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return true;
        }
    }

    public final void h(@NotNull dr.g gVar, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1724411408")) {
            iSurgeon.surgeon$dispatch("1724411408", new Object[]{this, gVar, jSONObject});
        } else {
            TaskUtil.f(new com.aliexpress.module.global.payment.front.a(1, gVar, jSONObject, this), "HomeEmbedSceneHelper");
        }
    }
}
