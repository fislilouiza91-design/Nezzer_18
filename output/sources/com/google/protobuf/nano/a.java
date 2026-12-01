package com.google.protobuf.nano;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f46612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f46614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f46615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f46616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f46617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f46618g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f46619h;

    public a(byte[] bArr, int i12, int i13) {
        this.f46612a = bArr;
        this.f46613b = i12;
        this.f46614c = i13 + i12;
        this.f46616e = i12;
    }

    public final byte[] a() throws IOException {
        int iH = h();
        int i12 = this.f46614c;
        int i13 = this.f46616e;
        if (iH > i12 - i13 || iH <= 0) {
            return iH == 0 ? e.f46623b : e(iH);
        }
        byte[] bArr = new byte[iH];
        System.arraycopy(this.f46612a, i13, bArr, 0, iH);
        this.f46616e += iH;
        return bArr;
    }

    public final void b(c cVar) throws IOException {
        int iH = h();
        int i12 = this.f46619h;
        if (i12 >= 64) {
            throw InvalidProtocolBufferNanoException.recursionLimitExceeded();
        }
        if (iH < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i13 = iH + this.f46616e;
        int i14 = this.f46618g;
        if (i13 > i14) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        this.f46618g = i13;
        int i15 = this.f46614c + this.f46615d;
        this.f46614c = i15;
        if (i15 > i13) {
            int i16 = i15 - i13;
            this.f46615d = i16;
            this.f46614c = i15 - i16;
        } else {
            this.f46615d = 0;
        }
        this.f46619h = i12 + 1;
        cVar.mergeFrom(this);
        if (this.f46617f != 0) {
            throw InvalidProtocolBufferNanoException.invalidEndTag();
        }
        this.f46619h--;
        this.f46618g = i14;
        int i17 = this.f46614c + this.f46615d;
        this.f46614c = i17;
        if (i17 <= i14) {
            this.f46615d = 0;
            return;
        }
        int i18 = i17 - i14;
        this.f46615d = i18;
        this.f46614c = i17 - i18;
    }

    /* JADX WARN: Type inference failed for: r8v15, types: [byte[], java.io.Serializable] */
    public final Serializable c(int i12) throws IOException {
        switch (i12) {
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
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i12, "Unknown type "));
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
        int i12 = this.f46616e;
        if (i12 == this.f46614c) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        this.f46616e = i12 + 1;
        return this.f46612a[i12];
    }

    public final byte[] e(int i12) throws IOException {
        if (i12 < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i13 = this.f46616e;
        int i14 = i13 + i12;
        int i15 = this.f46618g;
        if (i14 > i15) {
            m(i15 - i13);
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        if (i12 > this.f46614c - i13) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        byte[] bArr = new byte[i12];
        System.arraycopy(this.f46612a, i13, bArr, 0, i12);
        this.f46616e += i12;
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
        int i12;
        byte bD = d();
        if (bD >= 0) {
            return bD;
        }
        int i13 = bD & 127;
        byte bD2 = d();
        if (bD2 >= 0) {
            i12 = bD2 << 7;
        } else {
            i13 |= (bD2 & 127) << 7;
            byte bD3 = d();
            if (bD3 >= 0) {
                i12 = bD3 << 14;
            } else {
                i13 |= (bD3 & 127) << 14;
                byte bD4 = d();
                if (bD4 < 0) {
                    int i14 = i13 | ((bD4 & 127) << 21);
                    byte bD5 = d();
                    int i15 = i14 | (bD5 << 28);
                    if (bD5 < 0) {
                        for (int i16 = 0; i16 < 5; i16++) {
                            if (d() < 0) {
                            }
                        }
                        throw InvalidProtocolBufferNanoException.malformedVarint();
                    }
                    return i15;
                }
                i12 = bD4 << 21;
            }
        }
        return i13 | i12;
    }

    public final long i() throws IOException {
        long j12 = 0;
        for (int i12 = 0; i12 < 64; i12 += 7) {
            byte bD = d();
            j12 |= ((long) (bD & 127)) << i12;
            if ((bD & 128) == 0) {
                return j12;
            }
        }
        throw InvalidProtocolBufferNanoException.malformedVarint();
    }

    public final String j() throws IOException {
        int iH = h();
        int i12 = this.f46614c;
        int i13 = this.f46616e;
        if (iH > i12 - i13 || iH <= 0) {
            return new String(e(iH), b.f46620a);
        }
        String str = new String(this.f46612a, i13, iH, b.f46620a);
        this.f46616e += iH;
        return str;
    }

    public final int k() throws IOException {
        if (this.f46616e == this.f46614c) {
            this.f46617f = 0;
            return 0;
        }
        int iH = h();
        this.f46617f = iH;
        if (iH != 0) {
            return iH;
        }
        throw InvalidProtocolBufferNanoException.invalidTag();
    }

    public final boolean l(int i12) throws IOException {
        int iK;
        int i13 = i12 & 7;
        if (i13 == 0) {
            h();
            return true;
        }
        if (i13 == 1) {
            g();
            return true;
        }
        if (i13 == 2) {
            m(h());
            return true;
        }
        if (i13 != 3) {
            if (i13 == 4) {
                return false;
            }
            if (i13 != 5) {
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
        if (this.f46617f == (((i12 >>> 3) << 3) | 4)) {
            return true;
        }
        throw InvalidProtocolBufferNanoException.invalidEndTag();
    }

    public final void m(int i12) throws IOException {
        if (i12 < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i13 = this.f46616e;
        int i14 = i13 + i12;
        int i15 = this.f46618g;
        if (i14 > i15) {
            m(i15 - i13);
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        if (i12 > this.f46614c - i13) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        this.f46616e = i13 + i12;
    }
}
