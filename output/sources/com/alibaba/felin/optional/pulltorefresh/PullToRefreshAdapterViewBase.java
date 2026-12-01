package com.alibaba.felin.optional.pulltorefresh;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import com.alibaba.felin.optional.pulltorefresh.internal.IndicatorLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class PullToRefreshAdapterViewBase<T extends AbsListView> extends PullToRefreshBase<T> implements AbsListView.OnScrollListener {
    public boolean A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AbsListView.OnScrollListener f12978v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View f12979w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public IndicatorLayout f12980x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public IndicatorLayout f12981y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f12982z;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12983a;

        static {
            int[] iArr = new int[PullToRefreshBase.Mode.values().length];
            f12983a = iArr;
            try {
                iArr[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12983a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public PullToRefreshAdapterViewBase(Context context) {
        super(context);
        this.A = true;
        ((AbsListView) this.mRefreshableView).setOnScrollListener(this);
    }

    private boolean getShowIndicatorInternal() {
        return this.f12982z && isPullToRefreshEnabled();
    }

    public final void d() {
        IndicatorLayout indicatorLayout;
        IndicatorLayout indicatorLayout2;
        PullToRefreshBase.Mode mode = getMode();
        FrameLayout refreshableViewWrapper = getRefreshableViewWrapper();
        if (mode.showHeaderLoadingLayout() && this.f12980x == null) {
            this.f12980x = new IndicatorLayout(getContext(), PullToRefreshBase.Mode.PULL_FROM_START);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.rightMargin = getResources().getDimensionPixelSize(2131165952);
            layoutParams.gravity = 53;
            refreshableViewWrapper.addView(this.f12980x, layoutParams);
        } else if (!mode.showHeaderLoadingLayout() && (indicatorLayout = this.f12980x) != null) {
            refreshableViewWrapper.removeView(indicatorLayout);
            this.f12980x = null;
        }
        if (mode.showFooterLoadingLayout() && this.f12981y == null) {
            this.f12981y = new IndicatorLayout(getContext(), PullToRefreshBase.Mode.PULL_FROM_END);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.rightMargin = getResources().getDimensionPixelSize(2131165952);
            layoutParams2.gravity = 85;
            refreshableViewWrapper.addView(this.f12981y, layoutParams2);
            return;
        }
        if (mode.showFooterLoadingLayout() || (indicatorLayout2 = this.f12981y) == null) {
            return;
        }
        refreshableViewWrapper.removeView(indicatorLayout2);
        this.f12981y = null;
    }

    public final void e() {
        if (this.f12980x != null) {
            getRefreshableViewWrapper().removeView(this.f12980x);
            this.f12980x = null;
        }
        if (this.f12981y != null) {
            getRefreshableViewWrapper().removeView(this.f12981y);
            this.f12981y = null;
        }
    }

    public final void f() {
        if (this.f12980x != null) {
            if (isRefreshing() || !isReadyForPullStart()) {
                if (this.f12980x.isVisible()) {
                    this.f12980x.hide();
                }
            } else if (!this.f12980x.isVisible()) {
                this.f12980x.show();
            }
        }
        if (this.f12981y != null) {
            if (isRefreshing() || !isReadyForPullEnd()) {
                if (this.f12981y.isVisible()) {
                    this.f12981y.hide();
                }
            } else {
                if (this.f12981y.isVisible()) {
                    return;
                }
                this.f12981y.show();
            }
        }
    }

    public boolean getShowIndicator() {
        return this.f12982z;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public void handleStyledAttributes(TypedArray typedArray) {
        this.f12982z = typedArray.getBoolean(17, !isPullToRefreshOverScrollEnabled());
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public boolean isReadyForPullEnd() {
        Adapter adapter = ((AbsListView) this.mRefreshableView).getAdapter();
        if (adapter == null || adapter.isEmpty()) {
            return true;
        }
        int count = ((AbsListView) this.mRefreshableView).getCount();
        int lastVisiblePosition = ((AbsListView) this.mRefreshableView).getLastVisiblePosition();
        if (lastVisiblePosition < count - 2) {
            return false;
        }
        View childAt = ((AbsListView) this.mRefreshableView).getChildAt(lastVisiblePosition - ((AbsListView) this.mRefreshableView).getFirstVisiblePosition());
        return childAt != null && childAt.getBottom() <= ((AbsListView) this.mRefreshableView).getBottom();
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public boolean isReadyForPullStart() {
        View childAt;
        Adapter adapter = ((AbsListView) this.mRefreshableView).getAdapter();
        return adapter == null || adapter.isEmpty() || (((AbsListView) this.mRefreshableView).getFirstVisiblePosition() <= 1 && (childAt = ((AbsListView) this.mRefreshableView).getChildAt(0)) != null && childAt.getTop() >= ((AbsListView) this.mRefreshableView).getTop());
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public void onPullToRefresh() {
        super.onPullToRefresh();
        if (getShowIndicatorInternal()) {
            int i12 = a.f12983a[getCurrentMode().ordinal()];
            if (i12 == 1) {
                this.f12981y.pullToRefresh();
            } else {
                if (i12 != 2) {
                    return;
                }
                this.f12980x.pullToRefresh();
            }
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public void onRefreshing(boolean z12) {
        super.onRefreshing(z12);
        if (getShowIndicatorInternal()) {
            f();
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public void onReleaseToRefresh() {
        super.onReleaseToRefresh();
        if (getShowIndicatorInternal()) {
            int i12 = a.f12983a[getCurrentMode().ordinal()];
            if (i12 == 1) {
                this.f12981y.releaseToRefresh();
            } else {
                if (i12 != 2) {
                    return;
                }
                this.f12980x.releaseToRefresh();
            }
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public void onReset() {
        super.onReset();
        if (getShowIndicatorInternal()) {
            f();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i12, int i13, int i14) {
        if (getShowIndicatorInternal()) {
            f();
        }
        AbsListView.OnScrollListener onScrollListener = this.f12978v;
        if (onScrollListener != null) {
            onScrollListener.onScroll(absListView, i12, i13, i14);
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i12, int i13, int i14, int i15) {
        super.onScrollChanged(i12, i13, i14, i15);
        View view = this.f12979w;
        if (view == null || this.A) {
            return;
        }
        view.scrollTo(-i12, -i13);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i12) {
        AbsListView.OnScrollListener onScrollListener = this.f12978v;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i12);
        }
    }

    public void setAdapter(ListAdapter listAdapter) {
        ((AdapterView) this.mRefreshableView).setAdapter(listAdapter);
    }

    public final void setEmptyView(View view) {
        FrameLayout.LayoutParams layoutParams;
        FrameLayout refreshableViewWrapper = getRefreshableViewWrapper();
        if (view != null) {
            view.setClickable(true);
            ViewParent parent = view.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(view);
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams = new FrameLayout.LayoutParams(layoutParams2);
                if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    layoutParams.gravity = ((LinearLayout.LayoutParams) layoutParams2).gravity;
                } else {
                    layoutParams.gravity = 17;
                }
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                refreshableViewWrapper.addView(view, layoutParams);
            } else {
                refreshableViewWrapper.addView(view);
            }
        }
        T t7 = this.mRefreshableView;
        if (t7 instanceof com.alibaba.felin.optional.pulltorefresh.internal.a) {
            ((com.alibaba.felin.optional.pulltorefresh.internal.a) t7).setEmptyViewInternal(view);
        } else {
            ((AbsListView) t7).setEmptyView(view);
        }
        this.f12979w = view;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        ((AbsListView) this.mRefreshableView).setOnItemClickListener(onItemClickListener);
    }

    public final void setOnLastItemVisibleListener(PullToRefreshBase.d dVar) {
    }

    public final void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.f12978v = onScrollListener;
    }

    public final void setScrollEmptyView(boolean z12) {
        this.A = z12;
    }

    public void setShowIndicator(boolean z12) {
        this.f12982z = z12;
        if (getShowIndicatorInternal()) {
            d();
        } else {
            e();
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public void updateUIForMode() {
        super.updateUIForMode();
        if (getShowIndicatorInternal()) {
            d();
        } else {
            e();
        }
    }

    public PullToRefreshAdapterViewBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A = true;
        ((AbsListView) this.mRefreshableView).setOnScrollListener(this);
    }

    public PullToRefreshAdapterViewBase(Context context, PullToRefreshBase.Mode mode) {
        super(context, mode);
        this.A = true;
        ((AbsListView) this.mRefreshableView).setOnScrollListener(this);
    }

    public PullToRefreshAdapterViewBase(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.AnimationStyle animationStyle) {
        super(context, mode, animationStyle);
        this.A = true;
        ((AbsListView) this.mRefreshableView).setOnScrollListener(this);
    }
}
