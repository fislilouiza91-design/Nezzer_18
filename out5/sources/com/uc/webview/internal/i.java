package com.uc.webview.internal;

import com.uc.webview.base.Log;
import com.uc.webview.export.media.MessageID;
import com.uc.webview.internal.interfaces.IPlatformPort;
import com.uc.webview.internal.interfaces.IWebView;
import com.uc.webview.internal.stats.v;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            Iterator it = m.e.iterator();
            while (it.hasNext()) {
                if (((IWebView) it.next()).getView().getWindowVisibility() == 0) {
                    return;
                }
            }
            if (m.h) {
                m.h = false;
                Log.d("WebViewStatusMonitor", MessageID.onPause);
                IPlatformPort iPlatformPort = IPlatformPort.Instance.get();
                if (iPlatformPort != null) {
                    iPlatformPort.onPause();
                }
                v.a.a(false);
            }
        } catch (Throwable unused) {
        }
    }
}
