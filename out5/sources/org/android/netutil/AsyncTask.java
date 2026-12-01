package org.android.netutil;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public abstract class AsyncTask {
    protected boolean done;

    public void onTaskFinish() {
        this.done = true;
    }
}
