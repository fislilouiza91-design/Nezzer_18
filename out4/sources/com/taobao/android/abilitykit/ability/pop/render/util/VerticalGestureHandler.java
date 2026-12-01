package com.taobao.android.abilitykit.ability.pop.render.util;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class VerticalGestureHandler implements IGestureHandler {

    @NonNull
    private final Callback mCallback;
    private boolean mCloseBlocked;
    private float mDownTouchX;
    private float mDownTouchY;

    @NonNull
    private final IAKGestureAnimation mGestureAnimation;
    private int mInitHeight;
    private boolean mIsBlockClose;
    private int mMaxHeight;
    private VelocityTracker mVelocityTracker;
    private final float mCloseTriggerVelocity = 900.0f;
    private final float mCloseTriggerDistance = 0.1f;
    private int mState = 0;
    private float mDownTranslationY = BitmapDescriptorFactory.HUE_RED;
    boolean mInterceptPan = false;

    public interface Callback {
        boolean canContentViewScrollVertical(int i);

        boolean isAnimating();

        boolean isPanEnabled();

        void onCloseBlocked(@NonNull View view);

        void onStateChanged(@NonNull View view, int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
        public static final int ANIMATING = 4;
        public static final int CLOSED = 3;
        public static final int COLLAPSE = 2;
        public static final int EXPAND = 1;
        public static final int INIT = 0;
    }

    public VerticalGestureHandler(@NonNull Callback callback, @NonNull IAKGestureAnimation iAKGestureAnimation, boolean z) {
        this.mCallback = callback;
        this.mIsBlockClose = z;
        this.mGestureAnimation = iAKGestureAnimation;
    }

    private float computeYVelocity() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        velocityTracker.computeCurrentVelocity(1000);
        return this.mVelocityTracker.getYVelocity();
    }

    private int getLimitTranslationBottom() {
        return this.mInitHeight;
    }

    private int getLimitTranslationTop() {
        return this.mInitHeight - this.mMaxHeight;
    }

    private void handlePan(@NonNull View view, float f) {
        float fComputeYVelocity = computeYVelocity();
        if ((fComputeYVelocity >= 900.0f && f > BitmapDescriptorFactory.HUE_RED) || f >= this.mMaxHeight * 0.1f) {
            if (this.mIsBlockClose) {
                this.mCloseBlocked = true;
            } else {
                updateState(3, view, fComputeYVelocity);
            }
        }
        if (f < BitmapDescriptorFactory.HUE_RED) {
            updateState(1, view, fComputeYVelocity);
        } else if (1 == this.mState) {
            updateState(1, view, fComputeYVelocity);
        } else {
            updateState(2, view, fComputeYVelocity);
        }
    }

    private void setVelocityTrackerOnMove(MotionEvent motionEvent) {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
    }

    private boolean skipTouchEvent(@Nullable View view, float f) {
        if (view == null || !this.mCallback.isPanEnabled() || this.mCallback.canContentViewScrollVertical((int) f) || this.mCallback.isAnimating() || this.mGestureAnimation.isAnimating()) {
            return true;
        }
        return this.mState == 1 && f < BitmapDescriptorFactory.HUE_RED;
    }

    private void transVertical(@NonNull View view, float f) {
        view.setTranslationY(Math.min(getLimitTranslationBottom(), Math.max(getLimitTranslationTop(), f + this.mDownTranslationY)));
    }

    private void updateState(final int i, @NonNull final View view, float f) {
        Runnable runnable = new Runnable() { // from class: com.taobao.android.abilitykit.ability.pop.render.util.VerticalGestureHandler.1
            @Override // java.lang.Runnable
            public void run() {
                VerticalGestureHandler.this.mCallback.onStateChanged(view, i);
                if (VerticalGestureHandler.this.mCloseBlocked) {
                    VerticalGestureHandler.this.mCallback.onCloseBlocked(view);
                    VerticalGestureHandler.this.mCloseBlocked = false;
                }
                VerticalGestureHandler.this.mState = i;
            }
        };
        if (i == 1) {
            this.mGestureAnimation.expand(view, f, runnable);
        } else if (i == 2) {
            this.mGestureAnimation.collapse(view, f, runnable);
        } else if (i == 3) {
            this.mGestureAnimation.close(view, f, runnable);
        }
        this.mState = 4;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.util.IGestureHandler
    public boolean onInterceptTouchEvent(MotionEvent motionEvent, @Nullable View view) {
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (actionMasked == 0) {
            this.mDownTouchX = rawX;
            this.mDownTouchY = rawY;
            this.mDownTranslationY = view.getTranslationY();
            this.mInterceptPan = false;
            return false;
        }
        float f = rawX - this.mDownTouchX;
        float f2 = rawY - this.mDownTouchY;
        if (skipTouchEvent(view, f2)) {
            return false;
        }
        if (Math.abs(f2) < ViewConfiguration.get(view.getContext().getApplicationContext()).getScaledTouchSlop() * ((this.mMaxHeight - this.mInitHeight <= 0 || this.mState == 1) ? 5.0f : 0.8f) || Math.abs(f2) <= Math.abs(f)) {
            return false;
        }
        this.mDownTouchX = rawX;
        this.mDownTouchY = rawY;
        this.mInterceptPan = true;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    @Override // com.taobao.android.abilitykit.ability.pop.render.util.IGestureHandler
    public boolean onTouchEvent(MotionEvent motionEvent, View view) {
        int actionMasked = motionEvent.getActionMasked();
        float rawY = motionEvent.getRawY() - this.mDownTouchY;
        if (actionMasked == 1) {
            if (this.mInterceptPan) {
                handlePan(view, rawY);
                this.mVelocityTracker = null;
            }
        } else if (actionMasked == 2) {
            setVelocityTrackerOnMove(motionEvent);
            if (this.mInterceptPan) {
                transVertical(view, rawY);
            }
        } else if (actionMasked == 3) {
            if (this.mInterceptPan) {
                handlePan(view, rawY);
                this.mVelocityTracker = null;
            }
        }
        return this.mInterceptPan;
    }

    public void update(int i, int i2) {
        this.mState = 0;
        this.mInitHeight = i;
        this.mMaxHeight = i2;
        this.mGestureAnimation.updateLimitSize(i, i2);
    }
}
