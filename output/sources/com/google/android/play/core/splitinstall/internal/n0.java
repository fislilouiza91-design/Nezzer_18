package com.google.android.play.core.splitinstall.internal;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileChannel f46292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f46293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f46294c;

    public n0(FileChannel fileChannel, long j12, long j13) {
        this.f46292a = fileChannel;
        this.f46293b = j12;
        this.f46294c = j13;
    }

    @Override // com.google.android.play.core.splitinstall.internal.z
    public final void a(MessageDigest[] messageDigestArr, long j12, int i12) throws IOException {
        MappedByteBuffer map = this.f46292a.map(FileChannel.MapMode.READ_ONLY, this.f46293b + j12, i12);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }

    @Override // com.google.android.play.core.splitinstall.internal.z
    public final long zza() {
        return this.f46294c;
    }
}
