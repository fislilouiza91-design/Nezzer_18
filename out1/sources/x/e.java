package x;

import android.app.Application;
import android.content.res.AssetManager;
import android.os.Build;
import android.taobao.windvane.config.EnvEnum;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import androidx.recyclerview.widget.ItemTouchHelper;
import c1.n;
import com.taobao.orange.OrangeConfig;
import com.taobao.weaver.prefetch.WMLPrefetch;
import java.io.File;
import java.io.IOException;
import y.j;
import y.k;
import y.l;
import y.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f16837a = false;

    public static void a(Application application, y.e eVar) throws Throwable {
        if (f16837a) {
            n.f();
            return;
        }
        n.f();
        if (application == null) {
            throw new NullPointerException("init error, context is null");
        }
        y.a.f16949n = application;
        c1.e.a();
        String str = TextUtils.isEmpty(null) ? "caches" : null;
        android.taobao.windvane.cache.a aVarB = android.taobao.windvane.cache.a.b();
        synchronized (aVarB) {
            try {
                n.a();
                System.currentTimeMillis();
                try {
                    WMLPrefetch.getInstance().registerHandler(new w0.a());
                } catch (Throwable th2) {
                    th2.getMessage();
                    n.g();
                }
                if (aVarB.f202a == null) {
                    android.taobao.windvane.cache.b.f().getClass();
                    aVarB.f202a = android.taobao.windvane.cache.b.a(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, str, "wvcache");
                    android.taobao.windvane.cache.b.f().getClass();
                    aVarB.f203b = android.taobao.windvane.cache.b.a(300, str, "wvimage");
                }
                if (n.e()) {
                    System.currentTimeMillis();
                    n.a();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        CookieSyncManager.createInstance(application);
        AssetManager assets = y.a.f16949n.getResources().getAssets();
        try {
            File fileD = m0.c.d(y.a.f16949n, "windvane/ucsdk");
            File[] fileArrListFiles = fileD.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                m0.c.f(assets.open("uclibs.zip"), fileD.getAbsolutePath());
            }
            eVar.f16981g = fileD.getAbsolutePath();
            n.f();
        } catch (IOException unused) {
        }
        y.a.a().b(eVar);
        c1.b.f();
        q0.b.init();
        boolean z10 = r.f17039b;
        r rVar = r.a.f17051a;
        l lVarA = l.a();
        lVarA.getClass();
        lVarA.b(c1.b.d("wv_main_config", "domainwv-data"));
        y.f.a().getClass();
        y.f.b(c1.b.d("wv_main_config", "commonwv-data"));
        WVConfigManager.c().f221b.put("domain", new c());
        WVConfigManager.c().f221b.put("common", new d());
        k kVarB = k.b();
        if (kVarB.f17019a.compareAndSet(false, true)) {
            String strD = c1.b.d("wv_main_config", "cookie_black_list");
            n.f();
            kVarB.c(strD);
            try {
                OrangeConfig.getInstance().registerListener(new String[]{"cookie_black_list"}, new j());
            } catch (Throwable unused2) {
            }
        }
        WVConfigManager.c().f222c.put("cookie_black_list", k.b());
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                String strA = c1.a.a(application);
                if (!TextUtils.isEmpty(strA) && !TextUtils.equals(strA, y.a.f16949n.getPackageName())) {
                    String[] strArrSplit = strA.split(":");
                    if (strArrSplit.length == 2) {
                        WebView.setDataDirectorySuffix("wv_multi_" + strArrSplit[1]);
                    }
                }
            }
        } catch (Throwable unused3) {
        }
        try {
            n.f();
            String str2 = WVUCWebView.WINDVANE;
            eVar.getClass();
        } catch (Throwable unused4) {
            Object[] objArr = new Object[0];
            if (n.h() && n.f4590b != null) {
                n.d("failed to load WVUCWebView", objArr);
            }
        }
        f16837a = true;
    }

    public static void b(EnvEnum envEnum) {
        if (envEnum != null) {
            try {
                envEnum.getValue();
                n.f();
                y.a.f16947l = envEnum;
                if (c1.b.c("wv_evn", "evn_value") == envEnum.getKey()) {
                    return;
                }
                WVConfigManager.c().d();
                if (r0.e.getWvPackageAppConfig() != null) {
                    r0.e.getWvPackageAppConfig().getGlobalConfig().reset();
                }
                c1.b.g(envEnum.getKey(), "wv_evn", "evn_value");
                WVConfigManager.c().e(WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromTypeActive);
            } catch (Throwable unused) {
            }
        }
    }
}
