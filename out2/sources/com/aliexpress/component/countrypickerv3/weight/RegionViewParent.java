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
    public final ArrayList a;
    public final LinearLayout b;
    public int c;
    public boolean d;
    public ValueAnimator e;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "95438292")) {
                iSurgeon.surgeon$dispatch("95438292", new Object[]{this});
            } else {
                RegionViewParent.this.switchToIndex(this.a);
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
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "162379455")) {
                iSurgeon.surgeon$dispatch("162379455", new Object[]{this, animator});
            } else {
                RegionViewParent.this.d = false;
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
            regionViewParent.d = false;
            regionViewParent.c = this.a;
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
        this.a.add(regionListView);
        if (this.c < 0) {
            this.c = 0;
        }
        regionListView.setLayoutParams(layoutParams);
        this.b.addView(regionListView);
    }

    public int addViewWithSlideIn(@NonNull RegionListView regionListView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585970360")) {
            return ((Integer) iSurgeon.surgeon$dispatch("585970360", new Object[]{this, regionListView, Integer.valueOf(i)})).intValue();
        }
        if (this.d) {
            return -1;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        LinearLayout linearLayout = this.b;
        if (i < size) {
            for (int size2 = arrayList.size() - 1; size2 >= i; size2--) {
                linearLayout.removeView((RegionListView) arrayList.remove(size2));
            }
        }
        arrayList.add(regionListView);
        regionListView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.addView(regionListView);
        if (this.c >= 0) {
            regionListView.post(new a(i));
            return i;
        }
        this.c = i;
        return i;
    }

    public void clearAllViews() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-752916872")) {
            iSurgeon.surgeon$dispatch("-752916872", new Object[]{this});
            return;
        }
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.e.cancel();
        }
        this.b.removeAllViews();
        this.a.clear();
        this.c = -1;
        this.d = false;
        scrollTo(0, 0);
    }

    public int getCurrentIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1978585206") ? ((Integer) iSurgeon.surgeon$dispatch("1978585206", new Object[]{this})).intValue() : this.c;
    }

    @Nullable
    public RegionListView getCurrentTopView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1965438997")) {
            return (RegionListView) iSurgeon.surgeon$dispatch("-1965438997", new Object[]{this});
        }
        int i = this.c;
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.a;
        if (i < arrayList.size()) {
            return (RegionListView) arrayList.get(this.c);
        }
        return null;
    }

    @Nullable
    public RegionListView getViewAt(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126116569")) {
            return (RegionListView) iSurgeon.surgeon$dispatch("-126116569", new Object[]{this, Integer.valueOf(i)});
        }
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.a;
        if (i >= arrayList.size()) {
            return null;
        }
        return (RegionListView) arrayList.get(i);
    }

    public int getViewCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1798257815") ? ((Integer) iSurgeon.surgeon$dispatch("1798257815", new Object[]{this})).intValue() : this.a.size();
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
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146746917")) {
            iSurgeon.surgeon$dispatch("1146746917", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        if (width <= 0) {
            return;
        }
        while (true) {
            LinearLayout linearLayout = this.b;
            if (i5 >= linearLayout.getChildCount()) {
                return;
            }
            View childAt = linearLayout.getChildAt(i5);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams.width != width) {
                layoutParams.width = width;
                childAt.setLayoutParams(layoutParams);
            }
            i5++;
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

    public void switchToIndex(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1107852908")) {
            iSurgeon.surgeon$dispatch("-1107852908", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (i < 0 || i >= this.a.size() || i == this.c || this.d) {
            return;
        }
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.e.cancel();
        }
        int scrollX = getScrollX();
        int width = getWidth() * i;
        this.d = true;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(scrollX, width);
        this.e = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(300L);
        this.e.setInterpolator(new DecelerateInterpolator());
        this.e.addUpdateListener(new b());
        this.e.addListener(new c(i));
        this.e.start();
    }

    public void switchToIndexWithoutAnimation(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1973577904")) {
            iSurgeon.surgeon$dispatch("-1973577904", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (i < 0 || i >= this.a.size()) {
            return;
        }
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.e.cancel();
        }
        scrollTo(getWidth() * i, 0);
        this.c = i;
    }

    public RegionViewParent(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RegionViewParent(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
        this.c = -1;
        this.d = false;
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        addView(linearLayout);
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
    }
}
