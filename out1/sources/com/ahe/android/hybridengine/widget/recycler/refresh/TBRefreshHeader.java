package com.ahe.android.hybridengine.widget.recycler.refresh;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TBRefreshHeader extends TBAbsRefreshHeader {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f5969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RefreshHeadView f5970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CustomProgressBar f5971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f5972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f5973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f5974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f5975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f5976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObjectAnimator f5977i;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5978a;

        static {
            int[] iArr = new int[TBAbsRefreshHeader.RefreshState.values().length];
            f5978a = iArr;
            try {
                iArr[TBAbsRefreshHeader.RefreshState.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5978a[TBAbsRefreshHeader.RefreshState.PULL_TO_REFRESH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5978a[TBAbsRefreshHeader.RefreshState.RELEASE_TO_REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5978a[TBAbsRefreshHeader.RefreshState.REFRESHING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5978a[TBAbsRefreshHeader.RefreshState.PREPARE_TO_SECOND_FLOOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5978a[TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5978a[TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_END.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public TBRefreshHeader(Context context) {
        super(context);
        this.f5975g = new String[]{getContext().getString(2131891522), getContext().getString(2131891527), getContext().getString(2131891525), getContext().getString(2131891524)};
        this.f5976h = new String[]{getContext().getString(2131891522), getContext().getString(2131891527), getContext().getString(2131891525), getContext().getString(2131891524)};
        FrameLayout frameLayout = new FrameLayout(context);
        this.f5969a = frameLayout;
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.setId(2131368165);
        addView(frameLayout, layoutParams);
        this.f5974f = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        this.f5974f.setId(2131368170);
        frameLayout.addView(this.f5974f, layoutParams2);
        setBackgroundResource(2131101110);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        RefreshHeadView refreshHeadView = new RefreshHeadView(context, 2131891523, null, false);
        this.f5970b = refreshHeadView;
        frameLayout.addView(refreshHeadView, layoutParams3);
        this.f5973e = refreshHeadView.getRefreshStateText();
        this.f5971c = refreshHeadView.getProgressbar();
        this.f5972d = refreshHeadView.getArrow();
        changeToState(TBAbsRefreshHeader.RefreshState.NONE);
    }

    public void changeHeaderAlpha(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1473901715")) {
            iSurgeon.surgeon$dispatch("-1473901715", new Object[]{this, Float.valueOf(f10)});
            return;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        } else if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        this.f5970b.setAlpha(f10);
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBAbsRefreshHeader
    public void changeToState(TBAbsRefreshHeader.RefreshState refreshState) {
        TBAbsRefreshHeader.RefreshState refreshState2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "594876178")) {
            iSurgeon.surgeon$dispatch("594876178", new Object[]{this, refreshState});
            return;
        }
        CustomProgressBar customProgressBar = this.f5971c;
        if (customProgressBar == null || (refreshState2 = this.mState) == refreshState) {
            return;
        }
        TBSwipeRefreshLayout.e eVar = this.mPullRefreshListener;
        if (eVar != null) {
            eVar.b(refreshState2, refreshState);
        }
        this.mState = refreshState;
        int i10 = a.f5978a[refreshState.ordinal()];
        String[] strArr = this.f5975g;
        TextView textView = this.f5973e;
        if (i10 == 1) {
            customProgressBar.stopLoadingAnimation();
            String[] strArr2 = this.f5976h;
            textView.setText(strArr2 == null ? strArr[3] : strArr2[3]);
            customProgressBar.stopLoadingAnimation();
            changeHeaderAlpha(1.0f);
            return;
        }
        TextView textView2 = this.f5972d;
        RefreshHeadView refreshHeadView = this.f5970b;
        if (i10 == 2) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1061840952")) {
                iSurgeon2.surgeon$dispatch("-1061840952", new Object[]{this});
            } else {
                ObjectAnimator objectAnimator = this.f5977i;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                textView2.setAlpha(1.0f);
                textView2.setVisibility(0);
            }
            textView.setVisibility(0);
            String[] strArr3 = this.f5976h;
            textView.setText(strArr3 == null ? strArr[0] : strArr3[0]);
            refreshHeadView.setVisibility(0);
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 5) {
                    return;
                }
                refreshHeadView.setVisibility(8);
                return;
            } else {
                customProgressBar.startLoadingAnimaton();
                customProgressBar.setVisibility(0);
                textView2.setVisibility(4);
                String[] strArr4 = this.f5976h;
                textView.setText(strArr4 == null ? strArr[2] : strArr4[2]);
                refreshHeadView.setVisibility(0);
                return;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "567192958")) {
            iSurgeon3.surgeon$dispatch("567192958", new Object[]{this});
        } else {
            if (this.f5977i == null) {
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(textView2, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.0f), PropertyValuesHolder.ofFloat("alpha", 1.0f, 0.0f));
                this.f5977i = objectAnimatorOfPropertyValuesHolder;
                objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateDecelerateInterpolator());
                this.f5977i.setDuration(200L);
            }
            this.f5977i.start();
        }
        String[] strArr5 = this.f5976h;
        textView.setText(strArr5 == null ? strArr[1] : strArr5[1]);
        refreshHeadView.setVisibility(0);
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBAbsRefreshHeader
    public View getRefreshView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-313843186") ? (View) iSurgeon.surgeon$dispatch("-313843186", new Object[]{this}) : this.f5970b;
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBAbsRefreshHeader
    public View getSecondFloorView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "695432209") ? (View) iSurgeon.surgeon$dispatch("695432209", new Object[]{this}) : this.f5974f;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792908139")) {
            iSurgeon.surgeon$dispatch("-792908139", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            super.onMeasure(i10, i11);
            this.f5971c.setPullDownDistance(getMeasuredHeight());
        }
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBAbsRefreshHeader
    public void setProgress(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-361339685")) {
            iSurgeon.surgeon$dispatch("-361339685", new Object[]{this, Float.valueOf(f10)});
        } else if (this.mState == TBAbsRefreshHeader.RefreshState.PULL_TO_REFRESH) {
            if (getMeasuredHeight() != 0) {
                this.f5971c.changeProgressBarState((int) (getMeasuredHeight() * f10));
            }
            changeHeaderAlpha(f10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBAbsRefreshHeader
    public void setRefreshAnimation(String[] strArr, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "445636224")) {
            iSurgeon.surgeon$dispatch("445636224", new Object[]{this, strArr, str});
        }
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBAbsRefreshHeader
    public void setRefreshTipColor(@ColorInt int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711925106")) {
            iSurgeon.surgeon$dispatch("-1711925106", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        TextView textView = this.f5973e;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    public void setRefreshTipSize(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1490211438")) {
            iSurgeon.surgeon$dispatch("-1490211438", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        TextView textView = this.f5973e;
        if (textView != null) {
            textView.setTextSize(i10);
            textView.setSingleLine(true);
            textView.setMaxLines(1);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = -2;
            textView.setLayoutParams(layoutParams);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBAbsRefreshHeader
    public void setRefreshTips(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-943541862")) {
            iSurgeon.surgeon$dispatch("-943541862", new Object[]{this, strArr});
        } else if (strArr == null || strArr.length != 4) {
            this.f5976h = null;
        } else {
            this.f5976h = strArr;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBAbsRefreshHeader
    public void setSecondFloorView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1664310953")) {
            iSurgeon.surgeon$dispatch("-1664310953", new Object[]{this, view});
            return;
        }
        View view2 = this.f5974f;
        FrameLayout frameLayout = this.f5969a;
        if (view2 == null) {
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = view.getLayoutParams() == null ? new FrameLayout.LayoutParams(-2, -2) : new FrameLayout.LayoutParams(view.getLayoutParams());
                layoutParams.gravity = 80;
                frameLayout.addView(view, 0, layoutParams);
                this.f5974f = view;
                view.setId(2131368170);
                return;
            }
            return;
        }
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams2 = view.getLayoutParams() == null ? new FrameLayout.LayoutParams(-2, -2) : new FrameLayout.LayoutParams(view.getLayoutParams());
            layoutParams2.gravity = 80;
            frameLayout.removeView(this.f5974f);
            frameLayout.addView(view, 0, layoutParams2);
            this.f5974f = view;
            view.setId(2131368170);
        }
    }
}
