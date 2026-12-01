package com.google.android.play.core.splitinstall.internal;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f46229a;

    public a(ByteBuffer byteBuffer) {
        this.f46229a = byteBuffer.slice();
    }

    @Override // com.google.android.play.core.splitinstall.internal.z
    public final void a(MessageDigest[] messageDigestArr, long j12, int i12) throws IOException {
        ByteBuffer byteBufferSlice;
        synchronized (this.f46229a) {
            int i13 = (int) j12;
            this.f46229a.position(i13);
            this.f46229a.limit(i13 + i12);
            byteBufferSlice = this.f46229a.slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            byteBufferSlice.position(0);
            messageDigest.update(byteBufferSlice);
        }
    }

    @Override // com.google.android.play.core.splitinstall.internal.z
    public final long zza() {
        return this.f46229a.capacity();
    }
}
