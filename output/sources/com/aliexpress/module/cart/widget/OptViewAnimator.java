package com.aliexpress.module.cart.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.annotation.AnimRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class OptViewAnimator extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    boolean mAnimateFirstTime;
    boolean mFirstTime;
    Animation mInAnimation;
    Animation mOutAnimation;
    int mWhichChild;

    public OptViewAnimator(Context context) {
        super(context);
        this.mWhichChild = 0;
        this.mFirstTime = true;
        this.mAnimateFirstTime = false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i12, ViewGroup.LayoutParams layoutParams) {
        int i13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1005370212")) {
            iSurgeon.surgeon$dispatch("-1005370212", new Object[]{this, view, Integer.valueOf(i12), layoutParams});
            return;
        }
        super.addView(view, i12, layoutParams);
        if (getChildCount() == 1) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
        if (i12 < 0 || (i13 = this.mWhichChild) < i12) {
            return;
        }
        setDisplayedChild(i13 + 1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1231332337") ? (CharSequence) iSurgeon.surgeon$dispatch("-1231332337", new Object[]{this}) : OptViewAnimator.class.getName();
    }

    public boolean getAnimateFirstView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "708901392") ? ((Boolean) iSurgeon.surgeon$dispatch("708901392", new Object[]{this})).booleanValue() : this.mAnimateFirstTime;
    }

    @Override // android.view.View
    public int getBaseline() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2140182354")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2140182354", new Object[]{this})).intValue();
        }
        return getCurrentView() != null ? getCurrentView().getBaseline() : super.getBaseline();
    }

    public View getCurrentView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1574719826") ? (View) iSurgeon.surgeon$dispatch("-1574719826", new Object[]{this}) : getChildAt(this.mWhichChild);
    }

    public int getDisplayedChild() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1501226440") ? ((Integer) iSurgeon.surgeon$dispatch("-1501226440", new Object[]{this})).intValue() : this.mWhichChild;
    }

    public Animation getInAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1228445493") ? (Animation) iSurgeon.surgeon$dispatch("-1228445493", new Object[]{this}) : this.mInAnimation;
    }

    public Animation getOutAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1373536844") ? (Animation) iSurgeon.surgeon$dispatch("1373536844", new Object[]{this}) : this.mOutAnimation;
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1336909155")) {
            iSurgeon.surgeon$dispatch("1336909155", new Object[]{this});
            return;
        }
        super.removeAllViews();
        this.mWhichChild = 0;
        this.mFirstTime = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726863257")) {
            iSurgeon.surgeon$dispatch("-1726863257", new Object[]{this, view});
            return;
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            removeViewAt(iIndexOfChild);
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113078827")) {
            iSurgeon.surgeon$dispatch("113078827", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        super.removeViewAt(i12);
        int childCount = getChildCount();
        if (childCount == 0) {
            this.mWhichChild = 0;
            this.mFirstTime = true;
            return;
        }
        int i13 = this.mWhichChild;
        if (i13 >= childCount) {
            setDisplayedChild(childCount - 1);
        } else if (i13 == i12) {
            setDisplayedChild(i13);
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-335842826")) {
            iSurgeon.surgeon$dispatch("-335842826", new Object[]{this, view});
        } else {
            removeView(view);
        }
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1475331884")) {
            iSurgeon.surgeon$dispatch("1475331884", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        super.removeViews(i12, i13);
        if (getChildCount() == 0) {
            this.mWhichChild = 0;
            this.mFirstTime = true;
            return;
        }
        int i14 = this.mWhichChild;
        if (i14 < i12 || i14 >= i12 + i13) {
            return;
        }
        setDisplayedChild(i14);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-154517315")) {
            iSurgeon.surgeon$dispatch("-154517315", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            removeViews(i12, i13);
        }
    }

    public void setAnimateFirstView(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1741543084")) {
            iSurgeon.surgeon$dispatch("-1741543084", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.mAnimateFirstTime = z12;
        }
    }

    public void setDisplayedChild(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1052105878")) {
            iSurgeon.surgeon$dispatch("-1052105878", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.mWhichChild = i12;
        if (i12 >= getChildCount()) {
            this.mWhichChild = 0;
        } else if (i12 < 0) {
            this.mWhichChild = getChildCount() - 1;
        }
        boolean z12 = getFocusedChild() != null;
        showOnly(this.mWhichChild);
        if (z12) {
            requestFocus(2);
        }
    }

    public void setInAnimation(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1652427447")) {
            iSurgeon.surgeon$dispatch("1652427447", new Object[]{this, animation});
        } else {
            this.mInAnimation = animation;
        }
    }

    public void setOutAnimation(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "636221630")) {
            iSurgeon.surgeon$dispatch("636221630", new Object[]{this, animation});
        } else {
            this.mOutAnimation = animation;
        }
    }

    public void showNext() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1924702884")) {
            iSurgeon.surgeon$dispatch("1924702884", new Object[]{this});
        } else {
            setDisplayedChild(this.mWhichChild + 1);
        }
    }

    public void showOnly(int i12, boolean z12) {
        Animation animation;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1880465596")) {
            iSurgeon.surgeon$dispatch("1880465596", new Object[]{this, Integer.valueOf(i12), Boolean.valueOf(z12)});
            return;
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (i13 == i12) {
                if (z12 && (animation = this.mInAnimation) != null) {
                    childAt.startAnimation(animation);
                }
                childAt.setVisibility(0);
                this.mFirstTime = false;
            } else {
                if (z12 && this.mOutAnimation != null && childAt.getVisibility() == 0) {
                    childAt.startAnimation(this.mOutAnimation);
                } else if (childAt.getAnimation() == this.mInAnimation) {
                    childAt.clearAnimation();
                }
                childAt.setVisibility(8);
            }
        }
    }

    public void showPrevious() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1834814688")) {
            iSurgeon.surgeon$dispatch("-1834814688", new Object[]{this});
        } else {
            setDisplayedChild(this.mWhichChild - 1);
        }
    }

    public void setInAnimation(Context context, @AnimRes int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1936295118")) {
            iSurgeon.surgeon$dispatch("-1936295118", new Object[]{this, context, Integer.valueOf(i12)});
        } else {
            setInAnimation(AnimationUtils.loadAnimation(context, i12));
        }
    }

    public void setOutAnimation(Context context, @AnimRes int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-36020167")) {
            iSurgeon.surgeon$dispatch("-36020167", new Object[]{this, context, Integer.valueOf(i12)});
        } else {
            setOutAnimation(AnimationUtils.loadAnimation(context, i12));
        }
    }

    public OptViewAnimator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mWhichChild = 0;
        this.mFirstTime = true;
        this.mAnimateFirstTime = false;
        setInAnimation(context, 2130772004);
        setOutAnimation(context, 2130772005);
    }

    public OptViewAnimator(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.mWhichChild = 0;
        this.mFirstTime = true;
        this.mAnimateFirstTime = false;
    }

    public void showOnly(int i12) {
        boolean z12 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "337753368")) {
            iSurgeon.surgeon$dispatch("337753368", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (this.mFirstTime && !this.mAnimateFirstTime) {
            z12 = false;
        }
        showOnly(i12, z12);
    }

    public OptViewAnimator(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
        this.mWhichChild = 0;
        this.mFirstTime = true;
        this.mAnimateFirstTime = false;
    }
}
