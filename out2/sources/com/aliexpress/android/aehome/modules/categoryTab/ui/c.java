package com.aliexpress.android.aehome.modules.categoryTab.ui;

import android.content.Context;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    public static void a(RecyclerView recyclerView, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1213424923")) {
            iSurgeon.surgeon$dispatch("-1213424923", new Object[]{recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        i.f(recyclerView, "$rv");
        if (recyclerView.isComputingLayout() || recyclerView.getScrollState() != 0) {
            return;
        }
        a.d(recyclerView, i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0027, code lost:
    
        r7 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.material.appbar.AppBarLayout b(androidx.recyclerview.widget.RecyclerView r7) {
        /*
            r6 = this;
            r0 = 1
            r1 = 0
            com.alibaba.surgeon.bridge.ISurgeon r2 = com.aliexpress.android.aehome.modules.categoryTab.ui.c.$surgeonFlag
            java.lang.String r3 = "-560998969"
            boolean r4 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r2, r3)
            if (r4 == 0) goto L1a
            r4 = 2
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r1] = r6
            r4[r0] = r7
            java.lang.Object r7 = r2.surgeon$dispatch(r3, r4)
            com.google.android.material.appbar.AppBarLayout r7 = (com.google.android.material.appbar.AppBarLayout) r7
            return r7
        L1a:
            android.view.ViewParent r7 = r7.getParent()
            boolean r2 = r7 instanceof android.view.View
            r3 = 0
            if (r2 == 0) goto L26
            android.view.View r7 = (android.view.View) r7
            goto L27
        L26:
            r7 = r3
        L27:
            if (r7 == 0) goto L58
            boolean r2 = r7 instanceof com.google.android.material.appbar.AppBarLayout
            if (r2 == 0) goto L30
            com.google.android.material.appbar.AppBarLayout r7 = (com.google.android.material.appbar.AppBarLayout) r7
            return r7
        L30:
            boolean r2 = r7 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            if (r2 == 0) goto L4d
            androidx.coordinatorlayout.widget.CoordinatorLayout r7 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r7
            int r2 = r7.getChildCount()
        L3a:
            if (r1 >= r2) goto L58
            android.view.View r4 = r7.getChildAt(r1)
            boolean r5 = r4 instanceof com.google.android.material.appbar.AppBarLayout
            if (r5 == 0) goto L47
            com.google.android.material.appbar.AppBarLayout r4 = (com.google.android.material.appbar.AppBarLayout) r4
            goto L48
        L47:
            r4 = r3
        L48:
            if (r4 == 0) goto L4b
            return r4
        L4b:
            int r1 = r1 + r0
            goto L3a
        L4d:
            android.view.ViewParent r7 = r7.getParent()
            boolean r2 = r7 instanceof android.view.View
            if (r2 == 0) goto L26
            android.view.View r7 = (android.view.View) r7
            goto L27
        L58:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.android.aehome.modules.categoryTab.ui.c.b(androidx.recyclerview.widget.RecyclerView):com.google.android.material.appbar.AppBarLayout");
    }

    public final boolean c(AppBarLayout appBarLayout, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445561558")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1445561558", new Object[]{this, appBarLayout, Integer.valueOf(i)})).booleanValue();
        }
        CoordinatorLayout.d layoutParams = appBarLayout.getLayoutParams();
        CoordinatorLayout.d dVar = layoutParams instanceof CoordinatorLayout.d ? layoutParams : null;
        if (dVar != null) {
            CoordinatorLayout.Behavior behavior = dVar.a;
            AppBarLayout.Behavior behavior2 = behavior instanceof AppBarLayout.Behavior ? (AppBarLayout.Behavior) behavior : null;
            if (behavior2 != null && Math.abs(behavior2.y()) >= i) {
                return true;
            }
        }
        return false;
    }

    public final void d(@Nullable final RecyclerView recyclerView, final int i, final int i2) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1561522385")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1561522385", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)})).getClass();
            return;
        }
        if (i >= 0 && recyclerView != null) {
            LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
            final LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
            if (linearLayoutManager == null) {
                return;
            }
            if (recyclerView.isComputingLayout() || recyclerView.getScrollState() != 0) {
                recyclerView.post(new Runnable() { // from class: com.aliexpress.android.aehome.modules.categoryTab.ui.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.a(recyclerView, i, i2);
                    }
                });
                return;
            }
            try {
                kv1.a<l> aVar = new kv1.a<l>() { // from class: com.aliexpress.android.aehome.modules.categoryTab.ui.StickySnapScroller$snapToSticky$2$doSmoothScroll$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public static final class a extends LinearSmoothScroller {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        public final /* synthetic */ int a;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public a(int i, Context context) {
                            super(context);
                            this.a = i;
                        }

                        public final int calculateDyToMakeVisible(@Nullable View view, int i) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1956678578") ? ((Integer) iSurgeon.surgeon$dispatch("1956678578", new Object[]{this, view, Integer.valueOf(i)})).intValue() : super.calculateDyToMakeVisible(view, i) - this.a;
                        }

                        public final int getVerticalSnapPreference() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "311424624")) {
                                return ((Integer) iSurgeon.surgeon$dispatch("311424624", new Object[]{this})).intValue();
                            }
                            return -1;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m225invoke();
                        return l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m225invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-16216887")) {
                            iSurgeon2.surgeon$dispatch("-16216887", new Object[]{this});
                            return;
                        }
                        a aVar2 = new a(i2, recyclerView.getContext());
                        aVar2.setTargetPosition(i);
                        linearLayoutManager.startSmoothScroll(aVar2);
                    }
                };
                if (x40.c.a.i("optSnapScroll", true)) {
                    AppBarLayout appBarLayoutB = b(recyclerView);
                    int totalScrollRange = appBarLayoutB != null ? appBarLayoutB.getTotalScrollRange() : 0;
                    if (appBarLayoutB != null && totalScrollRange > 0 && !c(appBarLayoutB, totalScrollRange)) {
                        appBarLayoutB.setExpanded(false, true);
                    }
                    aVar.invoke();
                } else {
                    aVar.invoke();
                }
                obj = Result.constructor-impl(Boolean.TRUE);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.getMessage();
                obj = Boolean.FALSE;
            }
            ((Boolean) obj).getClass();
        }
    }
}
