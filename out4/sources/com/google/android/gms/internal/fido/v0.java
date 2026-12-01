package com.google.android.gms.internal.fido;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v0 implements Closeable {
    public final InputStream a;
    public u0 b;
    public final byte[] c = new byte[8];
    public final w0 d = new w0();

    public v0(InputStream inputStream) {
        this.a = inputStream;
    }

    public final byte[] A() throws IOException {
        s();
        long jR = r();
        if (jR < 0 || jR > 2147483647L) {
            throw new UnsupportedOperationException("the maximum supported byte/text string length is 2147483647 bytes");
        }
        if (this.a.available() < jR) {
            throw new EOFException();
        }
        int i = (int) jR;
        byte[] bArr = new byte[i];
        z(i, bArr);
        return bArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
        this.d.a();
    }

    public final long f() throws IOException {
        y((byte) -128);
        s();
        long jR = r();
        if (jR < 0) {
            throw new UnsupportedOperationException("the maximum supported array length is 9223372036854775807");
        }
        if (jR > 0) {
            this.d.a.push(Long.valueOf(jR));
        }
        return jR;
    }

    public final long h() throws IOException {
        boolean z;
        k();
        byte b = this.b.a;
        if (b == 0) {
            z = true;
        } else {
            if (b != 32) {
                throw new IllegalStateException(androidx.appcompat.view.menu.c.a((this.b.a >> 5) & 7, "expected major type 0 or 1 but found "));
            }
            z = false;
        }
        long jR = r();
        if (jR >= 0) {
            return z ? jR : ~jR;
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
            this.d.a.push(Long.valueOf(jR + jR));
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
        if (this.b.b > 24) {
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
        byte b = this.b.b;
        if (b < 24) {
            long j = b;
            this.b = null;
            return j;
        }
        if (b == 24) {
            int i = this.a.read();
            if (i == -1) {
                throw new EOFException();
            }
            this.b = null;
            return ((long) i) & 255;
        }
        byte[] bArr = this.c;
        if (b == 25) {
            z(2, bArr);
            return (((long) bArr[1]) & 255) | ((bArr[0] & 255) << 8);
        }
        if (b == 26) {
            z(4, bArr);
            long j2 = bArr[0];
            long j3 = bArr[1];
            return (((long) bArr[3]) & 255) | ((j3 & 255) << 16) | ((j2 & 255) << 24) | ((bArr[2] & 255) << 8);
        }
        if (b != 27) {
            u0 u0Var = this.b;
            throw new IOException(androidx.emoji2.text.flatbuffer.d.a(u0Var.b, (u0Var.a >> 5) & 7, "invalid additional information ", " for major type "));
        }
        z(8, bArr);
        return (((long) bArr[7]) & 255) | ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8);
    }

    public final void s() throws IOException {
        k();
        if (this.b.b == 31) {
            throw new IllegalStateException(androidx.appcompat.view.menu.c.a(this.b.b, "expected definite length but found "));
        }
    }

    public final void y(byte b) throws IOException {
        k();
        if (this.b.a != b) {
            throw new IllegalStateException(androidx.emoji2.text.flatbuffer.d.a((b >> 5) & 7, (this.b.a >> 5) & 7, "expected major type ", " but found "));
        }
    }

    public final void z(int i, byte[] bArr) throws IOException {
        int i2 = 0;
        while (i2 != i) {
            int i3 = this.a.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        this.b = null;
    }
}
