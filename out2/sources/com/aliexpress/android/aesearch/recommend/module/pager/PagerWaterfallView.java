package com.aliexpress.android.aesearch.recommend.module.pager;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/pager/PagerWaterfallView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/MotionEvent;", "ev", InitSecurityBridge.BLANK_STRING, "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroidx/viewpager2/widget/ViewPager2;", "a", "Landroidx/viewpager2/widget/ViewPager2;", "getViewPager", "()Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PagerWaterfallView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewPager2 viewPager;
    public final int b;
    public float c;
    public float d;
    public boolean e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PagerWaterfallView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0079  */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-265335731")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-265335731", new Object[]{this, ev2})).booleanValue();
        }
        i.f(ev2, "ev");
        int actionMasked = ev2.getActionMasked();
        ViewPager2 viewPager2 = this.viewPager;
        if (actionMasked == 0) {
            this.c = ev2.getX();
            this.d = ev2.getY();
            this.e = false;
            viewPager2.setUserInputEnabled(true);
        } else if (actionMasked == 1) {
            viewPager2.setUserInputEnabled(true);
            this.e = false;
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                viewPager2.setUserInputEnabled(true);
                this.e = false;
            }
        } else if (!this.e) {
            float fAbs = Math.abs(ev2.getX() - this.c);
            float fAbs2 = Math.abs(ev2.getY() - this.d);
            float f = this.b;
            if (fAbs > f || fAbs2 > f) {
                this.e = true;
                if (fAbs2 > fAbs) {
                    viewPager2.setUserInputEnabled(false);
                    ViewParent parent = getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                } else {
                    viewPager2.setUserInputEnabled(true);
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
        }
        return super.dispatchTouchEvent(ev2);
    }

    @NotNull
    public final ViewPager2 getViewPager() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "838719336") ? (ViewPager2) iSurgeon.surgeon$dispatch("838719336", new Object[]{this}) : this.viewPager;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PagerWaterfallView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ PagerWaterfallView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PagerWaterfallView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
        LayoutInflater.from(context).inflate(2131560590, (ViewGroup) this, true);
        ViewPager2 viewPager2B = new iy.a(this).b(2131365738);
        i.c(viewPager2B);
        this.viewPager = viewPager2B;
    }
}
