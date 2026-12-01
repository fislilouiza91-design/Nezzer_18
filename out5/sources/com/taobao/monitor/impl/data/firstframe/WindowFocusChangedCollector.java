package com.taobao.monitor.impl.data.firstframe;

import android.os.Handler;
import android.os.Looper;
import androidx.core.os.z;
import androidx.work.impl.utils.d;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackCollector;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.procedure.IPage;
import com.taobao.monitor.procedure.ProcedureManagerProxy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class WindowFocusChangedCollector implements WindowCallbackProxy.WindowFocusChangedListener {
    private WindowCallbackCollector callbackCollector;
    private IPage page;

    @Override // com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy.WindowFocusChangedListener
    public void onWindowFocusChanged(boolean z) {
        String strA = d.a("apm.onWindowFocusChanged:", z);
        int i = z.a;
        z.a.a(strA);
        IPage iPage = this.page;
        if (iPage != null) {
            ProcedureManagerProxy.PROXY.getProcedure(iPage.getPageSession()).stageIfAbsent("windowFirstFocus", TimeUtils.currentTimeMillis());
            DataLoggerUtils.logEvent("WindowFirstFocus", this.page.getPageSession(), this.page.getPageName());
        }
        z.a.b();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.monitor.impl.data.firstframe.WindowFocusChangedCollector.1
            @Override // java.lang.Runnable
            public void run() {
                if (WindowFocusChangedCollector.this.callbackCollector != null) {
                    WindowFocusChangedCollector.this.callbackCollector.removeUiThreadWindowFocusListener(WindowFocusChangedCollector.this);
                }
            }
        });
    }

    public void start(WindowCallbackCollector windowCallbackCollector, IPage iPage) {
        this.callbackCollector = windowCallbackCollector;
        this.page = iPage;
        if (windowCallbackCollector != null) {
            windowCallbackCollector.addUiThreadWindowFocusListener(this);
        }
    }
}
