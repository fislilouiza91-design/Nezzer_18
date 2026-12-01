package kotlin.reflect.jvm.internal.impl.protobuf;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59043c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InputStream f59045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59046f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f59049i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f59048h = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f59041a = new byte[4096];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59042b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59044d = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f59047g = 0;

    public d(InputStream inputStream) {
        this.f59045e = inputStream;
    }

    public final void a(int i12) throws InvalidProtocolBufferException {
        if (this.f59046f != i12) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    public final int b() {
        int i12 = this.f59048h;
        if (i12 == Integer.MAX_VALUE) {
            return -1;
        }
        return i12 - (this.f59047g + this.f59044d);
    }

    public final void c(int i12) {
        this.f59048h = i12;
        o();
    }

    public final int d(int i12) throws InvalidProtocolBufferException {
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i13 = this.f59047g + this.f59044d + i12;
        int i14 = this.f59048h;
        if (i13 > i14) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f59048h = i13;
        o();
        return i14;
    }

    public final l e() throws IOException {
        int iK = k();
        int i12 = this.f59042b;
        int i13 = this.f59044d;
        if (iK > i12 - i13 || iK <= 0) {
            return iK == 0 ? c.f59034a : new l(h(iK));
        }
        l lVar = c.f59034a;
        byte[] bArr = new byte[iK];
        System.arraycopy(this.f59041a, i13, bArr, 0, iK);
        l lVar2 = new l(bArr);
        this.f59044d += iK;
        return lVar2;
    }

    public final int f() throws IOException {
        return k();
    }

    public final <T extends m> T g(o<T> oVar, e eVar) throws IOException {
        int iK = k();
        if (this.f59049i >= 64) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iD = d(iK);
        this.f59049i++;
        T tA = oVar.a(this, eVar);
        a(0);
        this.f59049i--;
        c(iD);
        return tA;
    }

    public final byte[] h(int i12) throws IOException {
        if (i12 <= 0) {
            if (i12 == 0) {
                return g.f59060a;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i13 = this.f59047g;
        int i14 = this.f59044d;
        int i15 = i13 + i14 + i12;
        int i16 = this.f59048h;
        if (i15 > i16) {
            r((i16 - i13) - i14);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        byte[] bArr = this.f59041a;
        if (i12 < 4096) {
            byte[] bArr2 = new byte[i12];
            int i17 = this.f59042b - i14;
            System.arraycopy(bArr, i14, bArr2, 0, i17);
            this.f59044d = this.f59042b;
            int i18 = i12 - i17;
            if (i18 > 0) {
                p(i18);
            }
            System.arraycopy(bArr, 0, bArr2, i17, i18);
            this.f59044d = i18;
            return bArr2;
        }
        int i19 = this.f59042b;
        this.f59047g = i13 + i19;
        this.f59044d = 0;
        this.f59042b = 0;
        int length = i19 - i14;
        int i22 = i12 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i22 > 0) {
            int iMin = Math.min(i22, 4096);
            byte[] bArr3 = new byte[iMin];
            int i23 = 0;
            while (i23 < iMin) {
                InputStream inputStream = this.f59045e;
                int i24 = inputStream == null ? -1 : inputStream.read(bArr3, i23, iMin - i23);
                if (i24 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f59047g += i24;
                i23 += i24;
            }
            i22 -= iMin;
            arrayList.add(bArr3);
        }
        byte[] bArr4 = new byte[i12];
        System.arraycopy(bArr, i14, bArr4, 0, length);
        for (byte[] bArr5 : arrayList) {
            System.arraycopy(bArr5, 0, bArr4, length, bArr5.length);
            length += bArr5.length;
        }
        return bArr4;
    }

    public final int i() throws IOException {
        int i12 = this.f59044d;
        if (this.f59042b - i12 < 4) {
            p(4);
            i12 = this.f59044d;
        }
        this.f59044d = i12 + 4;
        byte[] bArr = this.f59041a;
        return ((bArr[i12 + 3] & Draft_75.END_OF_FRAME) << 24) | (bArr[i12] & Draft_75.END_OF_FRAME) | ((bArr[i12 + 1] & Draft_75.END_OF_FRAME) << 8) | ((bArr[i12 + 2] & Draft_75.END_OF_FRAME) << 16);
    }

    public final long j() throws IOException {
        int i12 = this.f59044d;
        if (this.f59042b - i12 < 8) {
            p(8);
            i12 = this.f59044d;
        }
        this.f59044d = i12 + 8;
        byte[] bArr = this.f59041a;
        return ((((long) bArr[i12 + 7]) & 255) << 56) | (((long) bArr[i12]) & 255) | ((((long) bArr[i12 + 1]) & 255) << 8) | ((((long) bArr[i12 + 2]) & 255) << 16) | ((((long) bArr[i12 + 3]) & 255) << 24) | ((((long) bArr[i12 + 4]) & 255) << 32) | ((((long) bArr[i12 + 5]) & 255) << 40) | ((((long) bArr[i12 + 6]) & 255) << 48);
    }

    public final int k() throws IOException {
        int i12;
        int i13 = this.f59044d;
        int i14 = this.f59042b;
        if (i14 != i13) {
            int i15 = i13 + 1;
            byte[] bArr = this.f59041a;
            byte b12 = bArr[i13];
            if (b12 >= 0) {
                this.f59044d = i15;
                return b12;
            }
            if (i14 - i15 >= 9) {
                int i16 = i13 + 2;
                int i17 = (bArr[i15] << 7) ^ b12;
                long j12 = i17;
                if (j12 < 0) {
                    i12 = (int) ((-128) ^ j12);
                } else {
                    int i18 = i13 + 3;
                    int i19 = (bArr[i16] << 14) ^ i17;
                    long j13 = i19;
                    if (j13 >= 0) {
                        i12 = (int) (16256 ^ j13);
                    } else {
                        int i22 = i13 + 4;
                        int i23 = i19 ^ (bArr[i18] << 21);
                        long j14 = i23;
                        if (j14 < 0) {
                            i12 = (int) ((-2080896) ^ j14);
                        } else {
                            i18 = i13 + 5;
                            byte b13 = bArr[i22];
                            int i24 = (int) (((long) (i23 ^ (b13 << 28))) ^ 266354560);
                            if (b13 < 0) {
                                i22 = i13 + 6;
                                if (bArr[i18] < 0) {
                                    i18 = i13 + 7;
                                    if (bArr[i22] < 0) {
                                        i22 = i13 + 8;
                                        if (bArr[i18] < 0) {
                                            i18 = i13 + 9;
                                            if (bArr[i22] < 0) {
                                                int i25 = i13 + 10;
                                                if (bArr[i18] >= 0) {
                                                    i16 = i25;
                                                    i12 = i24;
                                                }
                                            }
                                        }
                                    }
                                }
                                i12 = i24;
                            }
                            i12 = i24;
                        }
                        i16 = i22;
                    }
                    i16 = i18;
                }
                this.f59044d = i16;
                return i12;
            }
        }
        return (int) m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b6, code lost:
    
        if (r3[r2] < 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long l() throws java.io.IOException {
        /*
            r12 = this;
            int r0 = r12.f59044d
            int r1 = r12.f59042b
            if (r1 != r0) goto L8
            goto Lb8
        L8:
            int r2 = r0 + 1
            byte[] r3 = r12.f59041a
            r4 = r3[r0]
            if (r4 < 0) goto L14
            r12.f59044d = r2
            long r0 = (long) r4
            return r0
        L14:
            int r1 = r1 - r2
            r5 = 9
            if (r1 >= r5) goto L1b
            goto Lb8
        L1b:
            int r1 = r0 + 2
            r2 = r3[r2]
            int r2 = r2 << 7
            r2 = r2 ^ r4
            long r4 = (long) r2
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L2e
            r2 = -128(0xffffffffffffff80, double:NaN)
        L2b:
            long r2 = r2 ^ r4
            goto Lc1
        L2e:
            int r2 = r0 + 3
            r1 = r3[r1]
            int r1 = r1 << 14
            long r8 = (long) r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L42
            r0 = 16256(0x3f80, double:8.0315E-320)
        L3c:
            long r0 = r0 ^ r4
            r10 = r0
            r1 = r2
            r2 = r10
            goto Lc1
        L42:
            int r1 = r0 + 4
            r2 = r3[r2]
            int r2 = r2 << 21
            long r8 = (long) r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L52
            r2 = -2080896(0xffffffffffe03f80, double:NaN)
            goto L2b
        L52:
            int r2 = r0 + 5
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 28
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L63
            r0 = 266354560(0xfe03f80, double:1.315966377E-315)
            goto L3c
        L63:
            int r1 = r0 + 6
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 35
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L76
            r2 = -34093383808(0xfffffff80fe03f80, double:NaN)
            goto L2b
        L76:
            int r2 = r0 + 7
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 42
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L89
            r0 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
            goto L3c
        L89:
            int r1 = r0 + 8
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 49
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L9c
            r2 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
            goto L2b
        L9c:
            int r2 = r0 + 9
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 56
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            r8 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 >= 0) goto Lbf
            int r1 = r0 + 10
            r0 = r3[r2]
            long r2 = (long) r0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 >= 0) goto Lbd
        Lb8:
            long r0 = r12.m()
            return r0
        Lbd:
            r2 = r4
            goto Lc1
        Lbf:
            r1 = r2
            goto Lbd
        Lc1:
            r12.f59044d = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.d.l():long");
    }

    public final long m() throws IOException {
        long j12 = 0;
        for (int i12 = 0; i12 < 64; i12 += 7) {
            if (this.f59044d == this.f59042b) {
                p(1);
            }
            int i13 = this.f59044d;
            this.f59044d = i13 + 1;
            byte b12 = this.f59041a[i13];
            j12 |= ((long) (b12 & 127)) << i12;
            if ((b12 & 128) == 0) {
                return j12;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final int n() throws IOException {
        if (this.f59044d == this.f59042b && !s(1)) {
            this.f59046f = 0;
            return 0;
        }
        int iK = k();
        this.f59046f = iK;
        if ((iK >>> 3) != 0) {
            return iK;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public final void o() {
        int i12 = this.f59042b + this.f59043c;
        this.f59042b = i12;
        int i13 = this.f59047g + i12;
        int i14 = this.f59048h;
        if (i13 <= i14) {
            this.f59043c = 0;
            return;
        }
        int i15 = i13 - i14;
        this.f59043c = i15;
        this.f59042b = i12 - i15;
    }

    public final void p(int i12) throws IOException {
        if (!s(i12)) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public final boolean q(int i12, CodedOutputStream codedOutputStream) throws IOException {
        int iN;
        int i13 = i12 & 7;
        if (i13 == 0) {
            long jL = l();
            codedOutputStream.t(i12);
            codedOutputStream.u(jL);
            return true;
        }
        if (i13 == 1) {
            long j12 = j();
            codedOutputStream.t(i12);
            codedOutputStream.s(j12);
            return true;
        }
        if (i13 == 2) {
            l lVarE = e();
            codedOutputStream.t(i12);
            codedOutputStream.t(lVarE.size());
            codedOutputStream.p(lVarE);
            return true;
        }
        if (i13 != 3) {
            if (i13 == 4) {
                return false;
            }
            if (i13 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int i14 = i();
            codedOutputStream.t(i12);
            codedOutputStream.r(i14);
            return true;
        }
        codedOutputStream.t(i12);
        do {
            iN = n();
            if (iN == 0) {
                break;
            }
        } while (q(iN, codedOutputStream));
        int i15 = ((i12 >>> 3) << 3) | 4;
        a(i15);
        codedOutputStream.t(i15);
        return true;
    }

    public final void r(int i12) throws IOException {
        int i13 = this.f59042b;
        int i14 = this.f59044d;
        if (i12 <= i13 - i14 && i12 >= 0) {
            this.f59044d = i14 + i12;
            return;
        }
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i15 = this.f59047g;
        int i16 = i15 + i14 + i12;
        int i17 = this.f59048h;
        if (i16 > i17) {
            r((i17 - i15) - i14);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i18 = i13 - i14;
        this.f59044d = i13;
        p(1);
        while (true) {
            int i19 = i12 - i18;
            int i22 = this.f59042b;
            if (i19 <= i22) {
                this.f59044d = i19;
                return;
            } else {
                i18 += i22;
                this.f59044d = i22;
                p(1);
            }
        }
    }

    public final boolean s(int i12) throws IOException {
        InputStream inputStream;
        int i13 = this.f59044d;
        int i14 = i13 + i12;
        int i15 = this.f59042b;
        if (i14 <= i15) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i12);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f59047g + i13 + i12 <= this.f59048h && (inputStream = this.f59045e) != null) {
            byte[] bArr = this.f59041a;
            if (i13 > 0) {
                if (i15 > i13) {
                    System.arraycopy(bArr, i13, bArr, 0, i15 - i13);
                }
                this.f59047g += i13;
                this.f59042b -= i13;
                this.f59044d = 0;
            }
            int i16 = this.f59042b;
            int i17 = inputStream.read(bArr, i16, bArr.length - i16);
            if (i17 == 0 || i17 < -1 || i17 > bArr.length) {
                StringBuilder sb3 = new StringBuilder(102);
                sb3.append("InputStream#read(byte[]) returned invalid result: ");
                sb3.append(i17);
                sb3.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb3.toString());
            }
            if (i17 > 0) {
                this.f59042b += i17;
                if ((this.f59047g + i12) - 67108864 > 0) {
                    throw InvalidProtocolBufferException.sizeLimitExceeded();
                }
                o();
                if (this.f59042b >= i12) {
                    return true;
                }
                return s(i12);
            }
        }
        return false;
    }
}
