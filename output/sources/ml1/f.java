package ml1;

import com.alibaba.fastjson.parser.JSONLexer;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.google.zxing.pdf417.encoder.Compaction;
import com.taobao.ju.track.csv.CsvReader;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f61992c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f61990a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, Draft_75.CR, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f61991b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, Draft_75.CR, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f61993d = new byte[128];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f61994e = StandardCharsets.ISO_8859_1;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61995a;

        static {
            int[] iArr = new int[Compaction.values().length];
            f61995a = iArr;
            try {
                iArr[Compaction.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61995a[Compaction.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61995a[Compaction.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        int i12 = 0;
        byte[] bArr = new byte[128];
        f61992c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i13 = 0;
        while (true) {
            byte[] bArr2 = f61990a;
            if (i13 >= bArr2.length) {
                break;
            }
            byte b12 = bArr2[i13];
            if (b12 > 0) {
                f61992c[b12] = (byte) i13;
            }
            i13++;
        }
        Arrays.fill(f61993d, (byte) -1);
        while (true) {
            byte[] bArr3 = f61991b;
            if (i12 >= bArr3.length) {
                return;
            }
            byte b13 = bArr3[i12];
            if (b13 > 0) {
                f61993d[b13] = (byte) i12;
            }
            i12++;
        }
    }

    public static void a(int i12, int i13, StringBuilder sb2, byte[] bArr) {
        if (i12 == 1 && i13 == 0) {
            sb2.append((char) 913);
        } else if (i12 % 6 == 0) {
            sb2.append((char) 924);
        } else {
            sb2.append((char) 901);
        }
        int i14 = 0;
        if (i12 >= 6) {
            char[] cArr = new char[5];
            int i15 = 0;
            while (i12 - i15 >= 6) {
                long j12 = 0;
                for (int i16 = 0; i16 < 6; i16++) {
                    j12 = (j12 << 8) + ((long) (bArr[i15 + i16] & Draft_75.END_OF_FRAME));
                }
                for (int i17 = 0; i17 < 5; i17++) {
                    cArr[i17] = (char) (j12 % 900);
                    j12 /= 900;
                }
                for (int i18 = 4; i18 >= 0; i18--) {
                    sb2.append(cArr[i18]);
                }
                i15 += 6;
            }
            i14 = i15;
        }
        while (i14 < i12) {
            sb2.append((char) (bArr[i14] & Draft_75.END_OF_FRAME));
            i14++;
        }
    }

    public static void b(StringBuilder sb2, int i12, int i13, String str) {
        StringBuilder sb3 = new StringBuilder((i13 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i14 = 0;
        while (i14 < i13) {
            sb3.setLength(0);
            int iMin = Math.min(44, i13 - i14);
            StringBuilder sb4 = new StringBuilder("1");
            int i15 = i12 + i14;
            sb4.append(str.substring(i15, i15 + iMin));
            BigInteger bigInteger = new BigInteger(sb4.toString());
            do {
                sb3.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb3.length() - 1; length >= 0; length--) {
                sb2.append(sb3.charAt(length));
            }
            i14 += iMin;
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x00e4 A[EDGE_INSN: B:76:0x00e4->B:57:0x00e4 BREAK  A[LOOP:0: B:3:0x000e->B:93:0x000e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x000e A[SYNTHETIC] */
    public static int c(int i12, int i13, int i14, String str, StringBuilder sb2) {
        char cCharAt;
        StringBuilder sb3 = new StringBuilder(i13);
        int i15 = i14;
        int i16 = 0;
        while (true) {
            int i17 = i12 + i16;
            char cCharAt2 = str.charAt(i17);
            byte[] bArr = f61993d;
            byte[] bArr2 = f61992c;
            if (i15 == 0) {
                if (e(cCharAt2)) {
                    if (cCharAt2 == ' ') {
                        sb3.append(JSONLexer.EOI);
                    } else {
                        sb3.append((char) (cCharAt2 - 'A'));
                    }
                } else if (d(cCharAt2)) {
                    sb3.append(CsvReader.Letters.ESCAPE);
                    i15 = 1;
                } else if (bArr2[cCharAt2] != -1) {
                    sb3.append((char) 28);
                    i15 = 2;
                } else {
                    sb3.append((char) 29);
                    sb3.append((char) bArr[cCharAt2]);
                }
                i16++;
                if (i16 >= i13) {
                    break;
                    break;
                }
            } else {
                if (i15 != 1) {
                    if (i15 != 2) {
                        byte b12 = bArr[cCharAt2];
                        if (b12 != -1) {
                            sb3.append((char) b12);
                        } else {
                            sb3.append((char) 29);
                            i15 = 0;
                        }
                    } else {
                        byte b13 = bArr2[cCharAt2];
                        if (b13 != -1) {
                            sb3.append((char) b13);
                        } else if (e(cCharAt2)) {
                            sb3.append((char) 28);
                            i15 = 0;
                        } else if (d(cCharAt2)) {
                            sb3.append(CsvReader.Letters.ESCAPE);
                            i15 = 1;
                        } else {
                            int i18 = i17 + 1;
                            if (i18 >= i13 || bArr[str.charAt(i18)] == -1) {
                                sb3.append((char) 29);
                                sb3.append((char) bArr[cCharAt2]);
                            } else {
                                sb3.append((char) 25);
                                i15 = 3;
                            }
                        }
                    }
                } else if (d(cCharAt2)) {
                    if (cCharAt2 == ' ') {
                        sb3.append(JSONLexer.EOI);
                    } else {
                        sb3.append((char) (cCharAt2 - 'a'));
                    }
                } else if (e(cCharAt2)) {
                    sb3.append(CsvReader.Letters.ESCAPE);
                    sb3.append((char) (cCharAt2 - 'A'));
                } else if (bArr2[cCharAt2] != -1) {
                    sb3.append((char) 28);
                    i15 = 2;
                } else {
                    sb3.append((char) 29);
                    sb3.append((char) bArr[cCharAt2]);
                }
                i16++;
                if (i16 >= i13) {
                    break;
                }
            }
        }
        int length = sb3.length();
        char c12 = 0;
        for (int i19 = 0; i19 < length; i19++) {
            if (i19 % 2 != 0) {
                cCharAt = (char) (sb3.charAt(i19) + (c12 * 30));
                sb2.append(cCharAt);
            } else {
                cCharAt = sb3.charAt(i19);
            }
            c12 = cCharAt;
        }
        if (length % 2 != 0) {
            sb2.append((char) ((c12 * 30) + 29));
        }
        return i15;
    }

    public static boolean d(char c12) {
        if (c12 != ' ') {
            return c12 >= 'a' && c12 <= 'z';
        }
        return true;
    }

    public static boolean e(char c12) {
        if (c12 != ' ') {
            return c12 >= 'A' && c12 <= 'Z';
        }
        return true;
    }
}
