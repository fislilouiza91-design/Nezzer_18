package com.airbnb.lottie.parser.moshi;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.parser.JSONToken;
import gz1.g;
import gz1.y;
import java.io.EOFException;
import java.io.IOException;
import kotlin.text.d;
import okio.ByteString;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends JsonReader {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ByteString f6554l = ByteString.encodeUtf8("'\\");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ByteString f6555m = ByteString.encodeUtf8("\"\\");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ByteString f6556n = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y f6557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f6558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f6560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6561j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public String f6562k;

    static {
        ByteString.encodeUtf8("\n\r");
        ByteString.encodeUtf8("*/");
    }

    public a(y yVar) {
        this.f6530b = new int[32];
        this.f6531c = new String[32];
        this.f6532d = new int[32];
        this.f6559h = 0;
        this.f6557f = yVar;
        this.f6558g = yVar.a;
        C(6);
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final String A() throws IOException {
        String strH0;
        int iH0 = this.f6559h;
        if (iH0 == 0) {
            iH0 = h0();
        }
        if (iH0 == 10) {
            strH0 = o0();
        } else if (iH0 == 9) {
            strH0 = n0(f6555m);
        } else if (iH0 == 8) {
            strH0 = n0(f6554l);
        } else if (iH0 == 11) {
            strH0 = this.f6562k;
            this.f6562k = null;
        } else if (iH0 == 16) {
            strH0 = Long.toString(this.f6560i);
        } else {
            if (iH0 != 17) {
                throw new JsonDataException("Expected a string but was " + B() + " at path " + n());
            }
            long j10 = this.f6561j;
            g gVar = this.f6558g;
            gVar.getClass();
            strH0 = gVar.h0(j10, d.b);
        }
        this.f6559h = 0;
        int[] iArr = this.f6532d;
        int i10 = this.f6529a - 1;
        iArr[i10] = iArr[i10] + 1;
        return strH0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final JsonReader.Token B() throws IOException {
        int iH0 = this.f6559h;
        if (iH0 == 0) {
            iH0 = h0();
        }
        switch (iH0) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case JSONToken.RBRACE /* 13 */:
            case JSONToken.LBRACKET /* 14 */:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case JSONToken.COLON /* 17 */:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final int E(JsonReader.a aVar) throws IOException {
        int iH0 = this.f6559h;
        if (iH0 == 0) {
            iH0 = h0();
        }
        if (iH0 < 12 || iH0 > 15) {
            return -1;
        }
        if (iH0 == 15) {
            return j0(this.f6562k, aVar);
        }
        int iP = this.f6557f.P(aVar.f6534b);
        if (iP != -1) {
            this.f6559h = 0;
            this.f6531c[this.f6529a - 1] = aVar.f6533a[iP];
            return iP;
        }
        String str = this.f6531c[this.f6529a - 1];
        String strL0 = l0();
        int iJ0 = j0(strL0, aVar);
        if (iJ0 == -1) {
            this.f6559h = 15;
            this.f6562k = strL0;
            this.f6531c[this.f6529a - 1] = str;
        }
        return iJ0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void F() throws IOException {
        int iH0 = this.f6559h;
        if (iH0 == 0) {
            iH0 = h0();
        }
        if (iH0 == 14) {
            long jI = this.f6557f.i(f6556n);
            g gVar = this.f6558g;
            if (jI == -1) {
                jI = gVar.b;
            }
            gVar.l0(jI);
        } else if (iH0 == 13) {
            q0(f6555m);
        } else if (iH0 == 12) {
            q0(f6554l);
        } else if (iH0 != 15) {
            throw new JsonDataException("Expected a name but was " + B() + " at path " + n());
        }
        this.f6559h = 0;
        this.f6531c[this.f6529a - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void G() throws IOException {
        int i10 = 0;
        do {
            int iH0 = this.f6559h;
            if (iH0 == 0) {
                iH0 = h0();
            }
            if (iH0 == 3) {
                C(1);
            } else {
                if (iH0 == 1) {
                    C(3);
                } else if (iH0 == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new JsonDataException("Expected a value but was " + B() + " at path " + n());
                    }
                    this.f6529a--;
                } else if (iH0 == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new JsonDataException("Expected a value but was " + B() + " at path " + n());
                    }
                    this.f6529a--;
                } else {
                    g gVar = this.f6558g;
                    if (iH0 == 14 || iH0 == 10) {
                        long jI = this.f6557f.i(f6556n);
                        if (jI == -1) {
                            jI = gVar.b;
                        }
                        gVar.l0(jI);
                    } else if (iH0 == 9 || iH0 == 13) {
                        q0(f6555m);
                    } else if (iH0 == 8 || iH0 == 12) {
                        q0(f6554l);
                    } else if (iH0 == 17) {
                        gVar.l0(this.f6561j);
                    } else if (iH0 == 18) {
                        throw new JsonDataException("Expected a value but was " + B() + " at path " + n());
                    }
                }
                this.f6559h = 0;
            }
            i10++;
            this.f6559h = 0;
        } while (i10 != 0);
        int[] iArr = this.f6532d;
        int i11 = this.f6529a - 1;
        iArr[i11] = iArr[i11] + 1;
        this.f6531c[i11] = "null";
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f6559h = 0;
        this.f6530b[0] = 8;
        this.f6529a = 1;
        this.f6558g.f();
        this.f6557f.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void f() throws IOException {
        int iH0 = this.f6559h;
        if (iH0 == 0) {
            iH0 = h0();
        }
        if (iH0 == 3) {
            C(1);
            this.f6532d[this.f6529a - 1] = 0;
            this.f6559h = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + B() + " at path " + n());
        }
    }

    public final void f0() throws IOException {
        S("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void h() throws IOException {
        int iH0 = this.f6559h;
        if (iH0 == 0) {
            iH0 = h0();
        }
        if (iH0 == 1) {
            C(3);
            this.f6559h = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_OBJECT but was " + B() + " at path " + n());
        }
    }

    /* JADX WARN: Code duplicated, block: B:149:0x01b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:163:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:165:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:168:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:173:0x01ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:174:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:176:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:178:0x0201  */
    /* JADX WARN: Code duplicated, block: B:231:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x0117  */
    /* JADX WARN: Code duplicated, block: B:93:0x0128  */
    /* JADX WARN: Code duplicated, block: B:95:0x0131  */
    public final int h0() throws IOException {
        String str;
        String str2;
        int i10;
        long j10;
        char cA;
        char c10;
        int i11;
        int i12;
        int i13;
        byte bA;
        int[] iArr = this.f6530b;
        int i14 = this.f6529a - 1;
        int i15 = iArr[i14];
        g gVar = this.f6558g;
        if (i15 == 1) {
            iArr[i14] = 2;
        } else if (i15 == 2) {
            int iM0 = m0(true);
            gVar.B();
            if (iM0 != 44) {
                if (iM0 == 59) {
                    f0();
                    throw null;
                }
                if (iM0 == 93) {
                    this.f6559h = 4;
                    return 4;
                }
                S("Unterminated array");
                throw null;
            }
        } else {
            if (i15 == 3 || i15 == 5) {
                iArr[i14] = 4;
                if (i15 == 5) {
                    int iM1 = m0(true);
                    gVar.B();
                    if (iM1 != 44) {
                        if (iM1 == 59) {
                            f0();
                            throw null;
                        }
                        if (iM1 == 125) {
                            this.f6559h = 2;
                            return 2;
                        }
                        S("Unterminated object");
                        throw null;
                    }
                }
                int iM2 = m0(true);
                if (iM2 == 34) {
                    gVar.B();
                    this.f6559h = 13;
                    return 13;
                }
                if (iM2 == 39) {
                    gVar.B();
                    f0();
                    throw null;
                }
                if (iM2 != 125) {
                    f0();
                    throw null;
                }
                if (i15 == 5) {
                    S("Expected name");
                    throw null;
                }
                gVar.B();
                this.f6559h = 2;
                return 2;
            }
            if (i15 == 4) {
                iArr[i14] = 5;
                int iM3 = m0(true);
                gVar.B();
                if (iM3 != 58) {
                    if (iM3 != 61) {
                        S("Expected ':'");
                        throw null;
                    }
                    f0();
                    throw null;
                }
            } else if (i15 == 6) {
                iArr[i14] = 7;
            } else {
                if (i15 == 7) {
                    if (m0(false) == -1) {
                        this.f6559h = 18;
                        return 18;
                    }
                    f0();
                    throw null;
                }
                if (i15 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
            }
        }
        int iM4 = m0(true);
        if (iM4 == 34) {
            gVar.B();
            this.f6559h = 9;
            return 9;
        }
        if (iM4 == 39) {
            f0();
            throw null;
        }
        if (iM4 != 44 && iM4 != 59) {
            if (iM4 == 91) {
                gVar.B();
                this.f6559h = 3;
                return 3;
            }
            if (iM4 != 93) {
                if (iM4 == 123) {
                    gVar.B();
                    this.f6559h = 1;
                    return 1;
                }
                byte bA2 = gVar.A(0L);
                y yVar = this.f6557f;
                if (bA2 == 116 || bA2 == 84) {
                    str = "true";
                    str2 = "TRUE";
                    i10 = 5;
                } else {
                    if (bA2 != 102 && bA2 != 70) {
                        if (bA2 == 110 || bA2 == 78) {
                            str = "null";
                            str2 = "NULL";
                            i10 = 7;
                        } else {
                            j10 = 0;
                        }
                        i10 = 0;
                        if (i10 != 0) {
                            return i10;
                        }
                        long j11 = j10;
                        c10 = 0;
                        i11 = 0;
                        boolean z10 = true;
                        boolean z11 = false;
                        while (true) {
                            i12 = i11 + 1;
                            if (yVar.request(i12)) {
                                bA = gVar.A(i11);
                                if (bA != 43) {
                                    if (bA != 69 || bA == 101) {
                                        if (c10 != 2 || c10 == 4) {
                                            c10 = 5;
                                            i11 = i12;
                                        } else {
                                            i13 = 0;
                                        }
                                    } else if (bA == 45) {
                                        if (c10 == 0) {
                                            c10 = 1;
                                            z11 = true;
                                        } else {
                                            if (c10 != 5) {
                                                i13 = 0;
                                            }
                                            c10 = 6;
                                        }
                                        i11 = i12;
                                    } else if (bA != 46) {
                                        if (bA >= 48 && bA <= 57) {
                                            if (c10 == 1 || c10 == 0) {
                                                j11 = -(bA - 48);
                                                c10 = 2;
                                            } else {
                                                if (c10 == 2) {
                                                    if (j11 != j10) {
                                                        long j12 = (10 * j11) - ((long) (bA - 48));
                                                        z10 &= j11 > -922337203685477580L || (j11 == -922337203685477580L && j12 < j11);
                                                        j11 = j12;
                                                    }
                                                } else if (c10 == 3) {
                                                    c10 = 4;
                                                } else if (c10 == 5 || c10 == 6) {
                                                    c10 = 7;
                                                }
                                                i11 = i12;
                                            }
                                            i11 = i12;
                                        } else if (!k0(bA)) {
                                        }
                                        i13 = 0;
                                    } else if (c10 == 2) {
                                        c10 = 3;
                                        i11 = i12;
                                    } else {
                                        i13 = 0;
                                    }
                                    if (i13 != 0) {
                                        return i13;
                                    }
                                    if (k0(gVar.A(j10))) {
                                        f0();
                                        throw null;
                                    }
                                    S("Expected value");
                                    throw null;
                                }
                                if (c10 != 5) {
                                    i13 = 0;
                                    if (i13 != 0) {
                                        return i13;
                                    }
                                    if (k0(gVar.A(j10))) {
                                        S("Expected value");
                                        throw null;
                                    }
                                    f0();
                                    throw null;
                                }
                                c10 = 6;
                                i11 = i12;
                            }
                            if (c10 != 2 && z10 && ((j11 != Long.MIN_VALUE || z11) && (j11 != j10 || !z11))) {
                                if (!z11) {
                                    j11 = -j11;
                                }
                                this.f6560i = j11;
                                gVar.l0(i11);
                                i13 = 16;
                                this.f6559h = 16;
                            } else if (c10 != 2 || c10 == 4 || c10 == 7) {
                                this.f6561j = i11;
                                i13 = 17;
                                this.f6559h = 17;
                            } else {
                                i13 = 0;
                            }
                            if (i13 != 0) {
                                return i13;
                            }
                            if (k0(gVar.A(j10))) {
                                S("Expected value");
                                throw null;
                            }
                            f0();
                            throw null;
                        }
                    }
                    str = "false";
                    str2 = "FALSE";
                    i10 = 6;
                }
                int length = str.length();
                j10 = 0;
                int i16 = 1;
                while (true) {
                    if (i16 >= length) {
                        if (!yVar.request(length + 1) || !k0(gVar.A(length))) {
                            gVar.l0(length);
                            this.f6559h = i10;
                            break;
                        }
                    } else {
                        int i17 = i16 + 1;
                        if (yVar.request(i17) && ((cA = gVar.A(i16)) == str.charAt(i16) || cA == str2.charAt(i16))) {
                            i16 = i17;
                        }
                    }
                    i10 = 0;
                    break;
                }
                if (i10 != 0) {
                    return i10;
                }
                long j13 = j10;
                c10 = 0;
                i11 = 0;
                boolean z12 = true;
                boolean z13 = false;
                while (true) {
                    i12 = i11 + 1;
                    if (yVar.request(i12)) {
                        bA = gVar.A(i11);
                        if (bA != 43) {
                            if (bA != 69) {
                                if (c10 != 2) {
                                }
                                c10 = 5;
                                i11 = i12;
                            } else {
                                if (c10 != 2) {
                                }
                                c10 = 5;
                                i11 = i12;
                            }
                            if (i13 != 0) {
                                return i13;
                            }
                            if (k0(gVar.A(j10))) {
                                S("Expected value");
                                throw null;
                            }
                            f0();
                            throw null;
                        }
                        if (c10 != 5) {
                            i13 = 0;
                            if (i13 != 0) {
                                return i13;
                            }
                            if (k0(gVar.A(j10))) {
                                S("Expected value");
                                throw null;
                            }
                            f0();
                            throw null;
                        }
                        c10 = 6;
                        i11 = i12;
                    }
                    if (c10 != 2) {
                        if (c10 != 2) {
                        }
                        this.f6561j = i11;
                        i13 = 17;
                        this.f6559h = 17;
                    } else {
                        if (c10 != 2) {
                        }
                        this.f6561j = i11;
                        i13 = 17;
                        this.f6559h = 17;
                    }
                    if (i13 != 0) {
                        return i13;
                    }
                    if (k0(gVar.A(j10))) {
                        S("Expected value");
                        throw null;
                    }
                    f0();
                    throw null;
                }
            }
            if (i15 == 1) {
                gVar.B();
                this.f6559h = 4;
                return 4;
            }
        }
        if (i15 == 1 || i15 == 2) {
            f0();
            throw null;
        }
        S("Unexpected value");
        throw null;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void i() throws IOException {
        int iH0 = this.f6559h;
        if (iH0 == 0) {
            iH0 = h0();
        }
        if (iH0 != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + B() + " at path " + n());
        }
        int i10 = this.f6529a;
        this.f6529a = i10 - 1;
        int[] iArr = this.f6532d;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f6559h = 0;
    }

    public final int j0(String str, JsonReader.a aVar) {
        int length = aVar.f6533a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f6533a[i10])) {
                this.f6559h = 0;
                this.f6531c[this.f6529a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void k() throws IOException {
        int iH0 = this.f6559h;
        if (iH0 == 0) {
            iH0 = h0();
        }
        if (iH0 != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + B() + " at path " + n());
        }
        int i10 = this.f6529a;
        int i11 = i10 - 1;
        this.f6529a = i11;
        this.f6531c[i11] = null;
        int[] iArr = this.f6532d;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f6559h = 0;
    }

    public final boolean k0(int i10) throws IOException {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        f0();
        throw null;
    }

    public final String l0() throws IOException {
        String strN0;
        int iH0 = this.f6559h;
        if (iH0 == 0) {
            iH0 = h0();
        }
        if (iH0 == 14) {
            strN0 = o0();
        } else if (iH0 == 13) {
            strN0 = n0(f6555m);
        } else if (iH0 == 12) {
            strN0 = n0(f6554l);
        } else {
            if (iH0 != 15) {
                throw new JsonDataException("Expected a name but was " + B() + " at path " + n());
            }
            strN0 = this.f6562k;
        }
        this.f6559h = 0;
        this.f6531c[this.f6529a - 1] = strN0;
        return strN0;
    }

    public final int m0(boolean z10) throws IOException {
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            y yVar = this.f6557f;
            if (!yVar.request(i11)) {
                if (z10) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j10 = i10;
            g gVar = this.f6558g;
            byte bA = gVar.A(j10);
            if (bA != 10 && bA != 32 && bA != 13 && bA != 9) {
                gVar.l0(j10);
                if (bA == 47) {
                    if (yVar.request(2L)) {
                        f0();
                        throw null;
                    }
                } else if (bA == 35) {
                    f0();
                    throw null;
                }
                return bA;
            }
            i10 = i11;
        }
    }

    public final String n0(ByteString byteString) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jI = this.f6557f.i(byteString);
            if (jI == -1) {
                S("Unterminated string");
                throw null;
            }
            g gVar = this.f6558g;
            if (gVar.A(jI) != 92) {
                if (sb2 == null) {
                    String strH0 = gVar.h0(jI, d.b);
                    gVar.B();
                    return strH0;
                }
                sb2.append(gVar.h0(jI, d.b));
                gVar.B();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(gVar.h0(jI, d.b));
            gVar.B();
            sb2.append(p0());
        }
    }

    public final String o0() throws IOException {
        long jI = this.f6557f.i(f6556n);
        g gVar = this.f6558g;
        if (jI == -1) {
            return gVar.j0();
        }
        gVar.getClass();
        return gVar.h0(jI, d.b);
    }

    public final char p0() throws IOException {
        int i10;
        y yVar = this.f6557f;
        if (!yVar.request(1L)) {
            S("Unterminated escape sequence");
            throw null;
        }
        g gVar = this.f6558g;
        byte B = gVar.B();
        if (B == 10 || B == 34 || B == 39 || B == 47 || B == 92) {
            return (char) B;
        }
        if (B == 98) {
            return '\b';
        }
        if (B == 102) {
            return '\f';
        }
        if (B == 110) {
            return '\n';
        }
        if (B == 114) {
            return '\r';
        }
        if (B == 116) {
            return '\t';
        }
        if (B != 117) {
            S("Invalid escape sequence: \\" + ((char) B));
            throw null;
        }
        if (!yVar.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + n());
        }
        char c10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            byte bA = gVar.A(i11);
            char c11 = (char) (c10 << 4);
            if (bA >= 48 && bA <= 57) {
                i10 = bA - 48;
            } else if (bA >= 97 && bA <= 102) {
                i10 = bA - 87;
            } else {
                if (bA < 65 || bA > 70) {
                    S("\\u".concat(gVar.h0(4L, d.b)));
                    throw null;
                }
                i10 = bA - 55;
            }
            c10 = (char) (i10 + c11);
        }
        gVar.l0(4L);
        return c10;
    }

    public final void q0(ByteString byteString) throws IOException {
        while (true) {
            long jI = this.f6557f.i(byteString);
            if (jI == -1) {
                S("Unterminated string");
                throw null;
            }
            g gVar = this.f6558g;
            if (gVar.A(jI) != 92) {
                gVar.l0(jI + 1);
                return;
            } else {
                gVar.l0(jI + 1);
                p0();
            }
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final boolean r() throws IOException {
        int iH0 = this.f6559h;
        if (iH0 == 0) {
            iH0 = h0();
        }
        return (iH0 == 2 || iH0 == 4 || iH0 == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final boolean s() throws IOException {
        int iH0 = this.f6559h;
        if (iH0 == 0) {
            iH0 = h0();
        }
        if (iH0 == 5) {
            this.f6559h = 0;
            int[] iArr = this.f6532d;
            int i10 = this.f6529a - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iH0 == 6) {
            this.f6559h = 0;
            int[] iArr2 = this.f6532d;
            int i11 = this.f6529a - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + B() + " at path " + n());
    }

    public final String toString() {
        return "JsonReader(" + this.f6557f + ")";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final double y() throws IOException {
        int iH0 = this.f6559h;
        if (iH0 == 0) {
            iH0 = h0();
        }
        if (iH0 == 16) {
            this.f6559h = 0;
            int[] iArr = this.f6532d;
            int i10 = this.f6529a - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f6560i;
        }
        if (iH0 == 17) {
            long j10 = this.f6561j;
            g gVar = this.f6558g;
            gVar.getClass();
            this.f6562k = gVar.h0(j10, d.b);
        } else if (iH0 == 9) {
            this.f6562k = n0(f6555m);
        } else if (iH0 == 8) {
            this.f6562k = n0(f6554l);
        } else if (iH0 == 10) {
            this.f6562k = o0();
        } else if (iH0 != 11) {
            throw new JsonDataException("Expected a double but was " + B() + " at path " + n());
        }
        this.f6559h = 11;
        try {
            double d10 = Double.parseDouble(this.f6562k);
            if (Double.isNaN(d10) || Double.isInfinite(d10)) {
                throw new JsonEncodingException("JSON forbids NaN and infinities: " + d10 + " at path " + n());
            }
            this.f6562k = null;
            this.f6559h = 0;
            int[] iArr2 = this.f6532d;
            int i11 = this.f6529a - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return d10;
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f6562k + " at path " + n());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final int z() throws IOException {
        int iH0 = this.f6559h;
        if (iH0 == 0) {
            iH0 = h0();
        }
        if (iH0 == 16) {
            long j10 = this.f6560i;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f6559h = 0;
                int[] iArr = this.f6532d;
                int i11 = this.f6529a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new JsonDataException("Expected an int but was " + this.f6560i + " at path " + n());
        }
        if (iH0 == 17) {
            long j11 = this.f6561j;
            g gVar = this.f6558g;
            gVar.getClass();
            this.f6562k = gVar.h0(j11, d.b);
        } else if (iH0 == 9 || iH0 == 8) {
            String strN0 = iH0 == 9 ? n0(f6555m) : n0(f6554l);
            this.f6562k = strN0;
            try {
                int i12 = Integer.parseInt(strN0);
                this.f6559h = 0;
                int[] iArr2 = this.f6532d;
                int i13 = this.f6529a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iH0 != 11) {
            throw new JsonDataException("Expected an int but was " + B() + " at path " + n());
        }
        this.f6559h = 11;
        try {
            double d10 = Double.parseDouble(this.f6562k);
            int i14 = (int) d10;
            if (i14 != d10) {
                throw new JsonDataException("Expected an int but was " + this.f6562k + " at path " + n());
            }
            this.f6562k = null;
            this.f6559h = 0;
            int[] iArr3 = this.f6532d;
            int i15 = this.f6529a - 1;
            iArr3[i15] = iArr3[i15] + 1;
            return i14;
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f6562k + " at path " + n());
        }
    }
}
