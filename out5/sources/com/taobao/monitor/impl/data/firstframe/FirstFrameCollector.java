package com.taobao.monitor.impl.data.firstframe;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.RequiresApi;
import androidx.core.os.z;
import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.FirstFrameDispatcher;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@RequiresApi(api = 16)
public class FirstFrameCollector implements Choreographer.FrameCallback {
    private static final String TAG = "FirstFrameCollector";
    private FirstFrameDispatcher dispatcher;
    private WeakReference<Page> mPageRef;

    public FirstFrameCollector(Page page) {
        this.mPageRef = new WeakReference<>(page);
        IDispatcher dispatcher = DispatcherManager.getDispatcher(APMContext.PAGE_FIRST_FRAME_DISPATCHER);
        if (dispatcher instanceof FirstFrameDispatcher) {
            this.dispatcher = (FirstFrameDispatcher) dispatcher;
        }
    }

    private void runFirstMsgAfterFrame() {
        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new Runnable() { // from class: com.taobao.monitor.impl.data.firstframe.FirstFrameCollector.1
            @Override // java.lang.Runnable
            public void run() {
                Page page = (Page) FirstFrameCollector.this.mPageRef.get();
                if (page == null) {
                    return;
                }
                FirstFrameCollector.this.mPageRef = null;
                long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
                page.setFirstFrameTime(jCurrentTimeMillis);
                if (FirstFrameCollector.this.dispatcher != null) {
                    FirstFrameCollector.this.dispatcher.firstMsgAfterFirstFrame(page, jCurrentTimeMillis);
                }
                DataLoggerUtils.logEvent("firstMsgAfterFirstFrame", page.getPageSession(), page.getPageName());
            }
        });
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        int i = z.a;
        z.a.a("apm.firstFrame");
        Page page = this.mPageRef.get();
        if (page == null) {
            z.a.b();
            return;
        }
        runFirstMsgAfterFrame();
        DataLoggerUtils.logEvent("doFrame", page.getPageSession(), page.getPageName());
        z.a.b();
    }

    public void trace() {
        Choreographer.getInstance().postFrameCallback(this);
    }
}
