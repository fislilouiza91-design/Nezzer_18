package org.android.spdy;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    public AtomicLong a;
    public SpdySession b;
    public SpdySession.a c;

    public final boolean a() {
        AtomicLong atomicLong;
        long j;
        do {
            atomicLong = this.a;
            j = atomicLong.get();
            if (j == 3) {
                return false;
            }
        } while (!atomicLong.compareAndSet(j, 16 + j));
        return true;
    }

    public final void b() {
        AtomicLong atomicLong = this.a;
        atomicLong.addAndGet(-16L);
        if (atomicLong.compareAndSet(2L, 3L)) {
            if (this.c != null) {
                SpdySession spdySession = this.b;
                spdySession.NotifyNotInvokeAnyMoreN(spdySession.sessionNativePtr);
                spdySession.setSessionNativePtr(0L);
            }
            this.b = null;
        }
    }
}
