package com.taobao.av.common;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TBAVThread extends HandlerThread {
    private Handler mHandler;

    public TBAVThread(String str) {
        super(str);
        start();
        this.mHandler = new Handler(getLooper());
    }

    public Handler getHandler() {
        return this.mHandler;
    }

    public boolean isWXThreadAlive() {
        return (this.mHandler == null || getLooper() == null || !isAlive()) ? false : true;
    }

    @Override // android.os.HandlerThread
    public boolean quit() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mHandler = null;
        }
        return super.quit();
    }

    public TBAVThread(String str, Handler.Callback callback) {
        super(str);
        start();
        this.mHandler = new Handler(getLooper(), callback);
    }

    public TBAVThread(String str, int i12, Handler.Callback callback) {
        super(str, i12);
        start();
        this.mHandler = new Handler(getLooper(), callback);
    }

    public TBAVThread(String str, int i12) {
        super(str, i12);
        start();
        this.mHandler = new Handler(getLooper());
    }
}
