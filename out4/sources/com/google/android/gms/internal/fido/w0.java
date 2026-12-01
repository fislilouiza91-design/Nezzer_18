package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w0 {
    public final ArrayDeque a = new ArrayDeque(16);

    public final void a() throws IOException {
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + c());
    }

    public final void b(long j) throws IOException {
        long jC = c();
        if (jC != j) {
            if (jC != -1) {
                if (jC != -2) {
                    return;
                } else {
                    jC = -2;
                }
            }
            StringBuilder sbA = androidx.concurrent.futures.a.a(j, "expected non-string scope or scope ", " but found ");
            sbA.append(jC);
            throw new IOException(sbA.toString());
        }
    }

    public final long c() {
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }
}
