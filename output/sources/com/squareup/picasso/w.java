package com.squareup.picasso;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import okio.ByteString;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteString f48829a = ByteString.encodeUtf8("RIFF");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ByteString f48830b = ByteString.encodeUtf8("WEBP");

    public static class a extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    public static class b implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new a(runnable);
        }
    }
}
