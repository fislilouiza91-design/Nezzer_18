package com.ta.audid;

import android.content.Context;
import com.ta.audid.utils.UtdidLogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Variables {
    private static final Variables mInstance = new Variables();
    private Context mContext = null;
    private volatile boolean bInit = false;
    private long mDeltaTime = 0;

    private Variables() {
    }

    public static Variables getInstance() {
        return mInstance;
    }

    public Context getContext() {
        return this.mContext;
    }

    public long getCurrentTimeMillis() {
        return System.currentTimeMillis() + this.mDeltaTime;
    }

    public String getCurrentTimeMillisString() {
        return "" + getCurrentTimeMillis();
    }

    public synchronized void init() {
        if (!this.bInit) {
            this.bInit = true;
        }
    }

    public synchronized void initContext(Context context) {
        try {
            if (this.mContext == null) {
                if (context == null) {
                    return;
                }
                if (context.getApplicationContext() != null) {
                    this.mContext = context.getApplicationContext();
                } else {
                    this.mContext = context;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setDebug(boolean z12) {
        UtdidLogger.setDebug(z12);
    }

    public void setSystemTime(long j12) {
        this.mDeltaTime = j12 - System.currentTimeMillis();
    }
}
