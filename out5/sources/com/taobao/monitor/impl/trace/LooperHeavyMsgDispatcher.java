package com.taobao.monitor.impl.trace;

import android.os.Looper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LooperHeavyMsgDispatcher extends AbsDispatcher<ILooperHeavyMsgListener> {

    public interface ILooperHeavyMsgListener {
        void onHeavyMsg(Looper looper, String str);
    }

    public void onHeavyMsg(final Looper looper, final String str) {
        foreach(new AbsDispatcher.ListenerCaller<ILooperHeavyMsgListener>() { // from class: com.taobao.monitor.impl.trace.LooperHeavyMsgDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(ILooperHeavyMsgListener iLooperHeavyMsgListener) {
                iLooperHeavyMsgListener.onHeavyMsg(looper, str);
            }
        });
    }
}
