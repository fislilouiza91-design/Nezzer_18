package com.taobao.monitor.impl.trace;

import com.taobao.monitor.impl.processor.custom.Page;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PageLeaveDispatcher extends AbsDispatcher<PageLeaveListener> {
    public static final int TYPE_BACK = -4;
    public static final int TYPE_F2B = -3;
    public static final int TYPE_JUMP_NEXT_PAGE = -5;

    public interface PageLeaveListener {
        void onLeave(Page page, int i12, long j12);
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PageLeaveType {
    }

    public void onLeave(final Page page, final int i12, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<PageLeaveListener>() { // from class: com.taobao.monitor.impl.trace.PageLeaveDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(PageLeaveListener pageLeaveListener) {
                pageLeaveListener.onLeave(page, i12, j12);
            }
        });
    }
}
