package com.alibaba.fastjson.parser;

import android.taobao.windvane.jsbridge.utils.StatusBarUtils;
import androidx.concurrent.futures.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class JSONLexer {
    public static final char[] CA;
    public static final int END = 4;
    public static final char EOI = 26;
    static final int[] IA;
    public static final int NOT_MATCH = -1;
    public static final int NOT_MATCH_NAME = -2;
    public static final int UNKNOWN = 0;
    private static boolean V6 = false;
    public static final int VALUE = 3;
    protected static final int[] digits;
    public static final boolean[] firstIdentifierFlags;
    public static final boolean[] identifierFlags;
    private static final ThreadLocal<char[]> sbufLocal;
    protected int bp;
    public Calendar calendar;

    /* JADX INFO: renamed from: ch, reason: collision with root package name */
    protected char f9377ch;
    public boolean disableCircularReferenceDetect;
    protected int eofPos;
    protected boolean exp;
    public int features;
    protected long fieldHash;
    protected boolean hasSpecial;
    protected boolean isDouble;
    protected final int len;
    public Locale locale;
    public int matchStat;
    protected int np;
    protected int pos;
    protected char[] sbuf;
    protected int sp;
    protected String stringDefaultValue;
    protected final String text;
    public TimeZone timeZone;
    protected int token;

    static {
        int i10;
        char c10;
        char c11;
        try {
            i10 = Class.forName("android.os.Build$VERSION").getField("SDK_INT").getInt(null);
            while (true) {
                boolean[] zArr = firstIdentifierFlags;
                if (c11 >= zArr.length) {
                    break;
                }
                if (c11 >= 'A' && c11 <= 'Z') {
                    zArr[c11] = true;
                } else if (c11 >= 'a' && c11 <= 'z') {
                    zArr[c11] = true;
                } else if (c11 == '_') {
                    zArr[c11] = true;
                }
                c11 = (char) (c11 + 1);
            }
            while (true) {
                boolean[] zArr2 = identifierFlags;
                if (c10 >= zArr2.length) {
                    return;
                }
                if (c10 >= 'A' && c10 <= 'Z') {
                    zArr2[c10] = true;
                } else if (c10 >= 'a' && c10 <= 'z') {
                    zArr2[c10] = true;
                } else if (c10 == '_') {
                    zArr2[c10] = true;
                } else if (c10 >= '0' && c10 <= '9') {
                    zArr2[c10] = true;
                }
                c10 = (char) (c10 + 1);
            }
        } catch (Exception unused) {
            i10 = -1;
        }
        c10 = 0;
        V6 = i10 >= 23;
        sbufLocal = new ThreadLocal<>();
        digits = new int[103];
        for (int i11 = 48; i11 <= 57; i11++) {
            digits[i11] = i11 - 48;
        }
        for (int i12 = 97; i12 <= 102; i12++) {
            digits[i12] = i12 - 87;
        }
        for (int i13 = 65; i13 <= 70; i13++) {
            digits[i13] = i13 - 55;
        }
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        CA = charArray;
        int[] iArr = new int[256];
        IA = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i14 = 0; i14 < length; i14++) {
            IA[CA[i14]] = i14;
        }
        IA[61] = 0;
        firstIdentifierFlags = new boolean[256];
        c11 = 0;
        identifierFlags = new boolean[256];
    }

    public JSONLexer(String str) {
        this(str, JSON.DEFAULT_PARSER_FEATURE);
    }

    public static boolean checkDate(char c10, char c11, char c12, char c13, char c14, char c15, int i10, int i11) {
        if (c10 >= '1' && c10 <= '3' && c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9') {
            if (c14 == '0') {
                if (c15 < '1' || c15 > '9') {
                    return false;
                }
            } else if (c14 != '1' || (c15 != '0' && c15 != '1' && c15 != '2')) {
                return false;
            }
            if (i10 == 48) {
                return i11 >= 49 && i11 <= 57;
            }
            if (i10 != 49 && i10 != 50) {
                return i10 == 51 && (i11 == 48 || i11 == 49);
            }
            if (i11 >= 48 && i11 <= 57) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkTime(char c10, char c11, char c12, char c13, char c14, char c15) {
        if (c10 == '0') {
            if (c11 < '0' || c11 > '9') {
                return false;
            }
        } else {
            if (c10 != '1') {
                if (c10 == '2' && c11 >= '0' && c11 <= '4') {
                }
                return false;
            }
            if (c11 < '0' || c11 > '9') {
                return false;
            }
        }
        if (c12 < '0' || c12 > '5') {
            if (c12 != '6' || c13 != '0') {
                return false;
            }
        } else if (c13 < '0' || c13 > '9') {
            return false;
        }
        if (c14 < '0' || c14 > '5') {
            return c14 == '6' && c15 == '0';
        }
        return c15 >= '0' && c15 <= '9';
    }

    public static final byte[] decodeFast(String str, int i10, int i11) {
        int i12;
        int i13;
        if (i11 == 0) {
            return new byte[0];
        }
        int i14 = (i10 + i11) - 1;
        int i15 = i10;
        while (i15 < i14 && IA[str.charAt(i15)] < 0) {
            i15++;
        }
        while (i14 > 0 && IA[str.charAt(i14)] < 0) {
            i14--;
        }
        if (str.charAt(i14) == '=') {
            i12 = str.charAt(i14 + (-1)) == '=' ? 2 : 1;
        } else {
            i12 = 0;
        }
        int i16 = (i14 - i15) + 1;
        if (i11 > 76) {
            i13 = (str.charAt(76) == '\r' ? i16 / 78 : 0) << 1;
        } else {
            i13 = 0;
        }
        int i17 = (((i16 - i13) * 6) >> 3) - i12;
        byte[] bArr = new byte[i17];
        int i18 = (i17 / 3) * 3;
        int i19 = 0;
        int i20 = 0;
        while (i19 < i18) {
            int[] iArr = IA;
            int i21 = i15 + 4;
            int i22 = iArr[str.charAt(i15 + 3)] | (iArr[str.charAt(i15 + 1)] << 12) | (iArr[str.charAt(i15)] << 18) | (iArr[str.charAt(i15 + 2)] << 6);
            bArr[i19] = (byte) (i22 >> 16);
            int i23 = i19 + 2;
            bArr[i19 + 1] = (byte) (i22 >> 8);
            i19 += 3;
            bArr[i23] = (byte) i22;
            if (i13 <= 0 || (i20 = i20 + 1) != 19) {
                i15 = i21;
            } else {
                i15 += 6;
                i20 = 0;
            }
        }
        if (i19 < i17) {
            int i24 = 0;
            int i25 = 0;
            while (i15 <= i14 - i12) {
                i24 |= IA[str.charAt(i15)] << (18 - (i25 * 6));
                i25++;
                i15++;
            }
            int i26 = 16;
            while (i19 < i17) {
                bArr[i19] = (byte) (i24 >> i26);
                i26 -= 8;
                i19++;
            }
        }
        return bArr;
    }

    private int matchFieldHash(long j10) {
        char cCharAt = this.f9377ch;
        int i10 = 1;
        while (cCharAt != '\"' && cCharAt != '\'') {
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t' && cCharAt != '\f' && cCharAt != '\b') {
                this.fieldHash = 0L;
                this.matchStat = -2;
                return 0;
            }
            int i11 = i10 + 1;
            int i12 = this.bp + i10;
            cCharAt = i12 >= this.len ? EOI : this.text.charAt(i12);
            i10 = i11;
        }
        long j11 = -3750763034362895579L;
        for (int i13 = this.bp + i10; i13 < this.len; i13++) {
            char cCharAt2 = this.text.charAt(i13);
            if (cCharAt2 == cCharAt) {
                i10 += (i13 - this.bp) - i10;
                break;
            }
            j11 = 1099511628211L * (((long) cCharAt2) ^ j11);
        }
        if (j11 != j10) {
            this.fieldHash = j11;
            this.matchStat = -2;
            return 0;
        }
        int i14 = i10 + 1;
        int i15 = this.bp + i14;
        char cCharAt3 = i15 >= this.len ? EOI : this.text.charAt(i15);
        while (cCharAt3 != ':') {
            if (cCharAt3 > ' ' || !(cCharAt3 == ' ' || cCharAt3 == '\n' || cCharAt3 == '\r' || cCharAt3 == '\t' || cCharAt3 == '\f' || cCharAt3 == '\b')) {
                throw new JSONException("match feild error expect ':'");
            }
            int i16 = i14 + 1;
            int i17 = this.bp + i14;
            cCharAt3 = i17 >= this.len ? EOI : this.text.charAt(i17);
            i14 = i16;
        }
        return i14 + 1;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0103  */
    private static String readString(char[] cArr, int i10) {
        int i11;
        int i12 = 5;
        char[] cArr2 = new char[i10];
        int i13 = 0;
        int i14 = 0;
        while (i13 < i10) {
            char c10 = cArr[i13];
            if (c10 != '\\') {
                cArr2[i14] = c10;
                i14++;
            } else {
                int i15 = i13 + 1;
                char c11 = cArr[i15];
                if (c11 == '\"') {
                    i11 = i14 + 1;
                    cArr2[i14] = '\"';
                } else if (c11 != '\'') {
                    if (c11 == 'F') {
                        i11 = i14 + 1;
                        cArr2[i14] = '\f';
                    } else if (c11 == '\\') {
                        i11 = i14 + 1;
                        cArr2[i14] = '\\';
                    } else if (c11 == 'b') {
                        i11 = i14 + 1;
                        cArr2[i14] = '\b';
                    } else if (c11 == 'f') {
                        i11 = i14 + 1;
                        cArr2[i14] = '\f';
                    } else if (c11 == 'n') {
                        i11 = i14 + 1;
                        cArr2[i14] = '\n';
                    } else if (c11 == 'r') {
                        i11 = i14 + 1;
                        cArr2[i14] = '\r';
                    } else if (c11 != 'x') {
                        switch (c11) {
                            case '/':
                                i11 = i14 + 1;
                                cArr2[i14] = '/';
                                break;
                            case '0':
                                i11 = i14 + 1;
                                cArr2[i14] = 0;
                                break;
                            case '1':
                                i11 = i14 + 1;
                                cArr2[i14] = 1;
                                break;
                            case '2':
                                i11 = i14 + 1;
                                cArr2[i14] = 2;
                                break;
                            case '3':
                                i11 = i14 + 1;
                                cArr2[i14] = 3;
                                break;
                            case '4':
                                i11 = i14 + 1;
                                cArr2[i14] = 4;
                                break;
                            case '5':
                                i11 = i14 + 1;
                                cArr2[i14] = 5;
                                break;
                            case '6':
                                i11 = i14 + 1;
                                cArr2[i14] = 6;
                                break;
                            case '7':
                                i11 = i14 + 1;
                                cArr2[i14] = 7;
                                break;
                            default:
                                switch (c11) {
                                    case 't':
                                        i11 = i14 + 1;
                                        cArr2[i14] = '\t';
                                        break;
                                    case 'u':
                                        char c12 = cArr[i13 + 2];
                                        char c13 = cArr[i13 + 3];
                                        char c14 = cArr[i13 + 4];
                                        i13 += i12;
                                        cArr2[i14] = (char) Integer.parseInt(new String(new char[]{c12, c13, c14, cArr[i13]}), 16);
                                        i14++;
                                        break;
                                    case 'v':
                                        cArr2[i14] = 11;
                                        i14++;
                                        i13 = i15;
                                        break;
                                    default:
                                        throw new JSONException("unclosed.str.lit");
                                }
                                break;
                        }
                    } else {
                        int[] iArr = digits;
                        int i16 = iArr[cArr[i13 + 2]] * 16;
                        i13 += 3;
                        cArr2[i14] = (char) (i16 + iArr[cArr[i13]]);
                        i14++;
                    }
                    i13++;
                    i12 = 5;
                } else {
                    i11 = i14 + 1;
                    cArr2[i14] = '\'';
                }
                i14 = i11;
                i13 = i15;
                i13++;
                i12 = 5;
            }
            i13++;
            i12 = 5;
        }
        return new String(cArr2, 0, i14);
    }

    private void scanIdent() {
        this.np = this.bp - 1;
        this.hasSpecial = false;
        do {
            this.sp++;
            next();
        } while (Character.isLetterOrDigit(this.f9377ch));
        String strStringVal = stringVal();
        if (strStringVal.equals("null")) {
            this.token = 8;
            return;
        }
        if (strStringVal.equals("true")) {
            this.token = 6;
            return;
        }
        if (strStringVal.equals("false")) {
            this.token = 7;
            return;
        }
        if (strStringVal.equals("new")) {
            this.token = 9;
            return;
        }
        if (strStringVal.equals("undefined")) {
            this.token = 23;
            return;
        }
        if (strStringVal.equals("Set")) {
            this.token = 21;
        } else if (strStringVal.equals("TreeSet")) {
            this.token = 22;
        } else {
            this.token = 18;
        }
    }

    private void setCalendar(char c10, char c11, char c12, char c13, char c14, char c15, char c16, char c17) {
        Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
        this.calendar = calendar;
        int i10 = c13 - '0';
        calendar.set(1, i10 + ((c12 - '0') * 10) + ((c11 - '0') * 100) + ((c10 - '0') * 1000));
        this.calendar.set(2, ((c15 - '0') + ((c14 - '0') * 10)) - 1);
        this.calendar.set(5, (c17 - '0') + ((c16 - '0') * 10));
    }

    private final String subString(int i10, int i11) {
        char[] cArr = this.sbuf;
        if (i11 < cArr.length) {
            this.text.getChars(i10, i10 + i11, cArr, 0);
            return new String(this.sbuf, 0, i11);
        }
        char[] cArr2 = new char[i11];
        this.text.getChars(i10, i11 + i10, cArr2, 0);
        return new String(cArr2);
    }

    public byte[] bytesValue() {
        return decodeFast(this.text, this.np + 1, this.sp);
    }

    public char charAt(int i10) {
        return i10 >= this.len ? EOI : this.text.charAt(i10);
    }

    public void close() {
        char[] cArr = this.sbuf;
        if (cArr.length <= 8196) {
            sbufLocal.set(cArr);
        }
        this.sbuf = null;
    }

    public final void config(Feature feature, boolean z10) {
        if (z10) {
            this.features |= feature.mask;
        } else {
            this.features &= ~feature.mask;
        }
        if (feature == Feature.InitStringFieldAsEmpty) {
            this.stringDefaultValue = z10 ? CodeInputView.EMPTY_TEXT : null;
        }
        this.disableCircularReferenceDetect = (this.features & Feature.DisableCircularReferenceDetect.mask) != 0;
    }

    public final Number decimalValue(boolean z10) {
        char[] cArr;
        boolean z11;
        int i10 = (this.np + this.sp) - 1;
        char cCharAt = i10 >= this.len ? EOI : this.text.charAt(i10);
        try {
            if (cCharAt == 'F') {
                return Float.valueOf(Float.parseFloat(numberString()));
            }
            if (cCharAt == 'D') {
                return Double.valueOf(Double.parseDouble(numberString()));
            }
            if (z10) {
                return decimalValue();
            }
            char cCharAt2 = this.text.charAt((this.np + this.sp) - 1);
            int i11 = this.sp;
            if (cCharAt2 == 'L' || cCharAt2 == 'S' || cCharAt2 == 'B' || cCharAt2 == 'F' || cCharAt2 == 'D') {
                i11--;
            }
            int i12 = this.np;
            char[] cArr2 = this.sbuf;
            int i13 = 0;
            if (i11 < cArr2.length) {
                this.text.getChars(i12, i12 + i11, cArr2, 0);
                cArr = this.sbuf;
            } else {
                char[] cArr3 = new char[i11];
                this.text.getChars(i12, i12 + i11, cArr3, 0);
                cArr = cArr3;
            }
            if (i11 > 9 || this.exp) {
                return Double.valueOf(Double.parseDouble(new String(cArr, 0, i11)));
            }
            char c10 = cArr[0];
            int i14 = 2;
            if (c10 == '-') {
                c10 = cArr[1];
                z11 = true;
            } else if (c10 == '+') {
                c10 = cArr[1];
                z11 = false;
            } else {
                z11 = false;
                i14 = 1;
            }
            int i15 = c10 - '0';
            while (i14 < i11) {
                char c11 = cArr[i14];
                if (c11 == '.') {
                    i13 = 1;
                } else {
                    i15 = (i15 * 10) + (c11 - '0');
                    if (i13 != 0) {
                        i13 *= 10;
                    }
                }
                i14++;
            }
            double d10 = ((double) i15) / ((double) i13);
            if (z11) {
                d10 = -d10;
            }
            return Double.valueOf(d10);
        } catch (NumberFormatException e10) {
            throw new JSONException(e10.getMessage() + ", " + info());
        }
    }

    public String info() {
        StringBuilder sb2 = new StringBuilder("pos ");
        sb2.append(this.bp);
        sb2.append(", json : ");
        sb2.append(this.len < 65536 ? this.text : this.text.substring(0, 65536));
        return sb2.toString();
    }

    public final int intValue() {
        int i10;
        boolean z10;
        int i11 = this.np;
        int i12 = this.sp + i11;
        int i13 = 0;
        if ((i11 >= this.len ? EOI : this.text.charAt(i11)) == '-') {
            i11++;
            i10 = Integer.MIN_VALUE;
            z10 = true;
        } else {
            i10 = -2147483647;
            z10 = false;
        }
        if (i11 < i12) {
            int i14 = i11 + 1;
            i13 = -((i11 >= this.len ? EOI : this.text.charAt(i11)) - '0');
            i11 = i14;
        }
        while (i11 < i12) {
            int i15 = i11 + 1;
            char cCharAt = i11 >= this.len ? EOI : this.text.charAt(i11);
            if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B') {
                i11 = i15;
                break;
            }
            int i16 = cCharAt - '0';
            if (i13 < -214748364) {
                throw new NumberFormatException(numberString());
            }
            int i17 = i13 * 10;
            if (i17 < i10 + i16) {
                throw new NumberFormatException(numberString());
            }
            i13 = i17 - i16;
            i11 = i15;
        }
        if (!z10) {
            return -i13;
        }
        if (i11 > this.np + 1) {
            return i13;
        }
        throw new NumberFormatException(numberString());
    }

    public final Number integerValue() throws NumberFormatException {
        char c10;
        boolean z10;
        long j10;
        long j11;
        int i10 = this.np;
        int i11 = this.sp + i10;
        int i12 = i11 - 1;
        char cCharAt = i12 >= this.len ? EOI : this.text.charAt(i12);
        if (cCharAt == 'B') {
            i11--;
            c10 = 'B';
        } else if (cCharAt == 'L') {
            i11--;
            c10 = 'L';
        } else if (cCharAt != 'S') {
            c10 = ' ';
        } else {
            i11--;
            c10 = 'S';
        }
        int i13 = this.np;
        if ((i13 >= this.len ? EOI : this.text.charAt(i13)) == '-') {
            i10++;
            j10 = Long.MIN_VALUE;
            z10 = true;
        } else {
            z10 = false;
            j10 = -9223372036854775807L;
        }
        if (i10 < i11) {
            int i14 = i10 + 1;
            j11 = -((i10 >= this.len ? EOI : this.text.charAt(i10)) - '0');
            i10 = i14;
        } else {
            j11 = 0;
        }
        while (i10 < i11) {
            int i15 = i10 + 1;
            int iCharAt = (i10 >= this.len ? EOI : this.text.charAt(i10)) - '0';
            if (j11 < -922337203685477580L) {
                return new BigInteger(numberString());
            }
            long j12 = j11 * 10;
            long j13 = j10;
            long j14 = iCharAt;
            if (j12 < j13 + j14) {
                return new BigInteger(numberString());
            }
            j11 = j12 - j14;
            i10 = i15;
            j10 = j13;
        }
        if (!z10) {
            long j15 = -j11;
            if (j15 > 2147483647L || c10 == 'L') {
                return Long.valueOf(j15);
            }
            if (c10 == 'S') {
                return Short.valueOf((short) j15);
            }
            return c10 == 'B' ? Byte.valueOf((byte) j15) : Integer.valueOf((int) j15);
        }
        if (i10 <= this.np + 1) {
            throw new NumberFormatException(numberString());
        }
        if (j11 < -2147483648L || c10 == 'L') {
            return Long.valueOf(j11);
        }
        if (c10 == 'S') {
            return Short.valueOf((short) j11);
        }
        return c10 == 'B' ? Byte.valueOf((byte) j11) : Integer.valueOf((int) j11);
    }

    public final boolean isBlankInput() {
        int i10 = 0;
        while (true) {
            char cCharAt = charAt(i10);
            if (cCharAt == 26) {
                return true;
            }
            if (cCharAt > ' ' || !(cCharAt == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t' || cCharAt == '\f' || cCharAt == '\b')) {
                return false;
            }
            i10++;
        }
    }

    public final boolean isEnabled(Feature feature) {
        return (feature.mask & this.features) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:35:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0088  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005f -> B:8:0x0027). Please report as a decompilation issue!!! */
    public final long longValue() throws NumberFormatException {
        boolean z10;
        long j10;
        long j11;
        int i10;
        char cCharAt;
        int i11 = this.np;
        int i12 = this.sp + i11;
        if (charAt(i11) == '-') {
            i11++;
            j10 = Long.MIN_VALUE;
            z10 = true;
        } else {
            z10 = false;
            j10 = -9223372036854775807L;
        }
        if (i11 >= i12) {
            j11 = 0;
            if (i11 < i12) {
                i10 = i11 + 1;
                if (i11 >= this.len) {
                    cCharAt = EOI;
                } else {
                    cCharAt = this.text.charAt(i11);
                }
                if (cCharAt != 'L' || cCharAt == 'S' || cCharAt == 'B') {
                    i11 = i10;
                } else {
                    int i13 = cCharAt - '0';
                    if (j11 < -922337203685477580L) {
                        throw new NumberFormatException(numberString());
                    }
                    long j12 = j11 * 10;
                    long j13 = i13;
                    if (j12 < j10 + j13) {
                        throw new NumberFormatException(numberString());
                    }
                    j11 = j12 - j13;
                }
            }
            if (z10) {
                return -j11;
            }
            if (i11 > this.np + 1) {
                return j11;
            }
            throw new NumberFormatException(numberString());
        }
        i10 = i11 + 1;
        j11 = -(charAt(i11) - '0');
        i11 = i10;
        if (i11 < i12) {
            i10 = i11 + 1;
            if (i11 >= this.len) {
                cCharAt = EOI;
            } else {
                cCharAt = this.text.charAt(i11);
            }
            if (cCharAt != 'L') {
            }
            i11 = i10;
        }
        if (z10) {
            return -j11;
        }
        if (i11 > this.np + 1) {
            return j11;
        }
        throw new NumberFormatException(numberString());
    }

    public boolean matchField(long j10) {
        int i10;
        char cCharAt = this.f9377ch;
        int i11 = this.bp + 1;
        int i12 = 1;
        while (cCharAt != '\"' && cCharAt != '\'') {
            int i13 = i12;
            if (cCharAt > ' ' || !(cCharAt == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t' || cCharAt == '\f' || cCharAt == '\b')) {
                this.fieldHash = 0L;
                this.matchStat = -2;
                return false;
            }
            i12 = i13 + 1;
            int i14 = this.bp + i13;
            cCharAt = i14 >= this.len ? EOI : this.text.charAt(i14);
        }
        int i15 = i12;
        long j11 = -3750763034362895579L;
        int i16 = i11;
        while (true) {
            if (i16 >= this.len) {
                i10 = i15;
                break;
            }
            char cCharAt2 = this.text.charAt(i16);
            if (cCharAt2 == cCharAt) {
                i10 = (i16 - i11) + 1 + i15;
                break;
            }
            j11 = (j11 ^ ((long) cCharAt2)) * 1099511628211L;
            i16++;
        }
        if (j11 != j10) {
            this.matchStat = -2;
            this.fieldHash = j11;
            return false;
        }
        int i17 = i10 + 1;
        int i18 = this.bp + i10;
        char cCharAt3 = i18 >= this.len ? EOI : this.text.charAt(i18);
        while (cCharAt3 != ':') {
            if (cCharAt3 > ' ' || !(cCharAt3 == ' ' || cCharAt3 == '\n' || cCharAt3 == '\r' || cCharAt3 == '\t' || cCharAt3 == '\f' || cCharAt3 == '\b')) {
                throw new JSONException("match feild error expect ':'");
            }
            int i19 = i17 + 1;
            int i20 = this.bp + i17;
            cCharAt3 = i20 >= this.len ? EOI : this.text.charAt(i20);
            i17 = i19;
        }
        int i21 = this.bp + i17;
        char cCharAt4 = i21 >= this.len ? EOI : this.text.charAt(i21);
        if (cCharAt4 == '{') {
            int i22 = i21 + 1;
            this.bp = i22;
            this.f9377ch = i22 >= this.len ? EOI : this.text.charAt(i22);
            this.token = 12;
        } else if (cCharAt4 == '[') {
            int i23 = i21 + 1;
            this.bp = i23;
            this.f9377ch = i23 >= this.len ? EOI : this.text.charAt(i23);
            this.token = 14;
        } else {
            this.bp = i21;
            this.f9377ch = i21 >= this.len ? EOI : this.text.charAt(i21);
            nextToken();
        }
        return true;
    }

    public char next() {
        int i10 = this.bp + 1;
        this.bp = i10;
        char cCharAt = i10 >= this.len ? EOI : this.text.charAt(i10);
        this.f9377ch = cCharAt;
        return cCharAt;
    }

    public final void nextIdent() {
        char c10;
        while (true) {
            c10 = this.f9377ch;
            if (c10 > ' ' || !(c10 == ' ' || c10 == '\n' || c10 == '\r' || c10 == '\t' || c10 == '\f' || c10 == '\b')) {
                break;
            } else {
                next();
            }
        }
        if (c10 == '_' || Character.isLetter(c10)) {
            scanIdent();
        } else {
            nextToken();
        }
    }

    /* JADX WARN: Code duplicated, block: B:160:0x01dd  */
    public final void nextToken() {
        int i10;
        this.sp = 0;
        while (true) {
            int i11 = this.bp;
            this.pos = i11;
            char c10 = this.f9377ch;
            if (c10 == '/') {
                skipComment();
            } else {
                if (c10 == '\"') {
                    scanString();
                    return;
                }
                if ((c10 >= '0' && c10 <= '9') || c10 == '-') {
                    scanNumber();
                    return;
                }
                if (c10 == ',') {
                    next();
                    this.token = 16;
                    return;
                }
                if (c10 != '\f' && c10 != '\r' && c10 != ' ') {
                    if (c10 == ':') {
                        next();
                        this.token = 17;
                        return;
                    }
                    char cCharAt = EOI;
                    if (c10 == '[') {
                        int i12 = i11 + 1;
                        this.bp = i12;
                        if (i12 < this.len) {
                            cCharAt = this.text.charAt(i12);
                        }
                        this.f9377ch = cCharAt;
                        this.token = 14;
                        return;
                    }
                    if (c10 == ']') {
                        next();
                        this.token = 15;
                        return;
                    }
                    if (c10 == 'f') {
                        if (this.text.startsWith("false", i11)) {
                            int i13 = this.bp + 5;
                            this.bp = i13;
                            char cCharAt2 = charAt(i13);
                            this.f9377ch = cCharAt2;
                            if (cCharAt2 == ' ' || cCharAt2 == ',' || cCharAt2 == '}' || cCharAt2 == ']' || cCharAt2 == '\n' || cCharAt2 == '\r' || cCharAt2 == '\t' || cCharAt2 == 26 || cCharAt2 == '\f' || cCharAt2 == '\b' || cCharAt2 == ':') {
                                this.token = 7;
                                return;
                            }
                        }
                        throw new JSONException("scan false error");
                    }
                    if (c10 == 'n') {
                        if (this.text.startsWith("null", i11)) {
                            this.bp += 4;
                            i10 = 8;
                        } else if (this.text.startsWith("new", this.bp)) {
                            this.bp += 3;
                            i10 = 9;
                        } else {
                            i10 = 0;
                        }
                        if (i10 != 0) {
                            char cCharAt3 = charAt(this.bp);
                            this.f9377ch = cCharAt3;
                            if (cCharAt3 == ' ' || cCharAt3 == ',' || cCharAt3 == '}' || cCharAt3 == ']' || cCharAt3 == '\n' || cCharAt3 == '\r' || cCharAt3 == '\t' || cCharAt3 == 26 || cCharAt3 == '\f' || cCharAt3 == '\b') {
                                this.token = i10;
                                return;
                            }
                        }
                        throw new JSONException("scan null/new error");
                    }
                    if (c10 == '{') {
                        int i14 = i11 + 1;
                        this.bp = i14;
                        if (i14 < this.len) {
                            cCharAt = this.text.charAt(i14);
                        }
                        this.f9377ch = cCharAt;
                        this.token = 12;
                        return;
                    }
                    if (c10 == '}') {
                        int i15 = i11 + 1;
                        this.bp = i15;
                        if (i15 < this.len) {
                            cCharAt = this.text.charAt(i15);
                        }
                        this.f9377ch = cCharAt;
                        this.token = 13;
                        return;
                    }
                    if (c10 != 'S' && c10 != 'T') {
                        if (c10 == 't') {
                            if (this.text.startsWith("true", i11)) {
                                int i16 = this.bp + 4;
                                this.bp = i16;
                                char cCharAt4 = charAt(i16);
                                this.f9377ch = cCharAt4;
                                if (cCharAt4 == ' ' || cCharAt4 == ',' || cCharAt4 == '}' || cCharAt4 == ']' || cCharAt4 == '\n' || cCharAt4 == '\r' || cCharAt4 == '\t' || cCharAt4 == 26 || cCharAt4 == '\f' || cCharAt4 == '\b' || cCharAt4 == ':') {
                                    this.token = 6;
                                    return;
                                }
                            }
                            throw new JSONException("scan true error");
                        }
                        if (c10 != 'u') {
                            switch (c10) {
                                case '\b':
                                case '\t':
                                case '\n':
                                    next();
                                    break;
                                default:
                                    switch (c10) {
                                        case StatusBarUtils.DEFAULT_STATUS_BAR_HEIGHT_DP /* 39 */:
                                            scanString();
                                            return;
                                        case '(':
                                            next();
                                            this.token = 10;
                                            return;
                                        case ')':
                                            next();
                                            this.token = 11;
                                            return;
                                        default:
                                            int i17 = this.len;
                                            if (i11 == i17 || (c10 == 26 && i11 + 1 == i17)) {
                                                if (this.token == 20) {
                                                    throw new JSONException("EOF error");
                                                }
                                                this.token = 20;
                                                int i18 = this.eofPos;
                                                this.bp = i18;
                                                this.pos = i18;
                                                return;
                                            }
                                            if (c10 > 31 && c10 != 127) {
                                                this.token = 1;
                                                next();
                                                return;
                                            }
                                            next();
                                            break;
                                            break;
                                    }
                                    break;
                            }
                        }
                    }
                    scanIdent();
                    return;
                }
                next();
            }
        }
    }

    public final void nextTokenWithChar(char c10) {
        this.sp = 0;
        while (true) {
            char c11 = this.f9377ch;
            if (c11 == c10) {
                int i10 = this.bp + 1;
                this.bp = i10;
                this.f9377ch = i10 >= this.len ? EOI : this.text.charAt(i10);
                nextToken();
                return;
            }
            if (c11 != ' ' && c11 != '\n' && c11 != '\r' && c11 != '\t' && c11 != '\f' && c11 != '\b') {
                throw new JSONException("not match " + c10 + " - " + this.f9377ch);
            }
            next();
        }
    }

    public final String numberString() {
        char cCharAt = this.text.charAt((this.np + this.sp) - 1);
        int i10 = this.sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i10--;
        }
        return subString(this.np, i10);
    }

    public boolean scanBoolean() {
        int i10;
        boolean z10 = false;
        if (this.text.startsWith("false", this.bp)) {
            i10 = 5;
        } else {
            if (this.text.startsWith("true", this.bp)) {
                i10 = 4;
            } else {
                char c10 = this.f9377ch;
                if (c10 == '1') {
                    i10 = 1;
                } else {
                    if (c10 != '0') {
                        this.matchStat = -1;
                        return false;
                    }
                    i10 = 1;
                }
            }
            z10 = true;
        }
        int i11 = this.bp + i10;
        this.bp = i11;
        this.f9377ch = charAt(i11);
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0098  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:67:0x0108  */
    /* JADX WARN: Code duplicated, block: B:69:0x0111  */
    /* JADX WARN: Code duplicated, block: B:71:0x0115  */
    /* JADX WARN: Code duplicated, block: B:74:0x0124  */
    /* JADX WARN: Code duplicated, block: B:76:0x012d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x012f  */
    /* JADX WARN: Code duplicated, block: B:80:0x013c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0147  */
    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    /* JADX WARN: Code duplicated, block: B:88:0x0158  */
    public boolean scanFieldBoolean(long j10) {
        int i10;
        boolean z10;
        int i11;
        int i12;
        int i13;
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        int i14;
        int i15;
        int i16;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j10);
        if (iMatchFieldHash == 0) {
            return false;
        }
        if (!this.text.startsWith("false", this.bp + iMatchFieldHash)) {
            if (this.text.startsWith("true", this.bp + iMatchFieldHash)) {
                i10 = iMatchFieldHash + 4;
            } else if (this.text.startsWith("\"false\"", this.bp + iMatchFieldHash)) {
                i10 = iMatchFieldHash + 7;
            } else if (this.text.startsWith("\"true\"", this.bp + iMatchFieldHash)) {
                i10 = iMatchFieldHash + 6;
            } else if (this.text.charAt(this.bp + iMatchFieldHash) == '1') {
                i10 = iMatchFieldHash + 1;
            } else if (this.text.charAt(this.bp + iMatchFieldHash) == '0') {
                i10 = iMatchFieldHash + 1;
            } else if (this.text.startsWith("\"1\"", this.bp + iMatchFieldHash)) {
                i10 = iMatchFieldHash + 3;
            } else {
                if (!this.text.startsWith("\"0\"", this.bp + iMatchFieldHash)) {
                    this.matchStat = -1;
                    return false;
                }
                i10 = iMatchFieldHash + 3;
            }
            z10 = true;
            i11 = i10 + 1;
            i12 = this.bp + i10;
            i13 = this.len;
            cCharAt = EOI;
            if (i12 >= i13) {
                cCharAt2 = EOI;
            } else {
                cCharAt2 = this.text.charAt(i12);
            }
            while (cCharAt2 != ',') {
                if (cCharAt2 != '}' || (cCharAt2 != ' ' && cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != '\t' && cCharAt2 != '\f' && cCharAt2 != '\b')) {
                    break;
                    if (cCharAt2 == '}') {
                        this.matchStat = -1;
                        return false;
                    }
                    cCharAt3 = charAt(this.bp + i11);
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        i16 = this.bp + i11 + 1;
                        this.bp = i16;
                        if (i16 < this.len) {
                            cCharAt = this.text.charAt(i16);
                        }
                        this.f9377ch = cCharAt;
                    } else if (cCharAt3 == ']') {
                        this.token = 15;
                        i15 = this.bp + i11 + 1;
                        this.bp = i15;
                        if (i15 < this.len) {
                            cCharAt = this.text.charAt(i15);
                        }
                        this.f9377ch = cCharAt;
                    } else if (cCharAt3 == '}') {
                        this.token = 13;
                        i14 = this.bp + i11 + 1;
                        this.bp = i14;
                        if (i14 < this.len) {
                            cCharAt = this.text.charAt(i14);
                        }
                        this.f9377ch = cCharAt;
                    } else {
                        if (cCharAt3 == 26) {
                            this.matchStat = -1;
                            return false;
                        }
                        this.token = 20;
                        this.bp += i11;
                        this.f9377ch = EOI;
                    }
                    this.matchStat = 4;
                    return z10;
                }
                int i17 = i11 + 1;
                int i18 = this.bp + i11;
                cCharAt2 = i18 >= this.len ? EOI : this.text.charAt(i18);
                i11 = i17;
            }
            int i19 = (i11 - 1) + this.bp + 1;
            this.bp = i19;
            if (i19 < this.len) {
                cCharAt = this.text.charAt(i19);
            }
            this.f9377ch = cCharAt;
            this.matchStat = 3;
            this.token = 16;
            return z10;
        }
        i10 = iMatchFieldHash + 5;
        z10 = false;
        i11 = i10 + 1;
        i12 = this.bp + i10;
        i13 = this.len;
        cCharAt = EOI;
        if (i12 >= i13) {
            cCharAt2 = EOI;
        } else {
            cCharAt2 = this.text.charAt(i12);
        }
        while (true) {
            if (cCharAt2 != '}') {
                break;
            }
            i11 = i17;
        }
        if (cCharAt2 == '}') {
            this.matchStat = -1;
            return false;
        }
        cCharAt3 = charAt(this.bp + i11);
        if (cCharAt3 == ',') {
            this.token = 16;
            i16 = this.bp + i11 + 1;
            this.bp = i16;
            if (i16 < this.len) {
                cCharAt = this.text.charAt(i16);
            }
            this.f9377ch = cCharAt;
        } else if (cCharAt3 == ']') {
            this.token = 15;
            i15 = this.bp + i11 + 1;
            this.bp = i15;
            if (i15 < this.len) {
                cCharAt = this.text.charAt(i15);
            }
            this.f9377ch = cCharAt;
        } else if (cCharAt3 == '}') {
            this.token = 13;
            i14 = this.bp + i11 + 1;
            this.bp = i14;
            if (i14 < this.len) {
                cCharAt = this.text.charAt(i14);
            }
            this.f9377ch = cCharAt;
        } else {
            if (cCharAt3 == 26) {
                this.matchStat = -1;
                return false;
            }
            this.token = 20;
            this.bp += i11;
            this.f9377ch = EOI;
        }
        this.matchStat = 4;
        return z10;
    }

    public Date scanFieldDate(long j10) {
        int i10;
        char cCharAt;
        char cCharAt2;
        int i11;
        Date date;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j10);
        if (iMatchFieldHash == 0) {
            return null;
        }
        int i12 = this.bp;
        int i13 = iMatchFieldHash + 1;
        int i14 = i12 + iMatchFieldHash;
        int i15 = this.len;
        char cCharAt3 = EOI;
        char cCharAt4 = i14 >= i15 ? EOI : this.text.charAt(i14);
        if (cCharAt4 == '\"') {
            int i16 = this.bp;
            int i17 = i16 + i13;
            int i18 = iMatchFieldHash + 2;
            int i19 = i16 + i13;
            if (i19 < this.len) {
                this.text.charAt(i19);
            }
            int iIndexOf = this.text.indexOf(34, this.bp + i18);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            int i20 = iIndexOf - i17;
            this.bp = i17;
            if (!scanISO8601DateIfMatch(false, i20)) {
                this.bp = i12;
                this.matchStat = -1;
                return null;
            }
            date = this.calendar.getTime();
            int i21 = i18 + i20;
            i11 = i21 + 1;
            cCharAt2 = charAt(i21 + i12);
            this.bp = i12;
        } else {
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                this.matchStat = -1;
                return null;
            }
            long j11 = cCharAt4 - '0';
            while (true) {
                i10 = i13 + 1;
                int i22 = this.bp + i13;
                cCharAt = i22 >= this.len ? EOI : this.text.charAt(i22);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                j11 = (j11 * 10) + ((long) (cCharAt - '0'));
                i13 = i10;
            }
            if (cCharAt == '.') {
                this.matchStat = -1;
                return null;
            }
            if (cCharAt == '\"') {
                i11 = i13 + 2;
                int i23 = this.bp + i10;
                cCharAt2 = i23 >= this.len ? EOI : this.text.charAt(i23);
            } else {
                cCharAt2 = cCharAt;
                i11 = i10;
            }
            if (j11 < 0) {
                this.matchStat = -1;
                return null;
            }
            date = new Date(j11);
        }
        if (cCharAt2 == ',') {
            int i24 = (i11 - 1) + this.bp + 1;
            this.bp = i24;
            if (i24 < this.len) {
                cCharAt3 = this.text.charAt(i24);
            }
            this.f9377ch = cCharAt3;
            this.matchStat = 3;
            this.token = 16;
            return date;
        }
        if (cCharAt2 != '}') {
            this.matchStat = -1;
            return null;
        }
        char cCharAt5 = charAt(this.bp + i11);
        if (cCharAt5 == ',') {
            this.token = 16;
            int i25 = this.bp + i11 + 1;
            this.bp = i25;
            if (i25 < this.len) {
                cCharAt3 = this.text.charAt(i25);
            }
            this.f9377ch = cCharAt3;
        } else if (cCharAt5 == ']') {
            this.token = 15;
            int i26 = this.bp + i11 + 1;
            this.bp = i26;
            if (i26 < this.len) {
                cCharAt3 = this.text.charAt(i26);
            }
            this.f9377ch = cCharAt3;
        } else if (cCharAt5 == '}') {
            this.token = 13;
            int i27 = this.bp + i11 + 1;
            this.bp = i27;
            if (i27 < this.len) {
                cCharAt3 = this.text.charAt(i27);
            }
            this.f9377ch = cCharAt3;
        } else {
            if (cCharAt5 != 26) {
                this.matchStat = -1;
                return null;
            }
            this.token = 20;
            this.bp += i11;
            this.f9377ch = EOI;
        }
        this.matchStat = 4;
        return date;
    }

    public final double scanFieldDouble(long j10) {
        int i10;
        char cCharAt;
        int i11;
        double d10;
        double d11;
        int i12;
        char cCharAt2;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j10);
        if (iMatchFieldHash == 0) {
            return 0.0d;
        }
        int i13 = iMatchFieldHash + 1;
        char cCharAt3 = charAt(this.bp + iMatchFieldHash);
        int i14 = this.bp;
        int i15 = (i14 + i13) - 1;
        boolean z10 = cCharAt3 == '-';
        if (z10) {
            cCharAt3 = charAt(i14 + i13);
            i13 = iMatchFieldHash + 2;
        }
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            this.matchStat = -1;
            return 0.0d;
        }
        int i16 = cCharAt3 - '0';
        while (true) {
            i10 = i13 + 1;
            cCharAt = charAt(this.bp + i13);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i16 = (i16 * 10) + (cCharAt - '0');
            i13 = i10;
        }
        if (cCharAt == '.') {
            int i17 = i13 + 2;
            char cCharAt4 = charAt(this.bp + i10);
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                this.matchStat = -1;
                return 0.0d;
            }
            i16 = (cCharAt4 - '0') + (i16 * 10);
            int i18 = 10;
            while (true) {
                i12 = i17 + 1;
                cCharAt2 = charAt(this.bp + i17);
                if (cCharAt2 < '0' || cCharAt2 > '9') {
                    break;
                }
                i16 = (i16 * 10) + (cCharAt2 - '0');
                i18 *= 10;
                i17 = i12;
            }
            int i19 = i18;
            cCharAt = cCharAt2;
            i11 = i19;
            i10 = i12;
        } else {
            i11 = 1;
        }
        boolean z11 = cCharAt == 'e' || cCharAt == 'E';
        if (z11) {
            int i20 = i10 + 1;
            cCharAt = charAt(this.bp + i10);
            d10 = 0.0d;
            if (cCharAt == '+' || cCharAt == '-') {
                i10 += 2;
                cCharAt = charAt(this.bp + i20);
            } else {
                i10 = i20;
            }
            while (cCharAt >= '0' && cCharAt <= '9') {
                cCharAt = charAt(this.bp + i10);
                i10++;
            }
        } else {
            d10 = 0.0d;
        }
        int i21 = ((this.bp + i10) - i15) - 1;
        if (z11 || i21 >= 10) {
            d11 = Double.parseDouble(subString(i15, i21));
        } else {
            d11 = ((double) i16) / ((double) i11);
            if (z10) {
                d11 = -d11;
            }
        }
        if (cCharAt == ',') {
            this.bp = (i10 - 1) + this.bp;
            next();
            this.matchStat = 3;
            this.token = 16;
            return d11;
        }
        if (cCharAt != '}') {
            this.matchStat = -1;
            return d10;
        }
        char cCharAt5 = charAt(this.bp + i10);
        if (cCharAt5 == ',') {
            this.token = 16;
            this.bp += i10;
            next();
        } else if (cCharAt5 == ']') {
            this.token = 15;
            this.bp += i10;
            next();
        } else if (cCharAt5 == '}') {
            this.token = 13;
            this.bp += i10;
            next();
        } else {
            if (cCharAt5 != 26) {
                this.matchStat = -1;
                return d10;
            }
            this.bp += i10;
            this.token = 20;
            this.f9377ch = EOI;
        }
        this.matchStat = 4;
        return d11;
    }

    public final double[] scanFieldDoubleArray(long j10) {
        int i10;
        char cCharAt;
        int i11;
        double d10;
        char cCharAt2;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j10);
        double[] dArr = null;
        if (iMatchFieldHash == 0) {
            return null;
        }
        int i12 = iMatchFieldHash + 1;
        int i13 = this.bp + iMatchFieldHash;
        int i14 = -1;
        if ((i13 >= this.len ? EOI : this.text.charAt(i13)) != '[') {
            this.matchStat = -1;
            return null;
        }
        int i15 = iMatchFieldHash + 2;
        int i16 = this.bp + i12;
        char cCharAt3 = i16 >= this.len ? EOI : this.text.charAt(i16);
        double[] dArr2 = new double[16];
        int i17 = 0;
        while (true) {
            int i18 = this.bp;
            int i19 = (i18 + i15) - 1;
            boolean z10 = cCharAt3 == '-';
            if (z10) {
                int i20 = i15 + 1;
                int i21 = i18 + i15;
                cCharAt3 = i21 >= this.len ? EOI : this.text.charAt(i21);
                i15 = i20;
            }
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                break;
            }
            int i22 = cCharAt3 - '0';
            double[] dArr3 = dArr;
            while (true) {
                i10 = i15 + 1;
                int i23 = this.bp + i15;
                cCharAt = i23 >= this.len ? EOI : this.text.charAt(i23);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i22 = (i22 * 10) + (cCharAt - '0');
                i15 = i10;
            }
            if (cCharAt == '.') {
                int i24 = i15 + 2;
                int i25 = this.bp + i10;
                char cCharAt4 = i25 >= this.len ? EOI : this.text.charAt(i25);
                if (cCharAt4 < '0' || cCharAt4 > '9') {
                    this.matchStat = i14;
                    return dArr3;
                }
                i22 = (cCharAt4 - '0') + (i22 * 10);
                int i26 = 10;
                while (true) {
                    i10 = i24 + 1;
                    int i27 = this.bp + i24;
                    cCharAt2 = i27 >= this.len ? EOI : this.text.charAt(i27);
                    if (cCharAt2 < '0' || cCharAt2 > '9') {
                        break;
                    }
                    i22 = (i22 * 10) + (cCharAt2 - '0');
                    i26 *= 10;
                    i24 = i10;
                }
                int i28 = i26;
                cCharAt = cCharAt2;
                i11 = i28;
            } else {
                i11 = 1;
            }
            boolean z11 = cCharAt == 'e' || cCharAt == 'E';
            if (z11) {
                int i29 = i10 + 1;
                int i30 = this.bp + i10;
                cCharAt = i30 >= this.len ? EOI : this.text.charAt(i30);
                if (cCharAt == '+' || cCharAt == '-') {
                    i10 += 2;
                    int i31 = this.bp + i29;
                    cCharAt = i31 >= this.len ? EOI : this.text.charAt(i31);
                } else {
                    i10 = i29;
                }
                while (cCharAt >= '0' && cCharAt <= '9') {
                    int i32 = i10 + 1;
                    int i33 = this.bp + i10;
                    cCharAt = i33 >= this.len ? EOI : this.text.charAt(i33);
                    i10 = i32;
                }
            }
            int i34 = ((this.bp + i10) - i19) - 1;
            if (z11 || i34 >= 10) {
                d10 = Double.parseDouble(subString(i19, i34));
            } else {
                d10 = ((double) i22) / ((double) i11);
                if (z10) {
                    d10 = -d10;
                }
            }
            if (i17 >= dArr2.length) {
                double[] dArr4 = new double[(dArr2.length * 3) / 2];
                System.arraycopy(dArr2, 0, dArr4, 0, i17);
                dArr2 = dArr4;
            }
            int i35 = i17 + 1;
            dArr2[i17] = d10;
            if (cCharAt == ',') {
                int i36 = i10 + 1;
                int i37 = this.bp + i10;
                cCharAt = i37 >= this.len ? EOI : this.text.charAt(i37);
                i10 = i36;
            } else if (cCharAt == ']') {
                int i38 = i10 + 1;
                int i39 = this.bp + i10;
                char cCharAt5 = i39 >= this.len ? EOI : this.text.charAt(i39);
                if (i35 != dArr2.length) {
                    double[] dArr5 = new double[i35];
                    System.arraycopy(dArr2, 0, dArr5, 0, i35);
                    dArr2 = dArr5;
                }
                if (cCharAt5 == ',') {
                    this.bp += i10;
                    next();
                    this.matchStat = 3;
                    this.token = 16;
                    return dArr2;
                }
                if (cCharAt5 != '}') {
                    this.matchStat = -1;
                    return dArr3;
                }
                int i40 = this.bp + i38;
                char cCharAt6 = i40 >= this.len ? EOI : this.text.charAt(i40);
                if (cCharAt6 == ',') {
                    this.token = 16;
                    this.bp = i10 + 1 + this.bp;
                    next();
                } else if (cCharAt6 == ']') {
                    this.token = 15;
                    this.bp = i10 + 1 + this.bp;
                    next();
                } else if (cCharAt6 == '}') {
                    this.token = 13;
                    this.bp = i10 + 1 + this.bp;
                    next();
                } else {
                    if (cCharAt6 != 26) {
                        this.matchStat = -1;
                        return dArr3;
                    }
                    this.bp = i10 + 1 + this.bp;
                    this.token = 20;
                    this.f9377ch = EOI;
                }
                this.matchStat = 4;
                return dArr2;
            }
            i17 = i35;
            cCharAt3 = cCharAt;
            i15 = i10;
            i14 = -1;
            dArr = dArr3;
        }
        double[] dArr6 = dArr;
        this.matchStat = -1;
        return dArr6;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0137 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x0143  */
    /* JADX WARN: Code duplicated, block: B:93:0x0146  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x0134 -> B:88:0x0135). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final double[][] scanFieldDoubleArray2(long r22) {
        /*
            Method dump skipped, instruction units count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.scanFieldDoubleArray2(long):double[][]");
    }

    public final float scanFieldFloat(long j10) {
        int i10;
        char cCharAt;
        int i11;
        float f10;
        float f11;
        int i12;
        char cCharAt2;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j10);
        if (iMatchFieldHash == 0) {
            return 0.0f;
        }
        int i13 = iMatchFieldHash + 1;
        char cCharAt3 = charAt(this.bp + iMatchFieldHash);
        int i14 = this.bp;
        int i15 = (i14 + i13) - 1;
        boolean z10 = cCharAt3 == '-';
        if (z10) {
            cCharAt3 = charAt(i14 + i13);
            i13 = iMatchFieldHash + 2;
        }
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            this.matchStat = -1;
            return 0.0f;
        }
        int i16 = cCharAt3 - '0';
        while (true) {
            i10 = i13 + 1;
            cCharAt = charAt(this.bp + i13);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i16 = (i16 * 10) + (cCharAt - '0');
            i13 = i10;
        }
        if (cCharAt == '.') {
            int i17 = i13 + 2;
            char cCharAt4 = charAt(this.bp + i10);
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                this.matchStat = -1;
                return 0.0f;
            }
            i16 = (cCharAt4 - '0') + (i16 * 10);
            int i18 = 10;
            while (true) {
                i12 = i17 + 1;
                cCharAt2 = charAt(this.bp + i17);
                if (cCharAt2 < '0' || cCharAt2 > '9') {
                    break;
                }
                i16 = (i16 * 10) + (cCharAt2 - '0');
                i18 *= 10;
                i17 = i12;
            }
            int i19 = i18;
            cCharAt = cCharAt2;
            i11 = i19;
            i10 = i12;
        } else {
            i11 = 1;
        }
        boolean z11 = cCharAt == 'e' || cCharAt == 'E';
        if (z11) {
            int i20 = i10 + 1;
            cCharAt = charAt(this.bp + i10);
            f10 = 0.0f;
            if (cCharAt == '+' || cCharAt == '-') {
                i10 += 2;
                cCharAt = charAt(this.bp + i20);
            } else {
                i10 = i20;
            }
            while (cCharAt >= '0' && cCharAt <= '9') {
                cCharAt = charAt(this.bp + i10);
                i10++;
            }
        } else {
            f10 = 0.0f;
        }
        int i21 = ((this.bp + i10) - i15) - 1;
        if (z11 || i21 >= 10) {
            f11 = Float.parseFloat(subString(i15, i21));
        } else {
            f11 = i16 / i11;
            if (z10) {
                f11 = -f11;
            }
        }
        if (cCharAt == ',') {
            this.bp = (i10 - 1) + this.bp;
            next();
            this.matchStat = 3;
            this.token = 16;
            return f11;
        }
        if (cCharAt != '}') {
            this.matchStat = -1;
            return f10;
        }
        char cCharAt5 = charAt(this.bp + i10);
        if (cCharAt5 == ',') {
            this.token = 16;
            this.bp += i10;
            next();
        } else if (cCharAt5 == ']') {
            this.token = 15;
            this.bp += i10;
            next();
        } else if (cCharAt5 == '}') {
            this.token = 13;
            this.bp += i10;
            next();
        } else {
            if (cCharAt5 != 26) {
                this.matchStat = -1;
                return f10;
            }
            this.bp += i10;
            this.token = 20;
            this.f9377ch = EOI;
        }
        this.matchStat = 4;
        return f11;
    }

    public final float[] scanFieldFloatArray(long j10) {
        int i10;
        char cCharAt;
        int i11;
        float f10;
        char cCharAt2;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j10);
        float[] fArr = null;
        if (iMatchFieldHash == 0) {
            return null;
        }
        int i12 = iMatchFieldHash + 1;
        int i13 = this.bp + iMatchFieldHash;
        int i14 = -1;
        if ((i13 >= this.len ? EOI : this.text.charAt(i13)) != '[') {
            this.matchStat = -1;
            return null;
        }
        int i15 = iMatchFieldHash + 2;
        int i16 = this.bp + i12;
        char cCharAt3 = i16 >= this.len ? EOI : this.text.charAt(i16);
        float[] fArr2 = new float[16];
        int i17 = 0;
        while (true) {
            int i18 = this.bp;
            int i19 = (i18 + i15) - 1;
            boolean z10 = cCharAt3 == '-';
            if (z10) {
                int i20 = i15 + 1;
                int i21 = i18 + i15;
                cCharAt3 = i21 >= this.len ? EOI : this.text.charAt(i21);
                i15 = i20;
            }
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                break;
            }
            int i22 = cCharAt3 - '0';
            float[] fArr3 = fArr;
            while (true) {
                i10 = i15 + 1;
                int i23 = this.bp + i15;
                cCharAt = i23 >= this.len ? EOI : this.text.charAt(i23);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i22 = (i22 * 10) + (cCharAt - '0');
                i15 = i10;
            }
            if (cCharAt == '.') {
                int i24 = i15 + 2;
                int i25 = this.bp + i10;
                char cCharAt4 = i25 >= this.len ? EOI : this.text.charAt(i25);
                if (cCharAt4 < '0' || cCharAt4 > '9') {
                    this.matchStat = i14;
                    return fArr3;
                }
                i22 = (cCharAt4 - '0') + (i22 * 10);
                int i26 = 10;
                while (true) {
                    i10 = i24 + 1;
                    int i27 = this.bp + i24;
                    cCharAt2 = i27 >= this.len ? EOI : this.text.charAt(i27);
                    if (cCharAt2 < '0' || cCharAt2 > '9') {
                        break;
                    }
                    i22 = (i22 * 10) + (cCharAt2 - '0');
                    i26 *= 10;
                    i24 = i10;
                }
                int i28 = i26;
                cCharAt = cCharAt2;
                i11 = i28;
            } else {
                i11 = 1;
            }
            boolean z11 = cCharAt == 'e' || cCharAt == 'E';
            if (z11) {
                int i29 = i10 + 1;
                int i30 = this.bp + i10;
                cCharAt = i30 >= this.len ? EOI : this.text.charAt(i30);
                if (cCharAt == '+' || cCharAt == '-') {
                    i10 += 2;
                    int i31 = this.bp + i29;
                    cCharAt = i31 >= this.len ? EOI : this.text.charAt(i31);
                } else {
                    i10 = i29;
                }
                while (cCharAt >= '0' && cCharAt <= '9') {
                    int i32 = i10 + 1;
                    int i33 = this.bp + i10;
                    cCharAt = i33 >= this.len ? EOI : this.text.charAt(i33);
                    i10 = i32;
                }
            }
            int i34 = ((this.bp + i10) - i19) - 1;
            if (z11 || i34 >= 10) {
                f10 = Float.parseFloat(subString(i19, i34));
            } else {
                f10 = i22 / i11;
                if (z10) {
                    f10 = -f10;
                }
            }
            if (i17 >= fArr2.length) {
                float[] fArr4 = new float[(fArr2.length * 3) / 2];
                System.arraycopy(fArr2, 0, fArr4, 0, i17);
                fArr2 = fArr4;
            }
            int i35 = i17 + 1;
            fArr2[i17] = f10;
            if (cCharAt == ',') {
                int i36 = i10 + 1;
                int i37 = this.bp + i10;
                cCharAt = i37 >= this.len ? EOI : this.text.charAt(i37);
                i10 = i36;
            } else if (cCharAt == ']') {
                int i38 = i10 + 1;
                int i39 = this.bp + i10;
                char cCharAt5 = i39 >= this.len ? EOI : this.text.charAt(i39);
                if (i35 != fArr2.length) {
                    float[] fArr5 = new float[i35];
                    System.arraycopy(fArr2, 0, fArr5, 0, i35);
                    fArr2 = fArr5;
                }
                if (cCharAt5 == ',') {
                    this.bp += i10;
                    next();
                    this.matchStat = 3;
                    this.token = 16;
                    return fArr2;
                }
                if (cCharAt5 != '}') {
                    this.matchStat = -1;
                    return fArr3;
                }
                int i40 = this.bp + i38;
                char cCharAt6 = i40 >= this.len ? EOI : this.text.charAt(i40);
                if (cCharAt6 == ',') {
                    this.token = 16;
                    this.bp = i10 + 1 + this.bp;
                    next();
                } else if (cCharAt6 == ']') {
                    this.token = 15;
                    this.bp = i10 + 1 + this.bp;
                    next();
                } else if (cCharAt6 == '}') {
                    this.token = 13;
                    this.bp = i10 + 1 + this.bp;
                    next();
                } else {
                    if (cCharAt6 != 26) {
                        this.matchStat = -1;
                        return fArr3;
                    }
                    this.bp = i10 + 1 + this.bp;
                    this.token = 20;
                    this.f9377ch = EOI;
                }
                this.matchStat = 4;
                return fArr2;
            }
            i17 = i35;
            cCharAt3 = cCharAt;
            i15 = i10;
            i14 = -1;
            fArr = fArr3;
        }
        float[] fArr6 = fArr;
        this.matchStat = -1;
        return fArr6;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0138 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0144  */
    /* JADX WARN: Code duplicated, block: B:94:0x0147  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0135 -> B:89:0x0136). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final float[][] scanFieldFloatArray2(long r22) {
        /*
            Method dump skipped, instruction units count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.scanFieldFloatArray2(long):float[][]");
    }

    public int scanFieldInt(long j10) {
        int i10;
        char cCharAt;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j10);
        if (iMatchFieldHash == 0) {
            return 0;
        }
        int i11 = iMatchFieldHash + 1;
        int i12 = this.bp + iMatchFieldHash;
        int i13 = this.len;
        char cCharAt2 = EOI;
        char cCharAt3 = i12 >= i13 ? EOI : this.text.charAt(i12);
        boolean z10 = cCharAt3 == '\"';
        if (z10) {
            int i14 = iMatchFieldHash + 2;
            int i15 = this.bp + i11;
            cCharAt3 = i15 >= this.len ? EOI : this.text.charAt(i15);
            i11 = i14;
            z10 = true;
        }
        boolean z11 = cCharAt3 == '-';
        if (z11) {
            int i16 = i11 + 1;
            int i17 = this.bp + i11;
            cCharAt3 = i17 >= this.len ? EOI : this.text.charAt(i17);
            i11 = i16;
        }
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            this.matchStat = -1;
            return 0;
        }
        int i18 = cCharAt3 - '0';
        while (true) {
            i10 = i11 + 1;
            int i19 = this.bp + i11;
            cCharAt = i19 >= this.len ? EOI : this.text.charAt(i19);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i18 = (i18 * 10) + (cCharAt - '0');
            i11 = i10;
        }
        if (cCharAt == '.') {
            this.matchStat = -1;
            return 0;
        }
        if (cCharAt == '\"') {
            if (!z10) {
                this.matchStat = -1;
                return 0;
            }
            int i20 = i11 + 2;
            int i21 = this.bp + i10;
            cCharAt = i21 >= this.len ? EOI : this.text.charAt(i21);
            i10 = i20;
        }
        if (i18 < 0) {
            this.matchStat = -1;
            return 0;
        }
        while (cCharAt != ',') {
            if (cCharAt > ' ' || !(cCharAt == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t' || cCharAt == '\f' || cCharAt == '\b')) {
                if (cCharAt != '}') {
                    this.matchStat = -1;
                    return 0;
                }
                char cCharAt4 = charAt(this.bp + i10);
                if (cCharAt4 == ',') {
                    this.token = 16;
                    int i22 = this.bp + i10 + 1;
                    this.bp = i22;
                    if (i22 < this.len) {
                        cCharAt2 = this.text.charAt(i22);
                    }
                    this.f9377ch = cCharAt2;
                } else if (cCharAt4 == ']') {
                    this.token = 15;
                    int i23 = this.bp + i10 + 1;
                    this.bp = i23;
                    if (i23 < this.len) {
                        cCharAt2 = this.text.charAt(i23);
                    }
                    this.f9377ch = cCharAt2;
                } else if (cCharAt4 == '}') {
                    this.token = 13;
                    int i24 = this.bp + i10 + 1;
                    this.bp = i24;
                    if (i24 < this.len) {
                        cCharAt2 = this.text.charAt(i24);
                    }
                    this.f9377ch = cCharAt2;
                } else {
                    if (cCharAt4 != 26) {
                        this.matchStat = -1;
                        return 0;
                    }
                    this.token = 20;
                    this.bp += i10;
                    this.f9377ch = EOI;
                }
                this.matchStat = 4;
                if (z11) {
                    return -i18;
                }
                return i18;
            }
            int i25 = i10 + 1;
            int i26 = this.bp + i10;
            cCharAt = i26 >= this.len ? EOI : this.text.charAt(i26);
            i10 = i25;
        }
        int i27 = (i10 - 1) + this.bp + 1;
        this.bp = i27;
        if (i27 < this.len) {
            cCharAt2 = this.text.charAt(i27);
        }
        this.f9377ch = cCharAt2;
        this.matchStat = 3;
        this.token = 16;
        if (z11) {
            return -i18;
        }
        return i18;
    }

    public final int[] scanFieldIntArray(long j10) {
        boolean z10;
        int[] iArr;
        int i10;
        char cCharAt;
        int i11;
        char cCharAt2;
        int i12;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j10);
        int[] iArr2 = null;
        if (iMatchFieldHash == 0) {
            return null;
        }
        int i13 = iMatchFieldHash + 1;
        int i14 = this.bp + iMatchFieldHash;
        if ((i14 >= this.len ? EOI : this.text.charAt(i14)) != '[') {
            this.matchStat = -1;
            return null;
        }
        int i15 = iMatchFieldHash + 2;
        int i16 = this.bp + i13;
        char cCharAt3 = i16 >= this.len ? EOI : this.text.charAt(i16);
        int[] iArr3 = new int[16];
        if (cCharAt3 == ']') {
            i12 = iMatchFieldHash + 3;
            int i17 = this.bp + i15;
            cCharAt2 = i17 >= this.len ? EOI : this.text.charAt(i17);
            iArr = null;
            i11 = 0;
        } else {
            int i18 = 0;
            while (true) {
                if (cCharAt3 == '-') {
                    int i19 = i15 + 1;
                    int i20 = this.bp + i15;
                    cCharAt3 = i20 >= this.len ? EOI : this.text.charAt(i20);
                    i15 = i19;
                    z10 = true;
                } else {
                    z10 = false;
                }
                iArr = iArr2;
                if (cCharAt3 < '0' || cCharAt3 > '9') {
                    this.matchStat = -1;
                    return iArr;
                }
                int i21 = cCharAt3 - '0';
                while (true) {
                    i10 = i15 + 1;
                    int i22 = this.bp + i15;
                    cCharAt = i22 >= this.len ? EOI : this.text.charAt(i22);
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    i21 = (i21 * 10) + (cCharAt - '0');
                    i15 = i10;
                }
                if (i18 >= iArr3.length) {
                    int[] iArr4 = new int[(iArr3.length * 3) / 2];
                    System.arraycopy(iArr3, 0, iArr4, 0, i18);
                    iArr3 = iArr4;
                }
                i11 = i18 + 1;
                if (z10) {
                    i21 = -i21;
                }
                iArr3[i18] = i21;
                if (cCharAt == ',') {
                    i15 += 2;
                    int i23 = this.bp + i10;
                    cCharAt3 = i23 >= this.len ? EOI : this.text.charAt(i23);
                } else {
                    if (cCharAt == ']') {
                        int i24 = i15 + 2;
                        int i25 = this.bp + i10;
                        cCharAt2 = i25 >= this.len ? EOI : this.text.charAt(i25);
                        i12 = i24;
                        break;
                    }
                    cCharAt3 = cCharAt;
                    i15 = i10;
                }
                i18 = i11;
                iArr2 = iArr;
            }
        }
        if (i11 != iArr3.length) {
            int[] iArr5 = new int[i11];
            System.arraycopy(iArr3, 0, iArr5, 0, i11);
            iArr3 = iArr5;
        }
        if (cCharAt2 == ',') {
            this.bp = (i12 - 1) + this.bp;
            next();
            this.matchStat = 3;
            this.token = 16;
            return iArr3;
        }
        if (cCharAt2 != '}') {
            this.matchStat = -1;
            return iArr;
        }
        char cCharAt4 = charAt(this.bp + i12);
        if (cCharAt4 == ',') {
            this.token = 16;
            this.bp += i12;
            next();
        } else if (cCharAt4 == ']') {
            this.token = 15;
            this.bp += i12;
            next();
        } else if (cCharAt4 == '}') {
            this.token = 13;
            this.bp += i12;
            next();
        } else {
            if (cCharAt4 != 26) {
                this.matchStat = -1;
                return iArr;
            }
            this.bp += i12;
            this.token = 20;
            this.f9377ch = EOI;
        }
        this.matchStat = 4;
        return iArr3;
    }

    public long scanFieldLong(long j10) {
        int i10;
        long j11;
        char cCharAt;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j10);
        long j12 = 0;
        if (iMatchFieldHash == 0) {
            return 0L;
        }
        int i11 = iMatchFieldHash + 1;
        int i12 = this.bp + iMatchFieldHash;
        int i13 = this.len;
        char cCharAt2 = EOI;
        char cCharAt3 = i12 >= i13 ? EOI : this.text.charAt(i12);
        boolean z10 = cCharAt3 == '\"';
        if (z10) {
            int i14 = iMatchFieldHash + 2;
            int i15 = this.bp + i11;
            cCharAt3 = i15 >= this.len ? EOI : this.text.charAt(i15);
            i11 = i14;
        }
        boolean z11 = cCharAt3 == '-';
        if (z11) {
            int i16 = i11 + 1;
            int i17 = this.bp + i11;
            i11 = i16;
            cCharAt3 = i17 >= this.len ? EOI : this.text.charAt(i17);
        }
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            this.matchStat = -1;
            return 0L;
        }
        long j13 = cCharAt3 - '0';
        while (true) {
            i10 = i11 + 1;
            int i18 = this.bp + i11;
            j11 = j12;
            cCharAt = i18 >= this.len ? EOI : this.text.charAt(i18);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j13 = (j13 * 10) + ((long) (cCharAt - '0'));
            j12 = j11;
            i11 = i10;
        }
        if (cCharAt == '.') {
            this.matchStat = -1;
            return j11;
        }
        if (cCharAt == '\"') {
            if (!z10) {
                this.matchStat = -1;
                return j11;
            }
            int i19 = i11 + 2;
            int i20 = this.bp + i10;
            cCharAt = i20 >= this.len ? EOI : this.text.charAt(i20);
            i10 = i19;
        }
        if (j13 < j11) {
            this.matchStat = -1;
            return j11;
        }
        if (cCharAt == ',') {
            int i21 = (i10 - 1) + this.bp + 1;
            this.bp = i21;
            if (i21 < this.len) {
                cCharAt2 = this.text.charAt(i21);
            }
            this.f9377ch = cCharAt2;
            this.matchStat = 3;
            this.token = 16;
            if (z11) {
                return -j13;
            }
        } else {
            if (cCharAt != '}') {
                this.matchStat = -1;
                return j11;
            }
            char cCharAt4 = charAt(this.bp + i10);
            if (cCharAt4 == ',') {
                this.token = 16;
                int i22 = this.bp + i10 + 1;
                this.bp = i22;
                if (i22 < this.len) {
                    cCharAt2 = this.text.charAt(i22);
                }
                this.f9377ch = cCharAt2;
            } else if (cCharAt4 == ']') {
                this.token = 15;
                int i23 = this.bp + i10 + 1;
                this.bp = i23;
                if (i23 < this.len) {
                    cCharAt2 = this.text.charAt(i23);
                }
                this.f9377ch = cCharAt2;
            } else if (cCharAt4 == '}') {
                this.token = 13;
                int i24 = this.bp + i10 + 1;
                this.bp = i24;
                if (i24 < this.len) {
                    cCharAt2 = this.text.charAt(i24);
                }
                this.f9377ch = cCharAt2;
            } else {
                if (cCharAt4 != 26) {
                    this.matchStat = -1;
                    return j11;
                }
                this.token = 20;
                this.bp += i10;
                this.f9377ch = EOI;
            }
            this.matchStat = 4;
            if (z11) {
                return -j13;
            }
        }
        return j13;
    }

    public String scanFieldString(long j10) {
        String str;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j10);
        if (iMatchFieldHash == 0) {
            return null;
        }
        int i10 = iMatchFieldHash + 1;
        int i11 = this.bp + iMatchFieldHash;
        if (i11 >= this.len) {
            throw new JSONException("unclosed str, " + info());
        }
        if (this.text.charAt(i11) != '\"') {
            this.matchStat = -1;
            return this.stringDefaultValue;
        }
        int i12 = this.bp + i10;
        int iIndexOf = this.text.indexOf(34, i12);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str, " + info());
        }
        if (V6) {
            str = this.text.substring(i12, iIndexOf);
        } else {
            int i13 = iIndexOf - i12;
            str = new String(sub_chars(this.bp + i10, i13), 0, i13);
        }
        if (str.indexOf(92) != -1) {
            boolean z10 = false;
            while (true) {
                int i14 = iIndexOf - 1;
                int i15 = 0;
                while (i14 >= 0 && this.text.charAt(i14) == '\\') {
                    i15++;
                    i14--;
                    z10 = true;
                }
                if (i15 % 2 == 0) {
                    break;
                }
                iIndexOf = this.text.indexOf(34, iIndexOf + 1);
            }
            int i16 = iIndexOf - i12;
            char[] cArrSub_chars = sub_chars(this.bp + i10, i16);
            if (z10) {
                str = readString(cArrSub_chars, i16);
            } else {
                str = new String(cArrSub_chars, 0, i16);
                if (str.indexOf(92) != -1) {
                    str = readString(cArrSub_chars, i16);
                }
            }
        }
        int i17 = iIndexOf + 1;
        int i18 = this.len;
        char cCharAt = EOI;
        char cCharAt2 = i17 >= i18 ? EOI : this.text.charAt(i17);
        if (cCharAt2 == ',') {
            int i19 = iIndexOf + 2;
            this.bp = i19;
            if (i19 < this.len) {
                cCharAt = this.text.charAt(i19);
            }
            this.f9377ch = cCharAt;
            this.matchStat = 3;
            this.token = 16;
            return str;
        }
        if (cCharAt2 != '}') {
            this.matchStat = -1;
            return this.stringDefaultValue;
        }
        int i20 = iIndexOf + 2;
        char cCharAt3 = i20 >= this.len ? EOI : this.text.charAt(i20);
        if (cCharAt3 == ',') {
            this.token = 16;
            this.bp = i20;
            next();
        } else if (cCharAt3 == ']') {
            this.token = 15;
            this.bp = i20;
            next();
        } else if (cCharAt3 == '}') {
            this.token = 13;
            this.bp = i20;
            next();
        } else {
            if (cCharAt3 != 26) {
                this.matchStat = -1;
                return this.stringDefaultValue;
            }
            this.token = 20;
            this.bp = i20;
            this.f9377ch = EOI;
        }
        this.matchStat = 4;
        return str;
    }

    public long scanFieldSymbol(long j10) {
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j10);
        if (iMatchFieldHash == 0) {
            return 0L;
        }
        int i10 = iMatchFieldHash + 1;
        int i11 = this.bp + iMatchFieldHash;
        int i12 = this.len;
        char cCharAt = EOI;
        if ((i11 >= i12 ? EOI : this.text.charAt(i11)) != '\"') {
            this.matchStat = -1;
            return 0L;
        }
        long j11 = -3750763034362895579L;
        while (true) {
            int i13 = i10 + 1;
            int i14 = this.bp + i10;
            char cCharAt2 = i14 >= this.len ? EOI : this.text.charAt(i14);
            if (cCharAt2 == '\"') {
                int i15 = i10 + 2;
                int i16 = this.bp + i13;
                char cCharAt3 = i16 >= this.len ? EOI : this.text.charAt(i16);
                if (cCharAt3 == ',') {
                    int i17 = i10 + 1 + this.bp + 1;
                    this.bp = i17;
                    if (i17 < this.len) {
                        cCharAt = this.text.charAt(i17);
                    }
                    this.f9377ch = cCharAt;
                    this.matchStat = 3;
                    return j11;
                }
                if (cCharAt3 != '}') {
                    this.matchStat = -1;
                    return 0L;
                }
                int i18 = this.bp + i15;
                char cCharAt4 = i18 >= this.len ? EOI : this.text.charAt(i18);
                if (cCharAt4 == ',') {
                    this.token = 16;
                    this.bp = i10 + 2 + this.bp;
                    next();
                } else if (cCharAt4 == ']') {
                    this.token = 15;
                    this.bp = i10 + 2 + this.bp;
                    next();
                } else if (cCharAt4 == '}') {
                    this.token = 13;
                    this.bp = i10 + 2 + this.bp;
                    next();
                } else {
                    if (cCharAt4 != 26) {
                        this.matchStat = -1;
                        return 0L;
                    }
                    this.token = 20;
                    this.bp = i10 + 2 + this.bp;
                    this.f9377ch = EOI;
                }
                this.matchStat = 4;
                return j11;
            }
            j11 = (j11 ^ ((long) cCharAt2)) * 1099511628211L;
            if (cCharAt2 == '\\') {
                this.matchStat = -1;
                return 0L;
            }
            i10 = i13;
        }
    }

    public boolean scanISO8601DateIfMatch(boolean z10) {
        return scanISO8601DateIfMatch(z10, this.len - this.bp);
    }

    public final long scanLongValue() {
        long j10;
        boolean z10 = false;
        this.np = 0;
        if (this.f9377ch == '-') {
            this.np = 1;
            int i10 = this.bp + 1;
            this.bp = i10;
            if (i10 >= this.len) {
                throw new JSONException("syntax error, " + info());
            }
            this.f9377ch = this.text.charAt(i10);
            j10 = Long.MIN_VALUE;
            z10 = true;
        } else {
            j10 = -9223372036854775807L;
        }
        long j11 = 0;
        while (true) {
            char c10 = this.f9377ch;
            if (c10 < '0' || c10 > '9') {
                break;
            }
            int i11 = c10 - '0';
            if (j11 < -922337203685477580L) {
                StringBuilder sbA = a.a(j11, "error long value, ", ", ");
                sbA.append(info());
                throw new JSONException(sbA.toString());
            }
            long j12 = j11 * 10;
            long j13 = i11;
            if (j12 < j10 + j13) {
                StringBuilder sbA2 = a.a(j12, "error long value, ", ", ");
                sbA2.append(info());
                throw new JSONException(sbA2.toString());
            }
            j11 = j12 - j13;
            this.np++;
            int i12 = this.bp + 1;
            this.bp = i12;
            this.f9377ch = i12 >= this.len ? EOI : this.text.charAt(i12);
        }
        return !z10 ? -j11 : j11;
    }

    public final void scanNumber() {
        char c10;
        char c11;
        int i10 = this.bp;
        this.np = i10;
        this.exp = false;
        if (this.f9377ch == '-') {
            this.sp++;
            int i11 = i10 + 1;
            this.bp = i11;
            this.f9377ch = i11 >= this.len ? EOI : this.text.charAt(i11);
        }
        while (true) {
            c10 = this.f9377ch;
            if (c10 < '0' || c10 > '9') {
                break;
            }
            this.sp++;
            int i12 = this.bp + 1;
            this.bp = i12;
            this.f9377ch = i12 >= this.len ? EOI : this.text.charAt(i12);
        }
        this.isDouble = false;
        if (c10 == '.') {
            this.sp++;
            int i13 = this.bp + 1;
            this.bp = i13;
            this.f9377ch = i13 >= this.len ? EOI : this.text.charAt(i13);
            this.isDouble = true;
            while (true) {
                char c12 = this.f9377ch;
                if (c12 < '0' || c12 > '9') {
                    break;
                }
                this.sp++;
                int i14 = this.bp + 1;
                this.bp = i14;
                this.f9377ch = i14 >= this.len ? EOI : this.text.charAt(i14);
            }
        }
        char c13 = this.f9377ch;
        if (c13 == 'L' || c13 == 'S' || c13 == 'B') {
            this.sp++;
            next();
        } else if (c13 == 'F' || c13 == 'D') {
            this.sp++;
            next();
            this.isDouble = true;
        } else if (c13 == 'e' || c13 == 'E') {
            this.sp++;
            int i15 = this.bp + 1;
            this.bp = i15;
            char cCharAt = i15 >= this.len ? EOI : this.text.charAt(i15);
            this.f9377ch = cCharAt;
            if (cCharAt == '+' || cCharAt == '-') {
                this.sp++;
                int i16 = this.bp + 1;
                this.bp = i16;
                this.f9377ch = i16 >= this.len ? EOI : this.text.charAt(i16);
            }
            while (true) {
                c11 = this.f9377ch;
                if (c11 < '0' || c11 > '9') {
                    break;
                }
                this.sp++;
                int i17 = this.bp + 1;
                this.bp = i17;
                this.f9377ch = i17 >= this.len ? EOI : this.text.charAt(i17);
            }
            if (c11 == 'D' || c11 == 'F') {
                this.sp++;
                next();
            }
            this.exp = true;
            this.isDouble = true;
        }
        if (this.isDouble) {
            this.token = 3;
        } else {
            this.token = 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01da  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:150:0x024e A[Catch: NumberFormatException -> 0x022c, TryCatch #0 {NumberFormatException -> 0x022c, blocks: (B:120:0x0207, B:126:0x0213, B:128:0x0218, B:134:0x0229, B:131:0x0220, B:133:0x0227, B:138:0x0230, B:141:0x0236, B:143:0x023b, B:146:0x0241, B:125:0x0210, B:148:0x0246, B:150:0x024e, B:152:0x0253), top: B:156:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0253 A[Catch: NumberFormatException -> 0x022c, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x022c, blocks: (B:120:0x0207, B:126:0x0213, B:128:0x0218, B:134:0x0229, B:131:0x0220, B:133:0x0227, B:138:0x0230, B:141:0x0236, B:143:0x023b, B:146:0x0241, B:125:0x0210, B:148:0x0246, B:150:0x024e, B:152:0x0253), top: B:156:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0185 A[ADDED_TO_REGION, EDGE_INSN: B:169:0x0185->B:85:0x0185 BREAK  A[LOOP:3: B:77:0x0163->B:84:0x0182], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x0115  */
    /* JADX WARN: Code duplicated, block: B:65:0x0129  */
    /* JADX WARN: Code duplicated, block: B:67:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x013c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0146 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x0148  */
    /* JADX WARN: Code duplicated, block: B:74:0x0158  */
    /* JADX WARN: Code duplicated, block: B:75:0x015b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0167 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x0187 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x018c  */
    public final Number scanNumberValue() {
        long j10;
        boolean z10;
        char c10;
        int i10;
        Number numberValueOf;
        Number numberValueOf2;
        char c11;
        boolean z11;
        char c12;
        int i11;
        char cCharAt;
        int i12;
        char cCharAt2;
        char c13;
        boolean z12;
        int i13;
        char[] cArr;
        int i14;
        char[] cArr2;
        int i15;
        int i16;
        char cCharAt3;
        char c14;
        int i17 = this.bp;
        this.np = 0;
        if (this.f9377ch == '-') {
            this.np = 1;
            int i18 = i17 + 1;
            this.bp = i18;
            this.f9377ch = i18 >= this.len ? EOI : this.text.charAt(i18);
            j10 = Long.MIN_VALUE;
            z10 = true;
        } else {
            j10 = -9223372036854775807L;
            z10 = false;
        }
        long j11 = 0;
        boolean z13 = false;
        while (true) {
            c10 = this.f9377ch;
            if (c10 < '0' || c10 > '9') {
                break;
            }
            int i19 = c10 - '0';
            if (j11 < -922337203685477580L) {
                z13 = true;
            }
            long j12 = j11 * 10;
            long j13 = i19;
            if (j12 < j10 + j13) {
                z13 = true;
            }
            j11 = j12 - j13;
            this.np++;
            int i20 = this.bp + 1;
            this.bp = i20;
            this.f9377ch = i20 >= this.len ? EOI : this.text.charAt(i20);
        }
        if (!z10) {
            j11 = -j11;
        }
        try {
            if (c10 == 'L') {
                this.np++;
                next();
                numberValueOf2 = Long.valueOf(j11);
            } else if (c10 == 'S') {
                this.np++;
                next();
                numberValueOf2 = Short.valueOf((short) j11);
            } else {
                if (c10 != 'B') {
                    if (c10 == 'F') {
                        this.np++;
                        next();
                        numberValueOf2 = Float.valueOf(j11);
                    } else if (c10 == 'D') {
                        this.np++;
                        next();
                        i10 = 1;
                        numberValueOf = Double.valueOf(j11);
                    } else {
                        i10 = 1;
                        numberValueOf = null;
                    }
                    if (this.f9377ch == '.') {
                        this.np += i10;
                        i16 = this.bp + i10;
                        this.bp = i16;
                        c11 = 1;
                        if (i16 >= this.len) {
                            cCharAt3 = EOI;
                        } else {
                            cCharAt3 = this.text.charAt(i16);
                        }
                        this.f9377ch = cCharAt3;
                        while (true) {
                            c14 = this.f9377ch;
                            if (c14 < '0' || c14 > '9') {
                                break;
                            }
                            this.np++;
                            int i21 = this.bp + 1;
                            this.bp = i21;
                            this.f9377ch = i21 >= this.len ? EOI : this.text.charAt(i21);
                        }
                        z11 = true;
                    } else {
                        c11 = 1;
                        z11 = false;
                    }
                    c12 = this.f9377ch;
                    if (c12 != 'e' || c12 == 'E') {
                        this.np++;
                        i11 = this.bp + 1;
                        this.bp = i11;
                        if (i11 >= this.len) {
                            cCharAt = EOI;
                        } else {
                            cCharAt = this.text.charAt(i11);
                        }
                        this.f9377ch = cCharAt;
                        if (cCharAt != '+' || cCharAt == '-') {
                            this.np++;
                            i12 = this.bp + 1;
                            this.bp = i12;
                            if (i12 >= this.len) {
                                cCharAt2 = EOI;
                            } else {
                                cCharAt2 = this.text.charAt(i12);
                            }
                            this.f9377ch = cCharAt2;
                        }
                        while (true) {
                            c13 = this.f9377ch;
                            if (c13 >= '0' || c13 > '9') {
                                break;
                            }
                            this.np++;
                            int i22 = this.bp + 1;
                            this.bp = i22;
                            this.f9377ch = i22 >= this.len ? EOI : this.text.charAt(i22);
                        }
                        if (c13 != 'D' || c13 == 'F') {
                            this.np++;
                            next();
                        } else {
                            c13 = 0;
                        }
                        z12 = true;
                    } else {
                        c13 = 0;
                        z12 = false;
                    }
                    if (z11 && !z12) {
                        if (z13) {
                            int i23 = this.bp;
                            char[] cArr3 = new char[i23 - i17];
                            this.text.getChars(i17, i23, cArr3, 0);
                            numberValueOf = new BigInteger(new String(cArr3));
                        }
                        if (numberValueOf == null) {
                            return (j11 <= -2147483648L || j11 >= 2147483647L) ? Long.valueOf(j11) : Integer.valueOf((int) j11);
                        }
                        return numberValueOf;
                    }
                    i13 = this.bp - i17;
                    if (c13 != 0) {
                        i13--;
                    }
                    cArr = this.sbuf;
                    if (i13 < cArr.length) {
                        i14 = 0;
                        this.text.getChars(i17, i17 + i13, cArr, 0);
                        cArr2 = this.sbuf;
                    } else {
                        i14 = 0;
                        char[] cArr4 = new char[i13];
                        this.text.getChars(i17, i17 + i13, cArr4, 0);
                        cArr2 = cArr4;
                    }
                    if (z12 && (this.features & Feature.UseBigDecimal.mask) != 0) {
                        return new BigDecimal(cArr2, i14, i13);
                    }
                    if (i13 <= 9 || z12) {
                        String str = new String(cArr2, 0, i13);
                        return c13 == 'F' ? Float.valueOf(str) : Double.valueOf(Double.parseDouble(str));
                    }
                    char c15 = cArr2[i14];
                    if (c15 == '-' || c15 == '+') {
                        c15 = cArr2[c11];
                        i15 = 2;
                    } else {
                        i15 = 1;
                    }
                    int i24 = c15 - '0';
                    int i25 = 0;
                    while (i15 < i13) {
                        char c16 = cArr2[i15];
                        if (c16 == '.') {
                            i25 = 1;
                        } else {
                            i24 = (i24 * 10) + (c16 - '0');
                            if (i25 != 0) {
                                i25 *= 10;
                            }
                        }
                        i15++;
                    }
                    if (c13 == 'F') {
                        float f10 = i24 / i25;
                        if (z10) {
                            f10 = -f10;
                        }
                        return Float.valueOf(f10);
                    }
                    double d10 = ((double) i24) / ((double) i25);
                    if (z10) {
                        d10 = -d10;
                    }
                    return Double.valueOf(d10);
                }
                this.np++;
                next();
                numberValueOf2 = Byte.valueOf((byte) j11);
            }
            if (i13 <= 9) {
            }
            String str2 = new String(cArr2, 0, i13);
            if (c13 == 'F') {
            }
        } catch (NumberFormatException e10) {
            throw new JSONException(e10.getMessage() + ", " + info(), e10);
        }
        numberValueOf = numberValueOf2;
        i10 = 1;
        if (this.f9377ch == '.') {
            this.np += i10;
            i16 = this.bp + i10;
            this.bp = i16;
            c11 = 1;
            if (i16 >= this.len) {
                cCharAt3 = EOI;
            } else {
                cCharAt3 = this.text.charAt(i16);
            }
            this.f9377ch = cCharAt3;
            while (true) {
                c14 = this.f9377ch;
                if (c14 < '0') {
                    break;
                }
                break;
                break;
                this.f9377ch = i21 >= this.len ? EOI : this.text.charAt(i21);
            }
            z11 = true;
        } else {
            c11 = 1;
            z11 = false;
        }
        c12 = this.f9377ch;
        if (c12 != 'e') {
            this.np++;
            i11 = this.bp + 1;
            this.bp = i11;
            if (i11 >= this.len) {
                cCharAt = EOI;
            } else {
                cCharAt = this.text.charAt(i11);
            }
            this.f9377ch = cCharAt;
            if (cCharAt != '+') {
                this.np++;
                i12 = this.bp + 1;
                this.bp = i12;
                if (i12 >= this.len) {
                    cCharAt2 = EOI;
                } else {
                    cCharAt2 = this.text.charAt(i12);
                }
                this.f9377ch = cCharAt2;
            } else {
                this.np++;
                i12 = this.bp + 1;
                this.bp = i12;
                if (i12 >= this.len) {
                    cCharAt2 = EOI;
                } else {
                    cCharAt2 = this.text.charAt(i12);
                }
                this.f9377ch = cCharAt2;
            }
            while (true) {
                c13 = this.f9377ch;
                if (c13 >= '0') {
                    break;
                }
                break;
                break;
                this.f9377ch = i22 >= this.len ? EOI : this.text.charAt(i22);
            }
            if (c13 != 'D') {
                this.np++;
                next();
            } else {
                this.np++;
                next();
            }
            z12 = true;
        } else {
            this.np++;
            i11 = this.bp + 1;
            this.bp = i11;
            if (i11 >= this.len) {
                cCharAt = EOI;
            } else {
                cCharAt = this.text.charAt(i11);
            }
            this.f9377ch = cCharAt;
            if (cCharAt != '+') {
                this.np++;
                i12 = this.bp + 1;
                this.bp = i12;
                if (i12 >= this.len) {
                    cCharAt2 = EOI;
                } else {
                    cCharAt2 = this.text.charAt(i12);
                }
                this.f9377ch = cCharAt2;
            } else {
                this.np++;
                i12 = this.bp + 1;
                this.bp = i12;
                if (i12 >= this.len) {
                    cCharAt2 = EOI;
                } else {
                    cCharAt2 = this.text.charAt(i12);
                }
                this.f9377ch = cCharAt2;
            }
            while (true) {
                c13 = this.f9377ch;
                if (c13 >= '0') {
                    break;
                    break;
                }
                break;
                break;
                this.f9377ch = i22 >= this.len ? EOI : this.text.charAt(i22);
            }
            if (c13 != 'D') {
                this.np++;
                next();
            } else {
                this.np++;
                next();
            }
            z12 = true;
        }
        if (z11) {
        }
        i13 = this.bp - i17;
        if (c13 != 0) {
            i13--;
        }
        cArr = this.sbuf;
        if (i13 < cArr.length) {
            i14 = 0;
            this.text.getChars(i17, i17 + i13, cArr, 0);
            cArr2 = this.sbuf;
        } else {
            i14 = 0;
            char[] cArr5 = new char[i13];
            this.text.getChars(i17, i17 + i13, cArr5, 0);
            cArr2 = cArr5;
        }
        if (z12) {
        }
    }

    public final void scanString() {
        char c10 = this.f9377ch;
        int i10 = this.bp + 1;
        int iIndexOf = this.text.indexOf(c10, i10);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str, " + info());
        }
        int i11 = iIndexOf - i10;
        char[] cArrSub_chars = sub_chars(this.bp + 1, i11);
        boolean z10 = false;
        while (i11 > 0 && cArrSub_chars[i11 - 1] == '\\') {
            int i12 = 1;
            for (int i13 = i11 - 2; i13 >= 0 && cArrSub_chars[i13] == '\\'; i13--) {
                i12++;
            }
            if (i12 % 2 == 0) {
                break;
            }
            int iIndexOf2 = this.text.indexOf(c10, iIndexOf + 1);
            int i14 = (iIndexOf2 - iIndexOf) + i11;
            if (i14 >= cArrSub_chars.length) {
                int length = (cArrSub_chars.length * 3) / 2;
                if (length < i14) {
                    length = i14;
                }
                char[] cArr = new char[length];
                System.arraycopy(cArrSub_chars, 0, cArr, 0, cArrSub_chars.length);
                cArrSub_chars = cArr;
            }
            this.text.getChars(iIndexOf, iIndexOf2, cArrSub_chars, i11);
            iIndexOf = iIndexOf2;
            i11 = i14;
            z10 = true;
        }
        if (!z10) {
            for (int i15 = 0; i15 < i11; i15++) {
                if (cArrSub_chars[i15] == '\\') {
                    z10 = true;
                }
            }
        }
        this.sbuf = cArrSub_chars;
        this.sp = i11;
        this.np = this.bp;
        this.hasSpecial = z10;
        int i16 = iIndexOf + 1;
        this.bp = i16;
        this.f9377ch = i16 >= this.len ? EOI : this.text.charAt(i16);
        this.token = 4;
    }

    public String scanStringValue(char c10) {
        String str;
        int i10 = this.bp + 1;
        int iIndexOf = this.text.indexOf(c10, i10);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str, " + info());
        }
        if (V6) {
            str = this.text.substring(i10, iIndexOf);
        } else {
            int i11 = iIndexOf - i10;
            str = new String(sub_chars(this.bp + 1, i11), 0, i11);
        }
        if (str.indexOf(92) != -1) {
            while (true) {
                int i12 = 0;
                for (int i13 = iIndexOf - 1; i13 >= 0 && this.text.charAt(i13) == '\\'; i13--) {
                    i12++;
                }
                if (i12 % 2 == 0) {
                    break;
                }
                iIndexOf = this.text.indexOf(c10, iIndexOf + 1);
            }
            int i14 = iIndexOf - i10;
            str = readString(sub_chars(this.bp + 1, i14), i14);
        }
        int i15 = iIndexOf + 1;
        this.bp = i15;
        this.f9377ch = i15 >= this.len ? EOI : this.text.charAt(i15);
        return str;
    }

    public final String scanSymbol(SymbolTable symbolTable) {
        char c10;
        while (true) {
            c10 = this.f9377ch;
            if (c10 != ' ' && c10 != '\n' && c10 != '\r' && c10 != '\t' && c10 != '\f' && c10 != '\b') {
                break;
            }
            next();
        }
        if (c10 == '\"') {
            return scanSymbol(symbolTable, '\"');
        }
        if (c10 == '\'') {
            return scanSymbol(symbolTable, '\'');
        }
        if (c10 == '}') {
            next();
            this.token = 13;
            return null;
        }
        if (c10 == ',') {
            next();
            this.token = 16;
            return null;
        }
        if (c10 != 26) {
            return scanSymbolUnQuoted(symbolTable);
        }
        this.token = 20;
        return null;
    }

    public final String scanSymbolUnQuoted(SymbolTable symbolTable) {
        int i10 = this.f9377ch;
        boolean[] zArr = firstIdentifierFlags;
        if (i10 < zArr.length && !zArr[i10]) {
            throw new JSONException("illegal identifier : " + this.f9377ch + ", " + info());
        }
        this.np = this.bp;
        this.sp = 1;
        while (true) {
            char next = next();
            boolean[] zArr2 = identifierFlags;
            if (next < zArr2.length && !zArr2[next]) {
                break;
            }
            i10 = (i10 * 31) + next;
            this.sp++;
        }
        this.f9377ch = charAt(this.bp);
        this.token = 18;
        if (this.sp == 4 && this.text.startsWith("null", this.np)) {
            return null;
        }
        return symbolTable.addSymbol(this.text, this.np, this.sp, i10);
    }

    public void setTime(char c10, char c11, char c12, char c13, char c14, char c15) {
        this.calendar.set(11, (c11 - '0') + ((c10 - '0') * 10));
        this.calendar.set(12, (c13 - '0') + ((c12 - '0') * 10));
        this.calendar.set(13, (c15 - '0') + ((c14 - '0') * 10));
    }

    public void setTimeZone(char c10, char c11, char c12) {
        int i10 = ((c12 - '0') + ((c11 - '0') * 10)) * 3600000;
        if (c10 == '-') {
            i10 = -i10;
        }
        if (this.calendar.getTimeZone().getRawOffset() != i10) {
            String[] availableIDs = TimeZone.getAvailableIDs(i10);
            if (availableIDs.length > 0) {
                this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
            }
        }
    }

    public void skipComment() {
        next();
        char c10 = this.f9377ch;
        if (c10 == '/') {
            do {
                next();
            } while (this.f9377ch != '\n');
            next();
        } else {
            if (c10 != '*') {
                throw new JSONException("invalid comment");
            }
            next();
            while (true) {
                char c11 = this.f9377ch;
                if (c11 == 26) {
                    return;
                }
                if (c11 == '*') {
                    next();
                    if (this.f9377ch == '/') {
                        next();
                        return;
                    }
                } else {
                    next();
                }
            }
        }
    }

    public final void skipWhitespace() {
        while (true) {
            char c10 = this.f9377ch;
            if (c10 > '/') {
                return;
            }
            if (c10 == ' ' || c10 == '\r' || c10 == '\n' || c10 == '\t' || c10 == '\f' || c10 == '\b') {
                next();
            } else if (c10 != '/') {
                return;
            } else {
                skipComment();
            }
        }
    }

    public final String stringVal() {
        return this.hasSpecial ? readString(this.sbuf, this.sp) : subString(this.np + 1, this.sp);
    }

    public final char[] sub_chars(int i10, int i11) {
        char[] cArr = this.sbuf;
        if (i11 < cArr.length) {
            this.text.getChars(i10, i11 + i10, cArr, 0);
            return this.sbuf;
        }
        char[] cArr2 = new char[i11];
        this.sbuf = cArr2;
        this.text.getChars(i10, i11 + i10, cArr2, 0);
        return cArr2;
    }

    public final int token() {
        return this.token;
    }

    public JSONLexer(char[] cArr, int i10) {
        this(cArr, i10, JSON.DEFAULT_PARSER_FEATURE);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x025e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x025f  */
    /* JADX WARN: Code duplicated, block: B:161:0x037d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:163:0x0380  */
    /* JADX WARN: Code duplicated, block: B:165:0x039e  */
    /* JADX WARN: Code duplicated, block: B:180:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:200:0x0423  */
    /* JADX WARN: Code duplicated, block: B:202:0x0431  */
    /* JADX WARN: Code duplicated, block: B:237:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:243:0x04ef  */
    public boolean scanISO8601DateIfMatch(boolean z10, int i10) {
        boolean z11;
        char c10;
        char c11;
        char c12;
        int i11;
        int i12;
        int i13;
        int i14;
        char c13;
        char cCharAt;
        char c14;
        char c15;
        char c16;
        int i15;
        char c17;
        int i16;
        char c18;
        char c19;
        char c20;
        char c21;
        char c22;
        char c23;
        char c24;
        char c25;
        char cCharAt2;
        int i17;
        char cCharAt3;
        char cCharAt4;
        char cCharAt5;
        char cCharAt6;
        char cCharAt7;
        char cCharAt8;
        char cCharAt9;
        String[] availableIDs;
        int i18;
        char cCharAt10;
        int i19;
        int i20;
        char cCharAt11;
        char cCharAt12;
        char cCharAt13;
        int i21;
        int i22;
        char cCharAt14;
        char cCharAt15;
        char cCharAt16;
        char cCharAt17;
        if (z10 || i10 <= 13) {
            z11 = false;
        } else {
            char cCharAt18 = charAt(this.bp);
            char cCharAt19 = charAt(this.bp + 1);
            char cCharAt20 = charAt(this.bp + 2);
            char cCharAt21 = charAt(this.bp + 3);
            char cCharAt22 = charAt(this.bp + 4);
            z11 = false;
            char cCharAt23 = charAt(this.bp + 5);
            char cCharAt24 = charAt((this.bp + i10) - 1);
            char cCharAt25 = charAt((this.bp + i10) - 2);
            if (cCharAt18 == '/' && cCharAt19 == 'D' && cCharAt20 == 'a' && cCharAt21 == 't' && cCharAt22 == 'e' && cCharAt23 == '(' && cCharAt24 == '/' && cCharAt25 == ')') {
                int i23 = -1;
                for (int i24 = 6; i24 < i10; i24++) {
                    char cCharAt26 = charAt(this.bp + i24);
                    if (cCharAt26 != '+') {
                        if (cCharAt26 < '0' || cCharAt26 > '9') {
                            break;
                        }
                    } else {
                        i23 = i24;
                    }
                }
                if (i23 == -1) {
                    return false;
                }
                int i25 = this.bp + 6;
                long j10 = Long.parseLong(subString(i25, i23 - i25));
                Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
                this.calendar = calendar;
                calendar.setTimeInMillis(j10);
                this.token = 5;
                return true;
            }
        }
        if (i10 == 8 || i10 == 14 || ((i10 == 16 && ((cCharAt17 = charAt(this.bp + 10)) == 'T' || cCharAt17 == ' ')) || (i10 == 17 && charAt(this.bp + 6) != '-'))) {
            if (z10) {
                return false;
            }
            char cCharAt27 = charAt(this.bp);
            char cCharAt28 = charAt(this.bp + 1);
            char cCharAt29 = charAt(this.bp + 2);
            char cCharAt30 = charAt(this.bp + 3);
            char cCharAt31 = charAt(this.bp + 4);
            char cCharAt32 = charAt(this.bp + 5);
            char cCharAt33 = charAt(this.bp + 6);
            char cCharAt34 = charAt(this.bp + 7);
            char cCharAt35 = charAt(this.bp + 8);
            boolean z12 = cCharAt31 == '-' && cCharAt34 == '-';
            boolean z13 = z12 && i10 == 16;
            boolean z14 = z12 && i10 == 17;
            if (z14 || z13) {
                cCharAt34 = charAt(this.bp + 9);
                c10 = cCharAt32;
                c11 = cCharAt33;
                c12 = cCharAt35;
            } else {
                c10 = cCharAt31;
                c11 = cCharAt32;
                c12 = cCharAt33;
            }
            char c26 = cCharAt34;
            char c27 = c10;
            char c28 = c11;
            char c29 = c12;
            if (!checkDate(cCharAt27, cCharAt28, cCharAt29, cCharAt30, c10, c11, c12, c26)) {
                return false;
            }
            setCalendar(cCharAt27, cCharAt28, cCharAt29, cCharAt30, c27, c28, c29, c26);
            if (i10 != 8) {
                char cCharAt36 = charAt(this.bp + 9);
                char cCharAt37 = charAt(this.bp + 10);
                char cCharAt38 = charAt(this.bp + 11);
                char cCharAt39 = charAt(this.bp + 12);
                char cCharAt40 = charAt(this.bp + 13);
                if ((z14 && cCharAt37 == 'T' && cCharAt40 == ':' && charAt(this.bp + 16) == 'Z') || (z13 && ((cCharAt37 == ' ' || cCharAt37 == 'T') && cCharAt40 == ':'))) {
                    cCharAt37 = charAt(this.bp + 14);
                    cCharAt = charAt(this.bp + 15);
                    c16 = cCharAt38;
                    c13 = cCharAt39;
                    c14 = '0';
                    c15 = '0';
                } else {
                    c13 = cCharAt36;
                    cCharAt = cCharAt38;
                    c14 = cCharAt39;
                    c15 = cCharAt40;
                    c16 = cCharAt35;
                }
                char c30 = cCharAt37;
                char c31 = c16;
                char c32 = c13;
                char c33 = cCharAt;
                char c34 = c14;
                char c35 = c15;
                if (!checkTime(c16, c13, c30, cCharAt, c14, c15)) {
                    return false;
                }
                if (i10 != 17 || z14) {
                    i15 = 0;
                } else {
                    char cCharAt41 = charAt(this.bp + 14);
                    char cCharAt42 = charAt(this.bp + 15);
                    char cCharAt43 = charAt(this.bp + 16);
                    if (cCharAt41 < '0' || cCharAt41 > '9' || cCharAt42 < '0' || cCharAt42 > '9' || cCharAt43 < '0' || cCharAt43 > '9') {
                        return false;
                    }
                    i15 = (cCharAt43 - '0') + ((cCharAt42 - '0') * 10) + ((cCharAt41 - '0') * 100);
                }
                int i26 = c32 - '0';
                i12 = (c35 - '0') + ((c34 - '0') * 10);
                i14 = i15;
                i11 = (c33 - '0') + ((c30 - '0') * 10);
                i13 = i26 + ((c31 - '0') * 10);
            } else {
                i11 = 0;
                i12 = 0;
                i13 = 0;
                i14 = 0;
            }
            this.calendar.set(11, i13);
            this.calendar.set(12, i11);
            this.calendar.set(13, i12);
            this.calendar.set(14, i14);
            this.token = 5;
            return true;
        }
        if (i10 < 9) {
            return z11;
        }
        char cCharAt44 = charAt(this.bp);
        char cCharAt45 = charAt(this.bp + 1);
        char cCharAt46 = charAt(this.bp + 2);
        char cCharAt47 = charAt(this.bp + 3);
        char cCharAt48 = charAt(this.bp + 4);
        char cCharAt49 = charAt(this.bp + 5);
        char cCharAt50 = charAt(this.bp + 6);
        char cCharAt51 = charAt(this.bp + 7);
        cCharAt51 = charAt(this.bp + 8);
        char cCharAt52 = charAt(this.bp + 9);
        if ((cCharAt48 != '-' || cCharAt51 != '-') && (cCharAt48 != '/' || cCharAt51 != '/')) {
            if (cCharAt48 == '-' && cCharAt50 == '-') {
                if (cCharAt51 == ' ') {
                    i16 = 8;
                    c17 = '0';
                    cCharAt51 = '0';
                } else {
                    i16 = 9;
                    c17 = '0';
                }
            } else if ((cCharAt46 == '.' && cCharAt49 == '.') || (cCharAt46 == '-' && cCharAt49 == '-')) {
                cCharAt51 = cCharAt44;
                cCharAt51 = cCharAt45;
                c17 = cCharAt47;
                cCharAt49 = cCharAt48;
                cCharAt44 = cCharAt50;
                cCharAt46 = cCharAt51;
                cCharAt45 = cCharAt51;
                cCharAt47 = cCharAt52;
            } else {
                if (cCharAt48 != 24180 && cCharAt48 != 45380) {
                    return z11;
                }
                if (cCharAt51 != 26376 && cCharAt51 != 50900) {
                    if (cCharAt50 != 26376 && cCharAt50 != 50900) {
                        return z11;
                    }
                    if (cCharAt51 == 26085 || cCharAt51 == 51068) {
                        i16 = 10;
                        c17 = '0';
                        cCharAt51 = '0';
                    } else {
                        if (cCharAt52 != 26085 && cCharAt52 != 51068) {
                            return z11;
                        }
                        i16 = 10;
                        c17 = '0';
                    }
                } else if (cCharAt52 == 26085 || cCharAt52 == 51068) {
                    cCharAt44 = cCharAt44;
                    cCharAt45 = cCharAt45;
                    cCharAt47 = cCharAt47;
                    c17 = cCharAt49;
                    cCharAt49 = cCharAt50;
                    cCharAt51 = cCharAt51;
                    cCharAt46 = cCharAt46;
                    i16 = 10;
                    cCharAt51 = '0';
                } else {
                    if (charAt(this.bp + 10) != 26085 && charAt(this.bp + 10) != 51068) {
                        return z11;
                    }
                    cCharAt44 = cCharAt44;
                    cCharAt45 = cCharAt45;
                    cCharAt47 = cCharAt47;
                    c17 = cCharAt49;
                    cCharAt49 = cCharAt50;
                    cCharAt51 = cCharAt51;
                    cCharAt46 = cCharAt46;
                    cCharAt51 = cCharAt52;
                    i16 = 11;
                }
            }
            c18 = cCharAt44;
            c19 = cCharAt45;
            c20 = cCharAt46;
            c21 = cCharAt47;
            c22 = c17;
            c23 = cCharAt49;
            c24 = cCharAt51;
            c25 = cCharAt51;
            if (!checkDate(cCharAt44, cCharAt45, cCharAt46, cCharAt47, c17, cCharAt49, cCharAt51, cCharAt51)) {
                return z11;
            }
            setCalendar(c18, c19, c20, c21, c22, c23, c24, c25);
            cCharAt2 = charAt(this.bp + i16);
            if (cCharAt2 == 'T' && (cCharAt2 != ' ' || z10)) {
                if (cCharAt2 == '\"' || cCharAt2 == 26 || cCharAt2 == 26085 || cCharAt2 == 51068) {
                    this.calendar.set(11, 0);
                    this.calendar.set(12, 0);
                    this.calendar.set(13, 0);
                    this.calendar.set(14, 0);
                    int i27 = this.bp + i16;
                    this.bp = i27;
                    this.f9377ch = charAt(i27);
                    this.token = 5;
                    return true;
                }
                if (cCharAt2 != '+' && cCharAt2 != '-') {
                    return z11;
                }
                if (this.len != i16 + 6 || charAt(this.bp + i16 + 3) != ':' || charAt(this.bp + i16 + 4) != '0' || charAt(this.bp + i16 + 5) != '0') {
                    return false;
                }
                setTime('0', '0', '0', '0', '0', '0');
                this.calendar.set(14, 0);
                setTimeZone(cCharAt2, charAt(this.bp + i16 + 1), charAt(this.bp + i16 + 2));
                return true;
            }
            i17 = i16 + 9;
            if (i10 >= i17 || charAt(this.bp + i16 + 3) != ':' || charAt(this.bp + i16 + 6) != ':') {
                return false;
            }
            cCharAt3 = charAt(this.bp + i16 + 1);
            cCharAt4 = charAt(this.bp + i16 + 2);
            cCharAt5 = charAt(this.bp + i16 + 4);
            cCharAt6 = charAt(this.bp + i16 + 5);
            cCharAt7 = charAt(this.bp + i16 + 7);
            cCharAt8 = charAt(this.bp + i16 + 8);
            if (!checkTime(cCharAt3, cCharAt4, cCharAt5, cCharAt6, cCharAt7, cCharAt8)) {
                return false;
            }
            setTime(cCharAt3, cCharAt4, cCharAt5, cCharAt6, cCharAt7, cCharAt8);
            cCharAt9 = charAt(this.bp + i16 + 9);
            if (cCharAt9 == '.') {
                this.calendar.set(14, 0);
                int i28 = this.bp + i17;
                this.bp = i28;
                this.f9377ch = charAt(i28);
                this.token = 5;
                if (cCharAt9 == 'Z' && this.calendar.getTimeZone().getRawOffset() != 0) {
                    availableIDs = TimeZone.getAvailableIDs(0);
                    if (availableIDs.length > 0) {
                        this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
                    }
                }
                return true;
            }
            i18 = i16 + 11;
            if (i10 >= i18 || (cCharAt10 = charAt(this.bp + i16 + 10)) < '0' || cCharAt10 > '9') {
                return false;
            }
            i19 = cCharAt10 - '0';
            if (i10 > i18 || (cCharAt16 = charAt(this.bp + i16 + 11)) < '0' || cCharAt16 > '9') {
                i20 = 1;
            } else {
                i19 = (i19 * 10) + (cCharAt16 - '0');
                i20 = 2;
            }
            if (i20 == 2 && (cCharAt15 = charAt(this.bp + i16 + 12)) >= '0' && cCharAt15 <= '9') {
                i19 = (i19 * 10) + (cCharAt15 - '0');
                i20 = 3;
            }
            this.calendar.set(14, i19);
            cCharAt11 = charAt(this.bp + i16 + 10 + i20);
            if (cCharAt11 != '+' || cCharAt11 == '-') {
                cCharAt12 = charAt(this.bp + i16 + 10 + i20 + 1);
                if (cCharAt12 >= '0' || cCharAt12 > '1' || (cCharAt13 = charAt(this.bp + i16 + 10 + i20 + 2)) < '0' || cCharAt13 > '9') {
                    return false;
                }
                char cCharAt53 = charAt(this.bp + i16 + 10 + i20 + 3);
                if (cCharAt53 == ':') {
                    if (charAt(this.bp + i16 + 10 + i20 + 4) != '0' || charAt(this.bp + i16 + 10 + i20 + 5) != '0') {
                        return false;
                    }
                    i21 = 6;
                } else if (cCharAt53 != '0') {
                    i21 = 3;
                } else {
                    if (charAt(this.bp + i16 + 10 + i20 + 4) != '0') {
                        return false;
                    }
                    i21 = 5;
                }
                setTimeZone(cCharAt11, cCharAt12, cCharAt13);
                i22 = i21;
            } else if (cCharAt11 == 'Z') {
                if (this.calendar.getTimeZone().getRawOffset() != 0) {
                    String[] availableIDs2 = TimeZone.getAvailableIDs(0);
                    if (availableIDs2.length > 0) {
                        this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs2[0]));
                    }
                }
                i22 = 1;
            } else {
                i22 = 0;
            }
            int i29 = i16 + 10 + i20 + i22;
            cCharAt14 = charAt(this.bp + i29);
            if (cCharAt14 == 26 && cCharAt14 != '\"') {
                return false;
            }
            int i30 = this.bp + i29;
            this.bp = i30;
            this.f9377ch = charAt(i30);
            this.token = 5;
            return true;
        }
        cCharAt44 = cCharAt44;
        cCharAt45 = cCharAt45;
        cCharAt47 = cCharAt47;
        c17 = cCharAt49;
        cCharAt49 = cCharAt50;
        cCharAt51 = cCharAt51;
        cCharAt46 = cCharAt46;
        cCharAt51 = cCharAt52;
        i16 = 10;
        c18 = cCharAt44;
        c19 = cCharAt45;
        c20 = cCharAt46;
        c21 = cCharAt47;
        c22 = c17;
        c23 = cCharAt49;
        c24 = cCharAt51;
        c25 = cCharAt51;
        if (!checkDate(cCharAt44, cCharAt45, cCharAt46, cCharAt47, c17, cCharAt49, cCharAt51, cCharAt51)) {
            return z11;
        }
        setCalendar(c18, c19, c20, c21, c22, c23, c24, c25);
        cCharAt2 = charAt(this.bp + i16);
        if (cCharAt2 == 'T') {
        }
        i17 = i16 + 9;
        if (i10 >= i17) {
            return false;
        }
        cCharAt3 = charAt(this.bp + i16 + 1);
        cCharAt4 = charAt(this.bp + i16 + 2);
        cCharAt5 = charAt(this.bp + i16 + 4);
        cCharAt6 = charAt(this.bp + i16 + 5);
        cCharAt7 = charAt(this.bp + i16 + 7);
        cCharAt8 = charAt(this.bp + i16 + 8);
        if (!checkTime(cCharAt3, cCharAt4, cCharAt5, cCharAt6, cCharAt7, cCharAt8)) {
            return false;
        }
        setTime(cCharAt3, cCharAt4, cCharAt5, cCharAt6, cCharAt7, cCharAt8);
        cCharAt9 = charAt(this.bp + i16 + 9);
        if (cCharAt9 == '.') {
            this.calendar.set(14, 0);
            int i210 = this.bp + i17;
            this.bp = i210;
            this.f9377ch = charAt(i210);
            this.token = 5;
            if (cCharAt9 == 'Z') {
                availableIDs = TimeZone.getAvailableIDs(0);
                if (availableIDs.length > 0) {
                    this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
                }
            }
            return true;
        }
        i18 = i16 + 11;
        if (i10 >= i18) {
            return false;
        }
        i19 = cCharAt10 - '0';
        if (i10 > i18) {
            i20 = 1;
        } else {
            i20 = 1;
        }
        if (i20 == 2) {
            i19 = (i19 * 10) + (cCharAt15 - '0');
            i20 = 3;
        }
        this.calendar.set(14, i19);
        cCharAt11 = charAt(this.bp + i16 + 10 + i20);
        if (cCharAt11 != '+') {
            cCharAt12 = charAt(this.bp + i16 + 10 + i20 + 1);
            if (cCharAt12 >= '0') {
            }
            return false;
        }
        cCharAt12 = charAt(this.bp + i16 + 10 + i20 + 1);
        if (cCharAt12 >= '0') {
        }
        return false;
        int i211 = i16 + 10 + i20 + i22;
        cCharAt14 = charAt(this.bp + i211);
        if (cCharAt14 == 26) {
        }
        int i31 = this.bp + i211;
        this.bp = i31;
        this.f9377ch = charAt(i31);
        this.token = 5;
        return true;
    }

    public JSONLexer(char[] cArr, int i10, int i11) {
        this(new String(cArr, 0, i10), i11);
    }

    public JSONLexer(String str, int i10) {
        this.features = JSON.DEFAULT_PARSER_FEATURE;
        this.exp = false;
        this.isDouble = false;
        this.timeZone = JSON.defaultTimeZone;
        this.locale = JSON.defaultLocale;
        this.calendar = null;
        this.matchStat = 0;
        char[] cArr = sbufLocal.get();
        this.sbuf = cArr;
        if (cArr == null) {
            this.sbuf = new char[512];
        }
        this.features = i10;
        this.text = str;
        int length = str.length();
        this.len = length;
        int i11 = (-1) + 1;
        this.bp = i11;
        char cCharAt = i11 >= length ? EOI : str.charAt(i11);
        this.f9377ch = cCharAt;
        if (cCharAt == 65279) {
            next();
        }
        this.stringDefaultValue = (Feature.InitStringFieldAsEmpty.mask & i10) != 0 ? CodeInputView.EMPTY_TEXT : null;
        this.disableCircularReferenceDetect = (Feature.DisableCircularReferenceDetect.mask & i10) != 0;
    }

    public String scanSymbol(SymbolTable symbolTable, char c10) {
        String string;
        int i10 = this.bp + 1;
        int iIndexOf = this.text.indexOf(c10, i10);
        if (iIndexOf != -1) {
            int i11 = iIndexOf - i10;
            char[] cArrSub_chars = sub_chars(this.bp + 1, i11);
            boolean z10 = false;
            while (i11 > 0 && cArrSub_chars[i11 - 1] == '\\') {
                int i12 = 1;
                for (int i13 = i11 - 2; i13 >= 0 && cArrSub_chars[i13] == '\\'; i13--) {
                    i12++;
                }
                if (i12 % 2 == 0) {
                    break;
                }
                int iIndexOf2 = this.text.indexOf(c10, iIndexOf + 1);
                int i14 = (iIndexOf2 - iIndexOf) + i11;
                if (i14 >= cArrSub_chars.length) {
                    int length = (cArrSub_chars.length * 3) / 2;
                    if (length < i14) {
                        length = i14;
                    }
                    char[] cArr = new char[length];
                    System.arraycopy(cArrSub_chars, 0, cArr, 0, cArrSub_chars.length);
                    cArrSub_chars = cArr;
                }
                this.text.getChars(iIndexOf, iIndexOf2, cArrSub_chars, i11);
                iIndexOf = iIndexOf2;
                i11 = i14;
                z10 = true;
            }
            if (z10) {
                string = readString(cArrSub_chars, i11);
            } else {
                int i15 = 0;
                for (int i16 = 0; i16 < i11; i16++) {
                    char c11 = cArrSub_chars[i16];
                    i15 = (i15 * 31) + c11;
                    if (c11 == '\\') {
                        z10 = true;
                    }
                }
                if (z10) {
                    string = readString(cArrSub_chars, i11);
                } else {
                    string = i11 < 20 ? symbolTable.addSymbol(cArrSub_chars, 0, i11, i15) : new String(cArrSub_chars, 0, i11);
                }
            }
            int i17 = iIndexOf + 1;
            this.bp = i17;
            this.f9377ch = i17 >= this.len ? EOI : this.text.charAt(i17);
            return string;
        }
        throw new JSONException("unclosed str, " + info());
    }

    public final BigDecimal decimalValue() {
        char cCharAt = this.text.charAt((this.np + this.sp) - 1);
        int i10 = this.sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i10--;
        }
        int i11 = this.np;
        char[] cArr = this.sbuf;
        if (i10 < cArr.length) {
            this.text.getChars(i11, i11 + i10, cArr, 0);
            return new BigDecimal(this.sbuf, 0, i10);
        }
        char[] cArr2 = new char[i10];
        this.text.getChars(i11, i10 + i11, cArr2, 0);
        return new BigDecimal(cArr2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:124:0x00a3 A[SYNTHETIC] */
    public final void nextToken(int i10) {
        this.sp = 0;
        while (true) {
            if (i10 != 2) {
                char cCharAt = EOI;
                if (i10 == 4) {
                    char c10 = this.f9377ch;
                    if (c10 == '\"') {
                        this.pos = this.bp;
                        scanString();
                        return;
                    }
                    if (c10 >= '0' && c10 <= '9') {
                        this.pos = this.bp;
                        scanNumber();
                        return;
                    } else if (c10 == '{') {
                        this.token = 12;
                        int i11 = this.bp + 1;
                        this.bp = i11;
                        if (i11 < this.len) {
                            cCharAt = this.text.charAt(i11);
                        }
                        this.f9377ch = cCharAt;
                        return;
                    }
                } else if (i10 != 12) {
                    if (i10 == 18) {
                        nextIdent();
                        return;
                    }
                    if (i10 != 20) {
                        switch (i10) {
                            case JSONToken.LBRACKET /* 14 */:
                                char c11 = this.f9377ch;
                                if (c11 == '[') {
                                    this.token = 14;
                                    next();
                                } else if (c11 == '{') {
                                    this.token = 12;
                                    next();
                                }
                                break;
                            case 15:
                                if (this.f9377ch == ']') {
                                    this.token = 15;
                                    next();
                                }
                                if (this.f9377ch == 26) {
                                    this.token = 20;
                                }
                                break;
                            case 16:
                                char c12 = this.f9377ch;
                                if (c12 == ',') {
                                    this.token = 16;
                                    int i12 = this.bp + 1;
                                    this.bp = i12;
                                    if (i12 < this.len) {
                                        cCharAt = this.text.charAt(i12);
                                    }
                                    this.f9377ch = cCharAt;
                                } else if (c12 == '}') {
                                    this.token = 13;
                                    int i13 = this.bp + 1;
                                    this.bp = i13;
                                    if (i13 < this.len) {
                                        cCharAt = this.text.charAt(i13);
                                    }
                                    this.f9377ch = cCharAt;
                                } else if (c12 == ']') {
                                    this.token = 15;
                                    int i14 = this.bp + 1;
                                    this.bp = i14;
                                    if (i14 < this.len) {
                                        cCharAt = this.text.charAt(i14);
                                    }
                                    this.f9377ch = cCharAt;
                                } else if (c12 == 26) {
                                    this.token = 20;
                                }
                                break;
                        }
                        return;
                    }
                    if (this.f9377ch == 26) {
                        this.token = 20;
                        return;
                    }
                } else {
                    char c13 = this.f9377ch;
                    if (c13 == '{') {
                        this.token = 12;
                        int i15 = this.bp + 1;
                        this.bp = i15;
                        if (i15 < this.len) {
                            cCharAt = this.text.charAt(i15);
                        }
                        this.f9377ch = cCharAt;
                        return;
                    }
                    if (c13 == '[') {
                        this.token = 14;
                        int i16 = this.bp + 1;
                        this.bp = i16;
                        if (i16 < this.len) {
                            cCharAt = this.text.charAt(i16);
                        }
                        this.f9377ch = cCharAt;
                        return;
                    }
                }
            } else {
                char c14 = this.f9377ch;
                if (c14 >= '0' && c14 <= '9') {
                    this.pos = this.bp;
                    scanNumber();
                    return;
                }
                if (c14 == '\"') {
                    this.pos = this.bp;
                    scanString();
                    return;
                } else if (c14 == '[') {
                    this.token = 14;
                    next();
                    return;
                } else if (c14 == '{') {
                    this.token = 12;
                    next();
                    return;
                }
            }
            char c15 = this.f9377ch;
            if (c15 != ' ' && c15 != '\n' && c15 != '\r' && c15 != '\t' && c15 != '\f' && c15 != '\b') {
                nextToken();
                return;
            }
            next();
        }
    }
}
