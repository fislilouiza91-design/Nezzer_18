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
import androidx.p004lifecycle.Lifecycle;
import androidx.p004lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aehome.ahe.HomeAHEEngineProvider;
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
import com.aliexpress.android.globalhouyiadapter.service.GlobalHouyiFragmentConfiguration;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;
import com.aliexpress.android.home.base.lawfulpermission.BaseLawfulPermChecker;
import com.aliexpress.app.AEApp;
import com.aliexpress.component.ahe.event.AHEBindSpmEventHandler;
import com.aliexpress.component.ahe.event.AHEHTapEventHandler;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.home.service.HomeEventConst;
import com.aliexpress.module.onboard.service.IOnboardService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.utils.NetWorkUtil;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@GlobalHouyiFragmentConfiguration(fragmentName = "HomeFragment")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\rB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/android/aehome/page/NewHomeFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "", "Lcom/aliexpress/service/eventcenter/a;", "Lu40/b;", "Ldq0/c;", "<init>", "()V", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "a", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NewHomeFragment extends AEBasicFragment implements com.aliexpress.service.eventcenter.a, u40.b, dq0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public static final a f18005v = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f18006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f18007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HomeEventBus f18008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public qw.b f18009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HomeAHEEngineProvider f18010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public g f18011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public x0 f18012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public ANCContainerView f18013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public t f18014i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public HomeMotionViewModel f18015j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f18017l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f18019n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f18020o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public r40.b f18022q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public com.aliexpress.component.ahe.event.a f18025t;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final com.aliexpress.android.aehome.page.c f18016k = new com.aliexpress.android.aehome.page.c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final com.aliexpress.android.aehome.page.a f18018m = new com.aliexpress.android.aehome.page.a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final kb0.i f18021p = new kb0.i();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final kotlin.e f18023r = kotlin.f.b(new kv1.a<r40.a>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$shakeController$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // kv1.a
        @NotNull
        public final r40.a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1524405034") ? (r40.a) iSurgeon.surgeon$dispatch("-1524405034", new Object[]{this}) : new r40.a();
        }
    });

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final c f18024s = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final NewHomeFragment$shipToBroadcastReceiver$1 f18026u = new BroadcastReceiver() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$shipToBroadcastReceiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-130013228")) {
                iSurgeon.surgeon$dispatch("-130013228", new Object[]{this, context, intent});
                return;
            }
            vw.e eVar = vw.e.f71779a;
            if (eVar.f()) {
                StringBuilder sb2 = new StringBuilder("event source=currency_changed_broadcast_event action=");
                sb2.append(intent != null ? intent.getAction() : null);
                sb2.append(" country=");
                sb2.append(tg0.e.q().g());
                String string = sb2.toString();
                StringBuilder sb3 = new StringBuilder("HOME_CURRENCY_LOG: ");
                StringBuilder sb4 = new StringBuilder("event source=currency_changed_broadcast_event action=");
                sb4.append(intent != null ? intent.getAction() : null);
                sb4.append(" country=");
                sb4.append(tg0.e.q().g());
                sb3.append(sb4.toString());
                System.out.println((Object) sb3.toString());
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
            l lVar = this.this$0.f18006a;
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
                g2Var.f2483a.b(!eVar.d());
            }
        }

        @VisibleForTesting
        public final boolean b(int i12, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1199928081")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1199928081", new Object[]{this, str, Integer.valueOf(i12)})).booleanValue();
            }
            return "shipToEvent".equals(str) && i12 == 100;
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18027a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
            iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 3;
            iArr[Lifecycle.Event.ON_STOP.ordinal()] = 4;
            iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 5;
            f18027a = iArr;
        }
    }

    public static final class c implements y4.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // y4.d
        public final boolean a(long j12, @NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1331067319")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1331067319", new Object[]{this, Long.valueOf(j12), jSONObject})).booleanValue();
            }
            o40.h hVar = o40.h.f63776a;
            if (hVar.c()) {
                StringBuilder sb2 = new StringBuilder("SnapShotTrack: ");
                sb2.append("SnapShotTrack eventId = " + j12 + ", params = " + jSONObject);
                System.out.println((Object) sb2.toString());
                if (hVar.d()) {
                    hVar.a().add("SnapShotTrack eventId = " + j12 + ", params = " + jSONObject);
                }
            }
            rv.c.a aVar = rv.c.f67667a;
            long jA = aVar.a();
            NewHomeFragment newHomeFragment = NewHomeFragment.this;
            if (jA == j12) {
                FragmentActivity fragmentActivityM15getActivity = newHomeFragment.getActivity();
                LayoutInflater.Factory factoryM15getActivity = newHomeFragment.getActivity();
                kotlin.jvm.internal.i.d(factoryM15getActivity, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.SpmPageTrack");
                aVar.c(fragmentActivityM15getActivity, (ke.f) factoryM15getActivity, jSONObject);
            } else {
                rv.a.C0910a c0910a = rv.a.f67664a;
                if (c0910a.a() == j12) {
                    c0910a.b(newHomeFragment.f18025t, newHomeFragment.f18021p, jSONObject);
                } else {
                    rv.d.a aVar2 = rv.d.f67670a;
                    if (aVar2.a() == j12) {
                        com.aliexpress.component.ahe.event.a aVar3 = newHomeFragment.f18025t;
                        LayoutInflater.Factory factoryM15getActivity2 = newHomeFragment.getActivity();
                        kotlin.jvm.internal.i.d(factoryM15getActivity2, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.SpmPageTrack");
                        ke.f fVar = (ke.f) factoryM15getActivity2;
                        ANCContainerView aNCContainerView = newHomeFragment.f18013h;
                        aVar2.b(aVar3, fVar, aNCContainerView != null ? aNCContainerView.getRecyclerView() : null, jSONObject);
                    }
                }
            }
            return y4.d.a.a(this, j12, jSONObject);
        }
    }

    public static void E2(NewHomeFragment newHomeFragment, ANCContainerView anc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1413850733")) {
            iSurgeon.surgeon$dispatch("1413850733", new Object[]{newHomeFragment, anc});
            return;
        }
        kotlin.jvm.internal.i.f(anc, "$anc");
        if (newHomeFragment.f18006a != null) {
            newHomeFragment.e();
        } else {
            anc.setRefreshing(false);
        }
    }

    public static void F2(NewHomeFragment newHomeFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088061390")) {
            iSurgeon.surgeon$dispatch("1088061390", new Object[]{newHomeFragment});
            return;
        }
        ANCContainerView aNCContainerView = newHomeFragment.f18013h;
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
            (InstrumentAPI.support(iSurgeon3, "-2012567554") ? (r40.a) iSurgeon3.surgeon$dispatch("-2012567554", new Object[]{newHomeFragment}) : (r40.a) newHomeFragment.f18023r.getValue()).c(newHomeFragment.getActivity(), newHomeFragment.getPage());
        }
    }

    public static void H2(NewHomeFragment newHomeFragment, com.aliexpress.android.home.base.vm.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572397392")) {
            iSurgeon.surgeon$dispatch("-1572397392", new Object[]{newHomeFragment, bVar});
        } else {
            zk.a.a(new kv1.p<FragmentActivity, com.aliexpress.android.home.base.vm.b, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$observeData$3$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull FragmentActivity activity, @NotNull com.aliexpress.android.home.base.vm.b vm2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-760224399")) {
                        iSurgeon2.surgeon$dispatch("-760224399", new Object[]{this, activity, vm2});
                        return;
                    }
                    kotlin.jvm.internal.i.f(activity, "activity");
                    kotlin.jvm.internal.i.f(vm2, "vm");
                    ((com.aliexpress.android.home.base.vm.a) new z0(activity).a(com.aliexpress.android.home.base.vm.a.class)).P0(vm2);
                }

                @Override // kv1.p
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ kotlin.l mo0invoke(FragmentActivity fragmentActivity, com.aliexpress.android.home.base.vm.b bVar2) {
                    invoke2(fragmentActivity, bVar2);
                    return kotlin.l.f58020a;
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
            vw.e eVar = vw.e.f71779a;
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
            ANCContainerView aNCContainerView = newHomeFragment.f18013h;
            if (aNCContainerView != null && (recyclerView = aNCContainerView.getRecyclerView()) != null && (recyclerView.isComputingLayout() || recyclerView.isAnimating() || recyclerView.getScrollState() != 0)) {
                zBooleanValue = true;
            }
        }
        if (!zBooleanValue) {
            newHomeFragment.reselectHomeTab();
            return;
        }
        ANCContainerView aNCContainerView2 = newHomeFragment.f18013h;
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
        o40.h hVar = o40.h.f63776a;
        String strC0 = o40.j.f63780a.c0();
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
        ANCContainerView aNCContainerView = newHomeFragment.f18013h;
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

    public static void M2(NewHomeFragment newHomeFragment, androidx.p004lifecycle.x xVar, Lifecycle.Event event) {
        HomeAHEEngineProvider.LifecycleEvent lifecycleEvent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408642506")) {
            iSurgeon.surgeon$dispatch("-1408642506", new Object[]{newHomeFragment, xVar, event});
            return;
        }
        x0 x0Var = newHomeFragment.f18012g;
        if (x0Var == null) {
            return;
        }
        int i12 = b.f18027a[event.ordinal()];
        if (i12 == 1) {
            lifecycleEvent = HomeAHEEngineProvider.LifecycleEvent.ON_START;
        } else if (i12 == 2) {
            lifecycleEvent = HomeAHEEngineProvider.LifecycleEvent.ON_RESUME;
        } else if (i12 == 3) {
            lifecycleEvent = HomeAHEEngineProvider.LifecycleEvent.ON_PAUSE;
        } else if (i12 == 4) {
            lifecycleEvent = HomeAHEEngineProvider.LifecycleEvent.ON_STOP;
        } else if (i12 != 5) {
            return;
        } else {
            lifecycleEvent = HomeAHEEngineProvider.LifecycleEvent.ON_DESTROY;
        }
        HomeAHEEngineProvider homeAHEEngineProvider = newHomeFragment.f18010e;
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
            o40.h hVar = o40.h.f63776a;
            if (hVar.c()) {
                System.out.println((Object) "FloorMotion_AESplash: prepareFloorMotion  AESplash");
                if (hVar.d()) {
                    hVar.a().add("prepareFloorMotion  AESplash");
                }
            }
            HomeMotionViewModel homeMotionViewModel = newHomeFragment.f18015j;
            if (homeMotionViewModel != null) {
                homeMotionViewModel.X0(list);
            }
        }
    }

    public static void O2(NewHomeFragment newHomeFragment, sw.c action) {
        int i12 = 2;
        int i13 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561835737")) {
            iSurgeon.surgeon$dispatch("561835737", new Object[]{newHomeFragment, action});
            return;
        }
        d dVar = newHomeFragment.f18007b;
        if (dVar == null) {
            kotlin.jvm.internal.i.o("moduleManager");
            throw null;
        }
        kotlin.jvm.internal.i.e(action, "action");
        dVar.e(action);
        if (action instanceof sw.c.e) {
            newHomeFragment.f18017l = true;
            HomeEventBus homeEventBus = newHomeFragment.f18008c;
            if (homeEventBus == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            homeEventBus.a(null, "home.page.data.received");
            vw.e eVar = vw.e.f71779a;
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
        if (action instanceof sw.c.a) {
            newHomeFragment.f18017l = true;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-622044908")) {
                iSurgeon2.surgeon$dispatch("-622044908", new Object[]{newHomeFragment});
            } else {
                d dVar2 = newHomeFragment.f18007b;
                if (dVar2 == null) {
                    kotlin.jvm.internal.i.o("moduleManager");
                    throw null;
                }
                RecommendModule recommendModule = (RecommendModule) dVar2.d("home.recommend");
                if (recommendModule != null) {
                    recommendModule.t();
                }
            }
            HomeEventBus homeEventBus2 = newHomeFragment.f18008c;
            if (homeEventBus2 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            homeEventBus2.a(null, "home.page.data.received");
            vw.e eVar2 = vw.e.f71779a;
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
        if (action instanceof sw.c.b) {
            newHomeFragment.f18017l = true;
            vw.e eVar3 = vw.e.f71779a;
            if (eVar3.f()) {
                System.out.println((Object) "HomeFlowLog_New: dispatch net flow -----------------");
                if (eVar3.g()) {
                    eVar3.a().add("dispatch net flow -----------------");
                }
            }
            ANCContainerView aNCContainerView = newHomeFragment.f18013h;
            if (aNCContainerView != null) {
                aNCContainerView.post(new b9.a(newHomeFragment, 4));
            }
            HomeEventBus homeEventBus3 = newHomeFragment.f18008c;
            if (homeEventBus3 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            homeEventBus3.a(null, "home.page.data.received");
            HomeEventBus homeEventBus4 = newHomeFragment.f18008c;
            if (homeEventBus4 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            homeEventBus4.a(null, "home.page.data.network.received");
            ANCContainerView aNCContainerView2 = newHomeFragment.f18013h;
            if (aNCContainerView2 != null) {
                aNCContainerView2.postDelayed(new s(newHomeFragment, i13), 10L);
            }
            ANCContainerView aNCContainerView3 = newHomeFragment.f18013h;
            if (aNCContainerView3 != null) {
                aNCContainerView3.postDelayed(new b40.e(newHomeFragment, i12), 2000L);
                return;
            }
            return;
        }
        if (!(action instanceof sw.c.f)) {
            if (!(action instanceof sw.c.C0939c)) {
                if (action.equals(sw.c.g.f68589a)) {
                    HomeEventBus homeEventBus5 = newHomeFragment.f18008c;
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
            ANCContainerView aNCContainerView4 = newHomeFragment.f18013h;
            if (aNCContainerView4 != null) {
                aNCContainerView4.setRefreshing(false);
            }
            if (newHomeFragment.f18017l) {
                return;
            }
            HomeEventBus homeEventBus6 = newHomeFragment.f18008c;
            if (homeEventBus6 != null) {
                homeEventBus6.a(action, "home.page.data.error");
                return;
            } else {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
        }
        newHomeFragment.f18017l = true;
        ANCContainerView aNCContainerView5 = newHomeFragment.f18013h;
        if (aNCContainerView5 != null) {
            aNCContainerView5.setRefreshing(false);
        }
        HomeEventBus homeEventBus7 = newHomeFragment.f18008c;
        if (homeEventBus7 == null) {
            kotlin.jvm.internal.i.o("pageEventBus");
            throw null;
        }
        homeEventBus7.a(null, "home.page.tab.activated");
        HomeMotionViewModel homeMotionViewModel = newHomeFragment.f18015j;
        if (homeMotionViewModel != null) {
            homeMotionViewModel.m1(!((sw.c.f) action).d());
        }
        sw.c.f fVar = (sw.c.f) action;
        if (!kotlin.jvm.internal.i.a(fVar.a(), "2") || fVar.d()) {
            return;
        }
        vw.e eVar4 = vw.e.f71779a;
        if (eVar4.f()) {
            StringBuilder sb2 = new StringBuilder("[GYL 3/5] chunk2 arrived, floors=");
            sb2.append(fVar.b().size());
            sb2.append(", vm=");
            sb2.append(newHomeFragment.f18015j != null);
            String string = sb2.toString();
            StringBuilder sb3 = new StringBuilder("FloorMotion_AESplash: ");
            StringBuilder sb4 = new StringBuilder("[GYL 3/5] chunk2 arrived, floors=");
            sb4.append(fVar.b().size());
            sb4.append(", vm=");
            System.out.println((Object) a8.a.b(sb4, newHomeFragment.f18015j != null, sb3));
            if (eVar4.g()) {
                eVar4.a().add(string);
            }
        }
        HomeMotionViewModel homeMotionViewModel2 = newHomeFragment.f18015j;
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

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull FragmentActivity activity, @NotNull com.aliexpress.android.home.base.vm.b vm2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1583905870")) {
                        iSurgeon2.surgeon$dispatch("-1583905870", new Object[]{this, activity, vm2});
                        return;
                    }
                    kotlin.jvm.internal.i.f(activity, "activity");
                    kotlin.jvm.internal.i.f(vm2, "vm");
                    ((com.aliexpress.android.home.base.vm.a) new z0(activity).a(com.aliexpress.android.home.base.vm.a.class)).S0(vm2);
                }

                @Override // kv1.p
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ kotlin.l mo0invoke(FragmentActivity fragmentActivity, com.aliexpress.android.home.base.vm.b bVar2) {
                    invoke2(fragmentActivity, bVar2);
                    return kotlin.l.f58020a;
                }
            }, newHomeFragment.getActivity(), bVar);
        }
    }

    public static final void Q2(NewHomeFragment newHomeFragment, RecyclerView recyclerView, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879142979")) {
            iSurgeon.surgeon$dispatch("-879142979", new Object[]{newHomeFragment, recyclerView, Integer.valueOf(i12)});
        }
    }

    public static final void R2(NewHomeFragment newHomeFragment, RecyclerView recyclerView, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1992525762")) {
            iSurgeon.surgeon$dispatch("1992525762", new Object[]{newHomeFragment, recyclerView, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
    }

    public final boolean S2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1978675303")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1978675303", new Object[]{this})).booleanValue();
        }
        return this.f18019n && getLifecycle().b().isAtLeast(Lifecycle.State.RESUMED);
    }

    public final void T2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170819766")) {
            iSurgeon.surgeon$dispatch("-170819766", new Object[]{this});
            return;
        }
        if (NetWorkUtil.h(getContext())) {
            d dVar = this.f18007b;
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
        return InstrumentAPI.support(iSurgeon2, "-1790655593") ? (x0) iSurgeon2.surgeon$dispatch("-1790655593", new Object[]{this}) : this.f18012g;
    }

    public final boolean V2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220916077")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("220916077", new Object[]{this})).booleanValue();
        }
        HomeMotionViewModel homeMotionViewModel = this.f18015j;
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
            this.f18018m.b(S2(), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$requestEventRefresh$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Override // kv1.a
                public /* bridge */ /* synthetic */ kotlin.l invoke() {
                    invoke2();
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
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
        if (this.f18006a != null) {
            d dVar = this.f18007b;
            if (dVar == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            FloorListModule floorListModule = (FloorListModule) dVar.d("home.floorList");
            if (floorListModule != null) {
                floorListModule.w();
            }
            l lVar = this.f18006a;
            if (lVar != null) {
                lVar.e();
            } else {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
        }
    }

    @Override // dq0.c
    @Nullable
    public final xp0.j getAtmosphereConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1083368765")) {
            return (xp0.j) iSurgeon.surgeon$dispatch("-1083368765", new Object[]{this});
        }
        return null;
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment
    @NotNull
    public final String getFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "303850430") ? (String) iSurgeon.surgeon$dispatch("303850430", new Object[]{this}) : "HomeFragment";
    }

    @Override // dq0.c
    public final boolean getHomeDetainState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-755552270") ? ((Boolean) iSurgeon.surgeon$dispatch("-755552270", new Object[]{this})).booleanValue() : dq0.c.a.a(this);
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, ke.e
    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744321647")) {
            return (Map) iSurgeon.surgeon$dispatch("-1744321647", new Object[]{this});
        }
        Map<String, String> kvMap = super.getKvMap();
        kotlin.jvm.internal.i.e(kvMap, "kvMap");
        x40.e eVar = x40.e.f72767a;
        kvMap.put("launchType", eVar.O() ? "1" : "2");
        kvMap.put("flashType", eVar.c0() ? "1" : "0");
        kvMap.put("isNewAdapter", String.valueOf(eVar.r()));
        kvMap.put("responsePageId", eVar.B());
        kvMap.put("trackBizType", "homepage");
        return kvMap;
    }

    @Override // tf0.b, ke.e
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-74316974") ? (String) iSurgeon.surgeon$dispatch("-74316974", new Object[]{this}) : "Home";
    }

    @Override // tf0.b, ke.f
    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1143215686") ? (String) iSurgeon.surgeon$dispatch("1143215686", new Object[]{this}) : "home";
    }

    @Override // tf0.b, ke.e
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352049730")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("352049730", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026643781")) {
            iSurgeon.surgeon$dispatch("-1026643781", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        k40.b.f57528a.b(getActivity());
        if (com.aliexpress.component.monitor.launch.a.f26396a.c()) {
            T2();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "647051896")) {
            iSurgeon.surgeon$dispatch("647051896", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        o40.j.f63780a.O1();
        fd0.a.f52770a.a().e(this);
        com.aliexpress.android.aehome.page.c cVar = this.f18016k;
        cVar.c(this);
        cVar.d(this);
        hg0.d dVar = hg0.d.f54988b;
        dVar.b("aecmd://address/zipcode/home/show", new t40.c());
        dVar.b("aecmd://address/zipcode/home/close", new t40.b());
        com.aliexpress.module.navigation.c.c("home/bottom/benefitSheet", new com.aliexpress.module.navigation.a() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment.onCreate.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.aliexpress.module.navigation.a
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
        cw.b.f50490a.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1557032211")) {
            iSurgeon2.surgeon$dispatch("-1557032211", new Object[]{this});
        } else {
            this.f18008c = new HomeEventBus(EventScope.Page);
            this.f18009d = new qw.b();
            HomeAHEEngineProvider homeAHEEngineProvider = new HomeAHEEngineProvider();
            this.f18010e = homeAHEEngineProvider;
            this.f18012g = homeAHEEngineProvider.a();
            AHEBindSpmEventHandler.enableFixHomeSpm = true;
            AHEHTapEventHandler.INSTANCE.f(true);
            ow.a aVarA = ow.a.f65194d.a();
            HomeRepositoryImpl homeRepositoryImpl = new HomeRepositoryImpl(new RemoteHomeDataSource(), 2);
            qv.d dVar2 = new qv.d(this.f18012g);
            com.aliexpress.component.ahe.event.a aVar = new com.aliexpress.component.ahe.event.a();
            aVar.f(this.f18021p);
            LayoutInflater.Factory factoryM15getActivity = getActivity();
            kotlin.jvm.internal.i.d(factoryM15getActivity, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.SpmPageTrack");
            aVar.e((ke.f) factoryM15getActivity);
            this.f18025t = aVar;
            g gVar = new g(aVarA, homeRepositoryImpl, dVar2);
            this.f18011f = gVar;
            this.f18006a = (l) new z0(this, new l.a(gVar)).a(l.class);
        }
        BaseLawfulPermChecker baseLawfulPermCheckerA = BaseLawfulPermChecker.f20797h.a(this, tg0.e.q().g());
        if (baseLawfulPermCheckerA != null) {
            getLifecycle().a(baseLawfulPermCheckerA);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1820591604")) {
            return (View) iSurgeon.surgeon$dispatch("-1820591604", new Object[]{this, inflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(inflater, "inflater");
        return inflater.inflate(2131559392, viewGroup, false);
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onDestroy() {
        AHEngine aHEngineH;
        AHEngine aHEngineH2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958256200")) {
            iSurgeon.surgeon$dispatch("-1958256200", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.f71779a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onDestroy enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onDestroy enter");
            }
        }
        super.onDestroy();
        r40.b bVar = this.f18022q;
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
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            sb2.append("[Lifecycle] onDestroy done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb2.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ANCContainerView aNCContainerView;
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-529619117")) {
            iSurgeon.surgeon$dispatch("-529619117", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.f71779a;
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
            FragmentActivity fragmentActivityM15getActivity = getActivity();
            if (fragmentActivityM15getActivity != null) {
                l2.a.b(fragmentActivityM15getActivity).e(this.f18026u);
            }
        }
        d dVar = this.f18007b;
        if (dVar == null) {
            kotlin.jvm.internal.i.o("moduleManager");
            throw null;
        }
        dVar.a();
        this.f18015j = null;
        t tVar = this.f18014i;
        if (tVar != null && (aNCContainerView = this.f18013h) != null && (recyclerView = aNCContainerView.getRecyclerView()) != null) {
            recyclerView.removeOnScrollListener(tVar);
        }
        this.f18014i = null;
        this.f18013h = null;
        super.onDestroyView();
        if (eVar.f()) {
            String str = "[Lifecycle] onDestroyView done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            sb2.append("[Lifecycle] onDestroyView done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb2.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    @Override // com.aliexpress.service.eventcenter.a
    public void onEventHandler(@Nullable EventBean event) {
        TopBarModule topBarModule;
        int i12 = 2;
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
                vw.e eVar = vw.e.f71779a;
                if (eVar.f()) {
                    String str = "event source=EventCenter.ID_SHIP_TO_CHANGED payload=" + event.getObject() + " country=" + tg0.e.q().g() + ' ';
                    StringBuilder sb2 = new StringBuilder("HOME_CURRENCY_LOG: ");
                    sb2.append("event source=EventCenter.ID_SHIP_TO_CHANGED payload=" + event.getObject() + " country=" + tg0.e.q().g() + ' ');
                    System.out.println((Object) sb2.toString());
                    if (eVar.g()) {
                        eVar.a().add(str);
                    }
                }
                if (f18005v.b(event.getEventId(), event.getEventName())) {
                    l lVar = this.f18006a;
                    if (lVar == null) {
                        kotlin.jvm.internal.i.o("pageViewModel");
                        throw null;
                    }
                    lVar.e();
                    d dVar = this.f18007b;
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
                l lVar2 = this.f18006a;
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
        if (HomeEventConst.HOME_COUPON_EVENT.equals(event.getEventName())) {
            if (event.getEventId() == 2 && isAlive()) {
                vw.e eVar2 = vw.e.f71779a;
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
                l lVar3 = this.f18006a;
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
                l lVar4 = this.f18006a;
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
        if (HomeEventConst.HOME_EVENT_UI_INTERACTIVE_EVENT.equals(event.getEventName())) {
            if (event.getEventId() == 1001 && isAlive() && getContext() != null) {
                o40.h hVar = o40.h.f63776a;
                String strC0 = o40.j.f63780a.c0();
                if (hVar.c()) {
                    StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(strC0, ": ");
                    sbB.append("receive interactive delay 3000ms event " + this);
                    System.out.println((Object) sbB.toString());
                    if (hVar.d()) {
                        hVar.a().add("receive interactive delay 3000ms event " + this);
                    }
                }
                T2();
                r40.b bVarA = r40.b.a(getActivity(), new b8.c(this, i12));
                this.f18022q = bVarA;
                if (bVarA != null) {
                    bVarA.d();
                }
                bc0.d.f5780a.f();
                vw.h.f71788a.d();
                return;
            }
            return;
        }
        if (HomeEventConst.HOME_UI_INTERACTIVE_NO_DELAY_EVENT.equals(event.getEventName())) {
            if (event.getEventId() == 100 && isAlive() && getContext() != null) {
                o40.h hVar2 = o40.h.f63776a;
                o40.j jVar = o40.j.f63780a;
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
                l lVar5 = this.f18006a;
                if (lVar5 == null) {
                    kotlin.jvm.internal.i.o("pageViewModel");
                    throw null;
                }
                lVar5.m1();
                ISurgeon iSurgeon2 = $surgeonFlag;
                (InstrumentAPI.support(iSurgeon2, "-2012567554") ? (r40.a) iSurgeon2.surgeon$dispatch("-2012567554", new Object[]{this}) : (r40.a) this.f18023r.getValue()).b();
                return;
            }
            return;
        }
        if (!HomeEventConst.HOME_EVENT_UI_RENDER_DELAY_1000_EVENT.equals(event.getEventName())) {
            if (HomeEventConst.HOME_UI_SNAP_SHOT_INTERACTIVE_NO_DELAY.equals(event.getEventName()) && x40.e.f72767a.k0() && x40.d.f72757a.c()) {
                ub0.a.b().e();
                ub0.a.b().d("homepage", new vw.c(U2()));
                AHEngine.e("homepage", new android.taobao.windvane.extra.uc.i());
                return;
            }
            return;
        }
        if (event.getEventId() == 1002 && isAlive() && getContext() != null) {
            o40.h hVar3 = o40.h.f63776a;
            String strC2 = o40.j.f63780a.c0();
            if (hVar3.c()) {
                StringBuilder sbB3 = android.taobao.windvane.extra.uc.v.b(strC2, ": ");
                sbB3.append("receive interactive  delay 1000ms event " + this);
                System.out.println((Object) sbB3.toString());
                if (hVar3.d()) {
                    hVar3.a().add("receive interactive  delay 1000ms event " + this);
                }
            }
            bc0.d.f5780a.g();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, com.alibaba.aliexpress.masonry.track.visibility.c
    public final void onInVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1799264902")) {
            iSurgeon.surgeon$dispatch("1799264902", new Object[]{this, aVar});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.f71779a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onInVisible enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onInVisible enter");
            }
        }
        super.onInVisible(aVar);
        this.f18019n = false;
        ANCContainerView aNCContainerView = this.f18013h;
        if (aNCContainerView != null) {
            aNCContainerView.refreshViewAppear();
        }
        d dVar = this.f18007b;
        if (dVar != null) {
            dVar.g();
        }
        String page = getPage();
        String pageId = getPageId();
        g gVar = this.f18011f;
        this.f18021p.e(page, pageId, "Home_Floor", gVar != null ? gVar.m() : null);
        r40.b bVar = this.f18022q;
        if (bVar != null) {
            bVar.e();
        }
        fd0.a.f52770a.a().d(NewHomeFragment.class.getCanonicalName());
        if (eVar.f()) {
            String str = "[Lifecycle] onInVisible done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            sb2.append("[Lifecycle] onInVisible done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb2.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576843908")) {
            iSurgeon.surgeon$dispatch("-1576843908", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.f71779a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onPause enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onPause enter");
            }
        }
        super.onPause();
        d dVar = this.f18007b;
        if (dVar != null) {
            dVar.h();
        }
        if (eVar.f()) {
            String str = "[Lifecycle] onPause done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            sb2.append("[Lifecycle] onPause done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb2.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onResume() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10265611")) {
            iSurgeon.surgeon$dispatch("10265611", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.f71779a;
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
        d dVar = this.f18007b;
        if (dVar != null) {
            dVar.i();
        }
        if (eVar.f()) {
            String str = "[Lifecycle] onResume done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            sb2.append("[Lifecycle] onResume done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb2.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onStart() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1533739120")) {
            iSurgeon.surgeon$dispatch("-1533739120", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.f71779a;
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
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            sb2.append("[Lifecycle] onStart done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb2.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onStop() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240415958")) {
            iSurgeon.surgeon$dispatch("240415958", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.f71779a;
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
        o40.j.f63780a.D2();
        if (eVar.f()) {
            String str = "[Lifecycle] onStop done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            sb2.append("[Lifecycle] onStop done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb2.toString());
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
    @Override // tf0.b, u51.c, androidx.fragment.app.Fragment
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        char c12;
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
        vw.e eVar = vw.e.f71779a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onViewCreated enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onViewCreated enter");
            }
        }
        super.onViewCreated(view, bundle);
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
                    AEApp aEApp = com.aidc.immortal.a.f8351a;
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
            this.f18007b = dVar;
            x0 x0Var = this.f18012g;
            com.aliexpress.component.ahe.event.a aVar = this.f18025t;
            HomeEventBus homeEventBus = this.f18008c;
            if (homeEventBus == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            qw.b bVar = this.f18009d;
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
            c12 = 0;
        } else {
            d dVar2 = this.f18007b;
            if (dVar2 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            dVar2.k("home.appBar", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @NotNull
                public final BaseHomeModule invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "-630931843") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("-630931843", new Object[]{this}) : new AppBarModule();
                }
            });
            d dVar3 = this.f18007b;
            if (dVar3 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            dVar3.k("home.topBar", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @NotNull
                public final BaseHomeModule invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "323297052")) {
                        return (BaseHomeModule) iSurgeon5.surgeon$dispatch("323297052", new Object[]{this});
                    }
                    kw.c cVar = new kw.c(0);
                    jw.c cVar2 = new jw.c();
                    jw.b bVar2 = new jw.b();
                    SharedPreferences animPrefs = this.this$0.requireContext().getSharedPreferences("topbar_animation", 0);
                    kotlin.jvm.internal.i.e(animPrefs, "animPrefs");
                    jw.a aVar2 = new jw.a(animPrefs);
                    SharedPreferences entryCachePrefs = this.this$0.requireContext().getSharedPreferences("topbar_entry_cache", 0);
                    kotlin.jvm.internal.i.e(entryCachePrefs, "entryCachePrefs");
                    jw.e eVar2 = new jw.e(entryCachePrefs);
                    return new TopBarModule(com.aliexpress.android.aehome.modules.topBar.viewmodel.b.f17974a.a(cVar, new kw.d(eVar2), cVar2, bVar2, aVar2, eVar2), jw.d.f57293a.a());
                }
            });
            d dVar4 = this.f18007b;
            if (dVar4 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            dVar4.k("home.searchBar", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @NotNull
                public final BaseHomeModule invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "1277525947")) {
                        return (BaseHomeModule) iSurgeon5.surgeon$dispatch("1277525947", new Object[]{this});
                    }
                    SearchBarModule searchBarModule = new SearchBarModule();
                    searchBarModule.f17824s = hw.g.a.f55331a.a();
                    return searchBarModule;
                }
            });
            d dVar5 = this.f18007b;
            if (dVar5 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            dVar5.k("home.floorList", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @NotNull
                public final BaseHomeModule invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-2063212454")) {
                        return (BaseHomeModule) iSurgeon5.surgeon$dispatch("-2063212454", new Object[]{this});
                    }
                    NewHomeFragment newHomeFragment = this.this$0;
                    HomeAHEEngineProvider homeAHEEngineProvider = newHomeFragment.f18010e;
                    if (homeAHEEngineProvider != null) {
                        return new FloorListModule(homeAHEEngineProvider, newHomeFragment.f18024s);
                    }
                    kotlin.jvm.internal.i.o("aheEngineProvider");
                    throw null;
                }
            });
            d dVar6 = this.f18007b;
            if (dVar6 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            dVar6.k("home.recommend", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @NotNull
                public final BaseHomeModule invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "-1108983559") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("-1108983559", new Object[]{this}) : new RecommendModule();
                }
            });
            d dVar7 = this.f18007b;
            if (dVar7 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            c12 = 0;
            dVar7.k("ae_home_category_tab", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @NotNull
                public final BaseHomeModule invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "-154754664") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("-154754664", new Object[]{this}) : new HomeCategoryTabModule();
                }
            });
            d dVar8 = this.f18007b;
            if (dVar8 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            dVar8.k("home.module.houyiPop", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @NotNull
                public final BaseHomeModule invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "799474231") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("799474231", new Object[]{this}) : new dw.a();
                }
            });
            d dVar9 = this.f18007b;
            if (dVar9 == null) {
                kotlin.jvm.internal.i.o("moduleManager");
                throw null;
            }
            str = "moduleManager";
            dVar9.k("home.module.gdpr", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$8
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @NotNull
                public final BaseHomeModule invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "1753703126") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("1753703126", new Object[]{this}) : new bw.b();
                }
            });
            d dVar10 = this.f18007b;
            if (dVar10 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar10.k("home.module.shipto", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$9
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @NotNull
                public final BaseHomeModule invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "-1587035275") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("-1587035275", new Object[]{this}) : new ShipToWatcherModule();
                }
            });
            d dVar11 = this.f18007b;
            if (dVar11 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar11.k("home.module.loadingState", new kv1.a<BaseHomeModule>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$registerPageModules$10
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @NotNull
                public final BaseHomeModule invoke() {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon5, "-153537725") ? (BaseHomeModule) iSurgeon5.surgeon$dispatch("-153537725", new Object[]{this}) : new ew.a();
                }
            });
            d dVar12 = this.f18007b;
            if (dVar12 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar12.c("home.floorList");
            d dVar13 = this.f18007b;
            if (dVar13 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar13.c("home.appBar");
            d dVar14 = this.f18007b;
            if (dVar14 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar14.c("home.topBar");
            d dVar15 = this.f18007b;
            if (dVar15 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar15.c("home.searchBar");
            d dVar16 = this.f18007b;
            if (dVar16 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar16.c("home.recommend");
            d dVar17 = this.f18007b;
            if (dVar17 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar17.c("ae_home_category_tab");
            d dVar18 = this.f18007b;
            if (dVar18 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar18.c("home.module.houyiPop");
            d dVar19 = this.f18007b;
            if (dVar19 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar19.c("home.module.shipto");
            d dVar20 = this.f18007b;
            if (dVar20 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            dVar20.c("home.module.loadingState");
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-119108467")) {
            Object[] objArr = new Object[1];
            objArr[c12] = this;
            iSurgeon5.surgeon$dispatch("-119108467", objArr);
        } else {
            l lVar = this.f18006a;
            if (lVar == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            int i12 = 0;
            lVar.a1().f(getViewLifecycleOwner(), new n(this, i12));
            l lVar2 = this.f18006a;
            if (lVar2 == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            lVar2.Z0().f(this, new o(this, i12));
            l lVar3 = this.f18006a;
            if (lVar3 == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            lVar3.X0().f(this, new p(this, i12));
            l lVar4 = this.f18006a;
            if (lVar4 == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            lVar4.Y0().f(this, new q(this, i12));
            HomeEventBus homeEventBus2 = this.f18008c;
            if (homeEventBus2 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            androidx.p004lifecycle.x viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner, "viewLifecycleOwner");
            homeEventBus2.b("home.page.recommend.subTabRequest", viewLifecycleOwner, new kv1.l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$observeData$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(Object obj) {
                    invoke2(obj);
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Object obj) {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "476962024")) {
                        iSurgeon6.surgeon$dispatch("476962024", new Object[]{this, obj});
                        return;
                    }
                    fw.b bVar2 = obj instanceof fw.b ? (fw.b) obj : null;
                    if (bVar2 == null) {
                        return;
                    }
                    l lVar5 = this.this$0.f18006a;
                    if (lVar5 != null) {
                        lVar5.h1(bVar2);
                    } else {
                        kotlin.jvm.internal.i.o("pageViewModel");
                        throw null;
                    }
                }
            });
            HomeEventBus homeEventBus3 = this.f18008c;
            if (homeEventBus3 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            androidx.p004lifecycle.x viewLifecycleOwner2 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner2, "viewLifecycleOwner");
            homeEventBus3.b("home.page.theme.changed", viewLifecycleOwner2, new kv1.l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$observeData$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(Object obj) {
                    invoke2(obj);
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Object obj) {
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
                    NewHomeFragment.f18005v.a(eVar2, new g2(window, window.getDecorView()));
                }
            });
            HomeEventBus homeEventBus4 = this.f18008c;
            if (homeEventBus4 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            androidx.p004lifecycle.x viewLifecycleOwner3 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner3, "viewLifecycleOwner");
            homeEventBus4.b("home.page.recommend.hasCategoryTabModel", viewLifecycleOwner3, new kv1.l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$observeData$7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(Object obj) {
                    invoke2(obj);
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Object obj) {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "499594278")) {
                        iSurgeon6.surgeon$dispatch("499594278", new Object[]{this, obj});
                        return;
                    }
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    if (bool != null) {
                        this.this$0.f18020o = bool.booleanValue();
                    }
                }
            });
            FragmentActivity fragmentActivityM15getActivity = getActivity();
            if (fragmentActivityM15getActivity != null) {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "1067236834")) {
                    iSurgeon6.surgeon$dispatch("1067236834", new Object[]{this, fragmentActivityM15getActivity});
                } else {
                    IntentFilter intentFilterA = androidx.appcompat.app.p.a("currency_changed_broadcast_event");
                    FragmentActivity fragmentActivityM15getActivity2 = getActivity();
                    if (fragmentActivityM15getActivity2 != null) {
                        l2.a.b(fragmentActivityM15getActivity2).c(this.f18026u, intentFilterA);
                    }
                }
            }
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-651787506")) {
            iSurgeon7.surgeon$dispatch("-651787506", new Object[]{this});
        } else {
            getViewLifecycleOwner().getLifecycle().a(new androidx.p004lifecycle.v() { // from class: com.aliexpress.android.aehome.page.r
                @Override // androidx.p004lifecycle.v
                public final void r(androidx.p004lifecycle.x xVar, Lifecycle.Event event) {
                    NewHomeFragment.M2(this.f18105a, xVar, event);
                }
            });
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "185620501")) {
            iSurgeon8.surgeon$dispatch("185620501", new Object[]{this});
        } else {
            View view2 = getView();
            ANCContainerView aNCContainerView = view2 != null ? (ANCContainerView) view2.findViewById(2131363792) : null;
            this.f18013h = aNCContainerView;
            if (aNCContainerView != null && (adapterHelper = aNCContainerView.getAdapterHelper()) != null) {
                adapterHelper.e();
            }
            final ANCContainerView aNCContainerView2 = this.f18013h;
            if (aNCContainerView2 != null) {
                RecyclerView recyclerView3 = aNCContainerView2.getRecyclerView();
                if (recyclerView3 != null) {
                    recyclerView3.setItemAnimator(null);
                }
                if (eVar.f()) {
                    System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onViewCreated itemAnimator set null");
                    if (eVar.g()) {
                        eVar.a().add("[Lifecycle] onViewCreated itemAnimator set null");
                    }
                }
                ANCContainerView aNCContainerView3 = this.f18013h;
                if (aNCContainerView3 != null && (recyclerView = aNCContainerView3.getRecyclerView()) != null) {
                    recyclerView.addOnChildAttachStateChangeListener(new u(this));
                }
                ANCContainerView aNCContainerView4 = this.f18013h;
                if (aNCContainerView4 != null) {
                    Lifecycle lifecycle = getLifecycle();
                    kotlin.jvm.internal.i.e(lifecycle, "lifecycle");
                    aNCContainerView4.bindObserver(lifecycle);
                }
                ANCContainerView aNCContainerView5 = this.f18013h;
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
                    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.g
                    public final void onRefresh() {
                        NewHomeFragment.E2(this.f18076a, aNCContainerView2);
                    }
                });
            }
        }
        ISurgeon iSurgeon10 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon10, "-1873796294")) {
            iSurgeon10.surgeon$dispatch("-1873796294", new Object[]{this});
        } else {
            ANCContainerView aNCContainerView6 = this.f18013h;
            if (aNCContainerView6 != null && (recyclerView2 = aNCContainerView6.getRecyclerView()) != null) {
                t tVar = new t(this);
                this.f18014i = tVar;
                recyclerView2.addOnScrollListener(tVar);
            }
        }
        ISurgeon iSurgeon11 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon11, "-1863340273")) {
            iSurgeon11.surgeon$dispatch("-1863340273", new Object[]{this});
        } else {
            d dVar21 = this.f18007b;
            if (dVar21 == null) {
                kotlin.jvm.internal.i.o(str);
                throw null;
            }
            RecommendModule recommendModule = (RecommendModule) dVar21.d("home.recommend");
            if (recommendModule != null) {
                recommendModule.v(HomePreloadManager.f18088a.n());
            }
            HomePreloadManager.f18088a.c();
            l lVar5 = this.f18006a;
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
            FragmentActivity fragmentActivityM15getActivity3 = getActivity();
            if (fragmentActivityM15getActivity3 != null) {
                z0 z0Var = new z0(fragmentActivityM15getActivity3);
                com.aliexpress.android.home.base.vm.HomeMotionViewModel homeMotionViewModel = (com.aliexpress.android.home.base.vm.HomeMotionViewModel) new z0(fragmentActivityM15getActivity3, new x()).a(com.aliexpress.android.home.base.vm.HomeMotionViewModel.class);
                HomeMotionViewModel homeMotionViewModel2 = homeMotionViewModel instanceof HomeMotionViewModel ? (HomeMotionViewModel) homeMotionViewModel : null;
                this.f18015j = homeMotionViewModel2;
                if (homeMotionViewModel2 == null && eVar.f()) {
                    String strConcat = "setupMotionViewModels: base vm already created as ".concat(homeMotionViewModel.getClass().getName());
                    System.out.println((Object) ("FloorMotion_AESplash: " + "setupMotionViewModels: base vm already created as ".concat(homeMotionViewModel.getClass().getName())));
                    if (eVar.g()) {
                        eVar.a().add(strConcat);
                    }
                }
                HomeMotionViewModel homeMotionViewModel3 = this.f18015j;
                if (homeMotionViewModel3 != 0) {
                    ANCContainerView aNCContainerView7 = this.f18013h;
                    homeMotionViewModel3.Z0(aNCContainerView7 != null ? aNCContainerView7.getRecyclerView() : null);
                    homeMotionViewModel3.o1(new kv1.a<lz.e>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$setupMotionViewModels$2$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        @Override // kv1.a
                        @Nullable
                        public final lz.e invoke() {
                            ISurgeon iSurgeon13 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon13, "427514675")) {
                                return (lz.e) iSurgeon13.surgeon$dispatch("427514675", new Object[]{this});
                            }
                            d dVar22 = this.this$0.f18007b;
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
            HomeEventBus homeEventBus5 = this.f18008c;
            if (homeEventBus5 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            androidx.p004lifecycle.x viewLifecycleOwner4 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner4, "viewLifecycleOwner");
            homeEventBus5.b("home.page.shipto.changed", viewLifecycleOwner4, new kv1.l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$subscribeShipToChanged$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(Object obj) {
                    invoke2(obj);
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Object obj) {
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "-347985615")) {
                        iSurgeon14.surgeon$dispatch("-347985615", new Object[]{this, obj});
                        return;
                    }
                    vw.e eVar2 = vw.e.f71779a;
                    if (eVar2.f()) {
                        String str2 = "event source=HomeEvents.SHIPTO_CHANGED payload=" + obj + " country=" + tg0.e.q().g() + ' ';
                        StringBuilder sb2 = new StringBuilder("HOME_CURRENCY_LOG: ");
                        sb2.append("event source=HomeEvents.SHIPTO_CHANGED payload=" + obj + " country=" + tg0.e.q().g() + ' ');
                        System.out.println((Object) sb2.toString());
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
            HomeEventBus homeEventBus6 = this.f18008c;
            if (homeEventBus6 == null) {
                kotlin.jvm.internal.i.o("pageEventBus");
                throw null;
            }
            androidx.p004lifecycle.x viewLifecycleOwner5 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner5, "viewLifecycleOwner");
            homeEventBus6.b("home.page.pullRefresh", viewLifecycleOwner5, new kv1.l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$subscribePullRefreshTrigger$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(Object obj) {
                    invoke2(obj);
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Object obj) {
                    ISurgeon iSurgeon15 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon15, "-1929318490")) {
                        iSurgeon15.surgeon$dispatch("-1929318490", new Object[]{this, obj});
                    } else {
                        this.this$0.e();
                    }
                }
            });
        }
        this.f18016k.b(getActivity(), (ViewStub) view.findViewById(2131368505));
        if (eVar.f()) {
            String str2 = "[Lifecycle] onViewCreated done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            sb2.append("[Lifecycle] onViewCreated done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb2.toString());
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
    @Override // com.aliexpress.framework.base.AEBasicFragment, com.alibaba.aliexpress.masonry.track.visibility.c
    public final void onVisible(@Nullable le.a aVar) {
        IOnboardService iOnboardService;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567498497")) {
            iSurgeon.surgeon$dispatch("1567498497", new Object[]{this, aVar});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vw.e eVar = vw.e.f71779a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [Lifecycle] onVisible enter");
            if (eVar.g()) {
                eVar.a().add("[Lifecycle] onVisible enter");
            }
        }
        super.onVisible(aVar);
        this.f18019n = true;
        d dVar = this.f18007b;
        if (dVar != null) {
            dVar.j();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1208653826")) {
            iSurgeon2.surgeon$dispatch("-1208653826", new Object[]{this});
        } else {
            this.f18018m.a(S2(), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aehome.page.NewHomeFragment$consumeDeferredRefreshIfVisible$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Override // kv1.a
                public /* bridge */ /* synthetic */ kotlin.l invoke() {
                    invoke2();
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1525558849")) {
                        iSurgeon3.surgeon$dispatch("1525558849", new Object[]{this});
                    } else {
                        this.this$0.e();
                    }
                }
            });
        }
        ANCContainerView aNCContainerView = this.f18013h;
        if (aNCContainerView != null) {
            aNCContainerView.refreshViewAppear();
        }
        this.f18021p.f();
        r40.b bVar = this.f18022q;
        if (bVar != null) {
            bVar.d();
        }
        try {
            if ((getActivity() instanceof AEBasicActivity) && (iOnboardService = (IOnboardService) com.alibaba.droid.ripper.c.getServiceInstance(IOnboardService.class)) != null) {
                FragmentActivity fragmentActivityM15getActivity = getActivity();
                kotlin.jvm.internal.i.d(fragmentActivityM15getActivity, "null cannot be cast to non-null type com.aliexpress.framework.base.AEBasicActivity");
                iOnboardService.showNextOnboardNode((AEBasicActivity) fragmentActivityM15getActivity);
            }
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
        vw.e eVar2 = vw.e.f71779a;
        if (eVar2.f()) {
            String str = "[Lifecycle] onVisible done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms";
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            sb2.append("[Lifecycle] onVisible done cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            System.out.println((Object) sb2.toString());
            if (eVar2.g()) {
                eVar2.a().add(str);
            }
        }
    }

    @Override // dq0.c
    public final void reselectHomeTab() {
        kotlin.l lVar;
        AppBarLayout appBarLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824222068")) {
            iSurgeon.surgeon$dispatch("-824222068", new Object[]{this});
            return;
        }
        try {
            View view = getView();
            if (view != null && (appBarLayout = (AppBarLayout) view.findViewById(2131363782)) != null) {
                appBarLayout.setExpanded(true, false);
            }
            ANCContainerView aNCContainerView = this.f18013h;
            if (aNCContainerView != null) {
                aNCContainerView.scrollToTop(false);
                lVar = kotlin.l.f58020a;
            } else {
                lVar = null;
            }
            Result.m197constructorimpl(lVar);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @Override // dq0.c
    public final void scrollToOutSideTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2125172575")) {
            iSurgeon.surgeon$dispatch("2125172575", new Object[]{this});
        } else {
            dq0.c.a.b(this);
        }
    }

    @Override // dq0.c
    public final void setHomeDetainState(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-634109926")) {
            iSurgeon.surgeon$dispatch("-634109926", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            dq0.c.a.c(this, z12);
        }
    }
}
