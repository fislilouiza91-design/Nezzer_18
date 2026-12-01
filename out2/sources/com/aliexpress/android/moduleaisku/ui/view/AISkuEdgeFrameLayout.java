package com.aliexpress.android.moduleaisku.ui.view;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import dh0.c0;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0014J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/AISkuEdgeFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "left", "top", "right", "bottom", "Lkotlin/l;", "setPosition", "(IIII)V", "moveTopMargin", "moveBottomMargin", "setMoveTopAndBottomMargin", "(II)V", "topEdgeMargin", "bottomEdgeMargin", "setTopAndBottomEdgeMargin", "leftAndRightEdgeMargin", "setLeftAndRightEdgeMargin", "(I)V", InitSecurityBridge.BLANK_STRING, "changed", "onLayout", "(ZIIII)V", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuEdgeFrameLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public final int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AISkuEdgeFrameLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1500265440")) {
            iSurgeon.surgeon$dispatch("-1500265440", new Object[]{this, Boolean.valueOf(changed), Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(right), Integer.valueOf(bottom)});
            return;
        }
        if (this.f) {
            super.onLayout(changed, left, top, right, bottom);
            return;
        }
        int i = this.o;
        if (i == -1 || (top == i && left == this.m && right == this.n && bottom == this.p)) {
            super.onLayout(changed, left, top, right, bottom);
        } else {
            layout(this.m, i, this.n, this.p);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
    /* JADX WARN: Code duplicated, block: B:52:0x0163  */
    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        int width;
        int width2;
        int i;
        int height;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1120576700")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1120576700", new Object[]{this, event})).booleanValue();
        }
        kotlin.jvm.internal.i.f(event, "event");
        int action = event.getAction();
        if (action != 0) {
            int i2 = this.e;
            int i3 = this.d;
            int i4 = this.c;
            if (action == 1) {
                if ((getRight() + getLeft()) / 2 <= i4 / 2) {
                    width2 = this.j;
                    width = getWidth() + width2;
                } else {
                    width = i4 - this.j;
                    width2 = width - getWidth();
                }
                int top = getTop();
                int top2 = this.k;
                if (top <= top2) {
                    height = getHeight();
                } else {
                    int bottom = getBottom();
                    i = ((i3 - i2) - this.i) - this.l;
                    if (bottom >= i) {
                        top2 = i - getHeight();
                    } else {
                        top2 = getTop();
                        height = getHeight();
                    }
                    if (getLeft() == width2 || getTop() != top2 || getRight() != width || getBottom() != i) {
                        this.m = width2;
                        this.n = width;
                        this.o = top2;
                        this.p = i;
                        ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofInt("left", getLeft(), width2), PropertyValuesHolder.ofInt("top", getTop(), top2), PropertyValuesHolder.ofInt("right", getRight(), width), PropertyValuesHolder.ofInt("bottom", getBottom(), i)).setDuration(300L).start();
                    }
                    if (this.f) {
                        this.f = false;
                        return true;
                    }
                }
                i = height + top2;
                if (getLeft() == width2) {
                    this.m = width2;
                    this.n = width;
                    this.o = top2;
                    this.p = i;
                    ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofInt("left", getLeft(), width2), PropertyValuesHolder.ofInt("top", getTop(), top2), PropertyValuesHolder.ofInt("right", getRight(), width), PropertyValuesHolder.ofInt("bottom", getBottom(), i)).setDuration(300L).start();
                } else {
                    this.m = width2;
                    this.n = width;
                    this.o = top2;
                    this.p = i;
                    ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofInt("left", getLeft(), width2), PropertyValuesHolder.ofInt("top", getTop(), top2), PropertyValuesHolder.ofInt("right", getRight(), width), PropertyValuesHolder.ofInt("bottom", getBottom(), i)).setDuration(300L).start();
                }
                if (this.f) {
                    this.f = false;
                    return true;
                }
            } else if (action == 2) {
                int rawX = ((int) event.getRawX()) - this.a;
                int rawY = ((int) event.getRawY()) - this.b;
                if (rawX > 2 || rawY > 2) {
                    this.f = true;
                }
                int left = getLeft() + rawX;
                int top3 = getTop() + rawY;
                int right = getRight() + rawX;
                int bottom2 = getBottom() + rawY;
                int i5 = this.g;
                if (left < i5) {
                    right = getWidth() + i5;
                    left = i5;
                }
                int i6 = i4 - i5;
                if (right > i6) {
                    left = i6 - getWidth();
                    right = i6;
                }
                int i7 = this.h;
                if (top3 < i7) {
                    bottom2 = getHeight() + i7;
                    top3 = i7;
                }
                int i8 = (i3 - i2) - this.i;
                if (bottom2 > i8) {
                    top3 = i8 - getHeight();
                    bottom2 = i8;
                }
                layout(left, top3, right, bottom2);
                this.a = (int) event.getRawX();
                this.b = (int) event.getRawY();
            }
        } else {
            this.a = (int) event.getRawX();
            this.b = (int) event.getRawY();
        }
        return super.onTouchEvent(event);
    }

    public final void setLeftAndRightEdgeMargin(int leftAndRightEdgeMargin) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-250361265")) {
            iSurgeon.surgeon$dispatch("-250361265", new Object[]{this, Integer.valueOf(leftAndRightEdgeMargin)});
        } else {
            this.j = leftAndRightEdgeMargin;
        }
    }

    public final void setMoveTopAndBottomMargin(int moveTopMargin, int moveBottomMargin) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-568686721")) {
            iSurgeon.surgeon$dispatch("-568686721", new Object[]{this, Integer.valueOf(moveTopMargin), Integer.valueOf(moveBottomMargin)});
        } else {
            this.h = moveTopMargin;
            this.i = moveBottomMargin;
        }
    }

    public final void setPosition(int left, int top, int right, int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1049093726")) {
            iSurgeon.surgeon$dispatch("-1049093726", new Object[]{this, Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(right), Integer.valueOf(bottom)});
            return;
        }
        this.m = left;
        this.o = top;
        this.n = right;
        this.p = bottom;
    }

    public final void setTopAndBottomEdgeMargin(int topEdgeMargin, int bottomEdgeMargin) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "971327251")) {
            iSurgeon.surgeon$dispatch("971327251", new Object[]{this, Integer.valueOf(topEdgeMargin), Integer.valueOf(bottomEdgeMargin)});
        } else {
            this.k = topEdgeMargin;
            this.l = bottomEdgeMargin;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AISkuEdgeFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ AISkuEdgeFrameLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AISkuEdgeFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.g = com.aliexpress.service.utils.a.a(context, -20.0f);
        this.h = com.aliexpress.service.utils.a.a(context, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        this.i = com.aliexpress.service.utils.a.a(context, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        this.j = com.aliexpress.service.utils.a.a(context, 16.0f);
        this.k = com.aliexpress.service.utils.a.a(context, 40.0f);
        this.l = com.aliexpress.service.utils.a.a(context, 100.0f);
        this.m = -1;
        this.n = -1;
        this.o = -1;
        this.p = -1;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.c = displayMetrics.widthPixels;
        this.d = displayMetrics.heightPixels;
        this.e = c0.g(context);
    }
}
