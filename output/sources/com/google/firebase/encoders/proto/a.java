package com.google.firebase.encoders.proto;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f46464a;

    @Override // java.io.OutputStream
    public final void write(int i12) {
        this.f46464a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f46464a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i12, int i13) {
        int i14;
        if (i12 >= 0 && i12 <= bArr.length && i13 >= 0 && (i14 = i12 + i13) <= bArr.length && i14 >= 0) {
            this.f46464a += (long) i13;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
