package com.taobao.monitor.impl.trace;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ApplicationBackgroundChangedDispatcher extends AbsDispatcher<BackgroundChangedListener> {
    public static final int B2F = 0;
    public static final int F2B = 1;

    public interface BackgroundChangedListener {
        void onChanged(int i12, long j12);
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Status {
    }

    public void backgroundChanged(final int i12, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<BackgroundChangedListener>() { // from class: com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(BackgroundChangedListener backgroundChangedListener) {
                backgroundChangedListener.onChanged(i12, j12);
            }
        });
    }
}
