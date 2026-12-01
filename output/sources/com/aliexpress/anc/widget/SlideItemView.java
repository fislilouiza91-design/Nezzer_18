package com.aliexpress.anc.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kg0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ7\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/anc/widget/SlideItemView;", "Landroid/widget/HorizontalScrollView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "changed", a.PARA_FROM_PACKAGEINFO_LENGTH, "t", "r", "b", "Lkotlin/l;", "onLayout", "(ZIIII)V", "Landroid/view/MotionEvent;", "ev", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "slideLimit", "setSlideLimit", "(I)V", "reset", "()V", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SlideItemView extends HorizontalScrollView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16411c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideItemView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        a(context);
    }

    public final void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1373951078")) {
            iSurgeon.surgeon$dispatch("-1373951078", new Object[]{this, context});
            return;
        }
        setFillViewport(true);
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l12, int t7, int r6, int b12) {
        ViewGroup viewGroup;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2054541633")) {
            iSurgeon.surgeon$dispatch("-2054541633", new Object[]{this, Boolean.valueOf(changed), Integer.valueOf(l12), Integer.valueOf(t7), Integer.valueOf(r6), Integer.valueOf(b12)});
            return;
        }
        super.onLayout(changed, l12, t7, r6, b12);
        int childCount = getChildCount();
        if (childCount == 0) {
            return;
        }
        if (childCount <= 0) {
            viewGroup = null;
            break;
        }
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            View childAt = getChildAt(i12);
            if (childAt instanceof ViewGroup) {
                viewGroup = (ViewGroup) childAt;
                break;
            } else {
                if (i13 >= childCount) {
                    viewGroup = null;
                    break;
                }
                i12 = i13;
            }
        }
        if (viewGroup != null && viewGroup.getChildCount() >= 2) {
            View childAt2 = viewGroup.getChildAt(0);
            View childAt3 = viewGroup.getChildAt(1);
            int measuredWidth = getMeasuredWidth();
            int measuredWidth2 = childAt3.getMeasuredWidth();
            this.f16409a = measuredWidth2;
            if (this.f16410b == 0) {
                this.f16410b = measuredWidth2 / 2;
            }
            viewGroup.layout(viewGroup.getLeft(), viewGroup.getTop(), viewGroup.getLeft() + measuredWidth + this.f16409a, viewGroup.getBottom());
            childAt2.layout(childAt2.getLeft(), childAt2.getTop(), childAt2.getLeft() + measuredWidth, childAt2.getBottom());
            childAt3.layout(childAt2.getLeft() + measuredWidth, childAt2.getTop(), childAt2.getLeft() + measuredWidth + this.f16409a, childAt2.getBottom());
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent ev2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "653925117")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("653925117", new Object[]{this, ev2})).booleanValue();
        }
        i.f(ev2, "ev");
        int action = ev2.getAction();
        if (action != 1 && action != 3) {
            return super.onTouchEvent(ev2);
        }
        if (!this.f16411c) {
            if (getScrollX() <= this.f16410b) {
                smoothScrollTo(0, 0);
                return true;
            }
            this.f16411c = true;
            smoothScrollTo(this.f16409a, 0);
            return true;
        }
        int scrollX = getScrollX();
        int i12 = this.f16409a;
        if (scrollX >= i12 - this.f16410b) {
            smoothScrollTo(i12, 0);
            return true;
        }
        this.f16411c = false;
        smoothScrollTo(0, 0);
        return true;
    }

    public final void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1748071075")) {
            iSurgeon.surgeon$dispatch("-1748071075", new Object[]{this});
        } else {
            this.f16411c = false;
            smoothScrollTo(0, 0);
        }
    }

    public final void setSlideLimit(int slideLimit) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1261911811")) {
            iSurgeon.surgeon$dispatch("1261911811", new Object[]{this, Integer.valueOf(slideLimit)});
        } else {
            this.f16410b = slideLimit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        a(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        i.f(context, "context");
        a(context);
    }
}
