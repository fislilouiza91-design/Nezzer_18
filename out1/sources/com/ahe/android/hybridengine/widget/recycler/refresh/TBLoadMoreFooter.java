package com.ahe.android.hybridengine.widget.recycler.refresh;

import android.content.Context;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class TBLoadMoreFooter extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected TBSwipeRefreshLayout.f mPushLoadMoreListener;

    public enum LoadMoreState {
        NONE,
        PUSH_TO_LOAD,
        RELEASE_TO_LOAD,
        LOADING
    }

    public TBLoadMoreFooter(Context context) {
        super(context);
    }

    public abstract void changeToState(LoadMoreState loadMoreState);

    public abstract LoadMoreState getCurrentState();

    public abstract TextView getLoadMoreTipView();

    public abstract void setLoadMoreTipColor(@ColorInt int i10);

    public abstract void setLoadMoreTips(String[] strArr);

    public abstract void setProgress(float f10);

    public void setPushLoadMoreListener(TBSwipeRefreshLayout.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1799583474")) {
            iSurgeon.surgeon$dispatch("1799583474", new Object[]{this, fVar});
        }
    }
}
