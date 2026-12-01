package com.alibaba.felin.optional.pulltorefresh;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.alibaba.felin.optional.pulltorefresh.internal.LoadingLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PullToRefreshListView extends PullToRefreshAdapterViewBase<ListView> {
    public LoadingLayout B;
    public LoadingLayout C;
    public FrameLayout D;
    public boolean E;

    public class InternalListView extends ListView implements com.alibaba.felin.optional.pulltorefresh.internal.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10915a;

        public InternalListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f10915a = false;
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            try {
                super.dispatchDraw(canvas);
            } catch (IndexOutOfBoundsException e10) {
                e10.printStackTrace();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            try {
                return super.dispatchTouchEvent(motionEvent);
            } catch (IndexOutOfBoundsException e10) {
                e10.printStackTrace();
                return false;
            }
        }

        @Override // android.widget.AdapterView
        public void setEmptyView(View view) {
            PullToRefreshListView.this.setEmptyView(view);
        }

        @Override // com.alibaba.felin.optional.pulltorefresh.internal.a
        public void setEmptyViewInternal(View view) {
            super.setEmptyView(view);
        }

        @Override // android.widget.AdapterView
        public void setAdapter(ListAdapter listAdapter) {
            if (PullToRefreshListView.this.D != null && !this.f10915a) {
                addFooterView(PullToRefreshListView.this.D, null, false);
                this.f10915a = true;
            }
            super.setAdapter(listAdapter);
        }
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10916a;

        static {
            int[] iArr = new int[PullToRefreshBase.Mode.values().length];
            f10916a = iArr;
            try {
                iArr[PullToRefreshBase.Mode.MANUAL_REFRESH_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10916a[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10916a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @TargetApi(9)
    public final class b extends InternalListView {
        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.view.View
        public final boolean overScrollBy(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10) {
            boolean zOverScrollBy = super.overScrollBy(i10, i11, i12, i13, i14, i15, i16, i17, z10);
            c.a(PullToRefreshListView.this, i10, i12, i11, i13, 0, 0, 1.0f, z10);
            return zOverScrollBy;
        }
    }

    public PullToRefreshListView(Context context) {
        super(context);
    }

    public ListView createListView(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public com.alibaba.felin.optional.pulltorefresh.b createLoadingLayoutProxy(boolean z10, boolean z11) {
        com.alibaba.felin.optional.pulltorefresh.b bVarCreateLoadingLayoutProxy = super.createLoadingLayoutProxy(z10, z11);
        if (this.E) {
            PullToRefreshBase.Mode mode = getMode();
            if (z10 && mode.showHeaderLoadingLayout()) {
                LoadingLayout loadingLayout = this.B;
                if (loadingLayout != null) {
                    bVarCreateLoadingLayoutProxy.f10923a.add(loadingLayout);
                } else {
                    bVarCreateLoadingLayoutProxy.getClass();
                }
            }
            if (z11 && mode.showFooterLoadingLayout()) {
                LoadingLayout loadingLayout2 = this.C;
                if (loadingLayout2 != null) {
                    bVarCreateLoadingLayoutProxy.f10923a.add(loadingLayout2);
                } else {
                    bVarCreateLoadingLayoutProxy.getClass();
                }
            }
        }
        return bVarCreateLoadingLayoutProxy;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshAdapterViewBase, com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public void handleStyledAttributes(TypedArray typedArray) {
        super.handleStyledAttributes(typedArray);
        boolean z10 = typedArray.getBoolean(11, true);
        this.E = z10;
        if (z10) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 1);
            FrameLayout frameLayout = new FrameLayout(getContext());
            LoadingLayout loadingLayoutCreateLoadingLayout = createLoadingLayout(getContext(), PullToRefreshBase.Mode.PULL_FROM_START, typedArray);
            this.B = loadingLayoutCreateLoadingLayout;
            loadingLayoutCreateLoadingLayout.setVisibility(8);
            frameLayout.addView(this.B, layoutParams);
            ((ListView) this.mRefreshableView).addHeaderView(frameLayout, null, false);
            this.D = new FrameLayout(getContext());
            LoadingLayout loadingLayoutCreateLoadingLayout2 = createLoadingLayout(getContext(), PullToRefreshBase.Mode.PULL_FROM_END, typedArray);
            this.C = loadingLayoutCreateLoadingLayout2;
            loadingLayoutCreateLoadingLayout2.setVisibility(8);
            this.D.addView(this.C, layoutParams);
            if (typedArray.hasValue(16)) {
                return;
            }
            setScrollingWhileRefreshingEnabled(true);
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshAdapterViewBase, com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public void onRefreshing(boolean z10) {
        LoadingLayout footerLayout;
        int scrollY;
        LoadingLayout loadingLayout;
        LoadingLayout loadingLayout2;
        int i10;
        ListAdapter adapter = ((ListView) this.mRefreshableView).getAdapter();
        if (!this.E || !getShowViewWhileRefreshing() || adapter == null || adapter.isEmpty()) {
            super.onRefreshing(z10);
            return;
        }
        super.onRefreshing(false);
        int i11 = a.f10916a[getCurrentMode().ordinal()];
        if (i11 == 1 || i11 == 2) {
            footerLayout = getFooterLayout();
            LoadingLayout loadingLayout3 = this.C;
            LoadingLayout loadingLayout4 = this.B;
            int count = ((ListView) this.mRefreshableView).getCount() - 1;
            scrollY = getScrollY() - getFooterSize();
            loadingLayout = loadingLayout3;
            loadingLayout2 = loadingLayout4;
            i10 = count;
        } else {
            footerLayout = getHeaderLayout();
            loadingLayout = this.B;
            loadingLayout2 = this.C;
            scrollY = getHeaderSize() + getScrollY();
            i10 = 0;
        }
        footerLayout.reset();
        footerLayout.hideAllViews();
        loadingLayout2.setVisibility(8);
        loadingLayout.setVisibility(0);
        loadingLayout.refreshing();
        if (z10) {
            disableLoadingLayoutVisibilityChanges();
            setHeaderScroll(scrollY);
            ((ListView) this.mRefreshableView).setSelection(i10);
            smoothScrollTo(0);
        }
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshAdapterViewBase, com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public void onReset() {
        LoadingLayout footerLayout;
        LoadingLayout loadingLayout;
        int i10;
        if (!this.E) {
            super.onReset();
            return;
        }
        int i11 = a.f10916a[getCurrentMode().ordinal()];
        int i12 = 0;
        int i13 = 1;
        if (i11 == 1 || i11 == 2) {
            footerLayout = getFooterLayout();
            loadingLayout = this.C;
            int count = ((ListView) this.mRefreshableView).getCount() - 1;
            int footerSize = getFooterSize();
            i13 = Math.abs(((ListView) this.mRefreshableView).getLastVisiblePosition() - count) <= 1 ? 1 : 0;
            i12 = count;
            i10 = footerSize;
        } else {
            footerLayout = getHeaderLayout();
            loadingLayout = this.B;
            i10 = -getHeaderSize();
            if (Math.abs(((ListView) this.mRefreshableView).getFirstVisiblePosition()) > 1) {
                i13 = 0;
            }
        }
        if (loadingLayout.getVisibility() == 0) {
            footerLayout.showInvisibleViews();
            loadingLayout.setVisibility(8);
            if (i13 != 0 && getState() != PullToRefreshBase.State.MANUAL_REFRESHING) {
                ((ListView) this.mRefreshableView).setSelection(i12);
                setHeaderScroll(i10);
            }
        }
        super.onReset();
    }

    public PullToRefreshListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public ListView createRefreshableView(Context context, AttributeSet attributeSet) {
        ListView listViewCreateListView = createListView(context, attributeSet);
        listViewCreateListView.setId(R.id.list);
        return listViewCreateListView;
    }

    public PullToRefreshListView(Context context, PullToRefreshBase.Mode mode) {
        super(context, mode);
    }

    public PullToRefreshListView(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.AnimationStyle animationStyle) {
        super(context, mode, animationStyle);
    }
}
