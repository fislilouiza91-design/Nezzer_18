package com.alibaba.felin.optional.pulltorefresh;

import android.content.Context;
import android.util.AttributeSet;
import com.alibaba.felin.core.recycler.ExtendedRecyclerView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PullToRefreshRecyclerView extends PullToRefreshBase<ExtendedRecyclerView> {
    public PullToRefreshRecyclerView(Context context) {
        super(context);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.VERTICAL;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public boolean isReadyForPullEnd() {
        T t7 = this.mRefreshableView;
        if (t7 != 0 && ((ExtendedRecyclerView) t7).getAdapter() != null && ((ExtendedRecyclerView) this.mRefreshableView).getAdapter().getItemCount() != 0) {
            T t10 = this.mRefreshableView;
            if (((ExtendedRecyclerView) t10).getChildAdapterPosition(((ExtendedRecyclerView) t10).getChildAt(((ExtendedRecyclerView) t10).getChildCount() - 1)) >= ((ExtendedRecyclerView) this.mRefreshableView).getAdapter().getItemCount() - 1) {
                T t11 = this.mRefreshableView;
                if (((ExtendedRecyclerView) t11).getChildAt(((ExtendedRecyclerView) t11).getChildCount() - 1).getBottom() <= ((ExtendedRecyclerView) this.mRefreshableView).getBottom()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public boolean isReadyForPullStart() {
        T t7 = this.mRefreshableView;
        if (t7 != 0 && ((ExtendedRecyclerView) t7).getAdapter() != null && ((ExtendedRecyclerView) this.mRefreshableView).getAdapter().getItemCount() != 0) {
            if (((ExtendedRecyclerView) this.mRefreshableView).getChildCount() <= 0) {
                return true;
            }
            T t10 = this.mRefreshableView;
            if (((ExtendedRecyclerView) t10).getChildPosition(((ExtendedRecyclerView) t10).getChildAt(0)) == 0 && ((ExtendedRecyclerView) this.mRefreshableView).getChildAt(0).getTop() == ((ExtendedRecyclerView) this.mRefreshableView).getPaddingTop()) {
                return true;
            }
        }
        return false;
    }

    public PullToRefreshRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase
    public ExtendedRecyclerView createRefreshableView(Context context, AttributeSet attributeSet) {
        ExtendedRecyclerView extendedRecyclerView = new ExtendedRecyclerView(context, attributeSet);
        extendedRecyclerView.setId(2131365753);
        return extendedRecyclerView;
    }

    public PullToRefreshRecyclerView(Context context, PullToRefreshBase.Mode mode) {
        super(context, mode);
    }

    public PullToRefreshRecyclerView(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.AnimationStyle animationStyle) {
        super(context, mode, animationStyle);
    }
}
