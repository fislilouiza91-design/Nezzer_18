package com.aliexpress.android.order.ui;

import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/order/ui/StatusTabsHolder;", "Lcom/aliexpress/android/order/ui/OrderBaseFloorHolder;", "Lcom/aliexpress/android/order/viewmodel/n0;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StatusTabsHolder extends OrderBaseFloorHolder<com.aliexpress.android.order.viewmodel.n0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final HorizontalScrollView a;

    @Nullable
    public final LinearLayout b;

    @NotNull
    public final TextPaint c;

    @Nullable
    public com.aliexpress.android.order.viewmodel.n0 d;
    public int e;

    @NotNull
    public final com.aliexpress.android.aesearch.srp.module.brandzone.b f;

    public StatusTabsHolder(@NotNull View view) {
        super(view);
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) view.findViewById(2131362045);
        this.a = horizontalScrollView;
        this.b = (LinearLayout) view.findViewById(2131362044);
        this.c = new TextPaint();
        this.f = new com.aliexpress.android.aesearch.srp.module.brandzone.b(this, 2);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "968142973")) {
            iSurgeon.surgeon$dispatch("968142973", new Object[]{this});
        } else if (horizontalScrollView != null) {
            ViewCompat.p(horizontalScrollView, new p0(this));
        }
    }

    public static void T(StatusTabsHolder statusTabsHolder, String str) {
        LinearLayout linearLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1874562754")) {
            iSurgeon.surgeon$dispatch("-1874562754", new Object[]{statusTabsHolder, str});
            return;
        }
        kotlin.jvm.internal.i.f(statusTabsHolder, "this$0");
        kotlin.jvm.internal.i.f(str, "code");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-577849254")) {
            iSurgeon2.surgeon$dispatch("-577849254", new Object[]{statusTabsHolder, str});
            return;
        }
        if (TextUtils.isEmpty(str) || (linearLayout = statusTabsHolder.b) == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = linearLayout.getChildAt(i);
            boolean zA = kotlin.jvm.internal.i.a(childAt.getTag(), str);
            statusTabsHolder.W(childAt, zA);
            if (zA) {
                statusTabsHolder.e = i;
            }
        }
    }

    public static void U(StatusTabsHolder statusTabsHolder, View view, int i, int i2, boolean z) {
        HorizontalScrollView horizontalScrollView;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-556756469")) {
            iSurgeon.surgeon$dispatch("-556756469", new Object[]{statusTabsHolder, view, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(statusTabsHolder, "this$0");
        kotlin.jvm.internal.i.f(view, "$tab");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "985951280")) {
            iSurgeon2.surgeon$dispatch("985951280", new Object[]{statusTabsHolder, view, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)});
            return;
        }
        LinearLayout linearLayout = statusTabsHolder.b;
        if (linearLayout == null || (horizontalScrollView = statusTabsHolder.a) == null) {
            return;
        }
        if (i == i2 - 2) {
            View childAt = linearLayout.getChildAt(i2 - 1);
            if (childAt == null) {
                return;
            }
            int x = (int) ((childAt.getX() + childAt.getWidth()) - horizontalScrollView.getWidth());
            if (x < 0) {
                x = 0;
            }
            if (z) {
                horizontalScrollView.smoothScrollTo(x, 0);
                return;
            } else {
                horizontalScrollView.scrollTo(x, 0);
                return;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-17312885")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-17312885", new Object[]{statusTabsHolder, view})).booleanValue();
        } else {
            Rect rect = new Rect();
            horizontalScrollView.getDrawingRect(rect);
            float x2 = view.getX();
            float x3 = view.getX() + view.getWidth();
            if (rect.left >= x2 || rect.right <= x3) {
                zBooleanValue = false;
            }
        }
        if (zBooleanValue) {
            return;
        }
        int x4 = ((int) view.getX()) + (i < 3 ? -30 : 0);
        if (z) {
            horizontalScrollView.smoothScrollTo(x4, 0);
        } else {
            horizontalScrollView.scrollTo(x4, 0);
        }
    }

    public static void V(StatusTabsHolder statusTabsHolder, int i, int i2, View view) {
        View childAt;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "90608962")) {
            iSurgeon.surgeon$dispatch("90608962", new Object[]{statusTabsHolder, Integer.valueOf(i), Integer.valueOf(i2), view});
            return;
        }
        kotlin.jvm.internal.i.f(statusTabsHolder, "this$0");
        kotlin.jvm.internal.i.e(view, "it");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2109277767")) {
            iSurgeon2.surgeon$dispatch("2109277767", new Object[]{statusTabsHolder, view, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        com.aliexpress.android.order.viewmodel.n0 n0Var = statusTabsHolder.d;
        if (n0Var == null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        if (str == null || str.equals(n0Var.N0())) {
            return;
        }
        LinearLayout linearLayout = statusTabsHolder.b;
        int childCount = linearLayout != null ? linearLayout.getChildCount() : 0;
        int i3 = statusTabsHolder.e;
        if (i3 >= 0 && i3 < childCount && linearLayout != null && (childAt = linearLayout.getChildAt(i3)) != null) {
            statusTabsHolder.W(childAt, false);
        }
        statusTabsHolder.Z(view, i, i2, true);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1711064356")) {
            iSurgeon3.surgeon$dispatch("1711064356", new Object[]{statusTabsHolder, str});
        } else {
            com.aliexpress.android.order.viewmodel.n0 n0Var2 = statusTabsHolder.d;
            if (n0Var2 != null) {
                n0Var2.U0(str);
            }
        }
        n0Var.S0(str);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x013e  */
    /* JADX WARN: Code duplicated, block: B:45:0x014f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0167  */
    /* JADX WARN: Code duplicated, block: B:48:0x0172  */
    /* JADX WARN: Code duplicated, block: B:50:0x0177  */
    /* JADX WARN: Code duplicated, block: B:51:0x017b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // com.aliexpress.android.order.ui.OrderBaseFloorHolder
    public final void S(dt.a aVar) {
        View viewInflate;
        String strA;
        ISurgeon iSurgeon;
        com.aliexpress.android.order.viewmodel.n0 n0Var;
        androidx.lifecycle.e0<String> e0VarO0;
        ?? r5 = 0;
        com.aliexpress.android.order.viewmodel.n0 n0Var2 = (com.aliexpress.android.order.viewmodel.n0) aVar;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1283824704")) {
            iSurgeon2.surgeon$dispatch("-1283824704", new Object[]{this, n0Var2});
            return;
        }
        com.aliexpress.android.order.viewmodel.n0 n0Var3 = this.d;
        com.aliexpress.android.aesearch.srp.module.brandzone.b bVar = this.f;
        if (n0Var3 != n0Var2 && n0Var3 != null && (e0VarO0 = n0Var3.O0()) != null) {
            e0VarO0.k(bVar);
        }
        this.d = n0Var2;
        if (n0Var2 == null) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "570841918")) {
            iSurgeon3.surgeon$dispatch("570841918", new Object[]{this, n0Var2});
        } else {
            n0Var2.X0(new kv1.q<String, String, Map<String, ? extends String>, kotlin.l>() { // from class: com.aliexpress.android.order.ui.StatusTabsHolder$wireTracking$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((String) obj, (String) obj2, (Map<String, String>) obj3);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1987454806")) {
                        iSurgeon4.surgeon$dispatch("-1987454806", new Object[]{this, str, str2, map});
                        return;
                    }
                    kotlin.jvm.internal.i.f(str, "pageName");
                    kotlin.jvm.internal.i.f(str2, "clickName");
                    kotlin.jvm.internal.i.f(map, "args");
                    try {
                        ke.f context = ((RecyclerView.ViewHolder) this.this$0).itemView.getContext();
                        ke.f fVar = context instanceof ke.f ? context : null;
                        String strJ = fVar != null ? ke.i.j(fVar, OrderListActivity.SPM_B, "orderhead", "ordersupport_support") : null;
                        if (strJ == null) {
                            strJ = InitSecurityBridge.BLANK_STRING;
                        }
                        ke.i.E(str, str2, strJ, kotlin.collections.i0.s(map));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
            });
        }
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        List<x70.m> listP0 = n0Var2.P0();
        if (listP0.isEmpty()) {
            return;
        }
        final int i = 0;
        for (Object obj : listP0) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            x70.m mVar = (x70.m) obj;
            String strC = mVar.c();
            String strA2 = mVar.a();
            final int size = listP0.size();
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1104071814")) {
                Integer numValueOf = Integer.valueOf(i);
                Integer numValueOf2 = Integer.valueOf(size);
                Object[] objArr = new Object[5];
                objArr[r5] = this;
                objArr[1] = strC;
                objArr[2] = strA2;
                objArr[3] = numValueOf;
                objArr[4] = numValueOf2;
                viewInflate = (View) iSurgeon4.surgeon$dispatch("1104071814", objArr);
            } else {
                if (linearLayout == null) {
                    viewInflate = new View(((RecyclerView.ViewHolder) this).itemView.getContext());
                } else {
                    viewInflate = LayoutInflater.from(linearLayout.getContext()).inflate(2131558612, linearLayout, (boolean) r5);
                    viewInflate.setTag(strA2);
                    TextView textView = (TextView) viewInflate.findViewById(2131362042);
                    textView.setText(strC);
                    View viewFindViewById = viewInflate.findViewById(2131362043);
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    kotlin.jvm.internal.i.d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.width = X() + Y(strC, textView.getTextSize());
                    viewFindViewById.setLayoutParams(layoutParams2);
                    viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.order.ui.o0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            StatusTabsHolder.V(this.a, i, size, view);
                        }
                    });
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-1617567201")) {
                        iSurgeon5.surgeon$dispatch("-1617567201", new Object[]{this, viewInflate, strC, Integer.valueOf(i)});
                    } else {
                        ViewCompat.p(viewInflate, new q0(strC, i));
                    }
                }
                if (linearLayout != null) {
                    linearLayout.addView(viewInflate);
                }
                if (kotlin.jvm.internal.i.a(mVar.a(), n0Var2.N0())) {
                    this.e = i;
                    Z(viewInflate, i, listP0.size(), false);
                    strA = mVar.a();
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1602308848")) {
                        iSurgeon.surgeon$dispatch("-1602308848", new Object[]{this, strA});
                    } else {
                        n0Var = this.d;
                        if (n0Var != null) {
                            n0Var.V0(strA);
                        }
                    }
                } else {
                    W(viewInflate, false);
                }
                i = i2;
                r5 = 0;
            }
            if (linearLayout != null) {
                linearLayout.addView(viewInflate);
            }
            if (kotlin.jvm.internal.i.a(mVar.a(), n0Var2.N0())) {
                this.e = i;
                Z(viewInflate, i, listP0.size(), false);
                strA = mVar.a();
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1602308848")) {
                    iSurgeon.surgeon$dispatch("-1602308848", new Object[]{this, strA});
                } else {
                    n0Var = this.d;
                    if (n0Var != null) {
                        n0Var.V0(strA);
                    }
                }
            } else {
                W(viewInflate, false);
            }
            i = i2;
            r5 = 0;
        }
        View view = ((RecyclerView.ViewHolder) this).itemView;
        kotlin.jvm.internal.i.e(view, "itemView");
        androidx.lifecycle.x xVarA = ViewTreeLifecycleOwner.a(view);
        if (xVarA != null) {
            n0Var2.O0().f(xVarA, bVar);
        }
    }

    public final void W(@Nullable View view, boolean z) {
        View childAt;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286429589")) {
            iSurgeon.surgeon$dispatch("286429589", new Object[]{this, view, Boolean.valueOf(z)});
            return;
        }
        if (view == null) {
            return;
        }
        LinearLayout linearLayout = view instanceof LinearLayout ? (LinearLayout) view : null;
        if (linearLayout != null && linearLayout.getChildCount() >= 2) {
            View childAt2 = linearLayout.getChildAt(0);
            TextView textView = childAt2 instanceof TextView ? (TextView) childAt2 : null;
            if (textView == null || (childAt = linearLayout.getChildAt(1)) == null) {
                return;
            }
            ((LinearLayout) view).setSelected(z);
            if (!z) {
                textView.setTextSize(2, 14.0f);
                textView.setTypeface(Typeface.create(textView.getTypeface(), 0));
                textView.setTextColor(Color.parseColor("#979797"));
                childAt.setVisibility(8);
                return;
            }
            textView.setTextSize(2, 15.0f);
            textView.setTypeface(Typeface.create(textView.getTypeface(), 1));
            textView.setTextColor(Color.parseColor(CssStyle.DEFAULT_TEXT_COLOR));
            childAt.setVisibility(0);
            int iX = X() + Y(textView.getText().toString(), textView.getTextSize());
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            kotlin.jvm.internal.i.d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.width = iX;
            childAt.setLayoutParams(layoutParams2);
        }
    }

    public final int X() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1333157882") ? ((Integer) iSurgeon.surgeon$dispatch("-1333157882", new Object[]{this, Float.valueOf(3.0f)})).intValue() : (int) TypedValue.applyDimension(1, 3.0f, ((RecyclerView.ViewHolder) this).itemView.getResources().getDisplayMetrics());
    }

    public final int Y(String str, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "833402056")) {
            return ((Integer) iSurgeon.surgeon$dispatch("833402056", new Object[]{this, str, Float.valueOf(f)})).intValue();
        }
        TextPaint textPaint = this.c;
        textPaint.setTextSize(f);
        return (int) textPaint.measureText(str);
    }

    public final void Z(final View view, final int i, final int i2, final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-114080681")) {
            iSurgeon.surgeon$dispatch("-114080681", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)});
            return;
        }
        this.e = i;
        W(view, true);
        view.setSelected(true);
        HorizontalScrollView horizontalScrollView = this.a;
        if (horizontalScrollView != null) {
            horizontalScrollView.post(new Runnable() { // from class: com.aliexpress.android.order.ui.n0
                @Override // java.lang.Runnable
                public final void run() {
                    StatusTabsHolder.U(this.a, view, i, i2, z);
                }
            });
        }
    }
}
