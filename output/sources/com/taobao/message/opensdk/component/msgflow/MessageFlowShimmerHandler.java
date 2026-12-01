package com.taobao.message.opensdk.component.msgflow;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.opensdk.widget.shimmer.IShimmerLoadingView;
import com.taobao.message.uicommon.listener.OnPageLifecycleEventListener;
import com.taobao.message.uicommon.type.PageLifecycle;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageFlowShimmerHandler extends FeaturePresenter implements OnPageLifecycleEventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private IShimmerLoadingView mShimmerLoadingView;

    public MessageFlowShimmerHandler(IShimmerLoadingView iShimmerLoadingView) {
        this.mShimmerLoadingView = iShimmerLoadingView;
    }

    @Override // com.taobao.message.opensdk.component.msgflow.FeaturePresenter
    public void onCreate(FeaturePresenter.Host host) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1437341780")) {
            iSurgeon.surgeon$dispatch("1437341780", new Object[]{this, host});
            return;
        }
        IShimmerLoadingView iShimmerLoadingView = this.mShimmerLoadingView;
        if (iShimmerLoadingView != null) {
            iShimmerLoadingView.shimmering();
        }
    }

    @Override // com.taobao.message.uicommon.listener.OnPageLifecycleEventListener
    public void onLifecycleEvent(PageLifecycle pageLifecycle) {
        IShimmerLoadingView iShimmerLoadingView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-104415533")) {
            iSurgeon.surgeon$dispatch("-104415533", new Object[]{this, pageLifecycle});
        } else {
            if (!PageLifecycle.PAGE_PAUSE.equals(pageLifecycle) || (iShimmerLoadingView = this.mShimmerLoadingView) == null) {
                return;
            }
            iShimmerLoadingView.stopShimmering();
        }
    }

    @Override // com.taobao.message.opensdk.component.msgflow.FeaturePresenter
    public void onMessageLoad(int i12, List<MessageDO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2026185062")) {
            iSurgeon.surgeon$dispatch("2026185062", new Object[]{this, Integer.valueOf(i12), list});
            return;
        }
        IShimmerLoadingView iShimmerLoadingView = this.mShimmerLoadingView;
        if (iShimmerLoadingView != null) {
            iShimmerLoadingView.finishShimmering();
        }
    }
}
