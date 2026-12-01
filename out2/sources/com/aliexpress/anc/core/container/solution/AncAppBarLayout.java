package com.aliexpress.anc.core.container.solution;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.core.container.ANCAppbarHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ot.a;
import ot.b;
import ot.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002:\u0004/012B%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u0012J9\u0010\u001f\u001a\u00020\u00102\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u001b¢\u0006\u0004\b\"\u0010#J\u0013\u0010%\u001a\u0006\u0012\u0002\b\u00030$H\u0016¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0010¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0007¢\u0006\u0004\b+\u0010*J\r\u0010,\u001a\u00020\u0007¢\u0006\u0004\b,\u0010*J\r\u0010-\u001a\u00020\u000e¢\u0006\u0004\b-\u0010.¨\u00063"}, d2 = {"Lcom/aliexpress/anc/core/container/solution/AncAppBarLayout;", "Landroid/widget/LinearLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/aliexpress/anc/core/container/ANCAppbarHelper;", "getAdapterHelper", "()Lcom/aliexpress/anc/core/container/ANCAppbarHelper;", InitSecurityBridge.BLANK_STRING, "enable", "Lkotlin/l;", "setDiffEnable", "(Z)V", "Lcom/aliexpress/anc/core/container/ANCContainerView$b;", "listener", "addOffsetListener", "(Lcom/aliexpress/anc/core/container/ANCContainerView$b;)V", "removeOffsetListener", "always", "setIsEnterAlways", InitSecurityBridge.BLANK_STRING, "Ldt/a;", "sticky", "slide", "collapsible", "setData", "(Ljava/util/List;Ljava/util/List;Ldt/a;)V", AHEWrapperView.DATA, "notifyItemDataSetChanged", "(Ldt/a;)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "getBehavior", "()Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "setExpand", "()V", "getTotalScrollRange", "()I", "getDownNestedPreScrollRange", "getUpNestedPreScrollRange", "hasScrollableChildren", "()Z", "AncAppBarBehavior", "OffsetStickyLayout", "ScrollingViewBehavior", "SlideFrameLayout", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AncAppBarLayout extends LinearLayout implements CoordinatorLayout.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SlideFrameLayout a;

    @NotNull
    public final OffsetStickyLayout b;

    @Nullable
    public a c;

    @NotNull
    public final ANCAppbarHelper d;

    @Nullable
    public ArrayList e;

    @Nullable
    public ArrayList f;

    @Nullable
    public dt.a g;

    @Nullable
    public ArrayList h;
    public boolean i;
    public int j;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/anc/core/container/solution/AncAppBarLayout$AncAppBarBehavior;", "Lcom/aliexpress/anc/core/container/solution/ViewOffsetBehavior;", "Lcom/aliexpress/anc/core/container/solution/AncAppBarLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "()V", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class AncAppBarBehavior extends ViewOffsetBehavior<AncAppBarLayout> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AncAppBarBehavior(@Nullable Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public final int B(@Nullable CoordinatorLayout coordinatorLayout, @Nullable AncAppBarLayout ancAppBarLayout, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "835294936")) {
                return ((Integer) iSurgeon.surgeon$dispatch("835294936", new Object[]{this, coordinatorLayout, ancAppBarLayout, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
            }
            AncAppBarLayout.access$dispatchOffsetChange(ancAppBarLayout, i2);
            A(y() - i2);
            return i2;
        }

        public final void m(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
            int iMin = 0;
            AncAppBarLayout ancAppBarLayout = (AncAppBarLayout) view;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "564077667")) {
                iSurgeon.surgeon$dispatch("564077667", new Object[]{this, coordinatorLayout, ancAppBarLayout, view2, Integer.valueOf(i), Integer.valueOf(i2), iArr, Integer.valueOf(i3)});
                return;
            }
            i.f(view2, "target");
            i.f(iArr, "consumed");
            if (i2 != 0) {
                if (i2 >= 0) {
                    iMin = Math.min(ancAppBarLayout.getUpNestedPreScrollRange(), i2);
                } else if (ancAppBarLayout.i) {
                    iMin = Math.max(-ancAppBarLayout.getDownNestedPreScrollRange(), i2);
                }
                iArr[1] = B(coordinatorLayout, ancAppBarLayout, i2, iMin);
            }
        }

        public final void p(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            AncAppBarLayout ancAppBarLayout = (AncAppBarLayout) view;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1673905882")) {
                iSurgeon.surgeon$dispatch("1673905882", new Object[]{this, coordinatorLayout, ancAppBarLayout, view2, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), iArr});
                return;
            }
            i.f(view2, "target");
            i.f(iArr, "consumed");
            if (ancAppBarLayout.i || i4 == 0 || i4 >= 0) {
                return;
            }
            iArr[1] = B(coordinatorLayout, ancAppBarLayout, i4, Math.max(-ancAppBarLayout.getDownNestedPreScrollRange(), i4));
        }

        public final boolean u(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            boolean zBooleanValue;
            AncAppBarLayout ancAppBarLayout = (AncAppBarLayout) view;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "899249233")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("899249233", new Object[]{this, coordinatorLayout, ancAppBarLayout, view2, view3, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
            }
            i.f(view2, "directTargetChild");
            i.f(view3, "target");
            if ((i & 2) != 0) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1053597100")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1053597100", new Object[]{this, coordinatorLayout, ancAppBarLayout, view2})).booleanValue();
                } else {
                    zBooleanValue = ancAppBarLayout.hasScrollableChildren() && coordinatorLayout.getHeight() - view2.getHeight() <= ancAppBarLayout.getHeight();
                }
                if (zBooleanValue) {
                    return true;
                }
            }
            return false;
        }

        public final void w(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
            AncAppBarLayout ancAppBarLayout = (AncAppBarLayout) view;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1702649042")) {
                iSurgeon.surgeon$dispatch("-1702649042", new Object[]{this, coordinatorLayout, ancAppBarLayout, view2, Integer.valueOf(i)});
            } else {
                i.f(view2, "target");
                super.w(coordinatorLayout, ancAppBarLayout, view2, i);
            }
        }

        public AncAppBarBehavior() {
            this(null, null);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/anc/core/container/solution/AncAppBarLayout$ScrollingViewBehavior;", "Lcom/aliexpress/anc/core/container/solution/ViewOffsetBehavior;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class ScrollingViewBehavior extends ViewOffsetBehavior<View> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Rect c;

        @NotNull
        public final Rect d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScrollingViewBehavior(@NotNull Context context, @NotNull AttributeSet attributeSet) {
            super(context, attributeSet);
            i.f(context, "context");
            i.f(attributeSet, "attributeSet");
            this.c = new Rect();
            this.d = new Rect();
        }

        public final View B(List<? extends View> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1870838737")) {
                return (View) iSurgeon.surgeon$dispatch("1870838737", new Object[]{this, list});
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = list.get(i);
                if (view instanceof AncAppBarLayout) {
                    return view;
                }
            }
            return null;
        }

        public final boolean b(@NotNull CoordinatorLayout coordinatorLayout, @NotNull View view, @NotNull View view2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1648951735")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1648951735", new Object[]{this, coordinatorLayout, view, view2})).booleanValue();
            }
            i.f(coordinatorLayout, "parent");
            i.f(view, "child");
            return view2 instanceof AncAppBarLayout;
        }

        public final boolean d(@NotNull CoordinatorLayout coordinatorLayout, @NotNull View view, @NotNull View view2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "28845248")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("28845248", new Object[]{this, coordinatorLayout, view, view2})).booleanValue();
            }
            i.f(view2, "dependency");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "736774544")) {
                iSurgeon2.surgeon$dispatch("736774544", new Object[]{this, view, view2});
            } else {
                CoordinatorLayout.d layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                }
                if (layoutParams.a instanceof AncAppBarBehavior) {
                    ViewCompat.j(view2.getBottom() - view.getTop(), view);
                }
            }
            return false;
        }

        public final boolean i(@NotNull CoordinatorLayout coordinatorLayout, @NotNull View view, int i, int i2, int i3) {
            int totalScrollRange;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1203062836")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1203062836", new Object[]{this, coordinatorLayout, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), 0})).booleanValue();
            }
            int i4 = view.getLayoutParams().height;
            if (i4 == -2 || i4 == -1) {
                List<? extends View> dependencies = coordinatorLayout.getDependencies(view);
                i.e(dependencies, "parent.getDependencies(child)");
                View viewB = B(dependencies);
                if (viewB != null) {
                    int size = View.MeasureSpec.getSize(i3);
                    if (size <= 0) {
                        size = coordinatorLayout.getHeight();
                    }
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1352414987")) {
                        totalScrollRange = ((Integer) iSurgeon2.surgeon$dispatch("-1352414987", new Object[]{this, viewB})).intValue();
                    } else {
                        totalScrollRange = viewB instanceof AncAppBarLayout ? ((AncAppBarLayout) viewB).getTotalScrollRange() : viewB.getMeasuredHeight();
                    }
                    coordinatorLayout.onMeasureChild(view, i, i2, View.MeasureSpec.makeMeasureSpec((size + totalScrollRange) - viewB.getMeasuredHeight(), i4 == -1 ? 1073741824 : Integer.MIN_VALUE), 0);
                    return true;
                }
            }
            return false;
        }

        @Override // com.aliexpress.anc.core.container.solution.ViewOffsetBehavior
        public final void z(@NotNull CoordinatorLayout coordinatorLayout, @NotNull View view, int i) {
            int i2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-270723078")) {
                iSurgeon.surgeon$dispatch("-270723078", new Object[]{this, coordinatorLayout, view, Integer.valueOf(i)});
                return;
            }
            List<? extends View> dependencies = coordinatorLayout.getDependencies(view);
            i.e(dependencies, "parent.getDependencies(child)");
            View viewB = B(dependencies);
            if (viewB == null) {
                super.z(coordinatorLayout, view, i);
                return;
            }
            CoordinatorLayout.d layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            }
            CoordinatorLayout.d dVar = layoutParams;
            int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
            int bottom = viewB.getBottom() + ((ViewGroup.MarginLayoutParams) dVar).topMargin;
            int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
            int bottom2 = ((viewB.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin;
            Rect rect = this.d;
            rect.set(paddingLeft, bottom, width, bottom2);
            int iIntValue = dVar.c;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon2, "699666606")) {
                if (iIntValue == 0) {
                    i2 = 8388659;
                }
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                Rect rect2 = this.c;
                o.b(i2, measuredWidth, measuredHeight, rect, rect2, i);
                view.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
            }
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("699666606", new Object[]{this, Integer.valueOf(iIntValue)})).intValue();
            i2 = iIntValue;
            int measuredWidth2 = view.getMeasuredWidth();
            int measuredHeight2 = view.getMeasuredHeight();
            Rect rect3 = this.c;
            o.b(i2, measuredWidth2, measuredHeight2, rect, rect3, i);
            view.layout(rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AncAppBarLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public static final void access$dispatchOffsetChange(AncAppBarLayout ancAppBarLayout, int i) {
        boolean zBooleanValue = true;
        int iMax = 0;
        ancAppBarLayout.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1342871922")) {
            iSurgeon.surgeon$dispatch("-1342871922", new Object[]{ancAppBarLayout, Integer.valueOf(i)});
            return;
        }
        ancAppBarLayout.b.setTopAndBottomOffset(i);
        SlideFrameLayout slideFrameLayout = ancAppBarLayout.a;
        if (i > 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "15228489")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("15228489", new Object[]{ancAppBarLayout})).booleanValue();
            } else if (ancAppBarLayout.a(slideFrameLayout.getView()) > 0) {
                zBooleanValue = false;
            }
            if (!zBooleanValue) {
                iMax = Math.min(ancAppBarLayout.a(slideFrameLayout.getView()), i);
                slideFrameLayout.onOffsetChange(iMax);
            }
            if (i != iMax) {
                int i2 = i - iMax;
                a aVar = ancAppBarLayout.c;
                if (aVar != null) {
                    aVar.onOffsetChange(i2);
                }
            }
        } else if (i < 0) {
            a aVar2 = ancAppBarLayout.c;
            if (aVar2 != null) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "101704805")) {
                    zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("101704805", new Object[]{ancAppBarLayout})).booleanValue();
                } else {
                    a aVar3 = ancAppBarLayout.c;
                    if (aVar3 != null && ancAppBarLayout.a(aVar3.getView()) < aVar3.getMaxHeight()) {
                        zBooleanValue = false;
                    }
                }
                if (!zBooleanValue && (iMax = Math.max(ancAppBarLayout.a(aVar2.getView()) - aVar2.getView().getHeight(), i)) < 0) {
                    aVar2.onOffsetChange(iMax);
                }
            }
            if (i != iMax) {
                slideFrameLayout.onOffsetChange(i - iMax);
            }
        }
        if (i != 0) {
            ancAppBarLayout.j += i;
            ArrayList arrayList = ancAppBarLayout.h;
            if (arrayList == null) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ANCContainerView.b) it.next()).p(ancAppBarLayout, 0, i, 0, ancAppBarLayout.j, -1);
            }
        }
    }

    public static /* synthetic */ void setData$default(AncAppBarLayout ancAppBarLayout, List list, List list2, dt.a aVar, int i, Object obj) {
        if ((i & 4) != 0) {
            aVar = null;
        }
        ancAppBarLayout.setData(list, list2, aVar);
    }

    public final int a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-155515779")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-155515779", new Object[]{this, view})).intValue();
        }
        Rect rect = new Rect();
        CoordinatorLayout parent = getParent();
        CoordinatorLayout coordinatorLayout = parent instanceof CoordinatorLayout ? parent : null;
        if (coordinatorLayout == null) {
            return 0;
        }
        coordinatorLayout.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        view.getGlobalVisibleRect(rect2);
        return ((rect2.height() - rect.top) - this.b.getHeight()) + rect2.top;
    }

    public final void addOffsetListener(@NotNull ANCContainerView.b listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-197135284")) {
            iSurgeon.surgeon$dispatch("-197135284", new Object[]{this, listener});
            return;
        }
        i.f(listener, "listener");
        ArrayList arrayList = this.h;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.h = arrayList;
        }
        arrayList.add(listener);
    }

    @NotNull
    public final ANCAppbarHelper getAdapterHelper() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1426851076") ? (ANCAppbarHelper) iSurgeon.surgeon$dispatch("-1426851076", new Object[]{this}) : this.d;
    }

    @NotNull
    public CoordinatorLayout.Behavior<?> getBehavior() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1758698345") ? (CoordinatorLayout.Behavior) iSurgeon.surgeon$dispatch("1758698345", new Object[]{this}) : new AncAppBarBehavior();
    }

    public final int getDownNestedPreScrollRange() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-630951697") ? ((Integer) iSurgeon.surgeon$dispatch("-630951697", new Object[]{this})).intValue() : Math.min(getHeight() - getBottom(), getTotalScrollRange());
    }

    public final int getTotalScrollRange() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-648167415")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-648167415", new Object[]{this})).intValue();
        }
        int height = this.a.getView().getHeight();
        a aVar = this.c;
        return aVar == null ? height : (aVar.getMaxHeight() - aVar.getMinHeight()) + height;
    }

    public final int getUpNestedPreScrollRange() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-846895594")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-846895594", new Object[]{this})).intValue();
        }
        a aVar = this.c;
        OffsetStickyLayout offsetStickyLayout = this.b;
        return aVar == null ? getBottom() - offsetStickyLayout.getHeight() : (getBottom() - offsetStickyLayout.getHeight()) - aVar.getMinHeight();
    }

    public final boolean hasScrollableChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "694653340")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("694653340", new Object[]{this})).booleanValue();
        }
        return getTotalScrollRange() != 0;
    }

    public final void notifyItemDataSetChanged(@NotNull dt.a data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "914991768")) {
            iSurgeon.surgeon$dispatch("914991768", new Object[]{this, data});
        } else {
            i.f(data, AHEWrapperView.DATA);
            this.d.f(data);
        }
    }

    public final void removeOffsetListener(@NotNull ANCContainerView.b listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-421763435")) {
            iSurgeon.surgeon$dispatch("-421763435", new Object[]{this, listener});
            return;
        }
        i.f(listener, "listener");
        ArrayList arrayList = this.h;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(listener);
    }

    public final void setData(@Nullable List<? extends dt.a> sticky, @Nullable List<? extends dt.a> slide, @Nullable dt.a collapsible) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-268422260")) {
            iSurgeon.surgeon$dispatch("-268422260", new Object[]{this, sticky, slide, collapsible});
            return;
        }
        ArrayList arrayList3 = this.f;
        OffsetStickyLayout offsetStickyLayout = this.b;
        ANCAppbarHelper aNCAppbarHelper = this.d;
        List listI = aNCAppbarHelper.i(sticky, arrayList3, offsetStickyLayout);
        a aVar = null;
        if (listI == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            int i2 = 0;
            for (Object obj : listI) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    r.l();
                    throw null;
                }
                dt.a aVar2 = (((AbstractANCViewHolder) obj) == null || sticky == null) ? null : (dt.a) y.J(i2, sticky);
                if (aVar2 != null) {
                    arrayList.add(aVar2);
                }
                i2 = i3;
            }
        }
        this.f = arrayList;
        List listI2 = aNCAppbarHelper.i(slide, this.e, (ViewGroup) this.a.getView());
        if (listI2 == null) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList();
            for (Object obj2 : listI2) {
                int i4 = i + 1;
                if (i < 0) {
                    r.l();
                    throw null;
                }
                dt.a aVar3 = (((AbstractANCViewHolder) obj2) == null || slide == null) ? null : (dt.a) y.J(i, slide);
                if (aVar3 != null) {
                    arrayList2.add(aVar3);
                }
                i = i4;
            }
        }
        this.e = arrayList2;
        Object objJ = aNCAppbarHelper.j(collapsible, this.g, this, 2);
        if (objJ != null) {
            if (!(objJ instanceof a)) {
                throw new RuntimeException("the holder created from " + collapsible + ' ' + objJ + " is not ICollapsible");
            }
            this.g = collapsible;
            aVar = (a) objJ;
        }
        this.c = aVar;
    }

    public final void setDiffEnable(boolean enable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180654886")) {
            iSurgeon.surgeon$dispatch("180654886", new Object[]{this, Boolean.valueOf(enable)});
        } else {
            this.d.k(enable);
        }
    }

    public final void setExpand() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1200375812")) {
            iSurgeon.surgeon$dispatch("-1200375812", new Object[]{this});
            return;
        }
        CoordinatorLayout.d layoutParams = getLayoutParams();
        CoordinatorLayout.d dVar = layoutParams instanceof CoordinatorLayout.d ? layoutParams : null;
        CoordinatorLayout.Behavior behavior = dVar == null ? null : dVar.a;
        AncAppBarBehavior ancAppBarBehavior = behavior instanceof AncAppBarBehavior ? (AncAppBarBehavior) behavior : null;
        if (ancAppBarBehavior == null) {
            return;
        }
        ancAppBarBehavior.B(null, this, 0, -(getHeight() - getBottom()));
    }

    public final void setIsEnterAlways(boolean always) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651093853")) {
            iSurgeon.surgeon$dispatch("651093853", new Object[]{this, Boolean.valueOf(always)});
        } else {
            this.i = always;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/anc/core/container/solution/AncAppBarLayout$SlideFrameLayout;", "Landroid/widget/LinearLayout;", "Lot/b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", InitSecurityBridge.BLANK_STRING, "offset", "Lkotlin/l;", "onOffsetChange", "(I)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class SlideFrameLayout extends LinearLayout implements b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public SlideFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            i.f(context, "context");
            setOrientation(1);
        }

        @Override // ot.b
        @NotNull
        public View getView() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "19721349") ? (View) iSurgeon.surgeon$dispatch("19721349", new Object[]{this}) : this;
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-895375489")) {
                iSurgeon.surgeon$dispatch("-895375489", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
                return;
            }
            try {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } catch (Throwable th) {
                th.toString();
            }
        }

        @Override // ot.b
        public void onOffsetChange(int offset) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1810338393")) {
                iSurgeon.surgeon$dispatch("1810338393", new Object[]{this, Integer.valueOf(offset)});
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public SlideFrameLayout(@NotNull Context context) {
            this(context, null);
            i.f(context, "context");
        }
    }

    public /* synthetic */ AncAppBarLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/aliexpress/anc/core/container/solution/AncAppBarLayout$OffsetStickyLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", InitSecurityBridge.BLANK_STRING, "offset", "Lkotlin/l;", "setTopAndBottomOffset", "(I)V", InitSecurityBridge.BLANK_STRING, "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class OffsetStickyLayout extends LinearLayout {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public OffsetStickyLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            i.f(context, "context");
            this.a = new c(this);
            setOrientation(1);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean changed, int l, int t, int r, int b) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1753677713")) {
                iSurgeon.surgeon$dispatch("1753677713", new Object[]{this, Boolean.valueOf(changed), Integer.valueOf(l), Integer.valueOf(t), Integer.valueOf(r), Integer.valueOf(b)});
                return;
            }
            super.onLayout(changed, l, t, r, b);
            c cVar = this.a;
            cVar.c();
            cVar.a();
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-121186017")) {
                iSurgeon.surgeon$dispatch("-121186017", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
                return;
            }
            try {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } catch (Throwable th) {
                th.toString();
            }
        }

        public final void setTopAndBottomOffset(int offset) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1544991719")) {
                iSurgeon.surgeon$dispatch("1544991719", new Object[]{this, Integer.valueOf(offset)});
            } else {
                c cVar = this.a;
                cVar.d(cVar.b() + offset);
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public OffsetStickyLayout(@NotNull Context context) {
            this(context, null);
            i.f(context, "context");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AncAppBarLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        SlideFrameLayout slideFrameLayout = new SlideFrameLayout(context);
        this.a = slideFrameLayout;
        OffsetStickyLayout offsetStickyLayout = new OffsetStickyLayout(context);
        this.b = offsetStickyLayout;
        new Rect();
        this.d = new ANCAppbarHelper();
        this.i = true;
        setOrientation(1);
        addView(offsetStickyLayout, new LinearLayout.LayoutParams(-1, -2));
        offsetStickyLayout.setTranslationZ(10.0f);
        addView(slideFrameLayout.getView(), new LinearLayout.LayoutParams(-1, -2));
    }
}
