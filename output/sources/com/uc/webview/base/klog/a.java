package com.uc.webview.base.klog;

import android.os.AsyncTask;
import android.os.Build;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f49198c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue f49199a = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f49200b = new AtomicBoolean(false);

    public static void a(d dVar) {
        a aVar = f49198c;
        aVar.f49199a.add(dVar);
        if (aVar.f49200b.get()) {
            return;
        }
        aVar.f49200b.set(true);
        try {
            if (Build.VERSION.SDK_INT < 30) {
                AsyncTask.SERIAL_EXECUTOR.execute(aVar);
            } else {
                com.uc.webview.base.task.c.f49242a.f49243a.f49241a.execute(aVar);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        do {
            try {
                d dVar = (d) this.f49199a.poll();
                while (dVar != null) {
                    KLogHandler.a(dVar);
                    dVar = (d) this.f49199a.poll();
                }
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                } finally {
                    this.f49200b.set(false);
                }
            }
        } while (this.f49199a.peek() != null);
    }
}
