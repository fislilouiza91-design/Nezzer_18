package com.google.zxing.qrcode.decoder;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import hl1.h;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Hashtable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public static final char[] a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Mode.values().length];
            a = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Mode.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Mode.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[Mode.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[Mode.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[Mode.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[Mode.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    public static void a(hl1.c cVar, StringBuilder sb, int i, boolean z) throws FormatException {
        while (i > 1) {
            if (cVar.a() < 11) {
                throw FormatException.getFormatInstance();
            }
            int iB = cVar.b(11);
            sb.append(f(iB / 45));
            sb.append(f(iB % 45));
            i -= 2;
        }
        if (i == 1) {
            if (cVar.a() < 6) {
                throw FormatException.getFormatInstance();
            }
            sb.append(f(cVar.b(6)));
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x013e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0140  */
    /* JADX WARN: Code duplicated, block: B:113:0x0144  */
    /* JADX WARN: Code duplicated, block: B:118:0x014d  */
    /* JADX WARN: Code duplicated, block: B:119:0x014f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0153 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x015f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x016a  */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b A[PHI: r14
      0x008b: PHI (r14v2 int) = (r14v1 int), (r14v7 int) binds: [B:30:0x0082, B:34:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00be  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00da  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ea  */
    public static void b(hl1.c cVar, StringBuilder sb, int i, CharacterSetECI characterSetECI, ArrayList arrayList, Hashtable hashtable) throws FormatException {
        String strName;
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b;
        int i9;
        int i10;
        byte b2 = 128;
        if ((i << 3) > cVar.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i];
        int i11 = 0;
        for (int i12 = 0; i12 < i; i12++) {
            bArr[i12] = (byte) cVar.b(8);
        }
        if (characterSetECI == null) {
            String str = h.a;
            if (hashtable != null) {
                DecodeHintType decodeHintType = DecodeHintType.CHARACTER_SET;
                if (hashtable.containsKey(decodeHintType)) {
                    strName = hashtable.get(decodeHintType).toString();
                } else {
                    if (i <= 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i13 = 0;
                    int i14 = 0;
                    i2 = 0;
                    z2 = true;
                    z3 = true;
                    z4 = true;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                    int i15 = 0;
                    int i16 = 0;
                    while (i2 < i && (z2 || z3 || z4)) {
                        b = bArr[i2];
                        i9 = b & Draft_75.END_OF_FRAME;
                        if (!z4) {
                            if (i3 > 0) {
                                if ((b & b2) != 0) {
                                    i3--;
                                }
                            } else if ((b & 128) != 0) {
                                if ((b & 64) != 0) {
                                    i10 = i3 + 1;
                                    if ((b & 32) == 0) {
                                        i5++;
                                    } else {
                                        i10 = i3 + 2;
                                        if ((b & 16) == 0) {
                                            i6++;
                                        } else {
                                            i3 += 3;
                                            if ((b & 8) == 0) {
                                                i7++;
                                            }
                                        }
                                    }
                                    i3 = i10;
                                }
                            }
                            z4 = false;
                        }
                        if (z2) {
                            if (i9 <= 127 && i9 < 160) {
                                z2 = false;
                            } else if (i9 > 159 && (i9 < 192 || i9 == 215 || i9 == 247)) {
                                i8++;
                            }
                        }
                        if (!z3) {
                            if (i4 > 0) {
                                if (i9 >= 64 || i9 == 127 || i9 > 252) {
                                    z3 = false;
                                } else {
                                    i4--;
                                }
                            } else if (i9 != b2 || i9 == 160 || i9 > 239) {
                                z3 = false;
                            } else if (i9 <= 160 || i9 >= 224) {
                                if (i9 > 127) {
                                    i4++;
                                    int i17 = i15 + 1;
                                    if (i17 > i14) {
                                        i14 = i17;
                                        i15 = i14;
                                    } else {
                                        i15 = i17;
                                    }
                                } else {
                                    i15 = 0;
                                }
                                i16 = 0;
                            } else {
                                i11++;
                                int i18 = i16 + 1;
                                if (i18 > i13) {
                                    i13 = i18;
                                    i16 = i13;
                                } else {
                                    i16 = i18;
                                }
                                i15 = 0;
                            }
                        }
                        i2++;
                        b2 = 128;
                    }
                    if (z4 && i3 > 0) {
                        z4 = false;
                    }
                    if (z3 && i4 > 0) {
                        z3 = false;
                    }
                    if (!z4 && (z || i5 + i6 + i7 > 0)) {
                        strName = "UTF8";
                    } else if (!z3 && (h.b || i13 >= 3 || i14 >= 3)) {
                        strName = "SJIS";
                    } else if (z2 || !z3) {
                        if (z2) {
                            strName = "ISO8859_1";
                        } else if (z3) {
                            strName = "SJIS";
                        } else if (z4) {
                            strName = "UTF8";
                        } else {
                            strName = h.a;
                        }
                    } else if (!(i13 == 2 && i11 == 2) && i8 * 10 < i) {
                        strName = "ISO8859_1";
                    } else {
                        strName = "SJIS";
                    }
                }
            } else {
                if (i <= 3) {
                    z = false;
                } else {
                    z = false;
                }
                int i19 = 0;
                int i110 = 0;
                i2 = 0;
                z2 = true;
                z3 = true;
                z4 = true;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                i8 = 0;
                int i111 = 0;
                int i112 = 0;
                while (i2 < i) {
                    b = bArr[i2];
                    i9 = b & Draft_75.END_OF_FRAME;
                    if (!z4) {
                        if (i3 > 0) {
                            if ((b & b2) != 0) {
                                i3--;
                            }
                        } else if ((b & 128) != 0) {
                            if ((b & 64) != 0) {
                                i10 = i3 + 1;
                                if ((b & 32) == 0) {
                                    i5++;
                                } else {
                                    i10 = i3 + 2;
                                    if ((b & 16) == 0) {
                                        i6++;
                                    } else {
                                        i3 += 3;
                                        if ((b & 8) == 0) {
                                            i7++;
                                        }
                                    }
                                }
                                i3 = i10;
                            }
                        }
                        z4 = false;
                    }
                    if (z2) {
                        if (i9 <= 127) {
                            if (i9 > 159) {
                                i8++;
                            }
                        } else if (i9 > 159) {
                            i8++;
                        }
                    }
                    if (!z3) {
                        if (i4 > 0) {
                            if (i9 >= 64) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                        } else if (i9 != b2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                    }
                    i2++;
                    b2 = 128;
                }
                if (z4) {
                    z4 = false;
                }
                if (z3) {
                    z3 = false;
                }
                if (!z4) {
                    if (!z3) {
                        if (z2) {
                            if (z2) {
                                strName = "ISO8859_1";
                            } else if (z3) {
                                strName = "SJIS";
                            } else if (z4) {
                                strName = "UTF8";
                            } else {
                                strName = h.a;
                            }
                        } else if (z2) {
                            strName = "ISO8859_1";
                        } else if (z3) {
                            strName = "SJIS";
                        } else if (z4) {
                            strName = "UTF8";
                        } else {
                            strName = h.a;
                        }
                    } else if (z2) {
                        if (z2) {
                            strName = "ISO8859_1";
                        } else if (z3) {
                            strName = "SJIS";
                        } else if (z4) {
                            strName = "UTF8";
                        } else {
                            strName = h.a;
                        }
                    } else if (z2) {
                        strName = "ISO8859_1";
                    } else if (z3) {
                        strName = "SJIS";
                    } else if (z4) {
                        strName = "UTF8";
                    } else {
                        strName = h.a;
                    }
                } else if (!z3) {
                    if (z2) {
                        if (z2) {
                            strName = "ISO8859_1";
                        } else if (z3) {
                            strName = "SJIS";
                        } else if (z4) {
                            strName = "UTF8";
                        } else {
                            strName = h.a;
                        }
                    } else if (z2) {
                        strName = "ISO8859_1";
                    } else if (z3) {
                        strName = "SJIS";
                    } else if (z4) {
                        strName = "UTF8";
                    } else {
                        strName = h.a;
                    }
                } else if (z2) {
                    if (z2) {
                        strName = "ISO8859_1";
                    } else if (z3) {
                        strName = "SJIS";
                    } else if (z4) {
                        strName = "UTF8";
                    } else {
                        strName = h.a;
                    }
                } else if (z2) {
                    strName = "ISO8859_1";
                } else if (z3) {
                    strName = "SJIS";
                } else if (z4) {
                    strName = "UTF8";
                } else {
                    strName = h.a;
                }
            }
        } else {
            strName = characterSetECI.name();
        }
        try {
            sb.append(new String(bArr, strName));
            arrayList.add(bArr);
        } catch (UnsupportedEncodingException unused) {
            throw FormatException.getFormatInstance();
        }
    }

    public static void c(hl1.c cVar, StringBuilder sb, int i) throws FormatException {
        if (i * 13 > cVar.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iB = cVar.b(13);
            int i3 = (iB % 96) | ((iB / 96) << 8);
            int i4 = i3 + (i3 < 959 ? 41377 : 42657);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        try {
            sb.append(new String(bArr, "GB2312"));
        } catch (UnsupportedEncodingException unused) {
            throw FormatException.getFormatInstance();
        }
    }

    public static void d(hl1.c cVar, StringBuilder sb, int i) throws FormatException {
        if (i * 13 > cVar.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iB = cVar.b(13);
            int i3 = (iB % 192) | ((iB / 192) << 8);
            int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        try {
            sb.append(new String(bArr, "SJIS"));
        } catch (UnsupportedEncodingException unused) {
            throw FormatException.getFormatInstance();
        }
    }

    public static void e(hl1.c cVar, StringBuilder sb, int i) throws FormatException {
        while (i >= 3) {
            if (cVar.a() < 10) {
                throw FormatException.getFormatInstance();
            }
            int iB = cVar.b(10);
            if (iB >= 1000) {
                throw FormatException.getFormatInstance();
            }
            sb.append(f(iB / 100));
            sb.append(f((iB / 10) % 10));
            sb.append(f(iB % 10));
            i -= 3;
        }
        if (i == 2) {
            if (cVar.a() < 7) {
                throw FormatException.getFormatInstance();
            }
            int iB2 = cVar.b(7);
            if (iB2 >= 100) {
                throw FormatException.getFormatInstance();
            }
            sb.append(f(iB2 / 10));
            sb.append(f(iB2 % 10));
            return;
        }
        if (i == 1) {
            if (cVar.a() < 4) {
                throw FormatException.getFormatInstance();
            }
            int iB3 = cVar.b(4);
            if (iB3 >= 10) {
                throw FormatException.getFormatInstance();
            }
            sb.append(f(iB3));
        }
    }

    public static char f(int i) throws FormatException {
        char[] cArr = a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw FormatException.getFormatInstance();
    }
}
