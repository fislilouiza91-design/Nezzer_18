package com.google.protobuf.nano;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.huawei.hms.framework.common.NetworkUtil;
import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public final byte[] a;
    public final int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g = NetworkUtil.UNAVAILABLE;
    public int h;

    public a(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2 + i;
        this.e = i;
    }

    public final byte[] a() throws IOException {
        int iH = h();
        int i = this.c;
        int i2 = this.e;
        if (iH > i - i2 || iH <= 0) {
            return iH == 0 ? e.b : e(iH);
        }
        byte[] bArr = new byte[iH];
        System.arraycopy(this.a, i2, bArr, 0, iH);
        this.e += iH;
        return bArr;
    }

    public final void b(c cVar) throws IOException {
        int iH = h();
        int i = this.h;
        if (i >= 64) {
            throw InvalidProtocolBufferNanoException.recursionLimitExceeded();
        }
        if (iH < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i2 = iH + this.e;
        int i3 = this.g;
        if (i2 > i3) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        this.g = i2;
        int i4 = this.c + this.d;
        this.c = i4;
        if (i4 > i2) {
            int i5 = i4 - i2;
            this.d = i5;
            this.c = i4 - i5;
        } else {
            this.d = 0;
        }
        this.h = i + 1;
        cVar.mergeFrom(this);
        if (this.f != 0) {
            throw InvalidProtocolBufferNanoException.invalidEndTag();
        }
        this.h--;
        this.g = i3;
        int i6 = this.c + this.d;
        this.c = i6;
        if (i6 <= i3) {
            this.d = 0;
            return;
        }
        int i7 = i6 - i3;
        this.d = i7;
        this.c = i6 - i7;
    }

    /* JADX WARN: Type inference failed for: r8v15, types: [byte[], java.io.Serializable] */
    public final Serializable c(int i) throws IOException {
        switch (i) {
            case 1:
                return Double.valueOf(Double.longBitsToDouble(g()));
            case 2:
                return Float.valueOf(Float.intBitsToFloat(f()));
            case 3:
                return Long.valueOf(i());
            case 4:
                return Long.valueOf(i());
            case 5:
                return Integer.valueOf(h());
            case 6:
                return Long.valueOf(g());
            case 7:
                return Integer.valueOf(f());
            case 8:
                return Boolean.valueOf(h() != 0);
            case 9:
                return j();
            case 10:
            case 11:
            default:
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "Unknown type "));
            case 12:
                return a();
            case 13:
                return Integer.valueOf(h());
            case 14:
                return Integer.valueOf(h());
            case 15:
                return Integer.valueOf(f());
            case 16:
                return Long.valueOf(g());
            case 17:
                int iH = h();
                return Integer.valueOf((-(iH & 1)) ^ (iH >>> 1));
            case 18:
                long jI = i();
                return Long.valueOf((-(jI & 1)) ^ (jI >>> 1));
        }
    }

    public final byte d() throws IOException {
        int i = this.e;
        if (i == this.c) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        this.e = i + 1;
        return this.a[i];
    }

    public final byte[] e(int i) throws IOException {
        if (i < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i2 = this.e;
        int i3 = i2 + i;
        int i4 = this.g;
        if (i3 > i4) {
            m(i4 - i2);
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        if (i > this.c - i2) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.a, i2, bArr, 0, i);
        this.e += i;
        return bArr;
    }

    public final int f() throws IOException {
        return (d() & Draft_75.END_OF_FRAME) | ((d() & Draft_75.END_OF_FRAME) << 8) | ((d() & Draft_75.END_OF_FRAME) << 16) | ((d() & Draft_75.END_OF_FRAME) << 24);
    }

    public final long g() throws IOException {
        byte bD = d();
        return ((((long) d()) & 255) << 8) | (((long) bD) & 255) | ((((long) d()) & 255) << 16) | ((((long) d()) & 255) << 24) | ((((long) d()) & 255) << 32) | ((((long) d()) & 255) << 40) | ((((long) d()) & 255) << 48) | ((((long) d()) & 255) << 56);
    }

    public final int h() throws IOException {
        int i;
        byte bD = d();
        if (bD >= 0) {
            return bD;
        }
        int i2 = bD & 127;
        byte bD2 = d();
        if (bD2 >= 0) {
            i = bD2 << 7;
        } else {
            i2 |= (bD2 & 127) << 7;
            byte bD3 = d();
            if (bD3 >= 0) {
                i = bD3 << 14;
            } else {
                i2 |= (bD3 & 127) << 14;
                byte bD4 = d();
                if (bD4 < 0) {
                    int i3 = i2 | ((bD4 & 127) << 21);
                    byte bD5 = d();
                    int i4 = i3 | (bD5 << 28);
                    if (bD5 < 0) {
                        for (int i5 = 0; i5 < 5; i5++) {
                            if (d() < 0) {
                            }
                        }
                        throw InvalidProtocolBufferNanoException.malformedVarint();
                    }
                    return i4;
                }
                i = bD4 << 21;
            }
        }
        return i2 | i;
    }

    public final long i() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bD = d();
            j |= ((long) (bD & 127)) << i;
            if ((bD & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferNanoException.malformedVarint();
    }

    public final String j() throws IOException {
        int iH = h();
        int i = this.c;
        int i2 = this.e;
        if (iH > i - i2 || iH <= 0) {
            return new String(e(iH), b.a);
        }
        String str = new String(this.a, i2, iH, b.a);
        this.e += iH;
        return str;
    }

    public final int k() throws IOException {
        if (this.e == this.c) {
            this.f = 0;
            return 0;
        }
        int iH = h();
        this.f = iH;
        if (iH != 0) {
            return iH;
        }
        throw InvalidProtocolBufferNanoException.invalidTag();
    }

    public final boolean l(int i) throws IOException {
        int iK;
        int i2 = i & 7;
        if (i2 == 0) {
            h();
            return true;
        }
        if (i2 == 1) {
            g();
            return true;
        }
        if (i2 == 2) {
            m(h());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferNanoException.invalidWireType();
            }
            f();
            return true;
        }
        do {
            iK = k();
            if (iK == 0) {
                break;
            }
        } while (l(iK));
        if (this.f == (((i >>> 3) << 3) | 4)) {
            return true;
        }
        throw InvalidProtocolBufferNanoException.invalidEndTag();
    }

    public final void m(int i) throws IOException {
        if (i < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i2 = this.e;
        int i3 = i2 + i;
        int i4 = this.g;
        if (i3 > i4) {
            m(i4 - i2);
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        if (i > this.c - i2) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        this.e = i2 + i;
    }
}
