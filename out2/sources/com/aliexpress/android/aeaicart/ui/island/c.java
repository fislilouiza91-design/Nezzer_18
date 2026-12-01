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
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v;
import androidx.lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aeaicart.types.island.AddItemNoticeBean;
import com.aliexpress.android.aeaicart.types.island.IslandAtmos;
import com.aliexpress.android.aeaicart.types.island.IslandBean;
import com.aliexpress.android.aeaicart.types.island.IslandControl;
import com.aliexpress.android.aeaicart.viewmodel.island.CartIslandViewModel;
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

    @NotNull
    public final Context a;

    @NotNull
    public final Map<String, String> b;

    @NotNull
    public final Handler c = new Handler(Looper.getMainLooper());

    @NotNull
    public final AppCompatActivity d;

    @NotNull
    public final FrameLayout e;

    @NotNull
    public final CartIslandViewModel f;

    @NotNull
    public final ke.f g;

    @Nullable
    public ViewGroup h;

    @Nullable
    public j i;

    @Nullable
    public IslandBean j;

    public c(@NotNull Context context, @NotNull Map<String, String> map) {
        Object obj;
        this.a = context;
        this.b = map;
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        this.d = appCompatActivity;
        this.e = new FrameLayout(context);
        CartIslandViewModel cartIslandViewModel = new CartIslandViewModel();
        this.f = cartIslandViewModel;
        ISurgeon iSurgeon = $surgeonFlag;
        this.g = InstrumentAPI.support(iSurgeon, "710213378") ? (ke.f) iSurgeon.surgeon$dispatch("710213378", new Object[]{this}) : new b(this);
        cartIslandViewModel.e();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "107112214")) {
            iSurgeon2.surgeon$dispatch("107112214", new Object[]{this});
        } else {
            EventCenter.b().e(this, new EventType[]{EventType.build("CartEvent", 3001), EventType.build("CartEvent", 3002)});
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
                    public static final /* synthetic */ int[] a;

                    static {
                        int[] iArr = new int[Lifecycle.Event.values().length];
                        iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
                        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 2;
                        a = iArr;
                    }
                }

                public final void r(@NotNull x xVar, @NotNull Lifecycle.Event event) {
                    h hVarD;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "837399836")) {
                        iSurgeon4.surgeon$dispatch("837399836", new Object[]{this, xVar, event});
                        return;
                    }
                    int i = a.a[event.ordinal()];
                    c cVar = this.a;
                    if (i != 1) {
                        if (i != 2) {
                            return;
                        }
                        cVar.c.removeCallbacksAndMessages(null);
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
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.d("DynamicIslandImpl", th2, new Object[0]);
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

    public static void b(c cVar, IslandBean islandBean) {
        LayoutTransition layoutTransition;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1785451186")) {
            iSurgeon.surgeon$dispatch("1785451186", new Object[]{cVar, islandBean});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "this$0");
        cVar.j = islandBean;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1407645997")) {
            iSurgeon2.surgeon$dispatch("-1407645997", new Object[]{cVar});
        } else if (cVar.i == null || cVar.h == null) {
            Context context = cVar.a;
            View viewInflate = LayoutInflater.from(context).inflate(2131559488, (ViewGroup) null, false);
            kotlin.jvm.internal.i.d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            cVar.h = viewGroup;
            viewGroup.setLayoutDirection(com.aliexpress.service.utils.a.p(context) ? 1 : 0);
            ViewGroup viewGroup2 = cVar.h;
            kotlin.jvm.internal.i.c(viewGroup2);
            ISurgeon iSurgeon3 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon3, "1314876701");
            Map<String, String> map = cVar.b;
            if (zSupport) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("1314876701", new Object[]{cVar})).booleanValue();
            } else if (kotlin.jvm.internal.i.a(map.get("hostPage"), "mergeOrder") || kotlin.jvm.internal.i.a(map.get("hostPage"), "addon")) {
                zBooleanValue = true;
            }
            cVar.i = new j(viewGroup2, zBooleanValue, cVar.g, map);
            ViewGroup viewGroup3 = cVar.h;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            ViewGroup viewGroup4 = cVar.h;
            if (viewGroup4 != null) {
                viewGroup4.setTag("tag_dynamic_island");
            }
            ViewGroup viewGroup5 = cVar.h;
            if (viewGroup5 != null && (layoutTransition = viewGroup5.getLayoutTransition()) != null) {
                layoutTransition.setDuration(400L);
            }
        }
        cVar.c.postDelayed(new a9.e(cVar, 1), 1200L);
    }

    public static void c(final c cVar) {
        IslandBean islandBean;
        ArrayList<IslandAtmos> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582102282")) {
            iSurgeon.surgeon$dispatch("1582102282", new Object[]{cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "this$0");
        final IslandBean islandBean2 = cVar.j;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-739917416")) {
            iSurgeon2.surgeon$dispatch("-739917416", new Object[]{cVar, islandBean2});
            return;
        }
        Long lValueOf = null;
        if (islandBean2 == null || (islandBean2.addItemNotice == null && ((arrayList = islandBean2.islandAtmos) == null || arrayList.isEmpty()))) {
            ViewGroup viewGroup = cVar.h;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            try {
                j jVar = cVar.i;
                if (jVar != null) {
                    jVar.t();
                    lValueOf = l.a;
                }
                Result.constructor-impl(lValueOf);
                return;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        }
        FrameLayout frameLayout = cVar.e;
        if (frameLayout.getChildCount() == 0) {
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            ViewGroup viewGroup2 = cVar.h;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, d.a(40));
            layoutParams.gravity = 17;
            layoutParams.setMarginStart(d.a(18));
            layoutParams.setMarginEnd(d.a(18));
            l lVar = l.a;
            frameLayout.addView(viewGroup2, layoutParams);
        }
        kv1.a<l> aVar = new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.island.DynamicIslandImpl$initIslandBarView$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m115invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m115invoke() {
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
            iSurgeon3.surgeon$dispatch("1900762673", new Object[]{cVar, islandBean2, aVar});
            return;
        }
        AppCompatActivity appCompatActivity = cVar.d;
        if (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed()) {
            return;
        }
        AddItemNoticeBean addItemNoticeBean = islandBean2.addItemNotice;
        if (addItemNoticeBean == null) {
            aVar.invoke();
            return;
        }
        if (addItemNoticeBean.addItemIsland == null || ((islandBean = cVar.j) != null && islandBean.isFromCache)) {
            aVar.invoke();
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-2071137713")) {
            iSurgeon4.surgeon$dispatch("-2071137713", new Object[]{cVar, islandBean2, aVar});
            return;
        }
        j jVar2 = cVar.i;
        if (jVar2 != null) {
            AddItemNoticeBean addItemNoticeBean2 = islandBean2.addItemNotice;
            jVar2.e(q.b(addItemNoticeBean2 != null ? addItemNoticeBean2.addItemIsland : null), islandBean2.islandControl, false);
        }
        Handler handler = cVar.c;
        b9.a aVar2 = new b9.a(aVar, 3);
        IslandControl islandControl = islandBean2.islandControl;
        long jB = d.b(islandControl != null ? islandControl.showDuration : null);
        lValueOf = jB > 0 ? Long.valueOf(jB) : null;
        handler.postDelayed(aVar2, (lValueOf != null ? lValueOf.longValue() : 3L) * ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC));
    }

    @Nullable
    public final h d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-643322622") ? (h) iSurgeon.surgeon$dispatch("-643322622", new Object[]{this}) : this.i;
    }

    @Nullable
    public final IslandBean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1004201698") ? (IslandBean) iSurgeon.surgeon$dispatch("-1004201698", new Object[]{this}) : this.j;
    }

    @NotNull
    public final View f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-990982898") ? (View) iSurgeon.surgeon$dispatch("-990982898", new Object[]{this}) : this.e;
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "242487842")) {
            iSurgeon.surgeon$dispatch("242487842", new Object[]{this, eventBean});
            return;
        }
        if (eventBean != null && kotlin.jvm.internal.i.a(eventBean.getEventName(), "CartEvent")) {
            int eventId = eventBean.getEventId();
            if (eventId == 3001 || eventId == 3002) {
                this.f.f();
            }
        }
    }
}
