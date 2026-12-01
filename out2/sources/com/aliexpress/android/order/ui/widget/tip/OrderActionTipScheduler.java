package com.aliexpress.android.order.ui.widget.tip;

import aa0.z0;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpresshd.home.ui.d0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.app.init.tasks.x;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class OrderActionTipScheduler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static WeakReference<RecyclerView> b;

    @Nullable
    public static WeakReference<View> c;

    @Nullable
    public static PopupWindow d;

    @NotNull
    public static final OrderActionTipScheduler a = new OrderActionTipScheduler();

    @NotNull
    public static final LinkedHashSet e = new LinkedHashSet();

    @NotNull
    public static final Handler f = new Handler(Looper.getMainLooper());

    @NotNull
    public static final d0 g = new d0(2);

    @NotNull
    public static final x h = new x(1);

    @NotNull
    public static final c i = new c();

    @NotNull
    public static final OrderActionTipScheduler$showAction$1 j = OrderActionTipScheduler$showAction$1.INSTANCE;

    @NotNull
    public static final OrderActionTipScheduler$tipViewFactory$1 k = OrderActionTipScheduler$tipViewFactory$1.INSTANCE;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TextView a;

        @NotNull
        public final OrderBottomActionButtonModel.ActionTip b;

        @NotNull
        public final String c;

        public a(@NotNull TextView textView, @NotNull OrderBottomActionButtonModel.ActionTip actionTip, @NotNull String str) {
            i.f(actionTip, "tip");
            i.f(str, "fatigueKey");
            this.a = textView;
            this.b = actionTip;
            this.c = str;
        }

        @NotNull
        public final View a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-525631534") ? (View) iSurgeon.surgeon$dispatch("-525631534", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "29833971") ? (String) iSurgeon.surgeon$dispatch("29833971", new Object[]{this}) : this.c;
        }

        @NotNull
        public final OrderBottomActionButtonModel.ActionTip c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1873907924") ? (OrderBottomActionButtonModel.ActionTip) iSurgeon.surgeon$dispatch("-1873907924", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1853752496")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1853752496", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a.equals(aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1401851655") ? ((Integer) iSurgeon.surgeon$dispatch("1401851655", new Object[]{this})).intValue() : this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-520076323")) {
                return (String) iSurgeon.surgeon$dispatch("-520076323", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("PendingTip(anchor=");
            sb.append(this.a);
            sb.append(", tip=");
            sb.append(this.b);
            sb.append(", fatigueKey=");
            return z0.b(sb, this.c, ')');
        }
    }

    public interface b {
        @Nullable
        a pendingTip();
    }

    public static final class c extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-216809406")) {
                iSurgeon.surgeon$dispatch("-216809406", new Object[]{this, recyclerView, Integer.valueOf(i)});
                return;
            }
            i.f(recyclerView, "recyclerView");
            if (i == 0) {
                OrderActionTipScheduler.a.h();
            } else {
                OrderActionTipScheduler.a.d();
            }
        }

        public final void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
            View view;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1937144419")) {
                iSurgeon.surgeon$dispatch("-1937144419", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            i.f(recyclerView, "recyclerView");
            WeakReference<View> weakReference = OrderActionTipScheduler.c;
            if (weakReference == null || (view = weakReference.get()) == null) {
                return;
            }
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            if (y70.a.d(rect.height(), view.getHeight())) {
                return;
            }
            OrderActionTipScheduler.a.f();
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01a4  */
    public static void a() {
        WeakReference<RecyclerView> weakReference;
        ViewGroup viewGroup;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057766776")) {
            iSurgeon.surgeon$dispatch("-1057766776", new Object[0]);
            return;
        }
        OrderActionTipScheduler orderActionTipScheduler = a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "788702652")) {
            iSurgeon2.surgeon$dispatch("788702652", new Object[]{orderActionTipScheduler});
            return;
        }
        if (d != null || (weakReference = b) == null || (viewGroup = (RecyclerView) weakReference.get()) == null) {
            return;
        }
        if (viewGroup.getScrollState() != 0) {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        ArrayList<a> arrayList = new ArrayList();
        y70.a.c(viewGroup, arrayList);
        for (a aVar : arrayList) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "270985319")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("270985319", new Object[]{orderActionTipScheduler, aVar})).booleanValue();
            } else {
                View viewA = aVar.a();
                LinkedHashSet linkedHashSet = e;
                if (linkedHashSet.contains(aVar.b()) || !y70.a.a(viewA)) {
                    zBooleanValue = false;
                } else {
                    int[] iArr = new int[2];
                    viewA.getLocationOnScreen(iArr);
                    DisplayMetrics displayMetrics = viewA.getResources().getDisplayMetrics();
                    WeakHashMap weakHashMap = ViewCompat.a;
                    boolean z = ViewCompat.e.d(viewA) == 1;
                    int i2 = iArr[0];
                    int iB = y70.a.b(i2, viewA.getWidth() + i2, displayMetrics.widthPixels, (int) (12 * displayMetrics.density), z);
                    if (iB > 0) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-1472553375")) {
                            zBooleanValue2 = ((Boolean) iSurgeon4.surgeon$dispatch("-1472553375", new Object[]{orderActionTipScheduler, aVar, Boolean.valueOf(z), Integer.valueOf(iB)})).booleanValue();
                        } else {
                            View viewA2 = aVar.a();
                            OrderActionTipScheduler$tipViewFactory$1 orderActionTipScheduler$tipViewFactory$1 = k;
                            Context context = viewA2.getContext();
                            i.e(context, "anchor.context");
                            OrderActionTipView orderActionTipView = (OrderActionTipView) orderActionTipScheduler$tipViewFactory$1.invoke(context);
                            orderActionTipView.setTip(aVar.c());
                            orderActionTipView.setAvailableWidth(iB);
                            orderActionTipView.setRtl(z);
                            orderActionTipView.setOnCloseListener(new kv1.a<l>() { // from class: com.aliexpress.android.order.ui.widget.tip.OrderActionTipScheduler$showTip$1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m861invoke();
                                    return l.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m861invoke() {
                                    ISurgeon iSurgeon5 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon5, "-810314638")) {
                                        iSurgeon5.surgeon$dispatch("-810314638", new Object[]{this});
                                    } else {
                                        OrderActionTipScheduler.a.f();
                                    }
                                }
                            });
                            orderActionTipView.measure(View.MeasureSpec.makeMeasureSpec(iB, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
                            int measuredWidth = orderActionTipView.getMeasuredWidth();
                            int measuredHeight = orderActionTipView.getMeasuredHeight();
                            PopupWindow popupWindow = new PopupWindow(orderActionTipView, -2, -2);
                            popupWindow.setFocusable(false);
                            popupWindow.setOutsideTouchable(false);
                            popupWindow.setTouchable(true);
                            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                            popupWindow.setAnimationStyle(2131952237);
                            d = popupWindow;
                            c = new WeakReference<>(viewA2);
                            boolean zBooleanValue3 = ((Boolean) j.invoke(viewA2, Integer.valueOf(z ? 0 : viewA2.getWidth() - measuredWidth), Integer.valueOf(-(viewA2.getHeight() + measuredHeight + ((int) (4 * viewA2.getResources().getDisplayMetrics().density)))))).booleanValue();
                            if (zBooleanValue3) {
                                linkedHashSet.add(aVar.b());
                                f.postDelayed(h, OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
                            } else {
                                PopupWindow popupWindow2 = d;
                                if (popupWindow2 != null) {
                                    popupWindow2.dismiss();
                                }
                                d = null;
                                c = null;
                            }
                            zBooleanValue2 = zBooleanValue3;
                        }
                        if (zBooleanValue2) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    } else {
                        zBooleanValue = false;
                    }
                }
            }
            if (zBooleanValue) {
                return;
            }
        }
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1962907543")) {
            iSurgeon.surgeon$dispatch("-1962907543", new Object[0]);
        } else {
            a.f();
        }
    }

    public final void c(@NotNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780373771")) {
            iSurgeon.surgeon$dispatch("1780373771", new Object[]{this, recyclerView});
            return;
        }
        e();
        b = new WeakReference<>(recyclerView);
        c cVar = i;
        recyclerView.removeOnScrollListener(cVar);
        recyclerView.addOnScrollListener(cVar);
        e.clear();
        h();
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "433141164")) {
            iSurgeon.surgeon$dispatch("433141164", new Object[]{this});
        } else {
            f.removeCallbacks(g);
            f();
        }
    }

    public final void e() {
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-164045858")) {
            iSurgeon.surgeon$dispatch("-164045858", new Object[]{this});
            return;
        }
        WeakReference<RecyclerView> weakReference = b;
        if (weakReference != null && (recyclerView = weakReference.get()) != null) {
            recyclerView.removeOnScrollListener(i);
        }
        d();
        b = null;
        c = null;
        d = null;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1071127375")) {
            iSurgeon.surgeon$dispatch("1071127375", new Object[]{this});
            return;
        }
        f.removeCallbacks(h);
        PopupWindow popupWindow = d;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        d = null;
        c = null;
    }

    public final void g(@NotNull View view) {
        View view2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1374794179")) {
            iSurgeon.surgeon$dispatch("-1374794179", new Object[]{this, view});
            return;
        }
        i.f(view, "host");
        WeakReference<View> weakReference = c;
        if (weakReference == null || (view2 = weakReference.get()) == null) {
            return;
        }
        while (view2 != null && !view2.equals(view)) {
            Object parent = view2.getParent();
            view2 = parent instanceof View ? (View) parent : null;
        }
        if (i.a(view2, view)) {
            a.f();
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "764794056")) {
            iSurgeon.surgeon$dispatch("764794056", new Object[]{this});
            return;
        }
        Handler handler = f;
        d0 d0Var = g;
        handler.removeCallbacks(d0Var);
        handler.postDelayed(d0Var, 300L);
    }
}
