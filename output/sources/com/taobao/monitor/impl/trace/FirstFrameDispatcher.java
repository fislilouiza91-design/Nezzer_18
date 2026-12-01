package com.taobao.monitor.impl.trace;

import com.taobao.monitor.impl.processor.custom.Page;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FirstFrameDispatcher extends AbsDispatcher<FirstFrameListener> {

    public interface FirstFrameListener {
        void firstMsgAfterFirstDraw(Page page, long j12);
    }

    public void firstMsgAfterFirstFrame(final Page page, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<FirstFrameListener>() { // from class: com.taobao.monitor.impl.trace.FirstFrameDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(FirstFrameListener firstFrameListener) {
                firstFrameListener.firstMsgAfterFirstDraw(page, j12);
            }
        });
    }
}
