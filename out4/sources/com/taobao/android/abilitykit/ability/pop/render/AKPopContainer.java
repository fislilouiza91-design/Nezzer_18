package com.taobao.android.abilitykit.ability.pop.render;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimationCallback;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.ability.pop.render.util.AKGestureAnimation;
import com.taobao.android.abilitykit.ability.pop.render.util.GestureRoundCornerFrameLayout;
import com.taobao.android.abilitykit.ability.pop.render.util.VerticalGestureHandler;
import com.taobao.android.abilitykit.utils.AppMonitorUtils;
import com.taobao.android.abilitykit.utils.ScreenUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AKPopContainer<PARAMS extends AKPopParams, CONTEXT extends AKAbilityRuntimeContext> extends FrameLayout implements IAKPopContainer<PARAMS, CONTEXT> {
    protected final int DEFAULT_BACKGROUND_COLOR;
    boolean hasAnimatedIn;

    @Nullable
    protected ValueAnimator mBackgroundAnimator;

    @Nullable
    protected View mContentView;

    @Nullable
    protected GestureRoundCornerFrameLayout mContentWrapper;

    @Nullable
    private VerticalGestureHandler mGestureUtil;
    protected float mHeightRate;

    @Nullable
    protected View mLoadingView;
    protected AKPopParams mParams;

    @Nullable
    protected AKPopConfig mPopConfig;

    @Nullable
    protected IAKPopRender mPopRender;
    protected IAKPopContainer.Callback mStateCallback;
    protected int mWindowHeight;
    protected int mWindowWidth;

    public AKPopContainer(@NonNull Context context) {
        super(context);
        this.DEFAULT_BACKGROUND_COLOR = 1291845632;
        this.hasAnimatedIn = false;
    }

    private void animationBackgroundColor(int i, boolean z) {
        ValueAnimator valueAnimator = this.mBackgroundAnimator;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            this.mBackgroundAnimator.cancel();
        }
        this.mBackgroundAnimator = null;
        final int iRed = Color.red(i);
        final int iGreen = Color.green(i);
        final int iBlue = Color.blue(i);
        if (z) {
            this.mBackgroundAnimator = ValueAnimator.ofInt(0, Color.alpha(i));
        } else {
            this.mBackgroundAnimator = ValueAnimator.ofInt(Color.alpha(i), 0);
        }
        this.mBackgroundAnimator.setDuration(300L);
        this.mBackgroundAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.taobao.android.abilitykit.ability.pop.render.AKPopContainer.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                Object animatedValue = valueAnimator2.getAnimatedValue();
                if (animatedValue instanceof Integer) {
                    AKPopContainer.this.setBackgroundColor(Color.argb(((Integer) animatedValue).intValue(), iRed, iGreen, iBlue));
                }
            }
        });
        this.mBackgroundAnimator.start();
    }

    private void doAnimation(boolean z, @NonNull View view, @NonNull AKPopConfig aKPopConfig, @Nullable IAKPopAnimationCallback iAKPopAnimationCallback) {
        IAKPopAnimation popAnimation = aKPopConfig.getPopAnimation();
        if (popAnimation == null) {
            if (iAKPopAnimationCallback != null) {
                iAKPopAnimationCallback.onAnimationFinished();
            }
        } else if (popAnimation.isAnimating()) {
            if (iAKPopAnimationCallback != null) {
                iAKPopAnimationCallback.onAnimationFailure();
            }
        } else if (z) {
            popAnimation.show(view, null, iAKPopAnimationCallback);
        } else {
            popAnimation.dismiss(view, iAKPopAnimationCallback);
        }
    }

    private int getBackgroundColor(String str, String str2) {
        if ("color".equals(str) && !TextUtils.isEmpty(str2)) {
            try {
                return Color.parseColor(str2);
            } catch (IllegalArgumentException unused) {
            }
        }
        return 1291845632;
    }

    private void initGestureUtil() {
        if (this.mGestureUtil == null) {
            VerticalGestureHandler verticalGestureHandler = new VerticalGestureHandler(new VerticalGestureHandler.Callback() { // from class: com.taobao.android.abilitykit.ability.pop.render.AKPopContainer.4
                @Override // com.taobao.android.abilitykit.ability.pop.render.util.VerticalGestureHandler.Callback
                public boolean canContentViewScrollVertical(int i) {
                    IAKPopRender iAKPopRender;
                    AKPopContainer aKPopContainer = AKPopContainer.this;
                    View view = aKPopContainer.mContentView;
                    return (view == null || (iAKPopRender = aKPopContainer.mPopRender) == null || !iAKPopRender.canContentViewScrollVertically(view, i)) ? false : true;
                }

                @Override // com.taobao.android.abilitykit.ability.pop.render.util.VerticalGestureHandler.Callback
                public boolean isAnimating() {
                    IAKPopAnimation popAnimation = AKPopContainer.this.mPopConfig.getPopAnimation();
                    return popAnimation != null && popAnimation.isAnimating();
                }

                @Override // com.taobao.android.abilitykit.ability.pop.render.util.VerticalGestureHandler.Callback
                public boolean isPanEnabled() {
                    return AKPopContainer.this.mPopConfig.isEnablePan();
                }

                @Override // com.taobao.android.abilitykit.ability.pop.render.util.VerticalGestureHandler.Callback
                public void onCloseBlocked(@NonNull View view) {
                    AKPopContainer.this.notifyCloseType("panToDismiss");
                }

                @Override // com.taobao.android.abilitykit.ability.pop.render.util.VerticalGestureHandler.Callback
                public void onStateChanged(@NonNull View view, int i) {
                    if (i == 3) {
                        AKPopContainer.this.onDismissAnimEnd();
                    }
                }
            }, new AKGestureAnimation(), this.mPopConfig.getCloseBlock());
            this.mGestureUtil = verticalGestureHandler;
            this.mContentWrapper.setGestureHandler(verticalGestureHandler);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyCloseType(String str) {
        if (this.mPopRender != null) {
            JSONObject jSONObject = new JSONObject(2);
            jSONObject.put("type", str);
            AKPopParams aKPopParams = this.mParams;
            if (aKPopParams != null) {
                jSONObject.put(AKPopParams.KEY_POP_ID, aKPopParams.popId);
            }
            this.mPopRender.onBlockClose(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDismissAnimEnd() {
        IAKPopContainer.Callback callback = this.mStateCallback;
        if (callback != null) {
            callback.onDismissAnimationEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupContentView(View view) {
        this.mContentView = view;
        this.mContentWrapper.removeAllViews();
        this.mContentWrapper.addView(this.mContentView);
        this.mContentView.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.abilitykit.ability.pop.render.AKPopContainer.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
            }
        });
        adjustWrapperHeight();
    }

    public void adjustWrapperHeight() {
        GestureRoundCornerFrameLayout gestureRoundCornerFrameLayout;
        int i = this.mWindowHeight;
        if (i <= 0 || this.mWindowWidth <= 0 || this.mPopConfig == null || (gestureRoundCornerFrameLayout = this.mContentWrapper) == null) {
            return;
        }
        int i2 = (int) (i * this.mHeightRate);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gestureRoundCornerFrameLayout.getLayoutParams();
        if (!this.mPopConfig.isMatchContent() || this.mContentView == null) {
            layoutParams.height = i2;
            layoutParams.width = -1;
        } else {
            layoutParams.height = -2;
        }
        int originHeight = this.mPopConfig.getOriginHeight() > this.mHeightRate ? i2 : (int) (this.mPopConfig.getOriginHeight() * this.mWindowHeight);
        layoutParams.bottomMargin = originHeight - i2;
        this.mContentWrapper.setTranslationY(BitmapDescriptorFactory.HUE_RED);
        IAKPopRender iAKPopRender = this.mPopRender;
        if (iAKPopRender != null) {
            iAKPopRender.onSizeChanged(this.mWindowWidth, i2);
        }
        this.mContentWrapper.requestLayout();
        VerticalGestureHandler verticalGestureHandler = this.mGestureUtil;
        if (verticalGestureHandler != null) {
            verticalGestureHandler.update(originHeight, i2);
        }
        if (this.hasAnimatedIn || this.mContentView == null) {
            return;
        }
        this.hasAnimatedIn = true;
        doAnimation(true, this.mContentWrapper, this.mPopConfig, null);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopContainer
    public void changeSize(float f, float f2) {
        if (f2 == -2.0f) {
            this.mParams.popConfig.setMatchContent(true);
            this.mHeightRate = 1.0f;
        } else {
            if (f2 <= BitmapDescriptorFactory.HUE_RED || f2 > 1.0f) {
                return;
            }
            this.mHeightRate = f2;
            this.mParams.popConfig.setMatchContent(false);
        }
        this.mParams.popConfig.setOriginHeight(this.mHeightRate);
        adjustWrapperHeight();
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopContainer
    public void doDismissAnimation() {
        AKPopConfig aKPopConfig;
        AKPopConfig aKPopConfig2 = this.mPopConfig;
        if (aKPopConfig2 != null) {
            animationBackgroundColor(getBackgroundColor(aKPopConfig2.getBackgroundMode(), this.mPopConfig.getBackgroundStyle()), false);
        }
        if (this.mContentView == null || (aKPopConfig = this.mPopConfig) == null) {
            onDismissAnimEnd();
        } else {
            doAnimation(false, this.mContentWrapper, aKPopConfig, new IAKPopAnimationCallback() { // from class: com.taobao.android.abilitykit.ability.pop.render.AKPopContainer.6
                @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimationCallback
                public void onAnimationFailure() {
                    AKPopContainer.this.onDismissAnimEnd();
                }

                @Override // com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimationCallback
                public void onAnimationFinished() {
                    AKPopContainer.this.onDismissAnimEnd();
                }
            });
        }
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopContainer
    public ViewGroup onCreateView(@NonNull final CONTEXT context, @NonNull final PARAMS params, @Nullable View view, @NonNull IAKPopContainer.Callback callback, @NonNull final IAKPopRender<PARAMS, CONTEXT> iAKPopRender) {
        this.mParams = params;
        AKPopConfig aKPopConfig = params.popConfig;
        this.mPopConfig = aKPopConfig;
        this.mPopRender = iAKPopRender;
        this.mStateCallback = callback;
        this.mHeightRate = aKPopConfig.getMaxHeight();
        this.mContentWrapper = new GestureRoundCornerFrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.mContentWrapper.setBackgroundColor(this.mPopConfig.getContentBgColor());
        if ("center".equals(params.gravity)) {
            layoutParams.gravity = 17;
        } else {
            layoutParams.gravity = 81;
        }
        float fDip2px = ScreenUtil.dip2px(getContext().getApplicationContext(), this.mPopConfig.getCornerRadius());
        this.mContentWrapper.setRadius(fDip2px, fDip2px, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        addView(this.mContentWrapper, layoutParams);
        setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.abilitykit.ability.pop.render.AKPopContainer.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (AKPopContainer.this.mPopConfig.isEnableTap()) {
                    if (AKPopContainer.this.mPopConfig.getCloseBlock()) {
                        AKPopContainer.this.notifyCloseType("tapToDismiss");
                    } else {
                        AKPopContainer.this.doDismissAnimation();
                    }
                }
            }
        });
        initGestureUtil();
        animationBackgroundColor(getBackgroundColor(this.mPopConfig.getBackgroundMode(), this.mPopConfig.getBackgroundStyle()), true);
        this.mPopRender.onCreateView(context, params, view, new IAKPopRenderCallback() { // from class: com.taobao.android.abilitykit.ability.pop.render.AKPopContainer.2
            @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRenderCallback
            public void onRenderFailed(@NonNull AKAbilityError aKAbilityError, @Nullable View view2) {
                if (view2 != null) {
                    AKPopContainer.this.mPopConfig.setMatchContent(false);
                    AKPopContainer.this.setupContentView(view2);
                } else {
                    AKPopContainer.this.onDismissAnimEnd();
                }
                AppMonitorUtils.alarmFail(context, new AKBaseAbilityData(iAKPopRender.getClass().getName(), params.getParams()), new AKAbilityErrorResult(aKAbilityError));
            }

            @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRenderCallback
            public void onRenderSuccess(@NonNull View view2) {
                AKPopContainer.this.setupContentView(view2);
            }
        });
        if (this.mContentView == null && this.mPopConfig.getShowLoading()) {
            View viewInflate = View.inflate(context.getContext(), 2131558428, null);
            this.mLoadingView = viewInflate;
            this.mContentWrapper.addView(viewInflate);
        }
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.mBackgroundAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.mBackgroundAnimator = null;
        }
        this.mPopRender.onViewDetached(this.mContentView);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (this.mWindowWidth == measuredWidth && this.mWindowHeight == measuredHeight) {
            return;
        }
        this.mWindowHeight = measuredHeight;
        this.mWindowWidth = measuredWidth;
        adjustWrapperHeight();
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopContainer
    public void show() {
    }
}
