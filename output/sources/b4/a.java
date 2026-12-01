package b4;

import j3.c;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f5598a = new AtomicBoolean(false);

    public static synchronized void a() {
        if (f5598a.compareAndSet(false, true)) {
            c.b.f56911a.b();
        }
    }
}
