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
    public int f12984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f12985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f12986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f12987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public State f12990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Mode f12991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Mode f12992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FrameLayout f12993j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12994k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f12995l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12996m;
    T mRefreshableView;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12997n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12998o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Interpolator f12999p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AnimationStyle f13000q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LoadingLayout f13001r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LoadingLayout f13002s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public g<T> f13003t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PullToRefreshBase<T>.i f13004u;

    public enum AnimationStyle {
        ROTATE,
        FLIP;

        public static AnimationStyle getDefault() {
            return ROTATE;
        }

        public static AnimationStyle mapIntToValue(int i12) {
            return i12 != 1 ? ROTATE : FLIP;
        }

        public LoadingLayout createLoadingLayout(Context context, Mode mode, Orientation orientation, TypedArray typedArray) {
            return c.f13010d[ordinal()] != 2 ? new RotateLoadingLayout(context, mode, orientation, typedArray) : new FlipLoadingLayout(context, mode, orientation, typedArray);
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

        Mode(int i12) {
            this.mIntValue = i12;
        }

        public static Mode getDefault() {
            return PULL_FROM_START;
        }

        public static Mode mapIntToValue(int i12) {
            for (Mode mode : values()) {
                if (i12 == mode.getIntValue()) {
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

        State(int i12) {
            this.mIntValue = i12;
        }

        public static State mapIntToValue(int i12) {
            for (State state : values()) {
                if (i12 == state.getIntValue()) {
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
        public static final /* synthetic */ int[] f13007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f13008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f13009c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f13010d;

        static {
            int[] iArr = new int[AnimationStyle.values().length];
            f13010d = iArr;
            try {
                iArr[AnimationStyle.ROTATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13010d[AnimationStyle.FLIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Mode.values().length];
            f13009c = iArr2;
            try {
                iArr2[Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13009c[Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13009c[Mode.MANUAL_REFRESH_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13009c[Mode.BOTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[State.values().length];
            f13008b = iArr3;
            try {
                iArr3[State.RESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13008b[State.PULL_TO_REFRESH.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13008b[State.RELEASE_TO_REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13008b[State.REFRESHING.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13008b[State.MANUAL_REFRESHING.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13008b[State.OVERSCROLLING.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr4 = new int[Orientation.values().length];
            f13007a = iArr4;
            try {
                iArr4[Orientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13007a[Orientation.VERTICAL.ordinal()] = 2;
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
        public final Interpolator f13011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f13014d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final h f13015e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f13016f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f13017g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f13018h = -1;

        public i(int i12, int i13, long j12, h hVar) {
            this.f13013c = i12;
            this.f13012b = i13;
            this.f13011a = PullToRefreshBase.this.f12999p;
            this.f13014d = j12;
            this.f13015e = hVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j12 = this.f13017g;
            PullToRefreshBase pullToRefreshBase = PullToRefreshBase.this;
            int i12 = this.f13012b;
            if (j12 == -1) {
                this.f13017g = System.currentTimeMillis();
            } else {
                long jMax = Math.max(Math.min(((System.currentTimeMillis() - this.f13017g) * 1000) / this.f13014d, 1000L), 0L);
                int i13 = this.f13013c;
                int iRound = i13 - Math.round(this.f13011a.getInterpolation(jMax / 1000.0f) * (i13 - i12));
                this.f13018h = iRound;
                pullToRefreshBase.setHeaderScroll(iRound);
            }
            if (this.f13016f && i12 != this.f13018h) {
                pullToRefreshBase.postOnAnimation(this);
                return;
            }
            h hVar = this.f13015e;
            if (hVar != null) {
                hVar.a();
            }
        }
    }

    public PullToRefreshBase(Context context) {
        super(context);
        this.f12989f = false;
        this.f12990g = State.RESET;
        this.f12991h = Mode.getDefault();
        this.f12994k = true;
        this.f12995l = false;
        this.f12996m = true;
        this.f12997n = true;
        this.f12998o = true;
        this.f13000q = AnimationStyle.getDefault();
        a(context, null);
    }

    private LinearLayout.LayoutParams getLoadingLayoutLayoutParams() {
        return c.f13007a[getPullToRefreshScrollDirection().ordinal()] != 1 ? new LinearLayout.LayoutParams(-1, -2) : new LinearLayout.LayoutParams(-2, -1);
    }

    private int getMaximumPullScroll() {
        return c.f13007a[getPullToRefreshScrollDirection().ordinal()] != 1 ? Math.round(getHeight() / 2.0f) : Math.round(getWidth() / 2.0f);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        try {
            if (c.f13007a[getPullToRefreshScrollDirection().ordinal()] != 1) {
                setOrientation(1);
            } else {
                setOrientation(0);
            }
            setGravity(17);
            this.f12984a = ViewConfiguration.get(context).getScaledTouchSlop();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.S2);
            if (typedArrayObtainStyledAttributes.hasValue(12)) {
                this.f12991h = Mode.mapIntToValue(typedArrayObtainStyledAttributes.getInteger(12, 0));
            }
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                this.f13000q = AnimationStyle.mapIntToValue(typedArrayObtainStyledAttributes.getInteger(1, 0));
            }
            T t7 = (T) createRefreshableView(context, attributeSet);
            this.mRefreshableView = t7;
            FrameLayout frameLayout = new FrameLayout(context);
            this.f12993j = frameLayout;
            frameLayout.addView(t7, -1, -1);
            addViewInternal(this.f12993j, new LinearLayout.LayoutParams(-1, -1));
            this.f13001r = createLoadingLayout(context, Mode.PULL_FROM_START, typedArrayObtainStyledAttributes);
            this.f13002s = createLoadingLayout(context, Mode.PULL_FROM_END, typedArrayObtainStyledAttributes);
            if (typedArrayObtainStyledAttributes.hasValue(14)) {
                Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(14);
                if (drawable2 != null) {
                    this.mRefreshableView.setBackgroundDrawable(drawable2);
                }
            } else if (typedArrayObtainStyledAttributes.hasValue(0) && (drawable = typedArrayObtainStyledAttributes.getDrawable(0)) != null) {
                this.mRefreshableView.setBackgroundDrawable(drawable);
            }
            if (typedArrayObtainStyledAttributes.hasValue(13)) {
                this.f12997n = typedArrayObtainStyledAttributes.getBoolean(13, true);
            }
            if (typedArrayObtainStyledAttributes.hasValue(16)) {
                this.f12995l = typedArrayObtainStyledAttributes.getBoolean(16, false);
            }
            handleStyledAttributes(typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
            updateUIForMode();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i12, ViewGroup.LayoutParams layoutParams) {
        View refreshableView = getRefreshableView();
        if (!(refreshableView instanceof ViewGroup)) {
            throw new UnsupportedOperationException("Refreshable View is not a ViewGroup so can't addView");
        }
        ((ViewGroup) refreshableView).addView(view, i12, layoutParams);
    }

    public final void addViewInternal(View view, int i12, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i12, layoutParams);
    }

    public final boolean b() {
        int i12 = c.f13009c[this.f12991h.ordinal()];
        if (i12 == 1) {
            return isReadyForPullEnd();
        }
        if (i12 == 2) {
            return isReadyForPullStart();
        }
        if (i12 != 4) {
            return false;
        }
        return isReadyForPullEnd() || isReadyForPullStart();
    }

    public final void c(int i12, long j12, long j13, h hVar) {
        PullToRefreshBase<T>.i iVar = this.f13004u;
        if (iVar != null) {
            iVar.f13016f = false;
            PullToRefreshBase.this.removeCallbacks(iVar);
        }
        int scrollY = c.f13007a[getPullToRefreshScrollDirection().ordinal()] != 1 ? getScrollY() : getScrollX();
        if (scrollY != i12) {
            if (this.f12999p == null) {
                this.f12999p = new DecelerateInterpolator();
            }
            PullToRefreshBase<T>.i iVar2 = new i(scrollY, i12, j12, hVar);
            this.f13004u = iVar2;
            if (j13 > 0) {
                postDelayed(iVar2, j13);
            } else {
                post(iVar2);
            }
        }
    }

    public void callRefreshListener() {
        g<T> gVar = this.f13003t;
        if (gVar != null) {
            ((PullToRefreshWebView.a) gVar).getClass();
            ((WebView) getRefreshableView()).reload();
        }
    }

    public LoadingLayout createLoadingLayout(Context context, Mode mode, TypedArray typedArray) {
        LoadingLayout loadingLayoutCreateLoadingLayout = this.f13000q.createLoadingLayout(context, mode, getPullToRefreshScrollDirection(), typedArray);
        loadingLayoutCreateLoadingLayout.setVisibility(4);
        return loadingLayoutCreateLoadingLayout;
    }

    public com.alibaba.felin.optional.pulltorefresh.b createLoadingLayoutProxy(boolean z12, boolean z13) {
        LoadingLayout loadingLayout;
        LoadingLayout loadingLayout2;
        com.alibaba.felin.optional.pulltorefresh.b bVar = new com.alibaba.felin.optional.pulltorefresh.b();
        HashSet<LoadingLayout> hashSet = bVar.f13032a;
        if (z12 && this.f12991h.showHeaderLoadingLayout() && (loadingLayout2 = this.f13001r) != null) {
            hashSet.add(loadingLayout2);
        }
        if (z13 && this.f12991h.showFooterLoadingLayout() && (loadingLayout = this.f13002s) != null) {
            hashSet.add(loadingLayout);
        }
        return bVar;
    }

    public abstract T createRefreshableView(Context context, AttributeSet attributeSet);

    public final boolean demo() {
        if (this.f12991h.showHeaderLoadingLayout() && isReadyForPullStart()) {
            c((-getHeaderSize()) * 2, 200L, 0L, new com.alibaba.felin.optional.pulltorefresh.d(this));
            return true;
        }
        if (!this.f12991h.showFooterLoadingLayout() || !isReadyForPullEnd()) {
            return false;
        }
        c(getFooterSize() * 2, 200L, 0L, new com.alibaba.felin.optional.pulltorefresh.d(this));
        return true;
    }

    public final void disableLoadingLayoutVisibilityChanges() {
        this.f12998o = false;
    }

    public final Mode getCurrentMode() {
        return this.f12992i;
    }

    public final boolean getFilterTouchEvents() {
        return this.f12996m;
    }

    public final LoadingLayout getFooterLayout() {
        return this.f13002s;
    }

    public final int getFooterSize() {
        return this.f13002s.getContentSize();
    }

    public final LoadingLayout getHeaderLayout() {
        return this.f13001r;
    }

    public final int getHeaderSize() {
        return this.f13001r.getContentSize();
    }

    public final com.alibaba.felin.optional.pulltorefresh.a getLoadingLayoutProxy() {
        return getLoadingLayoutProxy(true, true);
    }

    public final Mode getMode() {
        return this.f12991h;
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
        return this.f12993j;
    }

    public final boolean getShowViewWhileRefreshing() {
        return this.f12994k;
    }

    public final State getState() {
        return this.f12990g;
    }

    public void handleStyledAttributes(TypedArray typedArray) {
    }

    public final boolean isDisableScrollingWhileRefreshing() {
        return !isScrollingWhileRefreshingEnabled();
    }

    public final boolean isPullToRefreshEnabled() {
        return this.f12991h.permitsPullToRefresh();
    }

    public boolean isPullToRefreshOverScrollEnabled() {
        return this.f12997n && this.mRefreshableView.getOverScrollMode() != 2;
    }

    public abstract boolean isReadyForPullEnd();

    public abstract boolean isReadyForPullStart();

    public final boolean isRefreshing() {
        State state = this.f12990g;
        return state == State.REFRESHING || state == State.MANUAL_REFRESHING;
    }

    public final boolean isScrollingWhileRefreshingEnabled() {
        return this.f12995l;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f12;
        float f13;
        if (!isPullToRefreshEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f12989f = false;
            return false;
        }
        if (action == 0 || !this.f12989f) {
            if (action != 0) {
                if (action == 2) {
                    if (this.f12995l || !isRefreshing()) {
                        if (b()) {
                            float y12 = motionEvent.getY();
                            float x12 = motionEvent.getX();
                            if (c.f13007a[getPullToRefreshScrollDirection().ordinal()] != 1) {
                                f12 = y12 - this.f12986c;
                                f13 = x12 - this.f12985b;
                            } else {
                                f12 = x12 - this.f12985b;
                                f13 = y12 - this.f12986c;
                            }
                            float fAbs = Math.abs(f12);
                            if (fAbs > this.f12984a && (!this.f12996m || fAbs > Math.abs(f13))) {
                                if (this.f12991h.showHeaderLoadingLayout() && f12 >= 1.0f && isReadyForPullStart()) {
                                    this.f12986c = y12;
                                    this.f12985b = x12;
                                    this.f12989f = true;
                                    if (this.f12991h == Mode.BOTH) {
                                        this.f12992i = Mode.PULL_FROM_START;
                                    }
                                } else if (this.f12991h.showFooterLoadingLayout() && f12 <= -1.0f && isReadyForPullEnd()) {
                                    this.f12986c = y12;
                                    this.f12985b = x12;
                                    this.f12989f = true;
                                    if (this.f12991h == Mode.BOTH) {
                                        this.f12992i = Mode.PULL_FROM_END;
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (b()) {
                float y13 = motionEvent.getY();
                this.f12988e = y13;
                this.f12986c = y13;
                float x13 = motionEvent.getX();
                this.f12987d = x13;
                this.f12985b = x13;
                this.f12989f = false;
            }
            return this.f12989f;
        }
        return true;
    }

    public void onPtrRestoreInstanceState(Bundle bundle) {
    }

    public void onPtrSaveInstanceState(Bundle bundle) {
    }

    public void onPullToRefresh() {
        int i12 = c.f13009c[this.f12992i.ordinal()];
        if (i12 == 1) {
            this.f13002s.pullToRefresh();
        } else {
            if (i12 != 2) {
                return;
            }
            this.f13001r.pullToRefresh();
        }
    }

    public final void onRefreshComplete() {
        if (isRefreshing()) {
            setState(State.RESET, new boolean[0]);
        }
    }

    public void onRefreshing(boolean z12) {
        if (this.f12991h.showHeaderLoadingLayout()) {
            this.f13001r.refreshing();
        }
        if (this.f12991h.showFooterLoadingLayout()) {
            this.f13002s.refreshing();
        }
        if (!z12) {
            callRefreshListener();
            return;
        }
        if (!this.f12994k) {
            smoothScrollTo(0);
            return;
        }
        a aVar = new a();
        int i12 = c.f13009c[this.f12992i.ordinal()];
        if (i12 == 1 || i12 == 3) {
            smoothScrollTo(getFooterSize(), aVar);
        } else {
            smoothScrollTo(-getHeaderSize(), aVar);
        }
    }

    public void onReleaseToRefresh() {
        int i12 = c.f13009c[this.f12992i.ordinal()];
        if (i12 == 1) {
            this.f13002s.releaseToRefresh();
        } else {
            if (i12 != 2) {
                return;
            }
            this.f13001r.releaseToRefresh();
        }
    }

    public void onReset() {
        this.f12989f = false;
        this.f12998o = true;
        this.f13001r.reset();
        this.f13002s.reset();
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
        this.f12992i = Mode.mapIntToValue(bundle.getInt(STATE_CURRENT_MODE, 0));
        this.f12995l = bundle.getBoolean(STATE_SCROLLING_REFRESHING_ENABLED, false);
        this.f12994k = bundle.getBoolean(STATE_SHOW_REFRESHING_VIEW, true);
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
        bundle.putInt(STATE_STATE, this.f12990g.getIntValue());
        bundle.putInt(STATE_MODE, this.f12991h.getIntValue());
        bundle.putInt(STATE_CURRENT_MODE, this.f12992i.getIntValue());
        bundle.putBoolean(STATE_SCROLLING_REFRESHING_ENABLED, this.f12995l);
        bundle.putBoolean(STATE_SHOW_REFRESHING_VIEW, this.f12994k);
        bundle.putParcelable(STATE_SUPER, super.onSaveInstanceState());
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        refreshLoadingViewsSize();
        refreshRefreshableViewSize(i12, i13);
        post(new b());
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f7  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f12;
        float f13;
        int iRound;
        int footerSize;
        if (isPullToRefreshEnabled()) {
            if (this.f12995l || !isRefreshing()) {
                if (motionEvent.getAction() != 0 || motionEvent.getEdgeFlags() == 0) {
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action == 1) {
                            if (this.f12989f) {
                                this.f12989f = false;
                                if (this.f12990g != State.RELEASE_TO_REFRESH && this.f13003t != null) {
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
                                if (this.f12989f) {
                                    this.f12989f = false;
                                    if (this.f12990g != State.RELEASE_TO_REFRESH) {
                                    }
                                    if (isRefreshing()) {
                                        smoothScrollTo(0);
                                        return true;
                                    }
                                    setState(State.RESET, new boolean[0]);
                                    return true;
                                }
                            }
                        } else if (this.f12989f) {
                            this.f12986c = motionEvent.getY();
                            this.f12985b = motionEvent.getX();
                            if (c.f13007a[getPullToRefreshScrollDirection().ordinal()] != 1) {
                                f12 = this.f12988e;
                                f13 = this.f12986c;
                            } else {
                                f12 = this.f12987d;
                                f13 = this.f12985b;
                            }
                            int[] iArr = c.f13009c;
                            if (iArr[this.f12992i.ordinal()] != 1) {
                                iRound = Math.round(Math.min(f12 - f13, 0.0f) / 2.0f);
                                footerSize = getHeaderSize();
                            } else {
                                iRound = Math.round(Math.max(f12 - f13, 0.0f) / 2.0f);
                                footerSize = getFooterSize();
                            }
                            setHeaderScroll(iRound);
                            if (iRound != 0 && !isRefreshing()) {
                                float fAbs = Math.abs(iRound) / footerSize;
                                if (iArr[this.f12992i.ordinal()] != 1) {
                                    this.f13001r.onPull(fAbs);
                                } else {
                                    this.f13002s.onPull(fAbs);
                                }
                                State state = this.f12990g;
                                State state2 = State.PULL_TO_REFRESH;
                                if (state != state2 && footerSize >= Math.abs(iRound)) {
                                    setState(state2, new boolean[0]);
                                    return true;
                                }
                                if (this.f12990g == state2 && footerSize < Math.abs(iRound)) {
                                    setState(State.RELEASE_TO_REFRESH, new boolean[0]);
                                }
                            }
                        }
                    } else if (b()) {
                        float y12 = motionEvent.getY();
                        this.f12988e = y12;
                        this.f12986c = y12;
                        float x12 = motionEvent.getX();
                        this.f12987d = x12;
                        this.f12985b = x12;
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
        int i12 = c.f13007a[getPullToRefreshScrollDirection().ordinal()];
        if (i12 == 1) {
            if (this.f12991h.showHeaderLoadingLayout()) {
                this.f13001r.setWidth(maximumPullScroll);
                paddingLeft = -maximumPullScroll;
            } else {
                paddingLeft = 0;
            }
            if (this.f12991h.showFooterLoadingLayout()) {
                this.f13002s.setWidth(maximumPullScroll);
                paddingRight = -maximumPullScroll;
            } else {
                paddingRight = 0;
            }
        } else if (i12 == 2) {
            if (this.f12991h.showHeaderLoadingLayout()) {
                this.f13001r.setHeight(maximumPullScroll);
                paddingTop = -maximumPullScroll;
            } else {
                paddingTop = 0;
            }
            if (this.f12991h.showFooterLoadingLayout()) {
                this.f13002s.setHeight(maximumPullScroll);
                paddingBottom = -maximumPullScroll;
            } else {
                paddingBottom = 0;
            }
        }
        setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public final void refreshRefreshableViewSize(int i12, int i13) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f12993j.getLayoutParams();
        int i14 = c.f13007a[getPullToRefreshScrollDirection().ordinal()];
        if (i14 == 1) {
            if (layoutParams.width != i12) {
                layoutParams.width = i12;
                this.f12993j.requestLayout();
                return;
            }
            return;
        }
        if (i14 == 2 && layoutParams.height != i13) {
            layoutParams.height = i13;
            this.f12993j.requestLayout();
        }
    }

    public void setDisableScrollingWhileRefreshing(boolean z12) {
        setScrollingWhileRefreshingEnabled(!z12);
    }

    public final void setFilterTouchEvents(boolean z12) {
        this.f12996m = z12;
    }

    public final void setHeaderScroll(int i12) {
        int maximumPullScroll = getMaximumPullScroll();
        int iMin = Math.min(maximumPullScroll, Math.max(-maximumPullScroll, i12));
        if (this.f12998o) {
            if (iMin < 0) {
                this.f13001r.setVisibility(0);
            } else if (iMin > 0) {
                this.f13002s.setVisibility(0);
            } else {
                this.f13001r.setVisibility(4);
                this.f13002s.setVisibility(4);
            }
        }
        int i13 = c.f13007a[getPullToRefreshScrollDirection().ordinal()];
        if (i13 == 1) {
            scrollTo(iMin, 0);
        } else {
            if (i13 != 2) {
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
    public void setLongClickable(boolean z12) {
        getRefreshableView().setLongClickable(z12);
    }

    public final void setMode(Mode mode) {
        if (mode != this.f12991h) {
            this.f12991h = mode;
            updateUIForMode();
        }
    }

    public void setOnPullEventListener(e<T> eVar) {
    }

    public final void setOnRefreshListener(g<T> gVar) {
        this.f13003t = gVar;
    }

    public void setPullLabel(CharSequence charSequence) {
        getLoadingLayoutProxy().setPullLabel(charSequence);
    }

    public final void setPullToRefreshEnabled(boolean z12) {
        setMode(z12 ? Mode.getDefault() : Mode.DISABLED);
    }

    public final void setPullToRefreshOverScrollEnabled(boolean z12) {
        this.f12997n = z12;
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
        this.f12999p = interpolator;
    }

    public final void setScrollingWhileRefreshingEnabled(boolean z12) {
        this.f12995l = z12;
    }

    public final void setShowViewWhileRefreshing(boolean z12) {
        this.f12994k = z12;
    }

    public final void setState(State state, boolean... zArr) {
        this.f12990g = state;
        int i12 = c.f13008b[state.ordinal()];
        if (i12 == 1) {
            onReset();
            return;
        }
        if (i12 == 2) {
            onPullToRefresh();
            return;
        }
        if (i12 == 3) {
            onReleaseToRefresh();
        } else if (i12 == 4 || i12 == 5) {
            onRefreshing(zArr[0]);
        }
    }

    public final void smoothScrollTo(int i12) {
        c(i12, getPullToRefreshScrollDuration(), 0L, null);
    }

    public final void smoothScrollToLonger(int i12) {
        c(i12, getPullToRefreshScrollDurationLonger(), 0L, null);
    }

    public void updateUIForMode() {
        LinearLayout.LayoutParams loadingLayoutLayoutParams = getLoadingLayoutLayoutParams();
        if (this == this.f13001r.getParent()) {
            removeView(this.f13001r);
        }
        if (this.f12991h.showHeaderLoadingLayout()) {
            addViewInternal(this.f13001r, 0, loadingLayoutLayoutParams);
        }
        if (this == this.f13002s.getParent()) {
            removeView(this.f13002s);
        }
        if (this.f12991h.showFooterLoadingLayout()) {
            addViewInternal(this.f13002s, loadingLayoutLayoutParams);
        }
        refreshLoadingViewsSize();
        Mode mode = this.f12991h;
        if (mode == Mode.BOTH) {
            mode = Mode.PULL_FROM_START;
        }
        this.f12992i = mode;
    }

    public final void addViewInternal(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, -1, layoutParams);
    }

    public final com.alibaba.felin.optional.pulltorefresh.a getLoadingLayoutProxy(boolean z12, boolean z13) {
        return createLoadingLayoutProxy(z12, z13);
    }

    public void setLoadingDrawable(Drawable drawable, Mode mode) {
        getLoadingLayoutProxy(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setLoadingDrawable(drawable);
    }

    public final void setOnRefreshListener(f<T> fVar) {
        this.f13003t = null;
    }

    public void setPullLabel(CharSequence charSequence, Mode mode) {
        getLoadingLayoutProxy(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setPullLabel(charSequence);
    }

    public final void setRefreshing(boolean z12) {
        if (isRefreshing()) {
            return;
        }
        setState(State.MANUAL_REFRESHING, z12);
    }

    public void setRefreshingLabel(CharSequence charSequence, Mode mode) {
        getLoadingLayoutProxy(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setRefreshingLabel(charSequence);
    }

    public void setReleaseLabel(CharSequence charSequence, Mode mode) {
        getLoadingLayoutProxy(mode.showHeaderLoadingLayout(), mode.showFooterLoadingLayout()).setReleaseLabel(charSequence);
    }

    public final void smoothScrollTo(int i12, h hVar) {
        c(i12, getPullToRefreshScrollDuration(), 0L, hVar);
    }

    public PullToRefreshBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12989f = false;
        this.f12990g = State.RESET;
        this.f12991h = Mode.getDefault();
        this.f12994k = true;
        this.f12995l = false;
        this.f12996m = true;
        this.f12997n = true;
        this.f12998o = true;
        this.f13000q = AnimationStyle.getDefault();
        a(context, attributeSet);
    }

    public PullToRefreshBase(Context context, Mode mode) {
        super(context);
        this.f12989f = false;
        this.f12990g = State.RESET;
        this.f12991h = Mode.getDefault();
        this.f12994k = true;
        this.f12995l = false;
        this.f12996m = true;
        this.f12997n = true;
        this.f12998o = true;
        this.f13000q = AnimationStyle.getDefault();
        this.f12991h = mode;
        a(context, null);
    }

    public PullToRefreshBase(Context context, Mode mode, AnimationStyle animationStyle) {
        super(context);
        this.f12989f = false;
        this.f12990g = State.RESET;
        this.f12991h = Mode.getDefault();
        this.f12994k = true;
        this.f12995l = false;
        this.f12996m = true;
        this.f12997n = true;
        this.f12998o = true;
        AnimationStyle.getDefault();
        this.f12991h = mode;
        this.f13000q = animationStyle;
        a(context, null);
    }
}
