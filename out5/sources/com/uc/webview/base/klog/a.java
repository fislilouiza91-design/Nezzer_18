package com.uc.webview.base.klog;

import android.os.AsyncTask;
import android.os.Build;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements Runnable {
    public static final a c = new a();
    public final ConcurrentLinkedQueue a = new ConcurrentLinkedQueue();
    public final AtomicBoolean b = new AtomicBoolean(false);

    public static void a(d dVar) {
        a aVar = c;
        aVar.a.add(dVar);
        if (aVar.b.get()) {
            return;
        }
        aVar.b.set(true);
        try {
            if (Build.VERSION.SDK_INT < 30) {
                AsyncTask.SERIAL_EXECUTOR.execute(aVar);
            } else {
                com.uc.webview.base.task.c.a.a.a.execute(aVar);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        do {
            try {
                d dVar = (d) this.a.poll();
                while (dVar != null) {
                    KLogHandler.a(dVar);
                    dVar = (d) this.a.poll();
                }
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    this.b.set(false);
                }
            }
        } while (this.a.peek() != null);
    }
}
