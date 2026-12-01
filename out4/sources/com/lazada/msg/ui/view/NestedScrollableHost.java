package com.lazada.msg.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/lazada/msg/ui/view/NestedScrollableHost;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "e", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "", HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "canScrollHorizontally", "(I)Z", "canScrollVertically", "Landroidx/viewpager2/widget/ViewPager2;", "getParentViewPager", "()Landroidx/viewpager2/widget/ViewPager2;", "parentViewPager", "Landroid/view/View;", "getChild", "()Landroid/view/View;", "child", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNestedScrollableHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NestedScrollableHost.kt\ncom/lazada/msg/ui/view/NestedScrollableHost\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,108:1\n51#2:109\n*S KotlinDebug\n*F\n+ 1 NestedScrollableHost.kt\ncom/lazada/msg/ui/view/NestedScrollableHost\n*L\n40#1:109\n*E\n"})
public final class NestedScrollableHost extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public float b;
    public float c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedScrollableHost(@NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private final View getChild() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2112516982")) {
            return (View) iSurgeon.surgeon$dispatch("2112516982", new Object[]{this});
        }
        if (getChildCount() != 0) {
            return getChildAt(0);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0024, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final androidx.viewpager2.widget.ViewPager2 getParentViewPager() {
        /*
            r4 = this;
            com.alibaba.surgeon.bridge.ISurgeon r0 = com.lazada.msg.ui.view.NestedScrollableHost.$surgeonFlag
            java.lang.String r1 = "-1707510141"
            boolean r2 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r0, r1)
            if (r2 == 0) goto L17
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r4
            java.lang.Object r0 = r0.surgeon$dispatch(r1, r2)
            androidx.viewpager2.widget.ViewPager2 r0 = (androidx.viewpager2.widget.ViewPager2) r0
            return r0
        L17:
            android.view.ViewParent r0 = r4.getParent()
            boolean r1 = r0 instanceof android.view.View
            r2 = 0
            if (r1 == 0) goto L23
            android.view.View r0 = (android.view.View) r0
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 == 0) goto L35
            boolean r1 = r0 instanceof androidx.viewpager2.widget.ViewPager2
            if (r1 != 0) goto L35
            android.view.ViewParent r0 = r0.getParent()
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L23
            android.view.View r0 = (android.view.View) r0
            goto L24
        L35:
            boolean r1 = r0 instanceof androidx.viewpager2.widget.ViewPager2
            if (r1 == 0) goto L3c
            androidx.viewpager2.widget.ViewPager2 r0 = (androidx.viewpager2.widget.ViewPager2) r0
            return r0
        L3c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lazada.msg.ui.view.NestedScrollableHost.getParentViewPager():androidx.viewpager2.widget.ViewPager2");
    }

    public final boolean a(float f, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-323431742")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-323431742", new Object[]{this, Integer.valueOf(i), Float.valueOf(f)})).booleanValue();
        }
        int i2 = -((int) Math.signum(f));
        if (i == 0) {
            View child = getChild();
            if (child != null) {
                return child.canScrollHorizontally(i2);
            }
            return false;
        }
        if (i != 1) {
            throw new IllegalArgumentException();
        }
        View child2 = getChild();
        if (child2 != null) {
            return child2.canScrollVertically(i2);
        }
        return false;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int direction) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "245617765")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("245617765", new Object[]{this, Integer.valueOf(direction)})).booleanValue();
        }
        View child = getChild();
        if (child != null) {
            return child.canScrollHorizontally(direction);
        }
        return false;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int direction) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "305201847")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("305201847", new Object[]{this, Integer.valueOf(direction)})).booleanValue();
        }
        View child = getChild();
        if (child != null) {
            return child.canScrollVertically(direction);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent e) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "888284139")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("888284139", new Object[]{this, e})).booleanValue();
        }
        kotlin.jvm.internal.i.f(e, "e");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1201948496")) {
            iSurgeon2.surgeon$dispatch("-1201948496", new Object[]{this, e});
        } else {
            ViewPager2 parentViewPager = getParentViewPager();
            if (parentViewPager != null) {
                int orientation = parentViewPager.getOrientation();
                if (a(-1.0f, orientation) || a(1.0f, orientation)) {
                    if (e.getAction() == 0) {
                        this.b = e.getX();
                        this.c = e.getY();
                        getParent().requestDisallowInterceptTouchEvent(true);
                    } else if (e.getAction() == 2) {
                        float x = e.getX() - this.b;
                        float y = e.getY() - this.c;
                        boolean z = orientation == 0;
                        float fAbs = Math.abs(x) * (z ? 0.5f : 1.0f);
                        float fAbs2 = Math.abs(y) * (z ? 1.0f : 0.5f);
                        float f = this.a;
                        if (fAbs > f || fAbs2 > f) {
                            if (z == (fAbs2 > fAbs)) {
                                getParent().requestDisallowInterceptTouchEvent(false);
                            } else {
                                if (!z) {
                                    x = y;
                                }
                                if (a(x, orientation)) {
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                } else {
                                    getParent().requestDisallowInterceptTouchEvent(false);
                                }
                            }
                        }
                    }
                }
            }
        }
        return super.onInterceptTouchEvent(e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedScrollableHost(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }
}
