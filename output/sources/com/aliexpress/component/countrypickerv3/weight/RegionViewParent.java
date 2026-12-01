package com.aliexpress.component.countrypickerv3.weight;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RegionViewParent extends HorizontalScrollView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f26187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f26188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ValueAnimator f26191e;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f26192a;

        public a(int i12) {
            this.f26192a = i12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "95438292")) {
                iSurgeon.surgeon$dispatch("95438292", new Object[]{this});
            } else {
                RegionViewParent.this.switchToIndex(this.f26192a);
            }
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "799188674")) {
                iSurgeon.surgeon$dispatch("799188674", new Object[]{this, valueAnimator});
            } else {
                RegionViewParent.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
            }
        }
    }

    public class c extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f26195a;

        public c(int i12) {
            this.f26195a = i12;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "162379455")) {
                iSurgeon.surgeon$dispatch("162379455", new Object[]{this, animator});
            } else {
                RegionViewParent.this.f26190d = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2100958416")) {
                iSurgeon.surgeon$dispatch("2100958416", new Object[]{this, animator});
                return;
            }
            RegionViewParent regionViewParent = RegionViewParent.this;
            regionViewParent.f26190d = false;
            regionViewParent.f26189c = this.f26195a;
        }
    }

    public RegionViewParent(@NonNull Context context) {
        this(context, null);
    }

    public void addView(@NonNull RegionListView regionListView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1361383556")) {
            iSurgeon.surgeon$dispatch("-1361383556", new Object[]{this, regionListView});
            return;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        this.f26187a.add(regionListView);
        if (this.f26189c < 0) {
            this.f26189c = 0;
        }
        regionListView.setLayoutParams(layoutParams);
        this.f26188b.addView(regionListView);
    }

    public int addViewWithSlideIn(@NonNull RegionListView regionListView, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585970360")) {
            return ((Integer) iSurgeon.surgeon$dispatch("585970360", new Object[]{this, regionListView, Integer.valueOf(i12)})).intValue();
        }
        if (this.f26190d) {
            return -1;
        }
        ArrayList arrayList = this.f26187a;
        int size = arrayList.size();
        LinearLayout linearLayout = this.f26188b;
        if (i12 < size) {
            for (int size2 = arrayList.size() - 1; size2 >= i12; size2--) {
                linearLayout.removeView((RegionListView) arrayList.remove(size2));
            }
        }
        arrayList.add(regionListView);
        regionListView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.addView(regionListView);
        if (this.f26189c >= 0) {
            regionListView.post(new a(i12));
            return i12;
        }
        this.f26189c = i12;
        return i12;
    }

    public void clearAllViews() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-752916872")) {
            iSurgeon.surgeon$dispatch("-752916872", new Object[]{this});
            return;
        }
        ValueAnimator valueAnimator = this.f26191e;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f26191e.cancel();
        }
        this.f26188b.removeAllViews();
        this.f26187a.clear();
        this.f26189c = -1;
        this.f26190d = false;
        scrollTo(0, 0);
    }

    public int getCurrentIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1978585206") ? ((Integer) iSurgeon.surgeon$dispatch("1978585206", new Object[]{this})).intValue() : this.f26189c;
    }

    @Nullable
    public RegionListView getCurrentTopView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1965438997")) {
            return (RegionListView) iSurgeon.surgeon$dispatch("-1965438997", new Object[]{this});
        }
        int i12 = this.f26189c;
        if (i12 < 0) {
            return null;
        }
        ArrayList arrayList = this.f26187a;
        if (i12 < arrayList.size()) {
            return (RegionListView) arrayList.get(this.f26189c);
        }
        return null;
    }

    @Nullable
    public RegionListView getViewAt(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126116569")) {
            return (RegionListView) iSurgeon.surgeon$dispatch("-126116569", new Object[]{this, Integer.valueOf(i12)});
        }
        if (i12 < 0) {
            return null;
        }
        ArrayList arrayList = this.f26187a;
        if (i12 >= arrayList.size()) {
            return null;
        }
        return (RegionListView) arrayList.get(i12);
    }

    public int getViewCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1798257815") ? ((Integer) iSurgeon.surgeon$dispatch("1798257815", new Object[]{this})).intValue() : this.f26187a.size();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976393773")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("976393773", new Object[]{this, motionEvent})).booleanValue();
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        int i16 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146746917")) {
            iSurgeon.surgeon$dispatch("1146746917", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.onLayout(z12, i12, i13, i14, i15);
        int width = getWidth();
        if (width <= 0) {
            return;
        }
        while (true) {
            LinearLayout linearLayout = this.f26188b;
            if (i16 >= linearLayout.getChildCount()) {
                return;
            }
            View childAt = linearLayout.getChildAt(i16);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams.width != width) {
                layoutParams.width = width;
                childAt.setLayoutParams(layoutParams);
            }
            i16++;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1109028777")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1109028777", new Object[]{this, motionEvent})).booleanValue();
        }
        return false;
    }

    public void switchToIndex(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1107852908")) {
            iSurgeon.surgeon$dispatch("-1107852908", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 < 0 || i12 >= this.f26187a.size() || i12 == this.f26189c || this.f26190d) {
            return;
        }
        ValueAnimator valueAnimator = this.f26191e;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f26191e.cancel();
        }
        int scrollX = getScrollX();
        int width = getWidth() * i12;
        this.f26190d = true;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(scrollX, width);
        this.f26191e = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(300L);
        this.f26191e.setInterpolator(new DecelerateInterpolator());
        this.f26191e.addUpdateListener(new b());
        this.f26191e.addListener(new c(i12));
        this.f26191e.start();
    }

    public void switchToIndexWithoutAnimation(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1973577904")) {
            iSurgeon.surgeon$dispatch("-1973577904", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 < 0 || i12 >= this.f26187a.size()) {
            return;
        }
        ValueAnimator valueAnimator = this.f26191e;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f26191e.cancel();
        }
        scrollTo(getWidth() * i12, 0);
        this.f26189c = i12;
    }

    public RegionViewParent(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RegionViewParent(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f26187a = new ArrayList();
        this.f26189c = -1;
        this.f26190d = false;
        LinearLayout linearLayout = new LinearLayout(context);
        this.f26188b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        addView(linearLayout);
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
    }
}
