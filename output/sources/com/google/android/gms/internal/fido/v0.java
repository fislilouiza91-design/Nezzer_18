package com.google.android.gms.internal.fido;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f43817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u0 f43818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f43819c = new byte[8];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w0 f43820d = new w0();

    public v0(InputStream inputStream) {
        this.f43817a = inputStream;
    }

    public final byte[] A() throws IOException {
        s();
        long jR = r();
        if (jR < 0 || jR > 2147483647L) {
            throw new UnsupportedOperationException("the maximum supported byte/text string length is 2147483647 bytes");
        }
        if (this.f43817a.available() < jR) {
            throw new EOFException();
        }
        int i12 = (int) jR;
        byte[] bArr = new byte[i12];
        z(i12, bArr);
        return bArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f43817a.close();
        this.f43820d.a();
    }

    public final long f() throws IOException {
        y((byte) -128);
        s();
        long jR = r();
        if (jR < 0) {
            throw new UnsupportedOperationException("the maximum supported array length is 9223372036854775807");
        }
        if (jR > 0) {
            this.f43820d.f43829a.push(Long.valueOf(jR));
        }
        return jR;
    }

    public final long h() throws IOException {
        boolean z12;
        k();
        byte b12 = this.f43818b.f43815a;
        if (b12 == 0) {
            z12 = true;
        } else {
            if (b12 != 32) {
                throw new IllegalStateException(androidx.appcompat.view.menu.c.a((this.f43818b.f43815a >> 5) & 7, "expected major type 0 or 1 but found "));
            }
            z12 = false;
        }
        long jR = r();
        if (jR >= 0) {
            return z12 ? jR : ~jR;
        }
        throw new UnsupportedOperationException("the maximum supported unsigned/negative integer is 9223372036854775807");
    }

    public final long i() throws IOException {
        y((byte) -96);
        s();
        long jR = r();
        if (jR < 0 || jR > 4611686018427387903L) {
            throw new UnsupportedOperationException("the maximum supported map length is 4611686018427387903L");
        }
        if (jR > 0) {
            this.f43820d.f43829a.push(Long.valueOf(jR + jR));
        }
        return jR;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d5  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0095, code lost:
    
        if (r0 != (-2)) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.fido.u0 k() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.fido.v0.k():com.google.android.gms.internal.fido.u0");
    }

    public final boolean n() throws IOException {
        y((byte) -32);
        if (this.f43818b.f43816b > 24) {
            throw new IllegalStateException("expected simple value");
        }
        int iR = (int) r();
        if (iR == 20) {
            return false;
        }
        if (iR == 21) {
            return true;
        }
        throw new IllegalStateException("expected FALSE or TRUE");
    }

    public final long r() throws IOException {
        byte b12 = this.f43818b.f43816b;
        if (b12 < 24) {
            long j12 = b12;
            this.f43818b = null;
            return j12;
        }
        if (b12 == 24) {
            int i12 = this.f43817a.read();
            if (i12 == -1) {
                throw new EOFException();
            }
            this.f43818b = null;
            return ((long) i12) & 255;
        }
        byte[] bArr = this.f43819c;
        if (b12 == 25) {
            z(2, bArr);
            return (((long) bArr[1]) & 255) | ((bArr[0] & 255) << 8);
        }
        if (b12 == 26) {
            z(4, bArr);
            long j13 = bArr[0];
            long j14 = bArr[1];
            return (((long) bArr[3]) & 255) | ((j14 & 255) << 16) | ((j13 & 255) << 24) | ((bArr[2] & 255) << 8);
        }
        if (b12 != 27) {
            u0 u0Var = this.f43818b;
            throw new IOException(androidx.emoji2.text.flatbuffer.d.a(u0Var.f43816b, (u0Var.f43815a >> 5) & 7, "invalid additional information ", " for major type "));
        }
        z(8, bArr);
        return (((long) bArr[7]) & 255) | ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8);
    }

    public final void s() throws IOException {
        k();
        if (this.f43818b.f43816b == 31) {
            throw new IllegalStateException(androidx.appcompat.view.menu.c.a(this.f43818b.f43816b, "expected definite length but found "));
        }
    }

    public final void y(byte b12) throws IOException {
        k();
        if (this.f43818b.f43815a != b12) {
            throw new IllegalStateException(androidx.emoji2.text.flatbuffer.d.a((b12 >> 5) & 7, (this.f43818b.f43815a >> 5) & 7, "expected major type ", " but found "));
        }
    }

    public final void z(int i12, byte[] bArr) throws IOException {
        int i13 = 0;
        while (i13 != i12) {
            int i14 = this.f43817a.read(bArr, i13, i12 - i13);
            if (i14 == -1) {
                throw new EOFException();
            }
            i13 += i14;
        }
        this.f43818b = null;
    }
}
