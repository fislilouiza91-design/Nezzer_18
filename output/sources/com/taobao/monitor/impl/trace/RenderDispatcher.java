package com.taobao.monitor.impl.trace;

import com.taobao.monitor.annotation.UnsafeMethod;
import com.taobao.monitor.impl.processor.custom.Page;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RenderDispatcher extends AbsDispatcher<PageRenderStandard> {

    public interface PageRenderStandard {
        void onPageCustomVisible(Page page, long j12);

        void onPageInteractive(Page page, long j12);

        void onPageLoadError(Page page, int i12);

        void onPageRenderPercent(Page page, float f12, long j12);

        void onPageRenderStart(Page page, long j12);

        void onPageVisible(Page page, long j12);

        void onTriggeredPageVisible(Page page, long j12);
    }

    @UnsafeMethod
    public void onPageCustomVisible(final Page page, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<PageRenderStandard>() { // from class: com.taobao.monitor.impl.trace.RenderDispatcher.4
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(PageRenderStandard pageRenderStandard) {
                pageRenderStandard.onPageCustomVisible(page, j12);
            }
        });
    }

    @UnsafeMethod
    public void onPageInteractive(final Page page, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<PageRenderStandard>() { // from class: com.taobao.monitor.impl.trace.RenderDispatcher.5
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(PageRenderStandard pageRenderStandard) {
                pageRenderStandard.onPageInteractive(page, j12);
            }
        });
    }

    @UnsafeMethod
    public void onPageLoadError(final Page page, final int i12) {
        foreach(new AbsDispatcher.ListenerCaller<PageRenderStandard>() { // from class: com.taobao.monitor.impl.trace.RenderDispatcher.6
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(PageRenderStandard pageRenderStandard) {
                pageRenderStandard.onPageLoadError(page, i12);
            }
        });
    }

    @UnsafeMethod
    public void onPageRenderPercent(final Page page, final float f12, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<PageRenderStandard>() { // from class: com.taobao.monitor.impl.trace.RenderDispatcher.2
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(PageRenderStandard pageRenderStandard) {
                pageRenderStandard.onPageRenderPercent(page, f12, j12);
            }
        });
    }

    @UnsafeMethod
    public void onPageRenderStart(final Page page, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<PageRenderStandard>() { // from class: com.taobao.monitor.impl.trace.RenderDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(PageRenderStandard pageRenderStandard) {
                pageRenderStandard.onPageRenderStart(page, j12);
            }
        });
    }

    @UnsafeMethod
    public void onPageVisible(final Page page, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<PageRenderStandard>() { // from class: com.taobao.monitor.impl.trace.RenderDispatcher.3
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(PageRenderStandard pageRenderStandard) {
                pageRenderStandard.onPageVisible(page, j12);
            }
        });
    }

    @UnsafeMethod
    public void onTriggeredPageVisible(final Page page, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<PageRenderStandard>() { // from class: com.taobao.monitor.impl.trace.RenderDispatcher.7
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(PageRenderStandard pageRenderStandard) {
                pageRenderStandard.onTriggeredPageVisible(page, j12);
            }
        });
    }
}
