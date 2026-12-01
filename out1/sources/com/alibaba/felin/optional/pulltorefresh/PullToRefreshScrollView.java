package com.alibaba.felin.optional.pulltorefresh;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.felin.core.scrollviewplus.ObservableScrollView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PullToRefreshScrollView extends PullToRefreshBase<ObservableScrollView> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a f10918v;

    @TargetApi(9)
    public final class a extends ObservableScrollView {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.view.View
        public final boolean overScrollBy(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10) {
            boolean zOverScrollBy = super.overScrollBy(i10, i11, i12, i13, i14, i15, i16, i17, z10);
            c.a(PullToRefreshScrollView.this, i10, i12, i11, i13, getChildCount() > 0 ? Math.max(0, getChildAt(0).getHeight() - ((getHeight() - getPaddingBottom()) - getPaddingTop())) : 0, 0, 1.0f, z10);
            return zOverScrollBy;
        }
    }

    public PullToRefreshScrollView(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.AnimationStyle animationStyle) {
        super(context, mode, animationStyle);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public boolean isPullToRefreshOverScrollEnabled() {
        return false;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public boolean isReadyForPullEnd() {
        View childAt = ((ObservableScrollView) this.mRefreshableView).getChildAt(0);
        return childAt != null && ((ObservableScrollView) this.mRefreshableView).getScrollY() >= childAt.getHeight() - getHeight();
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public boolean isReadyForPullStart() {
        return ((ObservableScrollView) this.mRefreshableView).getScrollY() == 0;
    }

    public void setScrollViewCallbacks(com.alibaba.felin.core.scrollviewplus.a aVar) {
        a aVar2 = this.f10918v;
        if (aVar2 != null) {
            aVar2.setScrollViewCallbacks(aVar);
        }
    }

    public PullToRefreshScrollView(Context context, PullToRefreshBase.Mode mode) {
        super(context, mode);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public ObservableScrollView createRefreshableView(Context context, AttributeSet attributeSet) {
        a aVar = new a(context, attributeSet);
        this.f10918v = aVar;
        aVar.setId(2131366221);
        return this.f10918v;
    }

    public PullToRefreshScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PullToRefreshScrollView(Context context) {
        super(context);
    }
}
