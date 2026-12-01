package com.aliexpress.android.aeaicart.ui.island;

import android.animation.LayoutTransition;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.p004lifecycle.Lifecycle;
import androidx.p004lifecycle.v;
import androidx.p004lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.island.AddItemNoticeBean;
import com.aliexpress.android.aeaicart.types.island.IslandAtmos;
import com.aliexpress.android.aeaicart.types.island.IslandBean;
import com.aliexpress.android.aeaicart.types.island.IslandControl;
import com.aliexpress.android.aeaicart.viewmodel.island.CartIslandViewModel;
import com.aliexpress.module.shopcart.service.constants.CartConst;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f16857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f16858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Handler f16859c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AppCompatActivity f16860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final FrameLayout f16861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final CartIslandViewModel f16862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ke.f f16863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public ViewGroup f16864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public j f16865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public IslandBean f16866j;

    public c(@NotNull Context context, @NotNull Map<String, String> map) {
        Object objM197constructorimpl;
        this.f16857a = context;
        this.f16858b = map;
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        this.f16860d = appCompatActivity;
        this.f16861e = new FrameLayout(context);
        CartIslandViewModel cartIslandViewModel = new CartIslandViewModel();
        this.f16862f = cartIslandViewModel;
        ISurgeon iSurgeon = $surgeonFlag;
        this.f16863g = InstrumentAPI.support(iSurgeon, "710213378") ? (ke.f) iSurgeon.surgeon$dispatch("710213378", new Object[]{this}) : new b(this);
        cartIslandViewModel.e();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "107112214")) {
            iSurgeon2.surgeon$dispatch("107112214", new Object[]{this});
        } else {
            EventCenter.b().e(this, EventType.build("CartEvent", 3001), EventType.build("CartEvent", 3002));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-671849729")) {
            iSurgeon3.surgeon$dispatch("-671849729", new Object[]{this});
            return;
        }
        try {
            cartIslandViewModel.d().g(new a(this, 0));
            appCompatActivity.getLifecycle().a(new v() { // from class: com.aliexpress.android.aeaicart.ui.island.DynamicIslandImpl$registerObserver$1$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public /* synthetic */ class a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public static final /* synthetic */ int[] f16853a;

                    static {
                        int[] iArr = new int[Lifecycle.Event.values().length];
                        iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
                        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 2;
                        f16853a = iArr;
                    }
                }

                @Override // androidx.p004lifecycle.v
                public final void r(@NotNull x xVar, @NotNull Lifecycle.Event event) {
                    h hVarD;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "837399836")) {
                        iSurgeon4.surgeon$dispatch("837399836", new Object[]{this, xVar, event});
                        return;
                    }
                    int i12 = a.f16853a[event.ordinal()];
                    c cVar = this.f16852a;
                    if (i12 != 1) {
                        if (i12 != 2) {
                            return;
                        }
                        cVar.f16859c.removeCallbacksAndMessages(null);
                        h hVarD2 = cVar.d();
                        if (hVarD2 != null) {
                            hVarD2.h();
                        }
                        EventCenter.b().f(cVar);
                        return;
                    }
                    if (cVar.e() == null || (hVarD = cVar.d()) == null) {
                        return;
                    }
                    IslandBean islandBeanE = cVar.e();
                    kotlin.jvm.internal.i.c(islandBeanE);
                    ArrayList<IslandAtmos> arrayList = islandBeanE.islandAtmos;
                    IslandBean islandBeanE2 = cVar.e();
                    kotlin.jvm.internal.i.c(islandBeanE2);
                    hVarD.e(arrayList, islandBeanE2.islandControl, true);
                }
            });
            objM197constructorimpl = Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl != null) {
            com.aliexpress.service.utils.l.d("DynamicIslandImpl", thM200exceptionOrNullimpl, new Object[0]);
        }
    }

    public static void a(DynamicIslandImpl$initIslandBarView$3 dynamicIslandImpl$initIslandBarView$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1582968039")) {
            iSurgeon.surgeon$dispatch("-1582968039", new Object[]{dynamicIslandImpl$initIslandBarView$3});
        } else {
            dynamicIslandImpl$initIslandBarView$3.invoke();
        }
    }

    public static void b(c this$0, IslandBean islandBean) {
        LayoutTransition layoutTransition;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1785451186")) {
            iSurgeon.surgeon$dispatch("1785451186", new Object[]{this$0, islandBean});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        this$0.f16866j = islandBean;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1407645997")) {
            iSurgeon2.surgeon$dispatch("-1407645997", new Object[]{this$0});
        } else if (this$0.f16865i == null || this$0.f16864h == null) {
            Context context = this$0.f16857a;
            View viewInflate = LayoutInflater.from(context).inflate(2131559488, (ViewGroup) null, false);
            kotlin.jvm.internal.i.d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            this$0.f16864h = viewGroup;
            viewGroup.setLayoutDirection(com.aliexpress.service.utils.a.p(context) ? 1 : 0);
            ViewGroup viewGroup2 = this$0.f16864h;
            kotlin.jvm.internal.i.c(viewGroup2);
            ISurgeon iSurgeon3 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon3, "1314876701");
            Map<String, String> map = this$0.f16858b;
            if (zSupport) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("1314876701", new Object[]{this$0})).booleanValue();
            } else if (kotlin.jvm.internal.i.a(map.get("hostPage"), "mergeOrder") || kotlin.jvm.internal.i.a(map.get("hostPage"), CartConst.PAGE_FROM_ADDON)) {
                zBooleanValue = true;
            }
            this$0.f16865i = new j(viewGroup2, zBooleanValue, this$0.f16863g, map);
            ViewGroup viewGroup3 = this$0.f16864h;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            ViewGroup viewGroup4 = this$0.f16864h;
            if (viewGroup4 != null) {
                viewGroup4.setTag("tag_dynamic_island");
            }
            ViewGroup viewGroup5 = this$0.f16864h;
            if (viewGroup5 != null && (layoutTransition = viewGroup5.getLayoutTransition()) != null) {
                layoutTransition.setDuration(400L);
            }
        }
        this$0.f16859c.postDelayed(new a9.e(this$0, 1), 1200L);
    }

    public static void c(final c this$0) {
        IslandBean islandBean;
        ArrayList<IslandAtmos> arrayList;
        int i12 = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582102282")) {
            iSurgeon.surgeon$dispatch("1582102282", new Object[]{this$0});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        final IslandBean islandBean2 = this$0.f16866j;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-739917416")) {
            iSurgeon2.surgeon$dispatch("-739917416", new Object[]{this$0, islandBean2});
            return;
        }
        l lVar = null;
        if (islandBean2 == null || (islandBean2.addItemNotice == null && ((arrayList = islandBean2.islandAtmos) == null || arrayList.isEmpty()))) {
            ViewGroup viewGroup = this$0.f16864h;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            try {
                j jVar = this$0.f16865i;
                if (jVar != null) {
                    jVar.t();
                    lVar = l.f58020a;
                }
                Result.m197constructorimpl(lVar);
                return;
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
                return;
            }
        }
        FrameLayout frameLayout = this$0.f16861e;
        if (frameLayout.getChildCount() == 0) {
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            View view = this$0.f16864h;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, d.a(40));
            layoutParams.gravity = 17;
            layoutParams.setMarginStart(d.a(18));
            layoutParams.setMarginEnd(d.a(18));
            l lVar2 = l.f58020a;
            frameLayout.addView(view, layoutParams);
        }
        kv1.a<l> aVar = new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.island.DynamicIslandImpl$initIslandBarView$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            public /* bridge */ /* synthetic */ l invoke() {
                invoke2();
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1794765997")) {
                    iSurgeon3.surgeon$dispatch("1794765997", new Object[]{this});
                    return;
                }
                h hVarD = this.this$0.d();
                if (hVarD != null) {
                    IslandBean islandBean3 = islandBean2;
                    hVarD.e(islandBean3.islandAtmos, islandBean3.islandControl, true);
                }
            }
        };
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1900762673")) {
            iSurgeon3.surgeon$dispatch("1900762673", new Object[]{this$0, islandBean2, aVar});
            return;
        }
        AppCompatActivity appCompatActivity = this$0.f16860d;
        if (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed()) {
            return;
        }
        AddItemNoticeBean addItemNoticeBean = islandBean2.addItemNotice;
        if (addItemNoticeBean == null) {
            aVar.invoke();
            return;
        }
        if (addItemNoticeBean.addItemIsland == null || ((islandBean = this$0.f16866j) != null && islandBean.isFromCache)) {
            aVar.invoke();
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-2071137713")) {
            iSurgeon4.surgeon$dispatch("-2071137713", new Object[]{this$0, islandBean2, aVar});
            return;
        }
        j jVar2 = this$0.f16865i;
        if (jVar2 != null) {
            AddItemNoticeBean addItemNoticeBean2 = islandBean2.addItemNotice;
            jVar2.e(q.b(addItemNoticeBean2 != null ? addItemNoticeBean2.addItemIsland : null), islandBean2.islandControl, false);
        }
        Handler handler = this$0.f16859c;
        b9.a aVar2 = new b9.a(aVar, i12);
        IslandControl islandControl = islandBean2.islandControl;
        long jB = d.b(islandControl != null ? islandControl.showDuration : null);
        Long lValueOf = jB > 0 ? Long.valueOf(jB) : null;
        handler.postDelayed(aVar2, (lValueOf != null ? lValueOf.longValue() : 3L) * ((long) 1000));
    }

    @Nullable
    public final h d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-643322622") ? (h) iSurgeon.surgeon$dispatch("-643322622", new Object[]{this}) : this.f16865i;
    }

    @Nullable
    public final IslandBean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1004201698") ? (IslandBean) iSurgeon.surgeon$dispatch("-1004201698", new Object[]{this}) : this.f16866j;
    }

    @NotNull
    public final View f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-990982898") ? (View) iSurgeon.surgeon$dispatch("-990982898", new Object[]{this}) : this.f16861e;
    }

    @Override // com.aliexpress.service.eventcenter.a
    public void onEventHandler(@Nullable EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "242487842")) {
            iSurgeon.surgeon$dispatch("242487842", new Object[]{this, eventBean});
            return;
        }
        if (eventBean != null && kotlin.jvm.internal.i.a(eventBean.getEventName(), "CartEvent")) {
            int eventId = eventBean.getEventId();
            if (eventId == 3001 || eventId == 3002) {
                this.f16862f.f();
            }
        }
    }
}
