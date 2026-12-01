package com.taobao.monitor.impl.trace;

import com.taobao.monitor.impl.processor.custom.Page;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CustomPageLifecycleDispatcher extends AbsDispatcher<CustomPageLifecycle> {

    public interface CustomPageLifecycle {
        void onPageAppear(Page page, long j12);

        void onPageCreate(Page page, Map<String, Object> map, long j12);

        void onPageDestroy(Page page, long j12);

        void onPageDisappear(Page page, long j12);
    }

    public void onPageAppear(final Page page, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<CustomPageLifecycle>() { // from class: com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.2
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(CustomPageLifecycle customPageLifecycle) {
                customPageLifecycle.onPageAppear(page, j12);
            }
        });
    }

    public void onPageCreate(final Page page, final Map<String, Object> map, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<CustomPageLifecycle>() { // from class: com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(CustomPageLifecycle customPageLifecycle) {
                customPageLifecycle.onPageCreate(page, map, j12);
            }
        });
    }

    public void onPageDestroy(final Page page, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<CustomPageLifecycle>() { // from class: com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.4
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(CustomPageLifecycle customPageLifecycle) {
                customPageLifecycle.onPageDestroy(page, j12);
            }
        });
    }

    public void onPageDisappear(final Page page, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<CustomPageLifecycle>() { // from class: com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.3
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(CustomPageLifecycle customPageLifecycle) {
                customPageLifecycle.onPageDisappear(page, j12);
            }
        });
    }
}
