package com.taobao.monitor.impl.data.visible;

import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.RenderDispatcher;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TriggeredVisibleCalculator extends BaseVisibleCalculator {
    private RenderDispatcher usableVisibleDispatcher;

    public TriggeredVisibleCalculator(Page page) {
        super(page);
        IDispatcher dispatcher = APMContext.getDispatcher(APMContext.PAGE_RENDER_DISPATCHER);
        if (dispatcher instanceof RenderDispatcher) {
            this.usableVisibleDispatcher = (RenderDispatcher) dispatcher;
        }
    }

    @Override // com.taobao.monitor.impl.data.visible.BaseVisibleCalculator
    public void onCalculate2Interactive(long j) {
    }

    @Override // com.taobao.monitor.impl.data.visible.BaseVisibleCalculator
    public void onCalculate2Visible(long j) {
        RenderDispatcher renderDispatcher = this.usableVisibleDispatcher;
        if (renderDispatcher != null) {
            renderDispatcher.onTriggeredPageVisible(this.page, j);
        }
    }

    @Override // com.taobao.monitor.impl.data.visible.BaseVisibleCalculator
    public void onReleaseCalculate() {
    }

    @Override // com.taobao.monitor.impl.data.visible.BaseVisibleCalculator
    public void onStartPageCalculate(long j) {
    }

    @Override // com.taobao.monitor.impl.data.visible.BaseVisibleCalculator
    public void onStopByStatus(int i) {
    }

    @Override // com.taobao.monitor.impl.data.visible.BaseVisibleCalculator
    public void onVisiblePercentChange(float f, long j) {
    }
}
