package com.aliexpress.android.aehome.page;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.g2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.f0;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aehome.event.EventScope;
import com.aliexpress.android.aehome.event.HomeEventBus;
import com.aliexpress.android.aehome.modules.appBar.ui.AppBarModule;
import com.aliexpress.android.aehome.modules.base.BaseHomeModule;
import com.aliexpress.android.aehome.modules.categoryTab.ui.HomeCategoryTabModule;
import com.aliexpress.android.aehome.modules.floorList.FloorListModule;
import com.aliexpress.android.aehome.modules.motion.HomeMotionViewModel;
import com.aliexpress.android.aehome.modules.recommend.RecommendModule;
import com.aliexpress.android.aehome.modules.searchBar.SearchBarModule;
import com.aliexpress.android.aehome.modules.shipto.ShipToWatcherModule;
import com.aliexpress.android.aehome.modules.topBar.ui.TopBarModule;
import com.aliexpress.android.aehome.page.preload.HomePreloadManager;
import com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl;
import com.aliexpress.android.aehome.page.repo.RemoteHomeDataSource;
import com.aliexpress.android.aehome.widget.HomeAHEEngineProvider;
import com.aliexpress.android.globalhouyiadapter.service.GlobalHouyiFragmentConfiguration;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;
import com.aliexpress.android.home.base.lawfulpermission.BaseLawfulPermChecker;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.event.AHEBindSpmEventHandler;
import com.aliexpress.component.ahe.event.AHEHTapEventHandler;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.global.payment.second.AEPaymentSecondFragment2;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.onboard.service.IOnboardService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.utils.NetWorkUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@GlobalHouyiFragmentConfiguration(fragmentName = "HomeFragment")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\rB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/android/aehome/page/NewHomeFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/service/eventcenter/a;", "Lu40/b;", "Ldq0/c;", "<init>", "()V", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "a", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NewHomeFragment extends AEBasicFragment implements com.aliexpress.service.eventcenter.a, u40.b, dq0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a v = new a();
    public l a;
    public d b;
    public HomeEventBus c;
    public qw.b d;
    public HomeAHEEngineProvider e;

    @Nullable
    public g f;

    @Nullable
    public x0 g;

    @Nullable
    public ANCContainerView h;

    @Nullable
    public t i;

    @Nullable
    public HomeMotionViewModel j;
    public boolean l;
    public boolean n;
    public boolean o;

    @Nullable
    public r40.b q;

    @Nullable
    public com.aliexpress.component.ahe.event.a t;

    @NotNull
    public final com.aliexpress.android.aehome.page.c k = new com.aliexpress.android.aehome.page.c();

    @NotNull
    public final com.aliexpress.android.aehome.page.a m = new com.aliexpress.android.aehome.page.a();

    @NotNull
    public final kb0.i p = new kb0.i();

    @NotNull
    public final kotlin.e r = kotlin.f.b(new kv1.a<r40.a>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$shakeController$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final r40.a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1524405034") ? (r40.a) iSurgeon.surgeon$dispatch("-1524405034", new Object[]{this}) : new r40.a();
        }
    });

    @NotNull
    public final c s = new c();

    @NotNull
    public final NewHomeFragment$shipToBroadcastReceiver$1 u = new BroadcastReceiver() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$shipToBroadcastReceiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-130013228")) {
                iSurgeon.surgeon$dispatch("-130013228", new Object[]{this, context, intent});
                return;
            }
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("event source=currency_changed_broadcast_event action=");
                sb.append(intent != null ? intent.getAction() : null);
                sb.append(" country=");
                sb.append(tg0.e.q().g());
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HOME_CURRENCY_LOG: ");
                StringBuilder sb3 = new StringBuilder("event source=currency_changed_broadcast_event action=");
                sb3.append(intent != null ? intent.getAction() : null);
                sb3.append(" country=");
                sb3.append(tg0.e.q().g());
                sb2.append(sb3.toString());
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
            l lVar = this.this$0.a;
            if (lVar != null) {
                lVar.e();
            } else {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
        }
    };

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @VisibleForTesting
        public final void a(@NotNull vv.e eVar, @NotNull g2 g2Var) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1395197440")) {
                iSurgeon.surgeon$dispatch("1395197440", new Object[]{this, eVar, g2Var});
            } else {
                g2Var.a.b(!eVar.d());
            }
        }

        @VisibleForTesting
        public final boolean b(int i, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1199928081")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1199928081", new Object[]{this, str, Integer.valueOf(i)})).booleanValue();
            }
            return "shipToEvent".equals(str) && i == 100;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
            iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 3;
            iArr[Lifecycle.Event.ON_STOP.ordinal()] = 4;
            iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 5;
            a = iArr;
        }
    }

    public static final class c implements y4.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final boolean a(long j, @NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1331067319")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1331067319", new Object[]{this, Long.valueOf(j), jSONObject})).booleanValue();
            }
            o40.h hVar = o40.h.a;
            if (hVar.c()) {
                StringBuilder sb = new StringBuilder("SnapShotTrack: ");
                sb.append("SnapShotTrack eventId = " + j + ", params = " + jSONObject);
                System.out.println((Object) sb.toString());
                if (hVar.d()) {
                    hVar.a().add("SnapShotTrack eventId = " + j + ", params = " + jSONObject);
                }
            }
            rv.c.a aVar = rv.c.a;
            long jA = aVar.a();
            NewHomeFragment newHomeFragment = NewHomeFragment.this;
            if (jA == j) {
                FragmentActivity activity = newHomeFragment.getActivity();
                FragmentActivity activity2 = newHomeFragment.getActivity();
                kotlin.jvm.internal.i.d(activity2, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.SpmPageTrack");
                aVar.c(activity, (ke.f) activity2, jSONObject);
            } else {
                rv.a.C0195a c0195a = rv.a.a;
                if (c0195a.a() == j) {
                    c0195a.b(newHomeFragment.t, newHomeFragment.p, jSONObject);
                } else {
                    rv.d.a aVar2 = rv.d.a;
                    if (aVar2.a() == j) {
                        com.aliexpress.component.ahe.event.a aVar3 = newHomeFragment.t;
                        FragmentActivity activity3 = newHomeFragment.getActivity();
                        kotlin.jvm.internal.i.d(activity3, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.SpmPageTrack");
                        ke.f fVar = (ke.f) activity3;
                        ANCContainerView aNCContainerView = newHomeFragment.h;
                        aVar2.b(aVar3, fVar, aNCContainerView != null ? aNCContainerView.getRecyclerView() : null, jSONObject);
                    }
                }
            }
            return y4.d.a.a(this, j, jSONObject);
        }
    }

    public static void E2(NewHomeFragment newHomeFragment, ANCContainerView aNCContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1413850733")) {
            iSurgeon.surgeon$dispatch("1413850733", new Object[]{newHomeFragment, aNCContainerView});
            return;
        }
        kotlin.jvm.internal.i.f(aNCContainerView, "$anc");
        if (newHomeFragment.a != null) {
            newHomeFragment.e();
        } else {
            aNCContainerView.setRefreshing(false);
        }
    }

    public static void F2(NewHomeFragment newHomeFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088061390")) {
            iSurgeon.surgeon$dispatch("1088061390", new Object[]{newHomeFragment});
            return;
        }
        ANCContainerView aNCContainerView = newHomeFragment.h;
        if (aNCContainerView != null) {
            aNCContainerView.refreshViewAppear();
        }
    }

    public static void G2(NewHomeFragment newHomeFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690306654")) {
            iSurgeon.surgeon$dispatch("-1690306654", new Object[]{newHomeFragment});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "119584179")) {
            iSurgeon2.surgeon$dispatch("119584179", new Object[]{newHomeFragment});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon3, "-2012567554") ? (r40.a) iSurgeon3.surgeon$dispatch("-2012567554", new Object[]{newHomeFragment}) : (r40.a) newHomeFragment.r.getValue()).c(newHomeFragment.getActivity(), newHomeFragment.getPage());
        }
    }

    public static void H2(NewHomeFragment newHomeFragment, com.aliexpress.android.home.base.vm.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572397392")) {
            iSurgeon.surgeon$dispatch("-1572397392", new Object[]{newHomeFragment, bVar});
        } else {
            zk.a.a(new kv1.p<FragmentActivity, com.aliexpress.android.home.base.vm.b, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$observeData$3$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(@NotNull FragmentActivity fragmentActivity, @NotNull com.aliexpress.android.home.base.vm.b bVar2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-760224399")) {
                        iSurgeon2.surgeon$dispatch("-760224399", new Object[]{this, fragmentActivity, bVar2});
                        return;
                    }
                    kotlin.jvm.internal.i.f(fragmentActivity, "activity");
                    kotlin.jvm.internal.i.f(bVar2, "vm");
                    ((com.aliexpress.android.home.base.vm.a) new z0(fragmentActivity).a(com.aliexpress.android.home.base.vm.a.class)).P0(bVar2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((FragmentActivity) obj, (com.aliexpress.android.home.base.vm.b) obj2);
                    return kotlin.l.a;
                }
            }, newHomeFragment.getActivity(), bVar);
        }
    }

    public static void I2(NewHomeFragment newHomeFragment) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1067724015")) {
            iSurgeon.surgeon$dispatch("1067724015", new Object[]{newHomeFragment});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-332641793")) {
            iSurgeon2.surgeon$dispatch("-332641793", new Object[]{newHomeFragment});
            return;
        }
        if (newHomeFragment.V2()) {
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                System.out.println((Object) "FloorMotion_AESplash: [GYL] skip reselectHomeTab after network: waterfall motion holding target position");
                if (eVar.g()) {
                    eVar.a().add("[GYL] skip reselectHomeTab after network: waterfall motion holding target position");
                    return;
                }
                return;
            }
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1127804520")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-1127804520", new Object[]{newHomeFragment})).booleanValue();
        } else {
            ANCContainerView aNCContainerView = newHomeFragment.h;
            if (aNCContainerView != null && (recyclerView = aNCContainerView.getRecyclerView()) != null && (recyclerView.isComputingLayout() || recyclerView.isAnimating() || recyclerView.getScrollState() != 0)) {
                zBooleanValue = true;
            }
        }
        if (!zBooleanValue) {
            newHomeFragment.reselectHomeTab();
            return;
        }
        ANCContainerView aNCContainerView2 = newHomeFragment.h;
        if (aNCContainerView2 == null || (recyclerView2 = aNCContainerView2.getRecyclerView()) == null) {
            return;
        }
        recyclerView2.post(new com.alibaba.aliexpress.android.search.image.presenter.g(newHomeFragment, 2));
    }

    public static void J2(ArrayList arrayList, ArrayList arrayList2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1546755370")) {
            iSurgeon.surgeon$dispatch("1546755370", new Object[]{arrayList, arrayList2});
            return;
        }
        o40.h hVar = o40.h.a;
        String strC0 = o40.j.a.c0();
        if (hVar.c()) {
            StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(strC0, ": ");
            sbB.append("successResults = " + arrayList + ", failResult = " + arrayList2);
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                hVar.a().add("successResults = " + arrayList + ", failResult = " + arrayList2);
            }
        }
    }

    public static void K2(NewHomeFragment newHomeFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "620301765")) {
            iSurgeon.surgeon$dispatch("620301765", new Object[]{newHomeFragment});
            return;
        }
        ANCContainerView aNCContainerView = newHomeFragment.h;
        if (aNCContainerView == null) {
            return;
        }
        aNCContainerView.setRefreshing(false);
    }

    public static void L2(NewHomeFragment newHomeFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223217123")) {
            iSurgeon.surgeon$dispatch("-1223217123", new Object[]{newHomeFragment});
        } else {
            if (newHomeFragment.V2()) {
                return;
            }
            newHomeFragment.reselectHomeTab();
        }
    }

    public static void M2(NewHomeFragment newHomeFragment, androidx.lifecycle.x xVar, Lifecycle.Event event) {
        HomeAHEEngineProvider.LifecycleEvent lifecycleEvent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408642506")) {
            iSurgeon.surgeon$dispatch("-1408642506", new Object[]{newHomeFragment, xVar, event});
            return;
        }
        x0 x0Var = newHomeFragment.g;
        if (x0Var == null) {
            return;
        }
        int i = b.a[event.ordinal()];
        if (i == 1) {
            lifecycleEvent = HomeAHEEngineProvider.LifecycleEvent.ON_START;
        } else if (i == 2) {
            lifecycleEvent = HomeAHEEngineProvider.LifecycleEvent.ON_RESUME;
        } else if (i == 3) {
            lifecycleEvent = HomeAHEEngineProvider.LifecycleEvent.ON_PAUSE;
        } else if (i == 4) {
            lifecycleEvent = HomeAHEEngineProvider.LifecycleEvent.ON_STOP;
        } else if (i != 5) {
            return;
        } else {
            lifecycleEvent = HomeAHEEngineProvider.LifecycleEvent.ON_DESTROY;
        }
        HomeAHEEngineProvider homeAHEEngineProvider = newHomeFragment.e;
        if (homeAHEEngineProvider != null) {
            homeAHEEngineProvider.b(x0Var, lifecycleEvent);
        } else {
            kotlin.jvm.internal.i.o("aheEngineProvider");
            throw null;
        }
    }

    public static void N2(NewHomeFragment newHomeFragment, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "774387837")) {
            iSurgeon.surgeon$dispatch("774387837", new Object[]{newHomeFragment, list});
            return;
        }
        if (list != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "74603437")) {
                iSurgeon2.surgeon$dispatch("74603437", new Object[]{newHomeFragment, list});
                return;
            }
            o40.h hVar = o40.h.a;
            if (hVar.c()) {
                System.out.println((Object) "FloorMotion_AESplash: prepareFloorMotion  AESplash");
                if (hVar.d()) {
                    hVar.a().add("prepareFloorMotion  AESplash");
                }
            }
            HomeMotionViewModel homeMotionViewModel = newHomeFragment.j;
            if (homeMotionViewModel != null) {
                homeMotionViewModel.X0(list);
            }
        }
    }

    public static void O2(NewHomeFragment newHomeFragment, sw.c cVar) {
        int i = 2;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561835737")) {
            iSurgeon.surgeon$dispatch("561835737", new Object[]{newHomeFragment, cVar});
            return;
        }
        d dVar = newHomeFragment.b;
        if (dVar == null) {
            kotlin.jvm.internal.i.o("moduleManager");
            throw null;
        }
        kotlin.jvm.internal.i.e(cVar, "action");
        dVar.e(cVar);
        if (cVar instanceof sw.c.e) {
            newHomeFragment.l = true;
            HomeEventBus homeEventBus = newHomeFragment.c;
            if (homeEventBus == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            homeEventBus.a(null, "home.page.data.received");
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: dispatched snapshot -----------");
                if (eVar.g()) {
                    eVar.a().add("dispatched snapshot -----------");
                    return;
                }
                return;
            }
            return;
        }
        if (cVar instanceof sw.c.a) {
            newHomeFragment.l = true;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-622044908")) {
                iSurgeon2.surgeon$dispatch("-622044908", new Object[]{newHomeFragment});
            } else {
                d dVar2 = newHomeFragment.b;
                if (dVar2 == null) {
                    kotlin.jvm.internal.i.o("moduleManager");
                    throw null;
                }
                RecommendModule recommendModule = (RecommendModule) dVar2.d("home.recommend");
                if (recommendModule != null) {
                    recommendModule.t();
                }
            }
            HomeEventBus homeEventBus2 = newHomeFragment.c;
            if (homeEventBus2 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            homeEventBus2.a(null, "home.page.data.received");
            vw.e eVar2 = vw.e.a;
            if (eVar2.f()) {
                System.out.println((Object) "HomeFlowLog_New: dispatched cache flow, start load recommend-----------");
                if (eVar2.g()) {
                    eVar2.a().add("dispatched cache flow, start load recommend-----------");
                    return;
                }
                return;
            }
            return;
        }
        if (cVar instanceof sw.c.b) {
            newHomeFragment.l = true;
            vw.e eVar3 = vw.e.a;
            if (eVar3.f()) {
                System.out.println((Object) "HomeFlowLog_New: dispatch net flow -----------------");
                if (eVar3.g()) {
                    eVar3.a().add("dispatch net flow -----------------");
                }
            }
            SwipeRefreshLayout swipeRefreshLayout = newHomeFragment.h;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.post(new b9.a(newHomeFragment, 4));
            }
            HomeEventBus homeEventBus3 = newHomeFragment.c;
            if (homeEventBus3 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            homeEventBus3.a(null, "home.page.data.received");
            HomeEventBus homeEventBus4 = newHomeFragment.c;
            if (homeEventBus4 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            homeEventBus4.a(null, "home.page.data.network.received");
            SwipeRefreshLayout swipeRefreshLayout2 = newHomeFragment.h;
            if (swipeRefreshLayout2 != null) {
                swipeRefreshLayout2.postDelayed(new s(newHomeFragment, i2), 10L);
            }
            SwipeRefreshLayout swipeRefreshLayout3 = newHomeFragment.h;
            if (swipeRefreshLayout3 != null) {
                swipeRefreshLayout3.postDelayed(new b40.e(newHomeFragment, i), 2000L);
                return;
            }
            return;
        }
        if (!(cVar instanceof sw.c.f)) {
            if (!(cVar instanceof sw.c.C0202c)) {
                if (cVar.equals(sw.c.g.a)) {
                    HomeEventBus homeEventBus5 = newHomeFragment.c;
                    if (homeEventBus5 != null) {
                        homeEventBus5.a(null, "home.page.loading.showSkeleton");
                        return;
                    } else {
                        kotlin.jvm.internal.i.o("pageEventBus");
                        throw null;
                    }
                }
                return;
            }
            ANCContainerView aNCContainerView = newHomeFragment.h;
            if (aNCContainerView != null) {
                aNCContainerView.setRefreshing(false);
            }
            if (newHomeFragment.l) {
                return;
            }
            HomeEventBus homeEventBus6 = newHomeFragment.c;
            if (homeEventBus6 != null) {
                homeEventBus6.a(cVar, "home.page.data.error");
                return;
            } else {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
        }
        newHomeFragment.l = true;
        ANCContainerView aNCContainerView2 = newHomeFragment.h;
        if (aNCContainerView2 != null) {
            aNCContainerView2.setRefreshing(false);
        }
        HomeEventBus homeEventBus7 = newHomeFragment.c;
        if (homeEventBus7 == null) {
            kotlin.jvm.internal.i.o("pageEventBus");
            throw null;
        }
        homeEventBus7.a(null, "home.page.tab.activated");
        HomeMotionViewModel homeMotionViewModel = newHomeFragment.j;
        if (homeMotionViewModel != null) {
            homeMotionViewModel.m1(!((sw.c.f) cVar).d());
        }
        sw.c.f fVar = (sw.c.f) cVar;
        if (!kotlin.jvm.internal.i.a(fVar.a(), "2") || fVar.d()) {
            return;
        }
        vw.e eVar4 = vw.e.a;
        if (eVar4.f()) {
            StringBuilder sb = new StringBuilder("[GYL 3/5] chunk2 arrived, floors=");
            sb.append(fVar.b().size());
            sb.append(", vm=");
            sb.append(newHomeFragment.j != null);
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder("FloorMotion_AESplash: ");
            StringBuilder sb3 = new StringBuilder("[GYL 3/5] chunk2 arrived, floors=");
            sb3.append(fVar.b().size());
            sb3.append(", vm=");
            System.out.println((Object) a8.a.b(sb3, newHomeFragment.j != null, sb2));
            if (eVar4.g()) {
                eVar4.a().add(string);
            }
        }
        HomeMotionViewModel homeMotionViewModel2 = newHomeFragment.j;
        if (homeMotionViewModel2 != null) {
            homeMotionViewModel2.n1(fVar.b());
        }
    }

    public static void P2(NewHomeFragment newHomeFragment, com.aliexpress.android.home.base.vm.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1438658737")) {
            iSurgeon.surgeon$dispatch("1438658737", new Object[]{newHomeFragment, bVar});
        } else {
            zk.a.a(new kv1.p<FragmentActivity, com.aliexpress.android.home.base.vm.b, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$observeData$4$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(@NotNull FragmentActivity fragmentActivity, @NotNull com.aliexpress.android.home.base.vm.b bVar2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1583905870")) {
                        iSurgeon2.surgeon$dispatch("-1583905870", new Object[]{this, fragmentActivity, bVar2});
                        return;
                    }
                    kotlin.jvm.internal.i.f(fragmentActivity, "activity");
                    kotlin.jvm.internal.i.f(bVar2, "vm");
                    ((com.aliexpress.android.home.base.vm.a) new z0(fragmentActivity).a(com.aliexpress.android.home.base.vm.a.class)).S0(bVar2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((FragmentActivity) obj, (com.aliexpress.android.home.base.vm.b) obj2);
                    return kotlin.l.a;
                }
            }, newHomeFragment.getActivity(), bVar);
        }
    }

    public static final void Q2(NewHomeFragment newHomeFragment, RecyclerView recyclerView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879142979")) {
            iSurgeon.surgeon$dispatch("-879142979", new Object[]{newHomeFragment, recyclerView, Integer.valueOf(i)});
        }
    }

    public static final void R2(NewHomeFragment newHomeFragment, RecyclerView recyclerView, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1992525762")) {
            iSurgeon.surgeon$dispatch("1992525762", new Object[]{newHomeFragment, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
        }
    }

    public final boolean S2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1978675303")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1978675303", new Object[]{this})).booleanValue();
        }
        return this.n && getLifecycle().b().isAtLeast(Lifecycle.State.RESUMED);
    }

    public final void T2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170819766")) {
            iSurgeon.surgeon$dispatch("-170819766", new Object[]{this});
            return;
        }
        if (NetWorkUtil.h(getContext())) {
            d dVar = this.b;
            if (dVar != null) {
                dVar.c("home.module.gdpr");
            } else {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
        }
    }

    public final x0 U2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226463450")) {
            return (x0) iSurgeon.surgeon$dispatch("1226463450", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "-1790655593") ? (x0) iSurgeon2.surgeon$dispatch("-1790655593", new Object[]{this}) : this.g;
    }

    public final boolean V2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220916077")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("220916077", new Object[]{this})).booleanValue();
        }
        HomeMotionViewModel homeMotionViewModel = this.j;
        return homeMotionViewModel != null && homeMotionViewModel.i1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.aehome.page.NewHomeFragment$requestEventRefresh$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void W2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-866390493")) {
            iSurgeon.surgeon$dispatch("-866390493", new Object[]{this});
        } else {
            this.m.b(S2(), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$requestEventRefresh$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m268invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m268invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1458165670")) {
                        iSurgeon2.surgeon$dispatch("1458165670", new Object[]{this});
                    } else {
                        this.this$0.e();
                    }
                }
            });
        }
    }

    @Override // u40.b
    public final void addPoplayerObserver() {
        com.alibaba.aliexpress.masonry.track.visibility.c fragmentVisibilityObserver;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "725038204")) {
            iSurgeon.surgeon$dispatch("725038204", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1476448724")) {
            fragmentVisibilityObserver = (com.alibaba.aliexpress.masonry.track.visibility.c) iSurgeon2.surgeon$dispatch("1476448724", new Object[]{this});
        } else {
            IGlobalHouyiFacadeService iGlobalHouyiFacadeService = (IGlobalHouyiFacadeService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
            fragmentVisibilityObserver = iGlobalHouyiFacadeService != null ? iGlobalHouyiFacadeService.getFragmentVisibilityObserver() : null;
        }
        if (fragmentVisibilityObserver != null) {
            getVisibilityLifecycle().b(fragmentVisibilityObserver);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1647358088")) {
            iSurgeon.surgeon$dispatch("-1647358088", new Object[]{this});
            return;
        }
        if (this.a != null) {
            d dVar = this.b;
            if (dVar == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            FloorListModule floorListModule = (FloorListModule) dVar.d("home.floorList");
            if (floorListModule != null) {
                floorListModule.w();
            }
            l lVar = this.a;
            if (lVar != null) {
                lVar.e();
            } else {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
        }
    }

    @Nullable
    public final xp0.j getAtmosphereConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1083368765")) {
            return (xp0.j) iSurgeon.surgeon$dispatch("-1083368765", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final String getFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "303850430") ? (String) iSurgeon.surgeon$dispatch("303850430", new Object[]{this}) : "HomeFragment";
    }

    public final boolean getHomeDetainState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-755552270") ? ((Boolean) iSurgeon.surgeon$dispatch("-755552270", new Object[]{this})).booleanValue() : dq0.c.a.a(this);
    }

    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744321647")) {
            return (Map) iSurgeon.surgeon$dispatch("-1744321647", new Object[]{this});
        }
        Map<String, String> kvMap = super.getKvMap();
        kotlin.jvm.internal.i.e(kvMap, "kvMap");
        x40.e eVar = x40.e.a;
        kvMap.put("launchType", eVar.O() ? "1" : "2");
        kvMap.put("flashType", eVar.c0() ? "1" : "0");
        kvMap.put("isNewAdapter", String.valueOf(eVar.r()));
        kvMap.put("responsePageId", eVar.B());
        kvMap.put("trackBizType", "homepage");
        return kvMap;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-74316974") ? (String) iSurgeon.surgeon$dispatch("-74316974", new Object[]{this}) : "Home";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1143215686") ? (String) iSurgeon.surgeon$dispatch("1143215686", new Object[]{this}) : "home";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352049730")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("352049730", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026643781")) {
            iSurgeon.surgeon$dispatch("-1026643781", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        k40.b.a.b(getActivity());
        if (com.aliexpress.component.monitor.launch.a.a.c()) {
            T2();
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "647051896")) {
            iSurgeon.surgeon$dispatch("647051896", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        o40.j.a.O1();
        fd0.a.a.a().e(this);
        com.aliexpress.android.aehome.page.c cVar = this.k;
        cVar.c(this);
        cVar.d(this);
        hg0.d dVar = hg0.d.b;
        dVar.b("aecmd://address/zipcode/home/show", new t40.c());
        dVar.b("aecmd://address/zipcode/home/close", new t40.b());
        com.aliexpress.module.navigation.c.c("home/bottom/benefitSheet", new com.aliexpress.module.navigation.a() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment.onCreate.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void run(@Nullable android.taobao.windvane.webview.h hVar, @Nullable Activity activity, @Nullable String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1393814778")) {
                    iSurgeon2.surgeon$dispatch("1393814778", new Object[]{this, hVar, activity, str});
                    return;
                }
                if (activity != null) {
                    Intent intent = activity.getIntent();
                    Bundle extras = intent != null ? intent.getExtras() : null;
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    activity.startActivity(new Intent(activity, (Class<?>) HomeBenefitSheetActivity.class).putExtras(extras));
                }
            }
        });
        cw.b.a.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1557032211")) {
            iSurgeon2.surgeon$dispatch("-1557032211", new Object[]{this});
        } else {
            this.c = new HomeEventBus(EventScope.Page);
            this.d = new qw.b();
            HomeAHEEngineProvider homeAHEEngineProvider = new HomeAHEEngineProvider();
            this.e = homeAHEEngineProvider;
            this.g = homeAHEEngineProvider.a();
            AHEBindSpmEventHandler.enableFixHomeSpm = true;
            AHEHTapEventHandler.INSTANCE.f(true);
            ow.a aVarA = ow.a.d.a();
            HomeRepositoryImpl homeRepositoryImpl = new HomeRepositoryImpl(new RemoteHomeDataSource(), 2);
            qv.d dVar2 = new qv.d(this.g);
            com.aliexpress.component.ahe.event.a aVar = new com.aliexpress.component.ahe.event.a();
            aVar.f(this.p);
            FragmentActivity activity = getActivity();
            kotlin.jvm.internal.i.d(activity, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.SpmPageTrack");
            aVar.e((ke.f) activity);
            this.t = aVar;
            g gVar = new g(aVarA, homeRepositoryImpl, dVar2);
            this.f = gVar;
            this.a = (l) new z0(this, new l.a(gVar)).a(l.class);
        }
        BaseLawfulPermChecker baseLawfulPermCheckerA = BaseLawfulPermChecker.h.a(this, tg0.e.q().g());
        if (baseLawfulPermCheckerA != null) {
            getLifecycle().a(baseLawfulPermCheckerA);
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1820591604")) {
            return (View) iSurgeon.surgeon$dispatch("-1820591604", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131559392, viewGroup, false);
    }

    public final void onDestroy() {
        AHEngine aHEngineH;
        AHEngine aHEngineH2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958256200")) {
            iSurgeon.surgeon$dispatch("-1958256200", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onDestroy enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onDestroy enter");
            }
        }
        super.onDestroy();
        r40.b bVar = this.q;
        if (bVar != null) {
            bVar.b();
        }
        x0 x0VarU2 = U2();
        if (x0VarU2 != null && (aHEngineH2 = x0VarU2.h()) != null) {
            aHEngineH2.h();
        }
        EventCenter.b().f(this);
        x0 x0VarU3 = U2();
        if (x0VarU3 != null && (aHEngineH = x0VarU3.h()) != null) {
            aHEngineH.B();
        }
        if (eVar.f()) {
            String str = "[Lifecycle] onDestroy done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[Lifecycle] onDestroy done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    public final void onDestroyView() {
        ANCContainerView aNCContainerView;
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-529619117")) {
            iSurgeon.surgeon$dispatch("-529619117", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onDestroyView enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onDestroyView enter");
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "451064413")) {
            iSurgeon2.surgeon$dispatch("451064413", new Object[]{this});
        } else {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                l2.a.b(activity).e(this.u);
            }
        }
        d dVar = this.b;
        if (dVar == null) {
            kotlin.jvm.internal.i.o("moduleManager");
            throw null;
        }
        dVar.a();
        this.j = null;
        t tVar = this.i;
        if (tVar != null && (aNCContainerView = this.h) != null && (recyclerView = aNCContainerView.getRecyclerView()) != null) {
            recyclerView.removeOnScrollListener(tVar);
        }
        this.i = null;
        this.h = null;
        super.onDestroyView();
        if (eVar.f()) {
            String str = "[Lifecycle] onDestroyView done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[Lifecycle] onDestroyView done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    public void onEventHandler(@Nullable EventBean event) {
        TopBarModule topBarModule;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100821450")) {
            iSurgeon.surgeon$dispatch("-100821450", new Object[]{this, event});
            return;
        }
        if (event == null) {
            return;
        }
        if ("LoadHomeData".equals(event.getEventName())) {
            int eventId = event.getEventId();
            if (eventId == 100) {
                if (isAlive()) {
                    W2();
                    return;
                }
                return;
            } else {
                if (eventId == 102 && isAlive()) {
                    W2();
                    return;
                }
                return;
            }
        }
        if ("shipToEvent".equals(event.getEventName())) {
            if (event.getEventId() == 100) {
                vw.e eVar = vw.e.a;
                if (eVar.f()) {
                    String str = "event source=EventCenter.ID_SHIP_TO_CHANGED payload=" + event.getObject() + " country=" + tg0.e.q().g() + ' ';
                    StringBuilder sb = new StringBuilder("HOME_CURRENCY_LOG: ");
                    sb.append("event source=EventCenter.ID_SHIP_TO_CHANGED payload=" + event.getObject() + " country=" + tg0.e.q().g() + ' ');
                    System.out.println((Object) sb.toString());
                    if (eVar.g()) {
                        eVar.a().add(str);
                    }
                }
                if (v.b(event.getEventId(), event.getEventName())) {
                    l lVar = this.a;
                    if (lVar == null) {
                        kotlin.jvm.internal.i.o("pageViewModel");
                        throw null;
                    }
                    lVar.e();
                    d dVar = this.b;
                    if (dVar == null || (topBarModule = (TopBarModule) dVar.d("home.topBar")) == null) {
                        return;
                    }
                    TopBarModule.B(topBarModule, getActivity());
                    return;
                }
                return;
            }
            return;
        }
        if ("AccountEvent".equals(event.getEventName())) {
            if (event.getEventId() == 100) {
                l lVar2 = this.a;
                if (lVar2 != null) {
                    lVar2.e();
                    return;
                } else {
                    kotlin.jvm.internal.i.o("pageViewModel");
                    throw null;
                }
            }
            return;
        }
        if ("home_coupon_event".equals(event.getEventName())) {
            if (event.getEventId() == 2 && isAlive()) {
                vw.e eVar2 = vw.e.a;
                if (eVar2.f()) {
                    System.out.println((Object) "HomeFlowLog_New: receive home coupon event, refresh home data");
                    if (eVar2.g()) {
                        eVar2.a().add("receive home coupon event, refresh home data");
                    }
                }
                e();
                return;
            }
            return;
        }
        if ("EVENT_GOP_MOCK".equals(event.getEventName())) {
            if (event.getEventId() == 200 && isAlive()) {
                l lVar3 = this.a;
                if (lVar3 == null) {
                    kotlin.jvm.internal.i.o("pageViewModel");
                    throw null;
                }
                Object object = event.getObject();
                l.j1(lVar3, object != null ? object.toString() : null);
                return;
            }
            return;
        }
        if ("GOP_AUTO_TEST_REFRESH".equals(event.getEventName())) {
            if (event.getEventId() == -999 && isAlive()) {
                l lVar4 = this.a;
                if (lVar4 != null) {
                    lVar4.f1();
                    return;
                } else {
                    kotlin.jvm.internal.i.o("pageViewModel");
                    throw null;
                }
            }
            return;
        }
        if ("home_event_ui_interactive".equals(event.getEventName())) {
            if (event.getEventId() == 1001 && isAlive() && getContext() != null) {
                o40.h hVar = o40.h.a;
                String strC0 = o40.j.a.c0();
                if (hVar.c()) {
                    StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(strC0, ": ");
                    sbB.append("receive interactive delay 3000ms event " + this);
                    System.out.println((Object) sbB.toString());
                    if (hVar.d()) {
                        hVar.a().add("receive interactive delay 3000ms event " + this);
                    }
                }
                T2();
                r40.b bVarA = r40.b.a(getActivity(), new b8.c(this, 2));
                this.q = bVarA;
                if (bVarA != null) {
                    bVarA.d();
                }
                bc0.d.a.f();
                vw.h.a.d();
                return;
            }
            return;
        }
        if ("home_event_ui_interactive_no_delay".equals(event.getEventName())) {
            if (event.getEventId() == 100 && isAlive() && getContext() != null) {
                o40.h hVar2 = o40.h.a;
                o40.j jVar = o40.j.a;
                String strC1 = jVar.c0();
                if (hVar2.c()) {
                    StringBuilder sbB2 = android.taobao.windvane.extra.uc.v.b(strC1, ": ");
                    sbB2.append("receive interactive no delay event " + this);
                    System.out.println((Object) sbB2.toString());
                    if (hVar2.d()) {
                        hVar2.a().add("receive interactive no delay event " + this);
                    }
                }
                jVar.z0(System.currentTimeMillis());
                l lVar5 = this.a;
                if (lVar5 == null) {
                    kotlin.jvm.internal.i.o("pageViewModel");
                    throw null;
                }
                lVar5.m1();
                ISurgeon iSurgeon2 = $surgeonFlag;
                (InstrumentAPI.support(iSurgeon2, "-2012567554") ? (r40.a) iSurgeon2.surgeon$dispatch("-2012567554", new Object[]{this}) : (r40.a) this.r.getValue()).b();
                return;
            }
            return;
        }
        if (!"home_event_ui_render_callback_delay_1000ms".equals(event.getEventName())) {
            if ("event_snap_shot_interactive_no_delay".equals(event.getEventName()) && x40.e.a.k0() && x40.d.a.c()) {
                ub0.a.b().e();
                ub0.a.b().d("homepage", new vw.c(U2()));
                AHEngine.e("homepage", new android.taobao.windvane.extra.uc.i());
                return;
            }
            return;
        }
        if (event.getEventId() == 1002 && isAlive() && getContext() != null) {
            o40.h hVar3 = o40.h.a;
            String strC2 = o40.j.a.c0();
            if (hVar3.c()) {
                StringBuilder sbB3 = android.taobao.windvane.extra.uc.v.b(strC2, ": ");
                sbB3.append("receive interactive  delay 1000ms event " + this);
                System.out.println((Object) sbB3.toString());
                if (hVar3.d()) {
                    hVar3.a().add("receive interactive  delay 1000ms event " + this);
                }
            }
            bc0.d.a.g();
        }
    }

    public final void onInVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1799264902")) {
            iSurgeon.surgeon$dispatch("1799264902", new Object[]{this, aVar});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onInVisible enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onInVisible enter");
            }
        }
        super.onInVisible(aVar);
        this.n = false;
        ANCContainerView aNCContainerView = this.h;
        if (aNCContainerView != null) {
            aNCContainerView.refreshViewAppear();
        }
        d dVar = this.b;
        if (dVar != null) {
            dVar.g();
        }
        String page = getPage();
        String pageId = getPageId();
        g gVar = this.f;
        this.p.e(page, pageId, "Home_Floor", gVar != null ? gVar.m() : null);
        r40.b bVar = this.q;
        if (bVar != null) {
            bVar.e();
        }
        fd0.a.a.a().d(NewHomeFragment.class.getCanonicalName());
        if (eVar.f()) {
            String str = "[Lifecycle] onInVisible done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[Lifecycle] onInVisible done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576843908")) {
            iSurgeon.surgeon$dispatch("-1576843908", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onPause enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onPause enter");
            }
        }
        super.onPause();
        d dVar = this.b;
        if (dVar != null) {
            dVar.h();
        }
        if (eVar.f()) {
            String str = "[Lifecycle] onPause done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[Lifecycle] onPause done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    public final void onResume() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10265611")) {
            iSurgeon.surgeon$dispatch("10265611", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onResume enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onResume enter");
            }
        }
        super.onResume();
        x0 x0VarU2 = U2();
        if (x0VarU2 != null && (aHEngineH = x0VarU2.h()) != null) {
            aHEngineH.D();
        }
        d dVar = this.b;
        if (dVar != null) {
            dVar.i();
        }
        if (eVar.f()) {
            String str = "[Lifecycle] onResume done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[Lifecycle] onResume done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    public final void onStart() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1533739120")) {
            iSurgeon.surgeon$dispatch("-1533739120", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onStart enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onStart enter");
            }
        }
        super.onStart();
        x0 x0VarU2 = U2();
        if (x0VarU2 != null && (aHEngineH = x0VarU2.h()) != null) {
            aHEngineH.I();
        }
        if (eVar.f()) {
            String str = "[Lifecycle] onStart done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[Lifecycle] onStart done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    public final void onStop() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240415958")) {
            iSurgeon.surgeon$dispatch("240415958", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onStop enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onStop enter");
            }
        }
        super.onStop();
        x0 x0VarU2 = U2();
        if (x0VarU2 != null && (aHEngineH = x0VarU2.h()) != null) {
            aHEngineH.J();
        }
        o40.j.a.D2();
        if (eVar.f()) {
            String str = "[Lifecycle] onStop done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[Lifecycle] onStop done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v67, types: [com.aliexpress.android.aehome.page.NewHomeFragment$setupMotionViewModels$2$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        char c2;
        String str;
        RecyclerView recyclerView;
        ANCAdapterHelper adapterHelper;
        RecyclerView recyclerView2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1060355473")) {
            iSurgeon.surgeon$dispatch("1060355473", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onViewCreated enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onViewCreated enter");
            }
        }
        super/*tf0.b*/.onViewCreated(view, bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "558140670")) {
            iSurgeon2.surgeon$dispatch("558140670", new Object[]{this, view});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-2138265670")) {
                iSurgeon3.surgeon$dispatch("-2138265670", new Object[]{this, view});
            } else {
                View viewFindViewById = view.findViewById(2131363801);
                if (viewFindViewById != null) {
                    AEApp aEApp = com.aidc.immortal.a.a;
                    kotlin.jvm.internal.i.e(aEApp, "getContext()");
                    int iA = bt.a.a(aEApp);
                    if (iA > 0 && viewFindViewById.getLayoutParams().height != iA) {
                        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                        layoutParams.height = iA;
                        viewFindViewById.setLayoutParams(layoutParams);
                    }
                }
            }
            d dVar = new d();
            this.b = dVar;
            x0 x0Var = this.g;
            com.aliexpress.component.ahe.event.a aVar = this.t;
            HomeEventBus homeEventBus = this.c;
            if (homeEventBus == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            qw.b bVar = this.d;
            if (bVar == null) {
                kotlin.jvm.internal.i.o("servicesImpl");
                throw null;
            }
            dVar.f(new com.aliexpress.android.aehome.modules.base.c(view, this, x0Var, aVar, homeEventBus, bVar));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1876686782")) {
            iSurgeon4.surgeon$dispatch("1876686782", new Object[]{this});
            str = "moduleManager";
            c2 = 0;
        } else {
            d dVar2 = this.b;
            if (dVar2 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            dVar2.k("home.appBar", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final BaseHomeModule m258invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "-630931843") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("-630931843", new Object[]{this}) : new AppBarModule();
                }
            });
            d dVar3 = this.b;
            if (dVar3 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            dVar3.k("home.topBar", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final BaseHomeModule m260invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "323297052")) {
                        return (BaseHomeModule) iSurgeon5.surgeon$dispatch("323297052", new Object[]{this});
                    }
                    kw.c cVar = new kw.c(0);
                    jw.c cVar2 = new jw.c();
                    jw.b bVar2 = new jw.b();
                    SharedPreferences sharedPreferences = this.this$0.requireContext().getSharedPreferences("topbar_animation", 0);
                    kotlin.jvm.internal.i.e(sharedPreferences, "animPrefs");
                    jw.a aVar2 = new jw.a(sharedPreferences);
                    SharedPreferences sharedPreferences2 = this.this$0.requireContext().getSharedPreferences("topbar_entry_cache", 0);
                    kotlin.jvm.internal.i.e(sharedPreferences2, "entryCachePrefs");
                    jw.e eVar2 = new jw.e(sharedPreferences2);
                    return new TopBarModule(com.aliexpress.android.aehome.modules.topBar.viewmodel.b.a.a(cVar, new kw.d(eVar2), cVar2, bVar2, aVar2, eVar2), jw.d.a.a());
                }
            });
            d dVar4 = this.b;
            if (dVar4 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            dVar4.k("home.searchBar", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final BaseHomeModule m261invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "1277525947")) {
                        return (BaseHomeModule) iSurgeon5.surgeon$dispatch("1277525947", new Object[]{this});
                    }
                    SearchBarModule searchBarModule = new SearchBarModule();
                    searchBarModule.s = hw.g.a.a.a();
                    return searchBarModule;
                }
            });
            d dVar5 = this.b;
            if (dVar5 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            dVar5.k("home.floorList", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final BaseHomeModule m262invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-2063212454")) {
                        return (BaseHomeModule) iSurgeon5.surgeon$dispatch("-2063212454", new Object[]{this});
                    }
                    NewHomeFragment newHomeFragment = this.this$0;
                    HomeAHEEngineProvider homeAHEEngineProvider = newHomeFragment.e;
                    if (homeAHEEngineProvider != null) {
                        return new FloorListModule(homeAHEEngineProvider, newHomeFragment.s);
                    }
                    kotlin.jvm.internal.i.o("aheEngineProvider");
                    throw null;
                }
            });
            d dVar6 = this.b;
            if (dVar6 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            dVar6.k("home.recommend", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final BaseHomeModule m263invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "-1108983559") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("-1108983559", new Object[]{this}) : new RecommendModule();
                }
            });
            d dVar7 = this.b;
            if (dVar7 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            c2 = 0;
            dVar7.k("ae_home_category_tab", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final BaseHomeModule m264invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "-154754664") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("-154754664", new Object[]{this}) : new HomeCategoryTabModule();
                }
            });
            d dVar8 = this.b;
            if (dVar8 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            dVar8.k("home.module.houyiPop", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final BaseHomeModule m265invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "799474231") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("799474231", new Object[]{this}) : new dw.a();
                }
            });
            d dVar9 = this.b;
            if (dVar9 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            str = "moduleManager";
            dVar9.k("home.module.gdpr", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$8
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final BaseHomeModule m266invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "1753703126") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("1753703126", new Object[]{this}) : new bw.b();
                }
            });
            d dVar10 = this.b;
            if (dVar10 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar10.k("home.module.shipto", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$9
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final BaseHomeModule m267invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "-1587035275") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("-1587035275", new Object[]{this}) : new ShipToWatcherModule();
                }
            });
            d dVar11 = this.b;
            if (dVar11 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar11.k("home.module.loadingState", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$10
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final BaseHomeModule m259invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "-153537725") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("-153537725", new Object[]{this}) : new ew.a();
                }
            });
            d dVar12 = this.b;
            if (dVar12 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar12.c("home.floorList");
            d dVar13 = this.b;
            if (dVar13 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar13.c("home.appBar");
            d dVar14 = this.b;
            if (dVar14 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar14.c("home.topBar");
            d dVar15 = this.b;
            if (dVar15 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar15.c("home.searchBar");
            d dVar16 = this.b;
            if (dVar16 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar16.c("home.recommend");
            d dVar17 = this.b;
            if (dVar17 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar17.c("ae_home_category_tab");
            d dVar18 = this.b;
            if (dVar18 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar18.c("home.module.houyiPop");
            d dVar19 = this.b;
            if (dVar19 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar19.c("home.module.shipto");
            d dVar20 = this.b;
            if (dVar20 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar20.c("home.module.loadingState");
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-119108467")) {
            Object[] objArr = new Object[1];
            objArr[c2] = this;
            iSurgeon5.surgeon$dispatch("-119108467", objArr);
        } else {
            l lVar = this.a;
            if (lVar == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            final int i = 0;
            lVar.a1().f(getViewLifecycleOwner(), new f0() { // from class: com.aliexpress.android.aehome.page.n
                public final void onChanged(Object obj) {
                    switch (i) {
                        case 0:
                            NewHomeFragment.O2(this, (sw.c) obj);
                            break;
                        case 1:
                            AEPaymentSecondFragment2.F3(this, (IDMComponent) obj);
                            break;
                        default:
                            KRHomeFragmentV5.X2(this, (lt.c) obj);
                            break;
                    }
                }
            });
            l lVar2 = this.a;
            if (lVar2 == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            lVar2.Z0().f(this, new o(this, i));
            l lVar3 = this.a;
            if (lVar3 == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            lVar3.X0().f(this, new p(this, 0));
            l lVar4 = this.a;
            if (lVar4 == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            lVar4.Y0().f(this, new q(this, 0));
            HomeEventBus homeEventBus2 = this.c;
            if (homeEventBus2 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            androidx.lifecycle.x viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner, "viewLifecycleOwner");
            homeEventBus2.b("home.page.recommend.subTabRequest", viewLifecycleOwner, new kv1.l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$observeData$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m255invoke(obj);
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m255invoke(@Nullable Object obj) {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "476962024")) {
                        iSurgeon6.surgeon$dispatch("476962024", new Object[]{this, obj});
                        return;
                    }
                    fw.b bVar2 = obj instanceof fw.b ? (fw.b) obj : null;
                    if (bVar2 == null) {
                        return;
                    }
                    l lVar5 = this.this$0.a;
                    if (lVar5 != null) {
                        lVar5.h1(bVar2);
                    } else {
                        kotlin.jvm.internal.i.o("pageViewModel");
                        throw null;
                    }
                }
            });
            HomeEventBus homeEventBus3 = this.c;
            if (homeEventBus3 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            androidx.lifecycle.x viewLifecycleOwner2 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner2, "viewLifecycleOwner");
            homeEventBus3.b("home.page.theme.changed", viewLifecycleOwner2, new kv1.l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$observeData$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m256invoke(obj);
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m256invoke(@Nullable Object obj) {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "488278151")) {
                        iSurgeon6.surgeon$dispatch("488278151", new Object[]{this, obj});
                        return;
                    }
                    vv.e eVar2 = obj instanceof vv.e ? (vv.e) obj : null;
                    if (eVar2 == null) {
                        return;
                    }
                    FragmentActivity activity = this.this$0.getActivity();
                    Window window = activity != null ? activity.getWindow() : null;
                    if (window == null) {
                        return;
                    }
                    NewHomeFragment.v.a(eVar2, new g2(window, window.getDecorView()));
                }
            });
            HomeEventBus homeEventBus4 = this.c;
            if (homeEventBus4 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            androidx.lifecycle.x viewLifecycleOwner3 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner3, "viewLifecycleOwner");
            homeEventBus4.b("home.page.recommend.hasCategoryTabModel", viewLifecycleOwner3, new kv1.l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$observeData$7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m257invoke(obj);
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m257invoke(@Nullable Object obj) {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "499594278")) {
                        iSurgeon6.surgeon$dispatch("499594278", new Object[]{this, obj});
                        return;
                    }
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    if (bool != null) {
                        this.this$0.o = bool.booleanValue();
                    }
                }
            });
            FragmentActivity activity = getActivity();
            if (activity != null) {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "1067236834")) {
                    iSurgeon6.surgeon$dispatch("1067236834", new Object[]{this, activity});
                } else {
                    IntentFilter intentFilterA = androidx.appcompat.app.p.a("currency_changed_broadcast_event");
                    FragmentActivity activity2 = getActivity();
                    if (activity2 != null) {
                        l2.a.b(activity2).c(this.u, intentFilterA);
                    }
                }
            }
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-651787506")) {
            iSurgeon7.surgeon$dispatch("-651787506", new Object[]{this});
        } else {
            getViewLifecycleOwner().getLifecycle().a(new androidx.lifecycle.v() { // from class: com.aliexpress.android.aehome.page.r
                public final void r(androidx.lifecycle.x xVar, Lifecycle.Event event) {
                    NewHomeFragment.M2(this.a, xVar, event);
                }
            });
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "185620501")) {
            iSurgeon8.surgeon$dispatch("185620501", new Object[]{this});
        } else {
            View view2 = getView();
            ANCContainerView aNCContainerView = view2 != null ? (ANCContainerView) view2.findViewById(2131363792) : null;
            this.h = aNCContainerView;
            if (aNCContainerView != null && (adapterHelper = aNCContainerView.getAdapterHelper()) != null) {
                adapterHelper.e();
            }
            final ANCContainerView aNCContainerView2 = this.h;
            if (aNCContainerView2 != null) {
                RecyclerView recyclerView3 = aNCContainerView2.getRecyclerView();
                if (recyclerView3 != null) {
                    recyclerView3.setItemAnimator((RecyclerView.ItemAnimator) null);
                }
                if (eVar.f()) {
                    System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onViewCreated itemAnimator set null");
                    if (eVar.g()) {
                        eVar.a().add("[Lifecycle] onViewCreated itemAnimator set null");
                    }
                }
                ANCContainerView aNCContainerView3 = this.h;
                if (aNCContainerView3 != null && (recyclerView = aNCContainerView3.getRecyclerView()) != null) {
                    recyclerView.addOnChildAttachStateChangeListener(new u(this));
                }
                ANCContainerView aNCContainerView4 = this.h;
                if (aNCContainerView4 != null) {
                    Lifecycle lifecycle = getLifecycle();
                    kotlin.jvm.internal.i.e(lifecycle, "lifecycle");
                    aNCContainerView4.bindObserver(lifecycle);
                }
                ANCContainerView aNCContainerView5 = this.h;
                if (aNCContainerView5 != null) {
                    aNCContainerView5.addOnChildContainerHeightAdjustListener(new v(this));
                }
                ISurgeon iSurgeon9 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon9, "-1658562512")) {
                    iSurgeon9.surgeon$dispatch("-1658562512", new Object[]{this, aNCContainerView2});
                } else {
                    aNCContainerView2.setAncSpConfig(new w(this));
                }
                aNCContainerView2.setOnRefreshListener(new SwipeRefreshLayout.g() { // from class: com.aliexpress.android.aehome.page.m
                    public final void onRefresh() {
                        NewHomeFragment.E2(this.a, aNCContainerView2);
                    }
                });
            }
        }
        ISurgeon iSurgeon10 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon10, "-1873796294")) {
            iSurgeon10.surgeon$dispatch("-1873796294", new Object[]{this});
        } else {
            ANCContainerView aNCContainerView6 = this.h;
            if (aNCContainerView6 != null && (recyclerView2 = aNCContainerView6.getRecyclerView()) != null) {
                t tVar = new t(this);
                this.i = tVar;
                recyclerView2.addOnScrollListener(tVar);
            }
        }
        ISurgeon iSurgeon11 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon11, "-1863340273")) {
            iSurgeon11.surgeon$dispatch("-1863340273", new Object[]{this});
        } else {
            d dVar21 = this.b;
            if (dVar21 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            RecommendModule recommendModule = (RecommendModule) dVar21.d("home.recommend");
            if (recommendModule != null) {
                recommendModule.v(HomePreloadManager.a.n());
            }
            HomePreloadManager.a.c();
            l lVar5 = this.a;
            if (lVar5 == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            lVar5.V0();
        }
        ISurgeon iSurgeon12 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon12, "-1535367663")) {
            iSurgeon12.surgeon$dispatch("-1535367663", new Object[]{this});
        } else {
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                z0 z0Var = new z0(activity3);
                com.aliexpress.android.home.base.vm.HomeMotionViewModel homeMotionViewModel = (com.aliexpress.android.home.base.vm.HomeMotionViewModel) new z0(activity3, new x()).a(com.aliexpress.android.home.base.vm.HomeMotionViewModel.class);
                HomeMotionViewModel homeMotionViewModel2 = homeMotionViewModel instanceof HomeMotionViewModel ? (HomeMotionViewModel) homeMotionViewModel : null;
                this.j = homeMotionViewModel2;
                if (homeMotionViewModel2 == null && eVar.f()) {
                    String strConcat = "setupMotionViewModels: base vm already created as ".concat(homeMotionViewModel.getClass().getName());
                    System.out.println((Object) ("FloorMotion_AESplash: " + "setupMotionViewModels: base vm already created as ".concat(homeMotionViewModel.getClass().getName())));
                    if (eVar.g()) {
                        eVar.a().add(strConcat);
                    }
                }
                HomeMotionViewModel homeMotionViewModel3 = this.j;
                if (homeMotionViewModel3 != 0) {
                    ANCContainerView aNCContainerView7 = this.h;
                    homeMotionViewModel3.Z0(aNCContainerView7 != null ? aNCContainerView7.getRecyclerView() : null);
                    homeMotionViewModel3.o1(new kv1.a<lz.e>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$setupMotionViewModels$2$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        @Nullable
                        public final lz.e invoke() {
                            ISurgeon iSurgeon13 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon13, "427514675")) {
                                return (lz.e) iSurgeon13.surgeon$dispatch("427514675", new Object[]{this});
                            }
                            d dVar22 = this.this$0.b;
                            if (dVar22 == null) {
                                kotlin.jvm.internal.i.o("moduleManager");
                                throw null;
                            }
                            RecommendModule recommendModule2 = (RecommendModule) dVar22.d("home.recommend");
                            if (recommendModule2 != null) {
                                return recommendModule2.r();
                            }
                            return null;
                        }
                    });
                }
            }
        }
        ISurgeon iSurgeon13 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon13, "-1328099740")) {
            iSurgeon13.surgeon$dispatch("-1328099740", new Object[]{this});
        } else {
            HomeEventBus homeEventBus5 = this.c;
            if (homeEventBus5 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            androidx.lifecycle.x viewLifecycleOwner4 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner4, "viewLifecycleOwner");
            homeEventBus5.b("home.page.shipto.changed", viewLifecycleOwner4, new kv1.l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$subscribeShipToChanged$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m272invoke(obj);
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m272invoke(@Nullable Object obj) {
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "-347985615")) {
                        iSurgeon14.surgeon$dispatch("-347985615", new Object[]{this, obj});
                        return;
                    }
                    vw.e eVar2 = vw.e.a;
                    if (eVar2.f()) {
                        String str2 = "event source=HomeEvents.SHIPTO_CHANGED payload=" + obj + " country=" + tg0.e.q().g() + ' ';
                        StringBuilder sb = new StringBuilder("HOME_CURRENCY_LOG: ");
                        sb.append("event source=HomeEvents.SHIPTO_CHANGED payload=" + obj + " country=" + tg0.e.q().g() + ' ');
                        System.out.println((Object) sb.toString());
                        if (eVar2.g()) {
                            eVar2.a().add(str2);
                        }
                    }
                    this.this$0.e();
                }
            });
        }
        ISurgeon iSurgeon14 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon14, "-543057209")) {
            iSurgeon14.surgeon$dispatch("-543057209", new Object[]{this});
        } else {
            HomeEventBus homeEventBus6 = this.c;
            if (homeEventBus6 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            androidx.lifecycle.x viewLifecycleOwner5 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner5, "viewLifecycleOwner");
            homeEventBus6.b("home.page.pullRefresh", viewLifecycleOwner5, new kv1.l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$subscribePullRefreshTrigger$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m271invoke(obj);
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m271invoke(@Nullable Object obj) {
                    ISurgeon iSurgeon15 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon15, "-1929318490")) {
                        iSurgeon15.surgeon$dispatch("-1929318490", new Object[]{this, obj});
                    } else {
                        this.this$0.e();
                    }
                }
            });
        }
        this.k.b(getActivity(), (ViewStub) view.findViewById(2131368505));
        if (eVar.f()) {
            String str2 = "[Lifecycle] onViewCreated done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[Lifecycle] onViewCreated done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.aehome.page.NewHomeFragment$consumeDeferredRefreshIfVisible$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void onVisible(@Nullable le.a aVar) {
        IOnboardService serviceInstance;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567498497")) {
            iSurgeon.surgeon$dispatch("1567498497", new Object[]{this, aVar});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onVisible enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onVisible enter");
            }
        }
        super.onVisible(aVar);
        this.n = true;
        d dVar = this.b;
        if (dVar != null) {
            dVar.j();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1208653826")) {
            iSurgeon2.surgeon$dispatch("-1208653826", new Object[]{this});
        } else {
            this.m.a(S2(), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$consumeDeferredRefreshIfVisible$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m254invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m254invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1525558849")) {
                        iSurgeon3.surgeon$dispatch("1525558849", new Object[]{this});
                    } else {
                        this.this$0.e();
                    }
                }
            });
        }
        ANCContainerView aNCContainerView = this.h;
        if (aNCContainerView != null) {
            aNCContainerView.refreshViewAppear();
        }
        this.p.f();
        r40.b bVar = this.q;
        if (bVar != null) {
            bVar.d();
        }
        try {
            if ((getActivity() instanceof AEBasicActivity) && (serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IOnboardService.class)) != null) {
                AEBasicActivity activity = getActivity();
                kotlin.jvm.internal.i.d(activity, "null cannot be cast to non-null type com.aliexpress.framework.base.AEBasicActivity");
                serviceInstance.showNextOnboardNode(activity);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        vw.e eVar2 = vw.e.a;
        if (eVar2.f()) {
            String str = "[Lifecycle] onVisible done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[Lifecycle] onVisible done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb.toString());
            if (eVar2.g()) {
                eVar2.a().add(str);
            }
        }
    }

    public final void reselectHomeTab() {
        kotlin.l lVar;
        AppBarLayout appBarLayoutFindViewById;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824222068")) {
            iSurgeon.surgeon$dispatch("-824222068", new Object[]{this});
            return;
        }
        try {
            View view = getView();
            if (view != null && (appBarLayoutFindViewById = view.findViewById(2131363782)) != null) {
                appBarLayoutFindViewById.setExpanded(true, false);
            }
            ANCContainerView aNCContainerView = this.h;
            if (aNCContainerView != null) {
                aNCContainerView.scrollToTop(false);
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void scrollToOutSideTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2125172575")) {
            iSurgeon.surgeon$dispatch("2125172575", new Object[]{this});
        } else {
            dq0.c.a.b(this);
        }
    }

    public final void setHomeDetainState(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-634109926")) {
            iSurgeon.surgeon$dispatch("-634109926", new Object[]{this, Boolean.valueOf(z)});
        } else {
            dq0.c.a.c(this, z);
        }
    }
}
