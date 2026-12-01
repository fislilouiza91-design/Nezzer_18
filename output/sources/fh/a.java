package fh;

import android.content.Context;
import android.os.SystemClock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static a f52800i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile String f52803c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Context f52801a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f52802b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f52804d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile String f52805e = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f52808h = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f52807g = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f52806f = "" + System.currentTimeMillis();

    public static a a() {
        if (f52800i == null) {
            synchronized (a.class) {
                try {
                    if (f52800i == null) {
                        f52800i = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f52800i;
    }
}
