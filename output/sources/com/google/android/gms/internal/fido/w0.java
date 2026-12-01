package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f43829a = new ArrayDeque(16);

    public final void a() throws IOException {
        ArrayDeque arrayDeque = this.f43829a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + c());
    }

    public final void b(long j12) throws IOException {
        long jC = c();
        if (jC != j12) {
            if (jC != -1) {
                if (jC != -2) {
                    return;
                } else {
                    jC = -2;
                }
            }
            StringBuilder sbA = androidx.concurrent.futures.a.a(j12, "expected non-string scope or scope ", " but found ");
            sbA.append(jC);
            throw new IOException(sbA.toString());
        }
    }

    public final long c() {
        ArrayDeque arrayDeque = this.f43829a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }
}
