package com.taobao.monitor.impl.trace;

import android.app.Activity;
import android.view.KeyEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class WindowEventDispatcher extends AbsDispatcher<OnEventListener> {

    public interface OnEventListener {
        void onKey(Activity activity, KeyEvent keyEvent, long j12);

        void onTouch(Activity activity, int i12, float f12, float f13, long j12);
    }

    public void onKey(final Activity activity, final KeyEvent keyEvent, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<OnEventListener>() { // from class: com.taobao.monitor.impl.trace.WindowEventDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(OnEventListener onEventListener) {
                onEventListener.onKey(activity, keyEvent, j12);
            }
        });
    }

    public void onTouch(final Activity activity, final int i12, final float f12, final float f13, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<OnEventListener>() { // from class: com.taobao.monitor.impl.trace.WindowEventDispatcher.2
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(OnEventListener onEventListener) {
                onEventListener.onTouch(activity, i12, f12, f13, j12);
            }
        });
    }
}
