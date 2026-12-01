package com.alibaba.aliexpresshd.home.ui;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.home.manager.TabBarDecoratorDelegate;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitUserGrowthLifeCycleListener;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/alibaba/aliexpresshd/home/ui/MainActivity$registerHomeTabCmd$1", "Lcom/aliexpress/module/navigation/a;", "home-entrance_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MainActivity$registerHomeTabCmd$1 extends com.aliexpress.module.navigation.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f8491a;

    public MainActivity$registerHomeTabCmd$1(MainActivity mainActivity) {
        this.f8491a = mainActivity;
    }

    public static void a(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "316997877")) {
            iSurgeon.surgeon$dispatch("316997877", new Object[]{mainActivity});
            return;
        }
        BottomNavigationView bottomNavigationView = mainActivity.f8480g;
        if (bottomNavigationView == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(2131365188);
    }

    public static void b(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1949383309")) {
            iSurgeon.surgeon$dispatch("-1949383309", new Object[]{mainActivity});
            return;
        }
        BottomNavigationView bottomNavigationView = mainActivity.f8480g;
        if (bottomNavigationView == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(2131365183);
    }

    public static void c(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "79202801")) {
            iSurgeon.surgeon$dispatch("79202801", new Object[]{mainActivity});
            return;
        }
        BottomNavigationView bottomNavigationView = mainActivity.f8480g;
        if (bottomNavigationView == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(2131365186);
    }

    public static void d(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1212393394")) {
            iSurgeon.surgeon$dispatch("1212393394", new Object[]{mainActivity});
            return;
        }
        BottomNavigationView bottomNavigationView = mainActivity.f8480g;
        if (bottomNavigationView == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(2131365182);
    }

    public static void e(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-816192716")) {
            iSurgeon.surgeon$dispatch("-816192716", new Object[]{mainActivity});
            return;
        }
        BottomNavigationView bottomNavigationView = mainActivity.f8480g;
        if (bottomNavigationView == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(2131365181);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void run(@Nullable android.taobao.windvane.webview.h hVar, @Nullable Activity activity, @Nullable String str) {
        String queryParameter;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-952977633")) {
            iSurgeon.surgeon$dispatch("-952977633", new Object[]{this, hVar, activity, str});
            return;
        }
        if (TextUtils.isEmpty(str) || (queryParameter = Uri.parse(str).getQueryParameter("tab")) == null) {
            return;
        }
        int iHashCode = queryParameter.hashCode();
        final MainActivity mainActivity = this.f8491a;
        switch (iHashCode) {
            case -1361224287:
                if (queryParameter.equals("choice")) {
                    if ("bUser".equals(Uri.parse(str).getQueryParameter(AHESnapshotModel.KEY_BIZ_TYPE))) {
                        com.alibaba.aliexpresshd.home.manager.t tVar = mainActivity.f8477d;
                        if (tVar == null) {
                            kotlin.jvm.internal.i.o("choiceTabFragmentManager");
                            throw null;
                        }
                        tVar.h();
                        TabBarDecoratorDelegate tabBarDecoratorDelegate = mainActivity.f8476c;
                        if (tabBarDecoratorDelegate != null) {
                            tabBarDecoratorDelegate.n();
                        }
                    }
                    mainActivity.f8475b.post(new aa0.i0(mainActivity, 1));
                    return;
                }
                return;
            case 3046176:
                if (queryParameter.equals("cart")) {
                    mainActivity.f8475b.post(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.b0
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i10) {
                                case 0:
                                    MainActivity$registerHomeTabCmd$1.e((MainActivity) mainActivity);
                                    break;
                                default:
                                    com.aliexpress.adc.ssr.chunk.h.d((com.aliexpress.adc.ssr.chunk.h) mainActivity);
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 3208415:
                if (queryParameter.equals("home")) {
                    mainActivity.f8475b.post(new androidx.p001activity.i(mainActivity, 1));
                    return;
                }
                return;
            case 3366608:
                if (queryParameter.equals("myae")) {
                    mainActivity.f8475b.post(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.c0
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i10) {
                                case 0:
                                    MainActivity$registerHomeTabCmd$1.a((MainActivity) mainActivity);
                                    break;
                                case 1:
                                    InitUserGrowthLifeCycleListener.b.c((InitUserGrowthLifeCycleListener) mainActivity);
                                    break;
                                default:
                                    y61.d.a((y61.c) mainActivity);
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 50511102:
                if (queryParameter.equals("category")) {
                    mainActivity.f8475b.post(new androidx.p001activity.k(mainActivity, 1));
                    return;
                }
                return;
            default:
                return;
        }
    }
}
