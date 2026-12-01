package xz;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.r0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.banner.preload.BannerTemplateInfo;
import com.aliexpress.android.aesearch.srp.util.pool.TaskPriority;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a f = new a();

    @NotNull
    public final AtomicReference<xz.a> a = new AtomicReference<>(null);

    @NotNull
    public final Handler b = new Handler(Looper.getMainLooper());

    @NotNull
    public final tz.a c = new tz.a();
    public boolean d;

    @Nullable
    public b e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final String a(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1347333478") ? (String) iSurgeon.surgeon$dispatch("1347333478", new Object[]{e.f, str, str2}) : com.aliexpress.framework.base.a.a(str, "/searchData/banner_ahe_data_", str2);
        }
    }

    public static void a(Context context, e eVar, x0 x0Var) {
        BannerTemplateInfo bannerTemplateInfo;
        JSONObject object;
        BannerTemplateInfo bannerTemplateInfo2;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "188050461")) {
            iSurgeon.surgeon$dispatch("188050461", new Object[]{context, eVar, x0Var});
            return;
        }
        i.f(context, "$context");
        i.f(eVar, "this$0");
        tz.a aVar = eVar.c;
        i.f(x0Var, "$engineRouter");
        ky.b bVar = ky.b.a;
        if (bVar.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("BannerPreload", ": ", "phase2 preload enter (thread=", sb);
            sbA.append(Thread.currentThread().getName());
            sbA.append(')');
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        try {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            String strB = gg0.c.b(absolutePath + "/searchData/banner_ahe_template_info");
            if (strB == null || strB.length() == 0) {
                if (bVar.b()) {
                    System.out.println((Object) (ky.b.a("BannerPreload") + ": phase2 skip: no disk cache (template_info empty)"));
                    return;
                }
                return;
            }
            try {
                bannerTemplateInfo = (BannerTemplateInfo) JSON.parseObject(strB, BannerTemplateInfo.class);
            } catch (Throwable th) {
                if (ky.b.a.b()) {
                    ky.b.a("BannerPreload");
                    th.getMessage();
                }
                bannerTemplateInfo = null;
            }
            if (bannerTemplateInfo != null && bannerTemplateInfo.getTemplateName().length() != 0) {
                i.e(absolutePath, "cacheDir");
                String strB2 = gg0.c.b(a.a(absolutePath, bannerTemplateInfo.getTemplateName()));
                if (strB2 == null || strB2.length() == 0) {
                    BannerTemplateInfo bannerTemplateInfo3 = bannerTemplateInfo;
                    if (ky.b.a.b()) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(ky.b.a("BannerPreload"));
                        sb2.append(": ");
                        sb2.append("phase2 skip: data file empty for " + bannerTemplateInfo3.getTemplateName());
                        System.out.println((Object) sb2.toString());
                        return;
                    }
                    return;
                }
                try {
                    object = JSON.parseObject(strB2);
                } catch (Throwable th2) {
                    if (ky.b.a.b()) {
                        ky.b.a("BannerPreload");
                        th2.getMessage();
                    }
                    object = null;
                }
                if (object == null) {
                    if (ky.b.a.b()) {
                        System.out.println((Object) (ky.b.a("BannerPreload") + ": phase2 skip: rawData null after parse"));
                        return;
                    }
                    return;
                }
                AHETemplateItem aHETemplateItem = new AHETemplateItem();
                aHETemplateItem.name = bannerTemplateInfo.getTemplateName();
                aHETemplateItem.version = bannerTemplateInfo.getVersion();
                aHETemplateItem.templateUrl = bannerTemplateInfo.getTemplateUrl();
                ky.b bVar2 = ky.b.a;
                if (bVar2.b()) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(ky.b.a("BannerPreload"));
                    sb3.append(": ");
                    StringBuilder sb4 = new StringBuilder("phase2 disk read: template=");
                    sb4.append(bannerTemplateInfo.getTemplateName());
                    sb4.append(", version=");
                    bannerTemplateInfo2 = bannerTemplateInfo;
                    sb4.append(bannerTemplateInfo2.getVersion());
                    sb3.append(sb4.toString());
                    System.out.println((Object) sb3.toString());
                } else {
                    bannerTemplateInfo2 = bannerTemplateInfo;
                }
                AHETemplateItem aHETemplateItemB = aVar.b(x0Var, aHETemplateItem);
                if (aHETemplateItemB == null) {
                    if (bVar2.b()) {
                        System.out.println((Object) (ky.b.a("BannerPreload") + ": phase2 skip: template not available in engine"));
                        return;
                    }
                    return;
                }
                f0 f0VarK = x0Var.k(context, aHETemplateItemB);
                if (!f0VarK.c() && (obj = f0VarK.a) != null) {
                    AHERootView aHERootView = (AHERootView) obj;
                    if (x0Var.s(context, aVar.a(object, null), aHERootView, -1, new AHERenderOptions.a().j((r0) null).a()).c()) {
                        if (bVar2.b()) {
                            ky.b.a("BannerPreload");
                            return;
                        }
                        return;
                    }
                    eVar.a.set(new xz.a(aHERootView, strB2));
                    if (bVar2.b()) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(ky.b.a("BannerPreload"));
                        sb5.append(": ");
                        sb5.append("phase2 preload done: template=" + bannerTemplateInfo2.getTemplateName());
                        System.out.println((Object) sb5.toString());
                        return;
                    }
                    return;
                }
                if (bVar2.b()) {
                    ky.b.a("BannerPreload");
                    f0VarK.c();
                    return;
                }
                return;
            }
            if (ky.b.a.b()) {
                System.out.println((Object) (ky.b.a("BannerPreload") + ": phase2 skip: templateInfo invalid (name empty or null)"));
            }
        } catch (Throwable th3) {
            if (ky.b.a.b()) {
                ky.b.a("BannerPreload");
                th3.getMessage();
            }
        }
    }

    public static void b(e eVar, final Context context, final String str, final String str2, final AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "799890717")) {
            iSurgeon.surgeon$dispatch("799890717", new Object[]{eVar, context, str, str2, aHETemplateItem});
            return;
        }
        i.f(eVar, "this$0");
        eVar.e = null;
        c20.b.a.e(TaskPriority.NORMAL, "banner_disk", new Runnable() { // from class: xz.d
            @Override // java.lang.Runnable
            public final void run() {
                e.c(context, str, str2, aHETemplateItem);
            }
        });
    }

    public static void c(Context context, String str, String str2, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723803933")) {
            iSurgeon.surgeon$dispatch("723803933", new Object[]{context, str, str2, aHETemplateItem});
            return;
        }
        BannerTemplateInfo bannerTemplateInfo = new BannerTemplateInfo();
        bannerTemplateInfo.setTemplateName(str);
        bannerTemplateInfo.setVersion(aHETemplateItem.version);
        String str3 = aHETemplateItem.templateUrl;
        if (str3 == null) {
            str3 = InitSecurityBridge.BLANK_STRING;
        }
        bannerTemplateInfo.setTemplateUrl(str3);
        String absolutePath = context.getCacheDir().getAbsolutePath();
        gg0.c.e(android.taobao.windvane.jsbridge.api.d.b(absolutePath, "/searchData/banner_ahe_template_info"), JSON.toJSONString(bannerTemplateInfo, new SerializerFeature[]{SerializerFeature.DisableCircularReferenceDetect}));
        i.e(absolutePath, "cacheDir");
        gg0.c.e(a.a(absolutePath, str), str2);
        if (ky.b.a.b()) {
            System.out.println((Object) (ky.b.a("BannerPreload") + ": " + "phase1 disk write done: template=".concat(str)));
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "447117828")) {
            iSurgeon.surgeon$dispatch("447117828", new Object[]{this});
            return;
        }
        if (ky.b.a.b()) {
            System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "BannerPreload", ": clearCache"));
        }
        b bVar = this.e;
        if (bVar != null) {
            this.b.removeCallbacks(bVar);
        }
        this.e = null;
        this.a.set(null);
        this.d = false;
    }

    @Nullable
    public final AHERootView e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1736342214")) {
            return (AHERootView) iSurgeon.surgeon$dispatch("-1736342214", new Object[]{this, str});
        }
        xz.a andSet = this.a.getAndSet(null);
        if (andSet != null) {
            boolean zA = i.a(andSet.a(), str);
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append(ky.b.a("BannerPreload"));
                sb.append(": ");
                sb.append("phase3 consume: ".concat(zA ? "hit" : "miss (data mismatch)"));
                System.out.println((Object) sb.toString());
            }
            if (zA) {
                return andSet.b();
            }
        } else if (ky.b.a.b()) {
            System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "BannerPreload", ": phase3 consume: no cache"));
            return null;
        }
        return null;
    }

    public final void f(@NotNull final Context context, @NotNull final x0 x0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-239364244")) {
            iSurgeon.surgeon$dispatch("-239364244", new Object[]{this, context, x0Var});
            return;
        }
        i.f(context, "context");
        i.f(x0Var, "engineRouter");
        ub0.c.a = true;
        ub0.c.b = true;
        if (ky.b.a.b()) {
            System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "BannerPreload", ": phase2 preload submit"));
        }
        c20.b.a.e(TaskPriority.HIGH, "banner_prerender", new Runnable() { // from class: xz.c
            @Override // java.lang.Runnable
            public final void run() {
                e.a(context, this, x0Var);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Runnable, xz.b] */
    public final void g(@NotNull final Context context, @NotNull com.aliexpress.android.aesearch.srp.module.appbar.banner.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-989322908")) {
            iSurgeon.surgeon$dispatch("-989322908", new Object[]{this, context, aVar});
            return;
        }
        if (this.d) {
            return;
        }
        this.d = true;
        JSONObject jSONObjectY0 = aVar.y0();
        final String jSONString = jSONObjectY0 != null ? JSON.toJSONString(jSONObjectY0, new SerializerFeature[]{SerializerFeature.DisableCircularReferenceDetect}) : null;
        if (jSONString == null) {
            this.d = false;
            return;
        }
        final AHETemplateItem aHETemplateItemT0 = aVar.T0();
        if (aHETemplateItemT0 == null) {
            this.d = false;
            return;
        }
        final String str = aHETemplateItemT0.name;
        if (str == null) {
            this.d = false;
            return;
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("BannerPreload"));
            sb.append(": ");
            sb.append("phase1 save: template=" + str + ", dataLen=" + jSONString.length());
            System.out.println((Object) sb.toString());
        }
        ?? r2 = new Runnable() { // from class: xz.b
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = jSONString;
                AHETemplateItem aHETemplateItem = aHETemplateItemT0;
                e.b(this.a, context, str, str2, aHETemplateItem);
            }
        };
        this.e = r2;
        this.b.postDelayed(r2, 2000L);
    }
}
