package com.taobao.monitor.impl.trace;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ScrollHitchRateV2Dispatcher extends AbsDispatcher<ScrollHitchRateV2Listener> {

    public interface ScrollHitchRateV2Listener {
        void onScrollHitchRateV2(int i12);
    }

    public void onScrollHitchRateV2(final int i12) {
        foreach(new AbsDispatcher.ListenerCaller<ScrollHitchRateV2Listener>() { // from class: com.taobao.monitor.impl.trace.ScrollHitchRateV2Dispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(ScrollHitchRateV2Listener scrollHitchRateV2Listener) {
                scrollHitchRateV2Listener.onScrollHitchRateV2(i12);
            }
        });
    }
}
