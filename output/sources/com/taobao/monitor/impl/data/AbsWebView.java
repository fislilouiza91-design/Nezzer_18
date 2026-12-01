package com.taobao.monitor.impl.data;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.Logger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class AbsWebView implements IWebView {
    private static final String TAG = "AbsWebView";
    private long progressEndTime;
    private long startTime;
    private int progress = 0;
    private int hashCode = 0;

    public abstract int getProgress(View view);

    @Override // com.taobao.monitor.impl.data.IWebView
    public abstract boolean isWebView(View view);

    @Override // com.taobao.monitor.impl.data.IWebView
    public int webViewProgress(final View view) {
        if (view.hashCode() != this.hashCode) {
            this.hashCode = view.hashCode();
            this.progress = 0;
            this.startTime = TimeUtils.currentTimeMillis();
            this.progressEndTime = 0L;
            return this.progress;
        }
        if (this.progress != 100) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.monitor.impl.data.AbsWebView.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AbsWebView absWebView = AbsWebView.this;
                        absWebView.progress = absWebView.getProgress(view);
                        if (AbsWebView.this.progress == 100) {
                            AbsWebView.this.progressEndTime = TimeUtils.currentTimeMillis();
                        }
                    } catch (Exception e12) {
                        Logger.throwException(e12);
                        AbsWebView.this.progress = 0;
                    }
                }
            });
        }
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        long j12 = this.progressEndTime;
        if (j12 != 0) {
            float fMin = ((10 - Math.min(10L, j12 - this.startTime)) * 1.5f) / 10.0f;
            long j13 = this.progressEndTime;
            if (jCurrentTimeMillis - j13 > fMin * (j13 - this.startTime)) {
                return this.progress;
            }
        }
        return this.progress - 1;
    }
}
