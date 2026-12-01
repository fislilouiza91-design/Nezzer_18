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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f46667a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46668a;

        static {
            int[] iArr = new int[Mode.values().length];
            f46668a = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46668a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46668a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46668a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46668a[Mode.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f46668a[Mode.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f46668a[Mode.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f46668a[Mode.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f46668a[Mode.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f46668a[Mode.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    public static void a(hl1.c cVar, StringBuilder sb2, int i12, boolean z12) throws FormatException {
        while (i12 > 1) {
            if (cVar.a() < 11) {
                throw FormatException.getFormatInstance();
            }
            int iB = cVar.b(11);
            sb2.append(f(iB / 45));
            sb2.append(f(iB % 45));
            i12 -= 2;
        }
        if (i12 == 1) {
            if (cVar.a() < 6) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(f(cVar.b(6)));
        }
        if (z12) {
            for (int length = sb2.length(); length < sb2.length(); length++) {
                if (sb2.charAt(length) == '%') {
                    if (length < sb2.length() - 1) {
                        int i13 = length + 1;
                        if (sb2.charAt(i13) == '%') {
                            sb2.deleteCharAt(i13);
                        } else {
                            sb2.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb2.setCharAt(length, (char) 29);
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
    public static void b(hl1.c cVar, StringBuilder sb2, int i12, CharacterSetECI characterSetECI, ArrayList arrayList, Hashtable hashtable) throws FormatException {
        String strName;
        boolean z12;
        int i13;
        boolean z13;
        boolean z14;
        boolean z15;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        byte b12;
        int i22;
        int i23;
        byte b13 = 128;
        if ((i12 << 3) > cVar.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i12];
        int i24 = 0;
        for (int i25 = 0; i25 < i12; i25++) {
            bArr[i25] = (byte) cVar.b(8);
        }
        if (characterSetECI == null) {
            String str = h.f55103a;
            if (hashtable != null) {
                DecodeHintType decodeHintType = DecodeHintType.CHARACTER_SET;
                if (hashtable.containsKey(decodeHintType)) {
                    strName = hashtable.get(decodeHintType).toString();
                } else {
                    if (i12 <= 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    int i26 = 0;
                    int i27 = 0;
                    i13 = 0;
                    z13 = true;
                    z14 = true;
                    z15 = true;
                    i14 = 0;
                    i15 = 0;
                    i16 = 0;
                    i17 = 0;
                    i18 = 0;
                    i19 = 0;
                    int i28 = 0;
                    int i29 = 0;
                    while (i13 < i12 && (z13 || z14 || z15)) {
                        b12 = bArr[i13];
                        i22 = b12 & Draft_75.END_OF_FRAME;
                        if (!z15) {
                            if (i14 > 0) {
                                if ((b12 & b13) != 0) {
                                    i14--;
                                }
                            } else if ((b12 & 128) != 0) {
                                if ((b12 & 64) != 0) {
                                    i23 = i14 + 1;
                                    if ((b12 & 32) == 0) {
                                        i16++;
                                    } else {
                                        i23 = i14 + 2;
                                        if ((b12 & 16) == 0) {
                                            i17++;
                                        } else {
                                            i14 += 3;
                                            if ((b12 & 8) == 0) {
                                                i18++;
                                            }
                                        }
                                    }
                                    i14 = i23;
                                }
                            }
                            z15 = false;
                        }
                        if (z13) {
                            if (i22 <= 127 && i22 < 160) {
                                z13 = false;
                            } else if (i22 > 159 && (i22 < 192 || i22 == 215 || i22 == 247)) {
                                i19++;
                            }
                        }
                        if (!z14) {
                            if (i15 > 0) {
                                if (i22 >= 64 || i22 == 127 || i22 > 252) {
                                    z14 = false;
                                } else {
                                    i15--;
                                }
                            } else if (i22 != b13 || i22 == 160 || i22 > 239) {
                                z14 = false;
                            } else if (i22 <= 160 || i22 >= 224) {
                                if (i22 > 127) {
                                    i15++;
                                    int i32 = i28 + 1;
                                    if (i32 > i27) {
                                        i27 = i32;
                                        i28 = i27;
                                    } else {
                                        i28 = i32;
                                    }
                                } else {
                                    i28 = 0;
                                }
                                i29 = 0;
                            } else {
                                i24++;
                                int i33 = i29 + 1;
                                if (i33 > i26) {
                                    i26 = i33;
                                    i29 = i26;
                                } else {
                                    i29 = i33;
                                }
                                i28 = 0;
                            }
                        }
                        i13++;
                        b13 = 128;
                    }
                    if (z15 && i14 > 0) {
                        z15 = false;
                    }
                    if (z14 && i15 > 0) {
                        z14 = false;
                    }
                    if (!z15 && (z12 || i16 + i17 + i18 > 0)) {
                        strName = "UTF8";
                    } else if (!z14 && (h.f55104b || i26 >= 3 || i27 >= 3)) {
                        strName = "SJIS";
                    } else if (z13 || !z14) {
                        if (z13) {
                            strName = "ISO8859_1";
                        } else if (z14) {
                            strName = "SJIS";
                        } else if (z15) {
                            strName = "UTF8";
                        } else {
                            strName = h.f55103a;
                        }
                    } else if (!(i26 == 2 && i24 == 2) && i19 * 10 < i12) {
                        strName = "ISO8859_1";
                    } else {
                        strName = "SJIS";
                    }
                }
            } else {
                if (i12 <= 3) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                int i210 = 0;
                int i211 = 0;
                i13 = 0;
                z13 = true;
                z14 = true;
                z15 = true;
                i14 = 0;
                i15 = 0;
                i16 = 0;
                i17 = 0;
                i18 = 0;
                i19 = 0;
                int i212 = 0;
                int i213 = 0;
                while (i13 < i12) {
                    b12 = bArr[i13];
                    i22 = b12 & Draft_75.END_OF_FRAME;
                    if (!z15) {
                        if (i14 > 0) {
                            if ((b12 & b13) != 0) {
                                i14--;
                            }
                        } else if ((b12 & 128) != 0) {
                            if ((b12 & 64) != 0) {
                                i23 = i14 + 1;
                                if ((b12 & 32) == 0) {
                                    i16++;
                                } else {
                                    i23 = i14 + 2;
                                    if ((b12 & 16) == 0) {
                                        i17++;
                                    } else {
                                        i14 += 3;
                                        if ((b12 & 8) == 0) {
                                            i18++;
                                        }
                                    }
                                }
                                i14 = i23;
                            }
                        }
                        z15 = false;
                    }
                    if (z13) {
                        if (i22 <= 127) {
                            if (i22 > 159) {
                                i19++;
                            }
                        } else if (i22 > 159) {
                            i19++;
                        }
                    }
                    if (!z14) {
                        if (i15 > 0) {
                            if (i22 >= 64) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                        } else if (i22 != b13) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                    }
                    i13++;
                    b13 = 128;
                }
                if (z15) {
                    z15 = false;
                }
                if (z14) {
                    z14 = false;
                }
                if (!z15) {
                    if (!z14) {
                        if (z13) {
                            if (z13) {
                                strName = "ISO8859_1";
                            } else if (z14) {
                                strName = "SJIS";
                            } else if (z15) {
                                strName = "UTF8";
                            } else {
                                strName = h.f55103a;
                            }
                        } else if (z13) {
                            strName = "ISO8859_1";
                        } else if (z14) {
                            strName = "SJIS";
                        } else if (z15) {
                            strName = "UTF8";
                        } else {
                            strName = h.f55103a;
                        }
                    } else if (z13) {
                        if (z13) {
                            strName = "ISO8859_1";
                        } else if (z14) {
                            strName = "SJIS";
                        } else if (z15) {
                            strName = "UTF8";
                        } else {
                            strName = h.f55103a;
                        }
                    } else if (z13) {
                        strName = "ISO8859_1";
                    } else if (z14) {
                        strName = "SJIS";
                    } else if (z15) {
                        strName = "UTF8";
                    } else {
                        strName = h.f55103a;
                    }
                } else if (!z14) {
                    if (z13) {
                        if (z13) {
                            strName = "ISO8859_1";
                        } else if (z14) {
                            strName = "SJIS";
                        } else if (z15) {
                            strName = "UTF8";
                        } else {
                            strName = h.f55103a;
                        }
                    } else if (z13) {
                        strName = "ISO8859_1";
                    } else if (z14) {
                        strName = "SJIS";
                    } else if (z15) {
                        strName = "UTF8";
                    } else {
                        strName = h.f55103a;
                    }
                } else if (z13) {
                    if (z13) {
                        strName = "ISO8859_1";
                    } else if (z14) {
                        strName = "SJIS";
                    } else if (z15) {
                        strName = "UTF8";
                    } else {
                        strName = h.f55103a;
                    }
                } else if (z13) {
                    strName = "ISO8859_1";
                } else if (z14) {
                    strName = "SJIS";
                } else if (z15) {
                    strName = "UTF8";
                } else {
                    strName = h.f55103a;
                }
            }
        } else {
            strName = characterSetECI.name();
        }
        try {
            sb2.append(new String(bArr, strName));
            arrayList.add(bArr);
        } catch (UnsupportedEncodingException unused) {
            throw FormatException.getFormatInstance();
        }
    }

    public static void c(hl1.c cVar, StringBuilder sb2, int i12) throws FormatException {
        if (i12 * 13 > cVar.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i12 * 2];
        int i13 = 0;
        while (i12 > 0) {
            int iB = cVar.b(13);
            int i14 = (iB % 96) | ((iB / 96) << 8);
            int i15 = i14 + (i14 < 959 ? 41377 : 42657);
            bArr[i13] = (byte) (i15 >> 8);
            bArr[i13 + 1] = (byte) i15;
            i13 += 2;
            i12--;
        }
        try {
            sb2.append(new String(bArr, "GB2312"));
        } catch (UnsupportedEncodingException unused) {
            throw FormatException.getFormatInstance();
        }
    }

    public static void d(hl1.c cVar, StringBuilder sb2, int i12) throws FormatException {
        if (i12 * 13 > cVar.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i12 * 2];
        int i13 = 0;
        while (i12 > 0) {
            int iB = cVar.b(13);
            int i14 = (iB % 192) | ((iB / 192) << 8);
            int i15 = i14 + (i14 < 7936 ? 33088 : 49472);
            bArr[i13] = (byte) (i15 >> 8);
            bArr[i13 + 1] = (byte) i15;
            i13 += 2;
            i12--;
        }
        try {
            sb2.append(new String(bArr, "SJIS"));
        } catch (UnsupportedEncodingException unused) {
            throw FormatException.getFormatInstance();
        }
    }

    public static void e(hl1.c cVar, StringBuilder sb2, int i12) throws FormatException {
        while (i12 >= 3) {
            if (cVar.a() < 10) {
                throw FormatException.getFormatInstance();
            }
            int iB = cVar.b(10);
            if (iB >= 1000) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(f(iB / 100));
            sb2.append(f((iB / 10) % 10));
            sb2.append(f(iB % 10));
            i12 -= 3;
        }
        if (i12 == 2) {
            if (cVar.a() < 7) {
                throw FormatException.getFormatInstance();
            }
            int iB2 = cVar.b(7);
            if (iB2 >= 100) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(f(iB2 / 10));
            sb2.append(f(iB2 % 10));
            return;
        }
        if (i12 == 1) {
            if (cVar.a() < 4) {
                throw FormatException.getFormatInstance();
            }
            int iB3 = cVar.b(4);
            if (iB3 >= 10) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(f(iB3));
        }
    }

    public static char f(int i12) throws FormatException {
        char[] cArr = f46667a;
        if (i12 < cArr.length) {
            return cArr[i12];
        }
        throw FormatException.getFormatInstance();
    }
}
