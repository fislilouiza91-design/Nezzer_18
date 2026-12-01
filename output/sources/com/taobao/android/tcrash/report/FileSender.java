package com.taobao.android.tcrash.report;

import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface FileSender {

    public interface Callback {
        void onCompleted(File file, boolean z12);
    }

    public interface Lifecycle {
        void afterSend(boolean z12);

        void beforeSend();
    }

    void send(File file, String str, Callback callback);
}
