package com.alibaba.aliexpress.featuremanager;

import aa0.z0;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.global.payment.sdk.request.Request;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.android.aesearch.srp.share.viewmodel.SearchListViewModel;
import com.aliexpress.android.moduleaisku.ui.AISkuANCQuantityVH;
import com.aliexpress.app.init.tasks.InitUserGrowthLifeCycleListener;
import com.aliexpress.service.app.BaseApplication;
import com.google.android.play.core.splitinstall.SplitInstallException;
import com.google.android.play.core.splitinstall.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final a f7672n = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public static p f7673o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kotlin.e f7675b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public com.google.android.play.core.splitinstall.d f7677d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public s f7685l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f7674a = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AtomicInteger f7676c = new AtomicInteger(-1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final kotlin.e f7678e = kotlin.f.b(new FeatureManager$installStateListener$2(this));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayList f7679f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f7680g = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final ConcurrentLinkedQueue<s> f7681h = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final ConcurrentLinkedQueue<s> f7682i = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f7683j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f7684k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final Handler f7686m = new Handler(Looper.getMainLooper());

    public static final class a {
        @JvmStatic
        @JvmOverloads
        @NotNull
        public final p a(@NotNull Context context) {
            p pVar;
            kotlin.jvm.internal.i.f(context, "context");
            p pVar2 = p.f7673o;
            if (pVar2 != null) {
                return pVar2;
            }
            synchronized (this) {
                pVar = p.f7673o;
                if (pVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    kotlin.jvm.internal.i.e(applicationContext, "context.applicationContext");
                    pVar = new p(applicationContext);
                    Context applicationContext2 = context.getApplicationContext();
                    kotlin.jvm.internal.i.e(applicationContext2, "context.applicationContext");
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("country_changed_broadcast_event");
                    l2.a.b(applicationContext2).c(new BroadcastReceiver() { // from class: com.alibaba.aliexpress.featuremanager.FeaturesOnDemandMgr$registerCountryCodeChangeListener$1
                        @Override // android.content.BroadcastReceiver
                        public void onReceive(@Nullable Context context2, @Nullable Intent intent) {
                            if (BaseApplication.hasOpenActivity()) {
                                t.a();
                            }
                        }
                    }, intentFilter);
                    p.f7673o = pVar;
                }
            }
            return pVar;
        }
    }

    public p(final Context context) {
        this.f7675b = kotlin.f.b(new kv1.a<com.google.android.play.core.splitinstall.b>() { // from class: com.alibaba.aliexpress.featuremanager.FeatureManager$installManager$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final com.google.android.play.core.splitinstall.b m154invoke() {
                com.google.android.play.core.splitinstall.v vVar;
                Context context2 = context;
                synchronized (i0.class) {
                    try {
                        if (i0.a == null) {
                            Context applicationContext = context2.getApplicationContext();
                            if (applicationContext != null) {
                                context2 = applicationContext;
                            }
                            i0.a = new com.google.android.play.core.splitinstall.v(new com.google.android.play.core.splitinstall.i(context2));
                        }
                        vVar = i0.a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                com.google.android.play.core.splitinstall.b bVar = (com.google.android.play.core.splitinstall.b) vVar.a.zza();
                bVar.f((com.google.android.play.core.splitinstall.e) this.f7678e.getValue());
                return bVar;
            }
        });
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final p h(@NotNull Context context) {
        a aVar = f7672n;
        kotlin.jvm.internal.i.f(context, "context");
        return aVar.a(context);
    }

    public static boolean j(@NotNull Resources resources, @NotNull String str) {
        String strA = CodeInputView.EMPTY_TEXT;
        try {
            int i10 = Build.VERSION.SDK_INT;
            AssetManager assetManager = (AssetManager) (i10 >= 24 ? u.d(resources).b("mResourcesImpl") : u.d(resources)).b("mAssets").f7701a;
            String strA2 = wa0.b.a();
            strA = i10 > 27 ? x.a(assetManager, strA2) : x.b(assetManager, strA2);
            System.out.println("ReflectAssetsUtil, resPath: " + strA);
        } catch (Throwable th2) {
            System.err.println("ReflectAssetsUtil, getResPath error, t: " + th2);
            th2.printStackTrace();
        }
        kotlin.jvm.internal.i.e(strA, "getResPath(resources)");
        boolean zU = kotlin.text.w.u(strA, str, false);
        if (!zU) {
            System.err.println("FeatureManager, isAssetsReady false, feature: " + str + ", path: " + strA);
        }
        return zU;
    }

    public final void a(@NotNull g gVar) {
        synchronized (this.f7679f) {
            this.f7679f.add(gVar);
        }
    }

    public final void b(final s sVar, final xi1.g gVar) {
        a0.d(gVar);
        Objects.toString(sVar.f7690c);
        final h hVar = sVar.f7690c;
        if (hVar == null) {
            return;
        }
        gVar.g(new m(sVar, gVar, this, hVar));
        gVar.e(new xi1.d() { // from class: com.alibaba.aliexpress.featuremanager.n
            public final void onFailure(Exception exc) {
                s sVar2 = sVar;
                kotlin.jvm.internal.i.f(sVar2, "$request");
                xi1.g gVar2 = gVar;
                p pVar = this;
                kotlin.jvm.internal.i.f(pVar, "this$0");
                h hVar2 = hVar;
                kotlin.jvm.internal.i.f(hVar2, "$this_run");
                Objects.toString(sVar2.f7688a);
                boolean z10 = exc instanceof SplitInstallException;
                if (z10) {
                    kotlin.jvm.internal.i.e("Exception(" + a0.a(((SplitInstallException) exc).getErrorCode()) + ")\n", "{\n            StringBuil…    .toString()\n        }");
                } else {
                    exc.toString();
                }
                a0.d(gVar2);
                pVar.f7683j.set(false);
                pVar.f7682i.add(sVar2);
                if (sVar2.f7694g != 1) {
                    sVar2.f7694g = 1;
                }
                SplitInstallException splitInstallException = z10 ? (SplitInstallException) exc : null;
                if (splitInstallException != null && splitInstallException.getErrorCode() == -1) {
                    pVar.g().c().c(new z0());
                }
                SplitInstallException splitInstallException2 = z10 ? (SplitInstallException) exc : null;
                r.a(sVar2.f7693f, 2, Integer.valueOf(splitInstallException2 == null ? -9999 : splitInstallException2.getErrorCode()));
                hVar2.d(sVar2, exc);
            }
        });
        gVar.c(new o(sVar, hVar));
    }

    public final void c() {
        AtomicBoolean atomicBoolean = this.f7683j;
        if (!atomicBoolean.get() && BaseApplication.hasOpenActivity()) {
            ConcurrentLinkedQueue<s> concurrentLinkedQueue = this.f7681h;
            if (concurrentLinkedQueue.isEmpty()) {
                ConcurrentLinkedQueue<s> concurrentLinkedQueue2 = this.f7682i;
                if (concurrentLinkedQueue2.isEmpty()) {
                    return;
                }
                kotlin.jvm.internal.i.l(Integer.valueOf(concurrentLinkedQueue2.size()), "retryFailedModules delay 1 min, downloadFailedQueue size: ");
                Handler handler = this.f7686m;
                handler.removeCallbacksAndMessages(null);
                final int i10 = 0;
                handler.postDelayed(new Runnable() { // from class: com.alibaba.aliexpress.featuremanager.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i10) {
                            case 0:
                                p pVar = (p) this;
                                if (BaseApplication.hasOpenActivity()) {
                                    ConcurrentLinkedQueue<s> concurrentLinkedQueue3 = pVar.f7682i;
                                    if (!concurrentLinkedQueue3.isEmpty()) {
                                        s sVar = null;
                                        for (s sVar2 : concurrentLinkedQueue3) {
                                            if (sVar2.f7688a.contains("ucSo")) {
                                                concurrentLinkedQueue3.remove(sVar2);
                                                sVar = sVar2;
                                            }
                                        }
                                        ConcurrentLinkedQueue<s> concurrentLinkedQueue4 = pVar.f7681h;
                                        concurrentLinkedQueue4.addAll(concurrentLinkedQueue3);
                                        if (sVar != null) {
                                            concurrentLinkedQueue4.add(sVar);
                                        }
                                        concurrentLinkedQueue3.clear();
                                        pVar.c();
                                        break;
                                    }
                                }
                                break;
                            case 1:
                                SearchListViewModel.O0((SearchListViewModel) this);
                                break;
                            case 2:
                                AISkuANCQuantityVH.U((AISkuANCQuantityVH) this);
                                break;
                            case 3:
                                InitUserGrowthLifeCycleListener.b.d((Activity) this);
                                break;
                            default:
                                cp0.f.d((Request.a) this);
                                break;
                        }
                    }
                }, FelinCountDownView.MIN_MILL);
                return;
            }
            kotlin.jvm.internal.i.l(Integer.valueOf(concurrentLinkedQueue.size()), "downloadByQueue, downloadQueue.size: ");
            s sVarPoll = concurrentLinkedQueue.poll();
            if (sVarPoll != null) {
                Set setE = g().e();
                kotlin.jvm.internal.i.e(setE, "installManager.installedModules");
                com.google.android.play.core.splitinstall.c.a aVar = new com.google.android.play.core.splitinstall.c.a();
                boolean z10 = false;
                for (String str : sVarPoll.f7688a) {
                    if (!setE.contains(str)) {
                        aVar.a.add(str);
                        z10 = true;
                    }
                }
                if (!z10) {
                    c();
                    return;
                }
                y yVar = sVarPoll.f7693f;
                yVar.a();
                yVar.f7716i = System.currentTimeMillis();
                yVar.f7720m = "featureDownloadByQueueInstall";
                yVar.f7721n = "feature";
                com.google.android.play.core.splitinstall.c cVar = new com.google.android.play.core.splitinstall.c(aVar);
                kotlin.jvm.internal.i.l(cVar.a, "featureInstall, builder: ");
                this.f7676c.set(-1);
                atomicBoolean.set(true);
                xi1.g gVarD = g().d(cVar);
                kotlin.jvm.internal.i.e(gVarD, "installManager.startInstall(r)");
                b(sVarPoll, gVarD);
            }
        }
    }

    public final void d(@NotNull s sVar) {
        kotlin.jvm.internal.i.f(sVar, "request");
        ArrayList<String> arrayList = sVar.f7688a;
        kotlin.jvm.internal.i.l(arrayList, "execute request, splits: ");
        y yVar = sVar.f7693f;
        yVar.a();
        yVar.f7716i = System.currentTimeMillis();
        if (arrayList.isEmpty()) {
            yVar.f7720m = "languageInstall";
            yVar.f7721n = "lang";
            Set setG = g().g();
            kotlin.jvm.internal.i.e(setG, "installManager.installedLanguages");
            com.google.android.play.core.splitinstall.c.a aVar = new com.google.android.play.core.splitinstall.c.a();
            for (String str : sVar.f7689b) {
                if (!setG.contains(str)) {
                    aVar.b.add(Locale.forLanguageTag(str));
                }
            }
            xi1.g gVarD = g().d(new com.google.android.play.core.splitinstall.c(aVar));
            kotlin.jvm.internal.i.e(gVarD, "installManager.startInstall(builder.build())");
            b(sVar, gVarD);
            return;
        }
        boolean z10 = sVar.f7691d;
        String str2 = yVar.f7709b;
        String str3 = yVar.f7708a;
        if (!z10) {
            kotlin.jvm.internal.i.l(str3, "addTasksToQueueAndToDownload, request: ");
            ke.i.u("featureAddTaskToQueue", kotlin.collections.i0.k(new Pair[]{new Pair("splits", str3), new Pair("bizScene", str2)}));
            this.f7681h.add(sVar);
            c();
            return;
        }
        yVar.f7720m = "featureBlockDownloadInstall";
        yVar.f7721n = "feature";
        AtomicInteger atomicInteger = this.f7676c;
        if (atomicInteger.get() != -1) {
            g().a(atomicInteger.get());
            atomicInteger.set(-1);
            this.f7684k.set(true);
        }
        Set setE = g().e();
        kotlin.jvm.internal.i.e(setE, "installManager.installedModules");
        com.google.android.play.core.splitinstall.c.a aVar2 = new com.google.android.play.core.splitinstall.c.a();
        for (String str4 : arrayList) {
            if (!setE.contains(str4)) {
                aVar2.a.add(str4);
            }
        }
        com.google.android.play.core.splitinstall.c cVar = new com.google.android.play.core.splitinstall.c(aVar2);
        kotlin.jvm.internal.i.l(cVar.a, "featureInstall, isBlockDownload: true, builder: ");
        kotlin.jvm.internal.i.f(str3, "feature");
        ke.i.u("featureBlockTypeInstall", kotlin.collections.i0.k(new Pair[]{new Pair("splits", str3), new Pair("bizScene", str2)}));
        this.f7683j.set(true);
        xi1.g gVarD2 = g().d(cVar);
        kotlin.jvm.internal.i.e(gVarD2, "installManager.startInstall(r)");
        b(sVar, gVarD2);
    }

    @Nullable
    public final f e(@NotNull String str) {
        Iterator it = this.f7680g.entrySet().iterator();
        while (it.hasNext()) {
            ((f) ((Map.Entry) it.next()).getValue()).getClass();
        }
        return null;
    }

    @Nullable
    public final f f(@NotNull String str) {
        kotlin.jvm.internal.i.f(str, WVPluginManager.KEY_NAME);
        return (f) this.f7680g.get(str);
    }

    @NotNull
    public final com.google.android.play.core.splitinstall.b g() {
        Object value = this.f7675b.getValue();
        kotlin.jvm.internal.i.e(value, "<get-installManager>(...)");
        return (com.google.android.play.core.splitinstall.b) value;
    }

    public final boolean i() {
        List<String> list = j.f7657a;
        return j.b(g().e()).isEmpty();
    }

    public final boolean k(@NotNull String str) {
        kotlin.jvm.internal.i.f(str, "feature");
        return g().e().contains(str);
    }

    public final boolean l(@Nullable String str, @Nullable String str2) {
        if (kotlin.text.w.E(str)) {
            return false;
        }
        boolean zK = k(str);
        ke.i.t(str2, "AE_REMOTE_is_feature_installed", kotlin.collections.i0.k(new Pair[]{new Pair("isFeatureInstalled", String.valueOf(zK)), new Pair("bizScene", str2)}));
        return zK;
    }

    public final void m() {
        this.f7683j.set(false);
        s sVar = this.f7685l;
        if (sVar == null) {
            c();
            return;
        }
        this.f7685l = null;
        if (sVar == null) {
            return;
        }
        d(sVar);
    }

    public final void n(@NotNull g gVar) {
        synchronized (this.f7679f) {
            this.f7679f.remove(gVar);
        }
    }
}
