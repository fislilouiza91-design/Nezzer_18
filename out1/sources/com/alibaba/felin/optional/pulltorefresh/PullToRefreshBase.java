package com.alibaba.felin.optional.pulltorefresh;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.alibaba.felin.optional.pulltorefresh.internal.FlipLoadingLayout;
import com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout;
import com.alibaba.felin.optional.pulltorefresh.internal.RotateLoadingLayout;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class PullToRefreshBase<T extends View> extends LinearLayout {
    static final boolean DEBUG = false;
    static final int DEMO_SCROLL_INTERVAL = 225;
    static final float FRICTION = 2.0f;
    static final String LOG_TAG = "PullToRefresh";
    public static final int SMOOTH_SCROLL_DURATION_MS = 200;
    public static final int SMOOTH_SCROLL_LONG_DURATION_MS = 325;
    static final String STATE_CURRENT_MODE = "ptr_current_mode";
    static final String STATE_MODE = "ptr_mode";
    static final String STATE_SCROLLING_REFRESHING_ENABLED = "ptr_disable_scrolling";
    static final String STATE_SHOW_REFRESHING_VIEW = "ptr_show_refreshing_view";
    static final String STATE_STATE = "ptr_state";
    static final String STATE_SUPER = "ptr_super";
    static final boolean USE_HW_LAYERS = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public State f10881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Mode f10882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Mode f10883i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FrameLayout f10884j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10885k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10886l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10887m;
    T mRefreshableView;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10888n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10889o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Interpolator f10890p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AnimationStyle f10891q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LoadingLayout f10892r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LoadingLayout f10893s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public g<T> f10894t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PullToRefreshBase<T>.i f10895u;

    public enum AnimationStyle {
        ROTATE,
        FLIP;

        public static AnimationStyle getDefault() {
            return ROTATE;
        }

        public static AnimationStyle mapIntToValue(int i10) {
            return i10 != 1 ? ROTATE : FLIP;
        }

        public LoadingLayout createLoadingLayout(Context context, Mode mode, Orientation orientation, TypedArray typedArray) {
            return c.f10901d[ordinal()] != 2 ? new RotateLoadingLayout(context, mode, orientation, typedArray) : new FlipLoadingLayout(context, mode, orientation, typedArray);
        }
    }

    public enum Mode {
        DISABLED(0),
        PULL_FROM_START(1),
        PULL_FROM_END(2),
        BOTH(3),
        MANUAL_REFRESH_ONLY(4);

        public static Mode PULL_DOWN_TO_REFRESH;
        public static Mode PULL_UP_TO_REFRESH;
        private int mIntValue;

        static {
            Mode mode = PULL_FROM_START;
            Mode mode2 = PULL_FROM_END;
            PULL_DOWN_TO_REFRESH = mode;
            PULL_UP_TO_REFRESH = mode2;
        }

        Mode(int i10) {
            this.mIntValue = i10;
        }

        public static Mode getDefault() {
            return PULL_FROM_START;
        }

        public static Mode mapIntToValue(int i10) {
            for (Mode mode : values()) {
                if (i10 == mode.getIntValue()) {
                    return mode;
                }
            }
            return getDefault();
        }

        public int getIntValue() {
            return this.mIntValue;
        }

        public boolean permitsPullToRefresh() {
            return (this == DISABLED || this == MANUAL_REFRESH_ONLY) ? false : true;
        }

        public boolean showFooterLoadingLayout() {
            return this == PULL_FROM_END || this == BOTH || this == MANUAL_REFRESH_ONLY;
        }

        public boolean showHeaderLoadingLayout() {
            return this == PULL_FROM_START || this == BOTH;
        }
    }

    public enum Orientation {
        VERTICAL,
        HORIZONTAL
    }

    public enum State {
        RESET(0),
        PULL_TO_REFRESH(1),
        RELEASE_TO_REFRESH(2),
        REFRESHING(8),
        MANUAL_REFRESHING(9),
        OVERSCROLLING(16);

        private int mIntValue;

        State(int i10) {
            this.mIntValue = i10;
        }

        public static State mapIntToValue(int i10) {
            for (State state : values()) {
                if (i10 == state.getIntValue()) {
                    return state;
                }
            }
            return RESET;
        }

        public int getIntValue() {
            return this.mIntValue;
        }
    }

    public class a implements h {
        public a() {
        }

        @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase.h
        public final void a() {
            PullToRefreshBase.this.callRefreshListener();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PullToRefreshBase.this.requestLayout();
        }
    }

    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f10899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f10900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f10901d;

        static {
            int[] iArr = new int[AnimationStyle.values().length];
            f10901d = iArr;
            try {
                iArr[AnimationStyle.ROTATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10901d[AnimationStyle.FLIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Mode.values().length];
            f10900c = iArr2;
            try {
                iArr2[Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10900c[Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10900c[Mode.MANUAL_REFRESH_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10900c[Mode.BOTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[State.values().length];
            f10899b = iArr3;
            try {
                iArr3[State.RESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10899b[State.PULL_TO_REFRESH.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10899b[State.RELEASE_TO_REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10899b[State.REFRESHING.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10899b[State.MANUAL_REFRESHING.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10899b[State.OVERSCROLLING.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr4 = new int[Orientation.values().length];
            f10898a = iArr4;
            try {
                iArr4[Orientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f10898a[Orientation.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public interface d {
    }

    public interface e<V extends View> {
    }

    public interface f<V extends View> {
    }

    public interface g<V extends View> {
    }

    public interface h {
        void a();
    }

    public final class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Interpolator f10902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f10905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final h f10906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f10907f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f10908g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f10909h = -1;

        public i(int i10, int i11, long j10, h hVar) {
            this.f10904c = i10;
            this.f10903b = i11;
            this.f10902a = PullToRefreshBase.this.f10890p;
            this.f10905d = j10;
            this.f10906e = hVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j10 = this.f10908g;
            PullToRefreshBase pullToRefreshBase = PullToRefreshBase.this;
            int i10 = this.f10903b;
            if (j10 == -1) {
                this.f10908g = System.currentTimeMillis();
            } else {
                long jMax = Math.max(Math.min(((System.currentTimeMillis() - this.f10908g) * 1000) / this.f10905d, 1000L), 0L);
                int i11 = this.f10904c;
                int iRound = i11 - Math.round(this.f10902a.getInterpolation(jMax / 1000.0f) * (i11 - i10));
                this.f10909h = iRound;
                pullToRefreshBase.setHeaderScroll(iRound);
            }
            if (this.f10907f && i10 != this.f10909h) {
                pullToRefreshBase.postOnAnimation(this);
                return;
            }
            h hVar = this.f10906e;
            if (hVar != null) {
                hVar.a();
            }
        }
    }

    public PullToRefreshBase(Context context) {
        super(context);
        this.f10880f = false;
        this.f10881g = State.RESET;
        this.f10882h = Mode.getDefault();
        this.f10885k = true;
        this.f10886l = false;
        this.f10887m = true;
        this.f10888n = true;
        this.f10889o = true;
        this.f10891q = AnimationStyle.getDefault();
        a(context, null);
    }

    private LinearLayout.LayoutParams getLoadingLayoutLayoutParams() {
        return c.f10898a[getPullToRefreshScrollDirection().ordinal()] != 1 ? new LinearLayout.LayoutParams(-1, -2) : new LinearLayout.LayoutParams(-2, -1);
    }

    private int getMaximumPullScroll() {
        return c.f10898a[getPullToRefreshScrollDirection().ordinal()] != 1 ? Math.round(getHeight() / FRICTION) : Math.round(getWidth() / FRICTION);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        try {
            if (c.f10898a[getPullToRefreshScrollDirection().ordinal()] != 1) {
                setOrientation(1);
            } else {
                setOrientation(0);
            }
            setGravity(17);
            this.f10875a = ViewConfiguration.get(context).getScaledTouchSlop();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.S2);
            if (typedArrayObtainStyledAttributes.hasValue(12)) {
                this.f10882h = Mode.mapIntToValue(typedArrayObtainStyledAttributes.getInteger(12, 0));
            }
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                this.f10891q = AnimationStyle.mapIntToValue(typedArrayObtainStyledAttributes.getInteger(1, 0));
            }
            T t7 = (T) createRefreshableView(context, attributeSet);
            this.mRefreshableView = t7;
            FrameLayout frameLayout = new FrameLayout(context);
            this.f10884j = frameLayout;
            frameLayout.addView(t7, -1, -1);
            addViewInternal(this.f10884j, new LinearLayout.LayoutParams(-1, -1));
            this.f10892r = createLoadingLayout(context, Mode.PULL_FROM_START, typedArrayObtainStyledAttributes);
            this.f10893s = createLoadingLayout(context, Mode.PULL_FROM_END, typedArrayObtainStyledAttributes);
            if (typedArrayObtainStyledAttributes.hasValue(14)) {
                Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(14);
                if (drawable2 != null) {
                    this.mRefreshableView.setBackgroundDrawable(drawable2);
                }
            } else if (typedArrayObtainStyledAttributes.hasValue(0) && (drawable = typedArrayObtainStyledAttributes.getDrawable(0)) != null) {
                this.mRefreshableView.setBackgroundDrawable(drawable);
            }
            if (typedArrayObtainStyledAttributes.hasValue(13)) {
                this.f10888n = typedArrayObtainStyledAttributes.getBoolean(13, true);
            }
            if (typedArrayObtainStyledAttributes.hasValue(16)) {
                this.f10886l = typedArrayObtainStyledAttributes.getBoolean(16, false);
            }
            handleStyledAttributes(typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
            updateUIForMode();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        View refreshableView = getRefreshableView();
        if (!(refreshableView instanceof ViewGroup)) {
            throw new UnsupportedOperationException("Refreshable View is not a ViewGroup so can't addView");
        }
        ((ViewGroup) refreshableView).addView(view, i10, layoutParams);
    }

    public final void addViewInternal(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
    }

    public final boolean b() {
        int i10 = c.f10900c[this.f10882h.ordinal()];
        if (i10 == 1) {
            return isReadyForPullEnd();
        }
        if (i10 == 2) {
            return isReadyForPullStart();
        }
        if (i10 != 4) {
            return false;
        }
        return isReadyForPullEnd() || isReadyForPullStart();
    }

    public final void c(int i10, long j10, long j11, h hVar) {
        PullToRefreshBase<T>.i iVar = this.f10895u;
        if (iVar != null) {
            iVar.f10907f = false;
            PullToRefreshBase.this.removeCallbacks(iVar);
        }
        int scrollY = c.f10898a[getPullToRefreshScrollDirection().ordinal()] != 1 ? getScrollY() : getScrollX();
        if (scrollY != i10) {
            if (this.f10890p == null) {
                this.f10890p = new DecelerateInterpolator();
            }
            PullToRefreshBase<T>.i iVar2 = new i(scrollY, i10, j10, hVar);
            this.f10895u = iVar2;
            if (j11 > 0) {
                postDelayed(iVar2, j11);
            } else {
                post(iVar2);
            }
        }
    }

    public void callRefreshListener() {
        g<T> gVar = this.f10894t;
        if (gVar != null) {
            ((PullToRefreshWebView.a) gVar).getClass();
            ((WebView) getRefreshableView()).reload();
        }
    }

    public LoadingLayout createLoadingLayout(Context context, Mode mode, TypedArray typedArray) {
        LoadingLayout loadingLayoutCreateLoadingLayout = this.f10891q.createLoadingLayout(context, mode, getPullToRefreshScrollDirection(), typedArray);
        loadingLayoutCreateLoadingLayout.setVisibility(4);
        return loadingLayoutCreateLoadingLayout;
    }

    public com.alibaba.felin.optional.pulltorefresh.b createLoadingLayoutProxy(boolean z10, boolean z11) {
        LoadingLayout loadingLayout;
        LoadingLayout loadingLayout2;
        com.alibaba.felin.optional.pulltorefresh.b bVar = new com.alibaba.felin.optional.pulltorefresh.b();
        HashSet<LoadingLayout> hashSet = bVar.f10923a;
        if (z10 && this.f10882h.showHeaderLoadingLayout() && (loadingLayout2 = this.f10892r) != null) {
            hashSet.add(loadingLayout2);
        }
        if (z11 && this.f10882h.showFooterLoadingLayout() && (loadingLayout = this.f10893s) != null) {
            hashSet.add(loadingLayout);
        }
        return bVar;
    }

    public abstract T createRefreshableView(Context context, AttributeSet attributeSet);

    public final boolean demo() {
        if (this.f10882h.showHeaderLoadingLayout() && isReadyForPullStart()) {
            c((-getHeaderSize()) * 2, 200L, 0L, new com.alibaba.felin.optional.pulltorefresh.d(this));
            return true;
        }
        if (!this.f10882h.showFooterLoadingLayout() || !isReadyForPullEnd()) {
            return false;
        }
        c(getFooterSize() * 2, 200L, 0L, new com.alibaba.felin.optional.pulltorefresh.d(this));
        return true;
    }

    public final void disableLoadingLayoutVisibilityChanges() {
        this.f10889o = false;
    }

    public final Mode getCurrentMode() {
        return this.f10883i;
    }

    public final boolean getFilterTouchEvents() {
        return this.f10887m;
    }

    public final LoadingLayout getFooterLayout() {
        return this.f10893s;
    }

    public final int getFooterSize() {
        return this.f10893s.getContentSize();
    }

    public final LoadingLayout getHeaderLayout() {
        return this.f10892r;
    }

    public final int getHeaderSize() {
        return this.f10892r.getContentSize();
    }

    public final com.alibaba.felin.optional.pulltorefresh.a getLoadingLayoutProxy() {
        return getLoadingLayoutProxy(true, true);
    }

    public final Mode getMode() {
        return this.f10882h;
    }

    public abstract Orientation getPullToRefreshScrollDirection();

    public int getPullToRefreshScrollDuration() {
        return 200;
    }

    public int getPullToRefreshScrollDurationLonger() {
        return SMOOTH_SCROLL_LONG_DURATION_MS;
    }

    public final T getRefreshableView() {
        return this.mRefreshableView;
    }

    public FrameLayout getRefreshableViewWrapper() {
        return this.f10884j;
    }

    public final boolean getShowViewWhileRefreshing() {
        return this.f10885k;
    }

    public final State getState() {
        return this.f10881g;
    }

    public void handleStyledAttributes(TypedArray typedArray) {
    }

    public final boolean isDisableScrollingWhileRefreshing() {
        return !isScrollingWhileRefreshingEnabled();
    }

    public final boolean isPullToRefreshEnabled() {
        return this.f10882h.permitsPullToRefresh();
    }

    public boolean isPullToRefreshOverScrollEnabled() {
        return this.f10888n && this.mRefreshableView.getOverScrollMode() != 2;
    }

    public abstract boolean isReadyForPullEnd();

    public abstract boolean isReadyForPullStart();

    public final boolean isRefreshing() {
        State state = this.f10881g;
        return state == State.REFRESHING || state == State.MANUAL_REFRESHING;
    }

    public final boolean isScrollingWhileRefreshingEnabled() {
        return this.f10886l;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f10;
        float f11;
        if (!isPullToRefreshEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f10880f = false;
            return false;
        }
        if (action == 0 || !this.f10880f) {
            if (action != 0) {
                if (action == 2) {
                    if (this.f10886l || !isRefreshing()) {
                        if (b()) {
                            float y10 = motionEvent.getY();
                            float x10 = motionEvent.getX();
                            if (c.f10898a[getPullToRefreshScrollDirection().ordinal()] != 1) {
                                f10 = y10 - this.f10877c;
                                f11 = x10 - this.f10876b;
                            } else {
                                f10 = x10 - this.f10876b;
                                f11 = y10 - this.f10877c;
                            }
                            float fAbs = Math.abs(f10);
                            if (fAbs > this.f10875a && (!this.f10887m || fAbs > Math.abs(f11))) {
                                if (this.f10882h.showHeaderLoadingLayout() && f10 >= 1.0f && isReadyForPullStart()) {
                                    this.f10877c = y10;
                                    this.f10876b = x10;
                                    this.f10880f = true;
                                    if (this.f10882h == Mode.BOTH) {
                                        this.f10883i = Mode.PULL_FROM_START;
                                    }
                                } else if (this.f10882h.showFooterLoadingLayout() && f10 <= -1.0f && isReadyForPullEnd()) {
                                    this.f10877c = y10;
                                    this.f10876b = x10;
                                    this.f10880f = true;
                                    if (this.f10882h == Mode.BOTH) {
                                        this.f10883i = Mode.PULL_FROM_END;
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (b()) {
                float y11 = motionEvent.getY();
                this.f10879e = y11;
                this.f10877c = y11;
                float x11 = motionEvent.getX();
                this.f10878d = x11;
                this.f10876b = x11;
                this.f10880f = false;
            }
            return this.f10880f;
        }
        return true;
    }

    public void onPtrRestoreInstanceState(Bundle bundle) {
    }

    public void onPtrSaveInstanceState(Bundle bundle) {
    }

    public void onPullToRefresh() {
        int i10 = c.f10900c[this.f10883i.ordinal()];
        if (i10 == 1) {
            this.f10893s.pullToRefresh();
        } else {
            if (i10 != 2) {
                return;
            }
            this.f10892r.pullToRefresh();
        }
    }

    public final void onRefreshComplete() {
        if (isRefreshing()) {
            setState(State.RESET, new boolean[0]);
        }
    }

    public void onRefreshing(boolean z10) {
        if (this.f10882h.showHeaderLoadingLayout()) {
            this.f10892r.refreshing();
        }
        if (this.f10882h.showFooterLoadingLayout()) {
            this.f10893s.refreshing();
        }
        if (!z10) {
            callRefreshListener();
            return;
        }
        if (!this.f10885k) {
            smoothScrollTo(0);
            return;
        }
        a aVar = new a();
        int i10 = c.f10900c[this.f10883i.ordinal()];
        if (i10 == 1 || i10 == 3) {
            smoothScrollTo(getFooterSize(), aVar);
        } else {
            smoothScrollTo(-getHeaderSize(), aVar);
        }
    }

    public void onReleaseToRefresh() {
        int i10 = c.f10900c[this.f10883i.ordinal()];
        if (i10 == 1) {
            this.f10893s.releaseToRefresh();
        } else {
            if (i10 != 2) {
                return;
            }
            this.f10892r.releaseToRefresh();
        }
    }

    public void onReset() {
        this.f10880f = false;
        this.f10889o = true;
        this.f10892r.reset();
        this.f10893s.reset();
        smoothScrollTo(0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        setMode(Mode.mapIntToValue(bundle.getInt(STATE_MODE, 0)));
        this.f10883i = Mode.mapIntToValue(bundle.getInt(STATE_CURRENT_MODE, 0));
        this.f10886l = bundle.getBoolean(STATE_SCROLLING_REFRESHING_ENABLED, false);
        this.f10885k = bundle.getBoolean(STATE_SHOW_REFRESHING_VIEW, true);
        super.onRestoreInstanceState(bundle.getParcelable(STATE_SUPER));
        State stateMapIntToValue = State.mapIntToValue(bundle.getInt(STATE_STATE, 0));
        if (stateMapIntToValue == State.REFRESHING || stateMapIntToValue == State.MANUAL_REFRESHING) {
            setState(stateMapIntToValue, true);
        }
        onPtrRestoreInstanceState(bundle);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        onPtrSaveInstanceState(bundle);
        bundle.putInt(STATE_STATE, this.f10881g.getIntValue());
        bundle.putInt(STATE_MODE, this.f10882h.getIntValue());
        bundle.putInt(STATE_CURRENT_MODE, this.f10883i.getIntValue());
        bundle.putBoolean(STATE_SCROLLING_REFRESHING_ENABLED, this.f10886l);
        bundle.putBoolean(STATE_SHOW_REFRESHING_VIEW, this.f10885k);
        bundle.putParcelable(STATE_SUPER, super.onSaveInstanceState());
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        refreshLoadingViewsSize();
        refreshRefreshableViewSize(i10, i11);
        post(new b());
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f7  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f10;
        float f11;
        int iRound;
        int footerSize;
        if (isPullToRefreshEnabled()) {
            if (this.f10886l || !isRefreshing()) {
                if (motionEvent.getAction() != 0 || motionEvent.getEdgeFlags() == 0) {
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action == 1) {
                            if (this.f10880f) {
                                this.f10880f = false;
                                if (this.f10881g != State.RELEASE_TO_REFRESH && this.f10894t != null) {
                                    setState(State.REFRESHING, true);
                                    return true;
                                }
                                if (isRefreshing()) {
                                    smoothScrollTo(0);
                                    return true;
                                }
                                setState(State.RESET, new boolean[0]);
                                return true;
                            }
                        } else if (action != 2) {
                            if (action == 3) {
                                if (this.f10880f) {
                                    this.f10880f = false;
                                    if (this.f10881g != State.RELEASE_TO_REFRESH) {
                                    }
                                    if (isRefreshing()) {
                                        smoothScrollTo(0);
                                        return true;
                                    }
                                    setState(State.RESET, new boolean[0]);
                                    return true;
                                }
                            }
                        } else if (this.f10880f) {
                            this.f10877c = motionEvent.getY();
                            this.f10876b = motionEvent.getX();
                            if (c.f10898a[getPullToRefreshScrollDirection().ordinal()] != 1) {
                                f10 = this.f10879e;
                                f11 = this.f10877c;
                            } else {
                                f10 = this.f10878d;
                                f11 = this.f10876b;
                            }
                            int[] iArr = c.f10900c;
                            if (iArr[this.f10883i.ordinal()] != 1) {
                                iRound = Math.round(Math.min(f10 - f11, 0.0f) / FRICTION);
                                footerSize = getHeaderSize();
                            } else {
                                iRound = Math.round(Math.max(f10 - f11, 0.0f) / FRICTION);
                                footerSize = getFooterSize();
                            }
                            setHeaderScroll(iRound);
                            if (iRound != 0 && !isRefreshing()) {
                                float fAbs = Math.abs(iRound) / footerSize;
                                if (iArr[this.f10883i.ordinal()] != 1) {
                                    this.f10892r.onPull(fAbs);
                                } else {
                                    this.f10893s.onPull(fAbs);
                                }
                                State state = this.f10881g;
                                State state2 = State.PULL_TO_REFRESH;
                                if (state != state2 && footerSize >= Math.abs(iRound)) {
                                    setState(state2, new boolean[0]);
                                    return true;
                                }
                                if (this.f10881g == state2 && footerSize < Math.abs(iRound)) {
                                    setState(State.RELEASE_TO_REFRESH, new boolean[0]);
                                }
                            }
                        }
                    } else if (b()) {
                        float y10 = motionEvent.getY();
                        this.f10879e = y10;
                        this.f10877c = y10;
                        float x10 = motionEvent.getX();
                        this.f10878d = x10;
                        this.f10876b = x10;
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void refreshLoadingViewsSize() {
        int maximumPullScroll = (int) (getMaximumPullScroll() * 1.2f);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int i10 = c.f10898a[getPullToRefreshScrollDirection().ordinal()];
        if (i10 == 1) {
            if (this.f10882h.showHeaderLoadingLayout()) {
                this.f10892r.setWidth(maximumPullScroll);
                paddingLeft = -maximumPullScroll;
            } else {
                paddingLeft = 0;
            }
            if (this.f10882h.showFooterLoadingLayout()) {
                this.f10893s.setWidth(maximumPullScroll);
                paddingRight = -maximumPullScroll;
            } else {
                paddingRight = 0;
            }
        } else if (i10 == 2) {
            if (this.f10882h.showHeaderLoadingLayout()) {
                this.f10892r.setHeight(maximumPullScroll);
                paddingTop = -maximumPullScroll;
            } else {
                paddingTop = 0;
            }
            if (this.f10882h.showFooterLoadingLayout()) {
                this.f10893s.setHeight(maximumPullScroll);
                paddingBottom = -maximumPullScroll;
            } else {
                paddingBottom = 0;
            }
        }
        setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public final void refreshRefreshableViewSize(int i10, int i11) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f10884j.getLayoutParams();
        int i12 = c.f10898a[getPullToRefreshScrollDirection().ordinal()];
        if (i12 == 1) {
            if (layoutParams.width != i10) {
                layoutParams.width = i10;
                this.f10884j.requestLayout();
                return;
            }
            return;
        }
        if (i12 == 2 && layoutParams.height != i11) {
            layoutParams.height = i11;
            this.f10884j.requestLayout();
        }
    }

    public void setDisableScrollingWhileRefreshing(boolean z10) {
        setScrollingWhileRefreshingEnabled(!z10);
    }

    public final void setFilterTouchEvents(boolean z10) {
        this.f10887m = z10;
    }

    public final void setHeaderScroll(int i10) {
        int maximumPullScroll = getMaximumPullScroll();
        int iMin = Math.min(maximumPullScroll, Math.max(-maximumPullScroll, i10));
        if (this.f10889o) {
            if (iMin < 0) {
                this.f10892r.setVisibility(0);
            } else if (iMin > 0) {
                this.f10893s.setVisibility(0);
            } else {
                this.f10892r.setVisibility(4);
                this.f10893s.setVisibility(4);
            }
        }
        int i11 = c.f10898a[getPullToRefreshScrollDirection().ordinal()];
        if (i11 == 1) {
            scrollTo(iMin, 0);
        } else {
            if (i11 != 2) {
                return;
            }
            scrollTo(0, iMin);
        }
    }

    public void setLastUpdatedLabel(CharSequence charSequence) {
        getLoadingLayoutProxy().setLastUpdatedLabel(charSequence);
    }

    public void setLoadingDrawable(Drawable drawable) {
        getLoadingLayoutProxy().setLoadingDrawable(drawable);
    }

    public void setLoadingDrawableRight(Drawable drawable) {
        getLoadingLayoutProxy().setLoadingDrawableRight(drawable);
    }

    @Override // android.view.View
    public void setLongClickable(boolean z10) {
        getRefreshableView().setLongClickable(z10);
    }

    public final void setMode(Mode mode) {
        if (mode != this.f10882h) {
            this.f10882h = mode;
            updateUIForMode();
        }
    }

    public void setOnPullEventListener(e<T> eVar) {
    }

    public final void setOnRefreshListener(g<T> gVar) {
        this.f10894t = gVar;
    }

    public void setPullLabel(CharSequence charSequence) {
        getLoadingLayoutProxy().setPullLabel(charSequence);
    }

    public final void setPullToRefreshEnabled(boolean z10) {
        setMode(z10 ? Mode.getDefault() : Mode.DISABLED);
    }

    public final void setPullToRefreshOverScrollEnabled(boolean z10) {
        this.f10888n = z10;
    }

    public final void setRefreshing() {
        setRefreshing(true);
    }

    public void setRefreshingLabel(CharSequence charSequence) {
        getLoadingLayoutProxy().setRefreshingLabel(charSequence);
    }

    public void setReleaseLabel(CharSequence charSequence) {
        setReleaseLabel(charSequence, Mode.BOTH);
    }

    public void setScrollAnimationInterpolator(Interpolator interpolator) {
        this.f10890p = interpolator;
    }

    public final void setScrollingWhileRefreshingEnabled(boolean z10) {
        this.f10886l = z10;
    }

    public final void setShowViewWhileRefreshing(boolean z10) {
        this.f10885k = z10;
    }

    public final void setState(State state, boolean... zArr) {
        this.f10881g = state;
        int i10 = c.f10899b[state.ordinal()];
        if (i10 == 1) {
            onReset();
            return;
        }
        if (i10 == 2) {
            onPullToRefresh();
            return;
        }
        if (i10 == 3) {
            onReleaseToRefresh();
        } else if (i10 == 4 || i10 == 5) {
            onRefreshing(zArr[0]);
        }
    }

    public final void smoothScrollTo(int i10) {
        c(i10, getPullToRefreshScrollDuration(), 0L, null);
    }

    public final void smoothScrollToLonger(int i10) {
        c(i10, getPullToRefreshScrollDurationLonger(), 0L, null);
    }

    public void updateUIForMode() {
        LinearLayout.LayoutParams loadingLayoutLayoutParams = getLoadingLayoutLayoutParams();
        if (this == this.f10892r.getParent()) {
            removeView(this.f10892r);
        }
        if (this.f10882h.showHeaderLoadingLayout()) {
            addViewInternal(this.f10892r, 0, loadingLayoutLayoutParams);
        }
        if (this == this.f10893s.getParent()) {
            removeView(this.f10893s);
        }
        if (this.f10882h.showFooterLoadingLayout()) {
            addViewInternal(this.f10893s, loadingLayoutLayoutParams);
        }
        refreshLoadingViewsSize();
        Mode mode = this.f10882h;
        if (mode == Mode.BOTH) {
            mode = Mode.PULL_FROM_START;
        }
        this.f10883i = mode;
    }

    public final void addViewInternal(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, -1, layoutParams);
    }

    public final com.alibaba.felin.optional.pulltorefresh.a getLoadingLayoutProxy(boolean z10, boolean z11) {
        return createLoadingLayoutProxy(z10, z11);
    }

    public void setLoadingDrawable(Drawable drawable, Mode mode) {
        getLoadingLayoutProxy(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setLoadingDrawable(drawable);
    }

    public final void setOnRefreshListener(f<T> fVar) {
        this.f10894t = null;
    }

    public void setPullLabel(CharSequence charSequence, Mode mode) {
        getLoadingLayoutProxy(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setPullLabel(charSequence);
    }

    public final void setRefreshing(boolean z10) {
        if (isRefreshing()) {
            return;
        }
        setState(State.MANUAL_REFRESHING, z10);
    }

    public void setRefreshingLabel(CharSequence charSequence, Mode mode) {
        getLoadingLayoutProxy(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setRefreshingLabel(charSequence);
    }

    public void setReleaseLabel(CharSequence charSequence, Mode mode) {
        getLoadingLayoutProxy(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setReleaseLabel(charSequence);
    }

    public final void smoothScrollTo(int i10, h hVar) {
        c(i10, getPullToRefreshScrollDuration(), 0L, hVar);
    }

    public PullToRefreshBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10880f = false;
        this.f10881g = State.RESET;
        this.f10882h = Mode.getDefault();
        this.f10885k = true;
        this.f10886l = false;
        this.f10887m = true;
        this.f10888n = true;
        this.f10889o = true;
        this.f10891q = AnimationStyle.getDefault();
        a(context, attributeSet);
    }

    public PullToRefreshBase(Context context, Mode mode) {
        super(context);
        this.f10880f = false;
        this.f10881g = State.RESET;
        this.f10882h = Mode.getDefault();
        this.f10885k = true;
        this.f10886l = false;
        this.f10887m = true;
        this.f10888n = true;
        this.f10889o = true;
        this.f10891q = AnimationStyle.getDefault();
        this.f10882h = mode;
        a(context, null);
    }

    public PullToRefreshBase(Context context, Mode mode, AnimationStyle animationStyle) {
        super(context);
        this.f10880f = false;
        this.f10881g = State.RESET;
        this.f10882h = Mode.getDefault();
        this.f10885k = true;
        this.f10886l = false;
        this.f10887m = true;
        this.f10888n = true;
        this.f10889o = true;
        AnimationStyle.getDefault();
        this.f10882h = mode;
        this.f10891q = animationStyle;
        a(context, null);
    }
}
