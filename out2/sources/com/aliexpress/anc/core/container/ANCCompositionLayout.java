package com.aliexpress.anc.core.container;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/anc/core/container/ANCCompositionLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", InitSecurityBridge.BLANK_STRING, "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "changed", "left", "top", "right", "bottom", "Lkotlin/l;", "onLayout", "(ZIIII)V", "isFloat", "setTopFloat", "(Z)V", "setBottomFloat", "onAttachedToWindow", "()V", "requestLayout", "Companion", "a", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ANCCompositionLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG_BOTTOM_CONTAINER = "bottom_container";

    @NotNull
    public static final String TAG_HEAD_CONTAINER = "header_container";
    public boolean a;
    public boolean b;

    @Nullable
    public Thread c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ANCCompositionLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1883842755")) {
            iSurgeon.surgeon$dispatch("1883842755", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            this.c = Thread.currentThread();
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0157  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        View childAt;
        View childAt2;
        View childAt3;
        View childAt4;
        int iIntValue;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = false;
        boolean z2 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-338747764")) {
            iSurgeon.surgeon$dispatch("-338747764", new Object[]{this, Boolean.valueOf(changed), Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(right), Integer.valueOf(bottom)});
            return;
        }
        int childCount = getChildCount();
        int i5 = bottom - top;
        if (childCount > 0) {
            int i6 = 0;
            childAt = null;
            childAt2 = null;
            childAt3 = null;
            childAt4 = null;
            while (true) {
                int i7 = i6 + 1;
                View childAt5 = getChildAt(i6);
                Object tag = childAt5.getTag();
                if (kotlin.jvm.internal.i.a(tag instanceof String ? (String) tag : null, TAG_HEAD_CONTAINER)) {
                    childAt = getChildAt(i6);
                }
                Object tag2 = childAt5.getTag();
                if (kotlin.jvm.internal.i.a(tag2 instanceof String ? (String) tag2 : null, TAG_BOTTOM_CONTAINER)) {
                    childAt2 = getChildAt(i6);
                }
                Object tag3 = childAt5.getTag();
                String str = tag3 instanceof String ? (String) tag3 : null;
                if (str != null && t.t(str, "TopStickyContainer", z) == z2) {
                    childAt3 = getChildAt(i6);
                } else if (childAt5 instanceof RecyclerView) {
                    childAt4 = getChildAt(i6);
                } else if (childAt5.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = childAt5.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    }
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    int measuredWidth = childAt5.getMeasuredWidth();
                    int measuredHeight = childAt5.getMeasuredHeight();
                    int i8 = layoutParams2.gravity;
                    if (i8 == -1) {
                        i8 = 8388659;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i8, getLayoutDirection());
                    int i9 = i8 & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED;
                    int i11 = absoluteGravity & 7;
                    if (i11 == 1) {
                        i = (((((right - left) - measuredWidth) / 2) + left) + layoutParams2.leftMargin) - layoutParams2.rightMargin;
                    } else if (i11 != 3) {
                        i = i11 != 5 ? layoutParams2.leftMargin + left : (right - measuredWidth) - layoutParams2.rightMargin;
                    } else {
                        i = left + layoutParams2.leftMargin;
                    }
                    if (i9 == 16) {
                        i2 = (((i5 - top) - measuredHeight) / 2) + top + layoutParams2.topMargin;
                        i3 = layoutParams2.bottomMargin;
                    } else if (i9 == 48 || i9 != 80) {
                        int i12 = layoutParams2.topMargin;
                        i4 = top + i12;
                        childAt5.layout(i, i4, i + measuredWidth, measuredHeight + i4);
                    } else {
                        i2 = i5 - measuredHeight;
                        i3 = layoutParams2.bottomMargin;
                    }
                    i4 = i2 - i3;
                    childAt5.layout(i, i4, i + measuredWidth, measuredHeight + i4);
                }
                if (i7 >= childCount) {
                    break;
                }
                i6 = i7;
                z = false;
                z2 = true;
            }
        } else {
            childAt = null;
            childAt2 = null;
            childAt3 = null;
            childAt4 = null;
        }
        int bottom2 = (this.a || childAt == null) ? 0 : childAt.getBottom();
        if (this.b) {
            iIntValue = getHeight();
        } else {
            Integer numValueOf = childAt2 == null ? null : Integer.valueOf(childAt2.getTop());
            if (numValueOf == null) {
                iIntValue = getHeight();
            } else {
                iIntValue = numValueOf.intValue();
            }
        }
        if (childAt4 != null) {
            childAt4.layout(left, bottom2, right, iIntValue);
        }
        int bottom3 = childAt == null ? 0 : childAt.getBottom();
        if (childAt3 == null) {
            return;
        }
        childAt3.layout(left, bottom3, right, childAt3.getMeasuredHeight() + bottom3);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "371926176")) {
            iSurgeon.surgeon$dispatch("371926176", new Object[]{this});
            return;
        }
        super.requestLayout();
        Thread thread = this.c;
        if (thread == null || kotlin.jvm.internal.i.a(thread, Thread.currentThread())) {
            return;
        }
        System.out.println((Object) "AncStability, error, call requestLayout on other thread!");
    }

    public final void setBottomFloat(boolean isFloat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "796913938")) {
            iSurgeon.surgeon$dispatch("796913938", new Object[]{this, Boolean.valueOf(isFloat)});
        } else if (this.b != isFloat) {
            this.b = isFloat;
            requestLayout();
        }
    }

    public final void setTopFloat(boolean isFloat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1135957212")) {
            iSurgeon.surgeon$dispatch("-1135957212", new Object[]{this, Boolean.valueOf(isFloat)});
        } else if (this.a != isFloat) {
            this.a = isFloat;
            requestLayout();
        }
    }

    public /* synthetic */ ANCCompositionLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ANCCompositionLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
    }
}
