package com.alibaba.fastjson.serializer;

import androidx.appcompat.view.menu.c;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.taobao.ju.track.csv.CsvReader;
import com.taobao.message.common.constant.MessageConstants;
import com.taobao.tao.image.Logger;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class SerializeWriter extends Writer {
    public static final char[] DIGITS;
    static final byte[] specicalFlags_doubleQuotes;
    static final byte[] specicalFlags_singleQuotes;
    protected char[] buf;
    protected int count;
    protected int features;
    protected final Writer writer;
    private static final ThreadLocal<char[]> bufLocal = new ThreadLocal<>();
    static final int[] sizeTable = {9, 99, 999, 9999, MessageConstants.MESSAGE_TEMPLATE_TYPE_CMD_LAST, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};
    static final char[] digits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    static final char[] DigitTens = {'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
    static final char[] DigitOnes = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    static final char[] ascii_chars = {'0', '0', '0', '1', '0', '2', '0', '3', '0', '4', '0', '5', '0', '6', '0', '7', '0', '8', '0', '9', '0', 'A', '0', 'B', '0', 'C', '0', Logger.LEVEL_D, '0', Logger.LEVEL_E, '0', 'F', '1', '0', '1', '1', '1', '2', '1', '3', '1', '4', '1', '5', '1', '6', '1', '7', '1', '8', '1', '9', '1', 'A', '1', 'B', '1', 'C', '1', Logger.LEVEL_D, '1', Logger.LEVEL_E, '1', 'F', '2', '0', '2', '1', '2', '2', '2', '3', '2', '4', '2', '5', '2', '6', '2', '7', '2', '8', '2', '9', '2', 'A', '2', 'B', '2', 'C', '2', Logger.LEVEL_D, '2', Logger.LEVEL_E, '2', 'F'};
    static final char[] replaceChars = new char[93];

    static {
        byte[] bArr = new byte[161];
        specicalFlags_doubleQuotes = bArr;
        byte[] bArr2 = new byte[161];
        specicalFlags_singleQuotes = bArr2;
        bArr[0] = 4;
        bArr[1] = 4;
        bArr[2] = 4;
        bArr[3] = 4;
        bArr[4] = 4;
        bArr[5] = 4;
        bArr[6] = 4;
        bArr[7] = 4;
        bArr[8] = 1;
        bArr[9] = 1;
        bArr[10] = 1;
        bArr[11] = 4;
        bArr[12] = 1;
        bArr[13] = 1;
        bArr[34] = 1;
        bArr[92] = 1;
        bArr2[0] = 4;
        bArr2[1] = 4;
        bArr2[2] = 4;
        bArr2[3] = 4;
        bArr2[4] = 4;
        bArr2[5] = 4;
        bArr2[6] = 4;
        bArr2[7] = 4;
        bArr2[8] = 1;
        bArr2[9] = 1;
        bArr2[10] = 1;
        bArr2[11] = 4;
        bArr2[12] = 1;
        bArr2[13] = 1;
        bArr2[92] = 1;
        bArr2[39] = 1;
        for (int i12 = 14; i12 <= 31; i12++) {
            specicalFlags_doubleQuotes[i12] = 4;
            specicalFlags_singleQuotes[i12] = 4;
        }
        for (int i13 = SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR; i13 < 160; i13++) {
            specicalFlags_doubleQuotes[i13] = 4;
            specicalFlags_singleQuotes[i13] = 4;
        }
        char[] cArr = replaceChars;
        cArr[0] = '0';
        cArr[1] = '1';
        cArr[2] = '2';
        cArr[3] = '3';
        cArr[4] = '4';
        cArr[5] = '5';
        cArr[6] = '6';
        cArr[7] = '7';
        cArr[8] = 'b';
        cArr[9] = 't';
        cArr[10] = 'n';
        cArr[11] = 'v';
        cArr[12] = 'f';
        cArr[13] = 'r';
        cArr[34] = '\"';
        cArr[39] = '\'';
        cArr[47] = '/';
        cArr[92] = '\\';
        DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', Logger.LEVEL_D, Logger.LEVEL_E, 'F'};
    }

    public SerializeWriter() {
        this((Writer) null);
    }

    public static void getChars(long j12, int i12, char[] cArr) {
        char c12;
        if (j12 < 0) {
            j12 = -j12;
            c12 = '-';
        } else {
            c12 = 0;
        }
        while (j12 > 2147483647L) {
            long j13 = j12 / 100;
            int i13 = (int) (j12 - (((j13 << 6) + (j13 << 5)) + (j13 << 2)));
            cArr[i12 - 1] = DigitOnes[i13];
            i12 -= 2;
            cArr[i12] = DigitTens[i13];
            j12 = j13;
        }
        int i14 = (int) j12;
        while (i14 >= 65536) {
            int i15 = i14 / 100;
            int i16 = i14 - (((i15 << 6) + (i15 << 5)) + (i15 << 2));
            cArr[i12 - 1] = DigitOnes[i16];
            i12 -= 2;
            cArr[i12] = DigitTens[i16];
            i14 = i15;
        }
        while (true) {
            int i17 = (52429 * i14) >>> 19;
            int i18 = i12 - 1;
            cArr[i18] = digits[i14 - ((i17 << 3) + (i17 << 1))];
            if (i17 == 0) {
                break;
            }
            i14 = i17;
            i12 = i18;
        }
        if (c12 != 0) {
            cArr[i12 - 2] = c12;
        }
    }

    private void writeKeyWithDoubleQuoteIfHasSpecial(String str) {
        int length = str.length();
        boolean z12 = true;
        int i12 = this.count + length + 1;
        if (i12 > this.buf.length) {
            if (this.writer != null) {
                if (length == 0) {
                    write(34);
                    write(34);
                    write(58);
                    return;
                }
                int i13 = 0;
                while (true) {
                    if (i13 >= length) {
                        z12 = false;
                        break;
                    }
                    char cCharAt = str.charAt(i13);
                    byte[] bArr = specicalFlags_doubleQuotes;
                    if (cCharAt < bArr.length && bArr[cCharAt] != 0) {
                        break;
                    } else {
                        i13++;
                    }
                }
                if (z12) {
                    write(34);
                }
                for (int i14 = 0; i14 < length; i14++) {
                    char cCharAt2 = str.charAt(i14);
                    byte[] bArr2 = specicalFlags_doubleQuotes;
                    if (cCharAt2 >= bArr2.length || bArr2[cCharAt2] == 0) {
                        write(cCharAt2);
                    } else {
                        write(92);
                        write(replaceChars[cCharAt2]);
                    }
                }
                if (z12) {
                    write(34);
                }
                write(58);
                return;
            }
            expandCapacity(i12);
        }
        if (length == 0) {
            int i15 = this.count;
            if (i15 + 3 > this.buf.length) {
                expandCapacity(i15 + 3);
            }
            char[] cArr = this.buf;
            int i16 = this.count;
            int i17 = i16 + 1;
            this.count = i17;
            cArr[i16] = '\"';
            int i18 = i16 + 2;
            this.count = i18;
            cArr[i17] = '\"';
            this.count = i16 + 3;
            cArr[i18] = ':';
            return;
        }
        int i19 = this.count;
        int i22 = i19 + length;
        str.getChars(0, length, this.buf, i19);
        this.count = i12;
        int i23 = i19;
        boolean z13 = false;
        while (i23 < i22) {
            char[] cArr2 = this.buf;
            char c12 = cArr2[i23];
            byte[] bArr3 = specicalFlags_doubleQuotes;
            if (c12 < bArr3.length && bArr3[c12] != 0) {
                if (z13) {
                    i12++;
                    if (i12 > cArr2.length) {
                        expandCapacity(i12);
                    }
                    this.count = i12;
                    char[] cArr3 = this.buf;
                    int i24 = i23 + 1;
                    System.arraycopy(cArr3, i24, cArr3, i23 + 2, i22 - i23);
                    char[] cArr4 = this.buf;
                    cArr4[i23] = '\\';
                    cArr4[i24] = replaceChars[c12];
                    i22++;
                    i23 = i24;
                } else {
                    i12 += 3;
                    if (i12 > cArr2.length) {
                        expandCapacity(i12);
                    }
                    this.count = i12;
                    char[] cArr5 = this.buf;
                    int i25 = i23 + 1;
                    System.arraycopy(cArr5, i25, cArr5, i23 + 3, (i22 - i23) - 1);
                    char[] cArr6 = this.buf;
                    System.arraycopy(cArr6, 0, cArr6, 1, i23);
                    char[] cArr7 = this.buf;
                    cArr7[i19] = '\"';
                    cArr7[i25] = '\\';
                    i23 += 2;
                    cArr7[i23] = replaceChars[c12];
                    i22 += 2;
                    cArr7[this.count - 2] = '\"';
                    z13 = true;
                }
            }
            i23++;
        }
        this.buf[this.count - 1] = ':';
    }

    private void writeKeyWithSingleQuoteIfHasSpecial(String str) {
        int length = str.length();
        boolean z12 = true;
        int i12 = this.count + length + 1;
        if (i12 > this.buf.length) {
            if (this.writer != null) {
                if (length == 0) {
                    write(39);
                    write(39);
                    write(58);
                    return;
                }
                int i13 = 0;
                while (true) {
                    if (i13 >= length) {
                        z12 = false;
                        break;
                    }
                    char cCharAt = str.charAt(i13);
                    byte[] bArr = specicalFlags_singleQuotes;
                    if (cCharAt < bArr.length && bArr[cCharAt] != 0) {
                        break;
                    } else {
                        i13++;
                    }
                }
                if (z12) {
                    write(39);
                }
                for (int i14 = 0; i14 < length; i14++) {
                    char cCharAt2 = str.charAt(i14);
                    byte[] bArr2 = specicalFlags_singleQuotes;
                    if (cCharAt2 >= bArr2.length || bArr2[cCharAt2] == 0) {
                        write(cCharAt2);
                    } else {
                        write(92);
                        write(replaceChars[cCharAt2]);
                    }
                }
                if (z12) {
                    write(39);
                }
                write(58);
                return;
            }
            expandCapacity(i12);
        }
        if (length == 0) {
            int i15 = this.count;
            if (i15 + 3 > this.buf.length) {
                expandCapacity(i15 + 3);
            }
            char[] cArr = this.buf;
            int i16 = this.count;
            int i17 = i16 + 1;
            this.count = i17;
            cArr[i16] = '\'';
            int i18 = i16 + 2;
            this.count = i18;
            cArr[i17] = '\'';
            this.count = i16 + 3;
            cArr[i18] = ':';
            return;
        }
        int i19 = this.count;
        int i22 = i19 + length;
        str.getChars(0, length, this.buf, i19);
        this.count = i12;
        int i23 = i19;
        boolean z13 = false;
        while (i23 < i22) {
            char[] cArr2 = this.buf;
            char c12 = cArr2[i23];
            byte[] bArr3 = specicalFlags_singleQuotes;
            if (c12 < bArr3.length && bArr3[c12] != 0) {
                if (z13) {
                    i12++;
                    if (i12 > cArr2.length) {
                        expandCapacity(i12);
                    }
                    this.count = i12;
                    char[] cArr3 = this.buf;
                    int i24 = i23 + 1;
                    System.arraycopy(cArr3, i24, cArr3, i23 + 2, i22 - i23);
                    char[] cArr4 = this.buf;
                    cArr4[i23] = '\\';
                    cArr4[i24] = replaceChars[c12];
                    i22++;
                    i23 = i24;
                } else {
                    i12 += 3;
                    if (i12 > cArr2.length) {
                        expandCapacity(i12);
                    }
                    this.count = i12;
                    char[] cArr5 = this.buf;
                    int i25 = i23 + 1;
                    System.arraycopy(cArr5, i25, cArr5, i23 + 3, (i22 - i23) - 1);
                    char[] cArr6 = this.buf;
                    System.arraycopy(cArr6, 0, cArr6, 1, i23);
                    char[] cArr7 = this.buf;
                    cArr7[i19] = '\'';
                    cArr7[i25] = '\\';
                    i23 += 2;
                    cArr7[i23] = replaceChars[c12];
                    i22 += 2;
                    cArr7[this.count - 2] = '\'';
                    z13 = true;
                }
            }
            i23++;
        }
        this.buf[i12 - 1] = ':';
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.writer != null && this.count > 0) {
            flush();
        }
        char[] cArr = this.buf;
        if (cArr.length <= 8192) {
            bufLocal.set(cArr);
        }
        this.buf = null;
    }

    public void config(SerializerFeature serializerFeature, boolean z12) {
        if (z12) {
            this.features = serializerFeature.mask | this.features;
        } else {
            this.features = (~serializerFeature.mask) & this.features;
        }
    }

    public void expandCapacity(int i12) {
        char[] cArr = this.buf;
        int iA = b.a(cArr.length, 3, 2, 1);
        if (iA >= i12) {
            i12 = iA;
        }
        char[] cArr2 = new char[i12];
        System.arraycopy(cArr, 0, cArr2, 0, this.count);
        this.buf = cArr2;
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        Writer writer = this.writer;
        if (writer == null) {
            return;
        }
        try {
            writer.write(this.buf, 0, this.count);
            this.writer.flush();
            this.count = 0;
        } catch (IOException e12) {
            throw new JSONException(e12.getMessage(), e12);
        }
    }

    public boolean isEnabled(SerializerFeature serializerFeature) {
        return (serializerFeature.mask & this.features) != 0;
    }

    public byte[] toBytes(String str) {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        if (str == null) {
            str = "UTF-8";
        }
        try {
            return new String(this.buf, 0, this.count).getBytes(str);
        } catch (UnsupportedEncodingException e12) {
            throw new JSONException("toBytes error", e12);
        }
    }

    public String toString() {
        return new String(this.buf, 0, this.count);
    }

    @Override // java.io.Writer
    public void write(int i12) {
        int i13 = 1;
        int i14 = this.count + 1;
        if (i14 <= this.buf.length) {
            i13 = i14;
        } else if (this.writer == null) {
            expandCapacity(i14);
            i13 = i14;
        } else {
            flush();
        }
        this.buf[this.count] = (char) i12;
        this.count = i13;
    }

    public void writeByteArray(byte[] bArr) {
        int length = bArr.length;
        boolean z12 = (this.features & SerializerFeature.UseSingleQuotes.mask) != 0;
        char c12 = z12 ? '\'' : '\"';
        if (length == 0) {
            write(z12 ? "''" : "\"\"");
            return;
        }
        char[] cArr = JSONLexer.CA;
        int i12 = (length / 3) * 3;
        int i13 = length - 1;
        int i14 = this.count;
        int i15 = (((i13 / 3) + 1) << 2) + i14;
        int i16 = i15 + 2;
        if (i16 > this.buf.length) {
            if (this.writer != null) {
                write(c12);
                int i17 = 0;
                while (i17 < i12) {
                    int i18 = i17 + 2;
                    int i19 = ((bArr[i17 + 1] & Draft_75.END_OF_FRAME) << 8) | ((bArr[i17] & Draft_75.END_OF_FRAME) << 16);
                    i17 += 3;
                    int i22 = i19 | (bArr[i18] & Draft_75.END_OF_FRAME);
                    write(cArr[(i22 >>> 18) & 63]);
                    write(cArr[(i22 >>> 12) & 63]);
                    write(cArr[(i22 >>> 6) & 63]);
                    write(cArr[i22 & 63]);
                }
                int i23 = length - i12;
                if (i23 > 0) {
                    int i24 = ((bArr[i12] & Draft_75.END_OF_FRAME) << 10) | (i23 == 2 ? (bArr[i13] & Draft_75.END_OF_FRAME) << 2 : 0);
                    write(cArr[i24 >> 12]);
                    write(cArr[(i24 >>> 6) & 63]);
                    write(i23 == 2 ? cArr[i24 & 63] : '=');
                    write(61);
                }
                write(c12);
                return;
            }
            expandCapacity(i16);
        }
        this.count = i16;
        int i25 = i14 + 1;
        this.buf[i14] = c12;
        int i26 = 0;
        while (i26 < i12) {
            int i27 = i26 + 2;
            int i28 = ((bArr[i26 + 1] & Draft_75.END_OF_FRAME) << 8) | ((bArr[i26] & Draft_75.END_OF_FRAME) << 16);
            i26 += 3;
            int i29 = i28 | (bArr[i27] & Draft_75.END_OF_FRAME);
            char[] cArr2 = this.buf;
            cArr2[i25] = cArr[(i29 >>> 18) & 63];
            cArr2[i25 + 1] = cArr[(i29 >>> 12) & 63];
            int i32 = i25 + 3;
            cArr2[i25 + 2] = cArr[(i29 >>> 6) & 63];
            i25 += 4;
            cArr2[i32] = cArr[i29 & 63];
        }
        int i33 = length - i12;
        if (i33 > 0) {
            int i34 = ((bArr[i12] & Draft_75.END_OF_FRAME) << 10) | (i33 == 2 ? (bArr[i13] & Draft_75.END_OF_FRAME) << 2 : 0);
            char[] cArr3 = this.buf;
            cArr3[i15 - 3] = cArr[i34 >> 12];
            cArr3[i15 - 2] = cArr[(i34 >>> 6) & 63];
            cArr3[i15 - 1] = i33 == 2 ? cArr[i34 & 63] : '=';
            cArr3[i15] = '=';
        }
        this.buf[i15 + 1] = c12;
    }

    public void writeFieldName(String str, boolean z12) {
        int i12 = this.features;
        if ((SerializerFeature.UseSingleQuotes.mask & i12) == 0) {
            if ((i12 & SerializerFeature.QuoteFieldNames.mask) != 0) {
                writeStringWithDoubleQuote(str, ':', z12);
                return;
            } else {
                writeKeyWithDoubleQuoteIfHasSpecial(str);
                return;
            }
        }
        if ((SerializerFeature.QuoteFieldNames.mask & i12) == 0) {
            writeKeyWithSingleQuoteIfHasSpecial(str);
        } else {
            writeStringWithSingleQuote(str);
            write(58);
        }
    }

    public void writeInt(int i12) {
        if (i12 == Integer.MIN_VALUE) {
            write("-2147483648");
            return;
        }
        int i13 = 0;
        while ((i12 < 0 ? -i12 : i12) > sizeTable[i13]) {
            i13++;
        }
        int i14 = i13 + 1;
        if (i12 < 0) {
            i14 = i13 + 2;
        }
        int i15 = this.count + i14;
        if (i15 > this.buf.length) {
            if (this.writer != null) {
                char[] cArr = new char[i14];
                getChars(i12, i14, cArr);
                write(cArr, 0, i14);
                return;
            }
            expandCapacity(i15);
        }
        getChars(i12, i15, this.buf);
        this.count = i15;
    }

    public void writeLong(long j12) {
        if (j12 == Long.MIN_VALUE) {
            write("-9223372036854775808");
            return;
        }
        long j13 = j12 < 0 ? -j12 : j12;
        int i12 = 1;
        long j14 = 10;
        while (true) {
            if (i12 >= 19) {
                i12 = 0;
                break;
            } else {
                if (j13 < j14) {
                    break;
                }
                j14 *= 10;
                i12++;
            }
        }
        int i13 = i12 != 0 ? i12 : 19;
        if (j12 < 0) {
            i13++;
        }
        int i14 = this.count + i13;
        if (i14 > this.buf.length) {
            if (this.writer != null) {
                char[] cArr = new char[i13];
                getChars(j12, i13, cArr);
                write(cArr, 0, i13);
                return;
            }
            expandCapacity(i14);
        }
        getChars(j12, i14, this.buf);
        this.count = i14;
    }

    public void writeNull() {
        write("null");
    }

    public void writeString(String str) {
        if ((this.features & SerializerFeature.UseSingleQuotes.mask) != 0) {
            writeStringWithSingleQuote(str);
        } else {
            writeStringWithDoubleQuote(str, (char) 0, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0092 A[PHI: r5 r7
      0x0092: PHI (r5v20 int) = (r5v15 int), (r5v21 int) binds: [B:74:0x00dd, B:41:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r7v13 int) = (r7v9 int), (r7v14 int) binds: [B:74:0x00dd, B:41:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0096 A[PHI: r5 r7 r14
      0x0096: PHI (r5v18 int) = (r5v15 int), (r5v17 int), (r5v21 int) binds: [B:74:0x00dd, B:52:0x00a8, B:41:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0096: PHI (r7v11 int) = (r7v9 int), (r7v10 int), (r7v14 int) binds: [B:74:0x00dd, B:52:0x00a8, B:41:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0096: PHI (r14v10 int) = (r14v1 int), (r14v8 int), (r14v1 int) binds: [B:74:0x00dd, B:52:0x00a8, B:41:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    public void writeStringWithDoubleQuote(String str, char c12, boolean z12) {
        if (str == null) {
            writeNull();
            if (c12 != 0) {
                write(c12);
                return;
            }
            return;
        }
        int length = str.length();
        int i12 = this.count + length;
        int i13 = i12 + 2;
        if (c12 != 0) {
            i13 = i12 + 3;
        }
        char c13 = '/';
        int i14 = 0;
        if (i13 > this.buf.length) {
            if (this.writer != null) {
                write(34);
                while (i14 < str.length()) {
                    char cCharAt = str.charAt(i14);
                    byte[] bArr = specicalFlags_doubleQuotes;
                    if ((cCharAt >= bArr.length || bArr[cCharAt] == 0) && (cCharAt != '/' || (this.features & SerializerFeature.WriteSlashAsSpecial.mask) == 0)) {
                        write(cCharAt);
                    } else {
                        write(92);
                        write(replaceChars[cCharAt]);
                    }
                    i14++;
                }
                write(34);
                if (c12 != 0) {
                    write(c12);
                    return;
                }
                return;
            }
            expandCapacity(i13);
        }
        int i15 = this.count;
        int i16 = i15 + 1;
        int i17 = i16 + length;
        char[] cArr = this.buf;
        cArr[i15] = '\"';
        str.getChars(0, length, cArr, i16);
        this.count = i13;
        if (z12) {
            int i18 = i16;
            char c14 = 0;
            int i19 = -1;
            int i22 = -1;
            while (i18 < i17) {
                char c15 = this.buf[i18];
                if (c15 == 8232) {
                    i14++;
                    i13 += 4;
                    if (i19 == -1) {
                        c14 = c15;
                        i19 = i18;
                        i22 = i19;
                    } else {
                        c14 = c15;
                        i22 = i18;
                    }
                } else if (c15 >= ']') {
                    if (c15 >= 127 && c15 < 160) {
                        if (i19 == -1) {
                            i19 = i18;
                        }
                        i14++;
                        i13 += 4;
                        c14 = c15;
                        i22 = i18;
                    }
                } else if (c15 != ' ' && ((c15 == c13 && (this.features & SerializerFeature.WriteSlashAsSpecial.mask) != 0) || ((c15 <= '#' || c15 == '\\') && (c15 <= 31 || c15 == '\\' || c15 == '\"')))) {
                    i14++;
                    byte[] bArr2 = specicalFlags_doubleQuotes;
                    if (c15 < bArr2.length && bArr2[c15] == 4) {
                        i13 += 4;
                    }
                    if (i19 == -1) {
                        c14 = c15;
                        i19 = i18;
                        i22 = i19;
                    } else {
                        c14 = c15;
                        i22 = i18;
                    }
                }
                i18++;
                c13 = '/';
            }
            if (i14 > 0) {
                int i23 = i13 + i14;
                if (i23 > this.buf.length) {
                    expandCapacity(i23);
                }
                this.count = i23;
                if (i14 == 1) {
                    if (c14 == 8232) {
                        int i24 = i22 + 1;
                        char[] cArr2 = this.buf;
                        System.arraycopy(cArr2, i24, cArr2, i22 + 6, (i17 - i22) - 1);
                        char[] cArr3 = this.buf;
                        cArr3[i22] = '\\';
                        cArr3[i24] = 'u';
                        cArr3[i22 + 2] = '2';
                        cArr3[i22 + 3] = '0';
                        cArr3[i22 + 4] = '2';
                        cArr3[i22 + 5] = '8';
                    } else {
                        byte[] bArr3 = specicalFlags_doubleQuotes;
                        if (c14 >= bArr3.length || bArr3[c14] != 4) {
                            int i25 = i22 + 1;
                            char[] cArr4 = this.buf;
                            System.arraycopy(cArr4, i25, cArr4, i22 + 2, (i17 - i22) - 1);
                            char[] cArr5 = this.buf;
                            cArr5[i22] = '\\';
                            cArr5[i25] = replaceChars[c14];
                        } else {
                            int i26 = i22 + 1;
                            char[] cArr6 = this.buf;
                            System.arraycopy(cArr6, i26, cArr6, i22 + 6, (i17 - i22) - 1);
                            char[] cArr7 = this.buf;
                            cArr7[i22] = '\\';
                            cArr7[i26] = 'u';
                            char[] cArr8 = DIGITS;
                            cArr7[i22 + 2] = cArr8[(c14 >>> CsvReader.Letters.FORM_FEED) & 15];
                            cArr7[i22 + 3] = cArr8[(c14 >>> '\b') & 15];
                            cArr7[i22 + 4] = cArr8[(c14 >>> 4) & 15];
                            cArr7[i22 + 5] = cArr8[c14 & 15];
                        }
                    }
                } else if (i14 > 1) {
                    for (int i27 = i19 - i16; i27 < str.length(); i27++) {
                        char cCharAt2 = str.charAt(i27);
                        byte[] bArr4 = specicalFlags_doubleQuotes;
                        if ((cCharAt2 < bArr4.length && bArr4[cCharAt2] != 0) || (cCharAt2 == '/' && (this.features & SerializerFeature.WriteSlashAsSpecial.mask) != 0)) {
                            char[] cArr9 = this.buf;
                            int i28 = i19 + 1;
                            cArr9[i19] = '\\';
                            if (bArr4[cCharAt2] == 4) {
                                cArr9[i28] = 'u';
                                char[] cArr10 = DIGITS;
                                cArr9[i19 + 2] = cArr10[(cCharAt2 >>> CsvReader.Letters.FORM_FEED) & 15];
                                cArr9[i19 + 3] = cArr10[(cCharAt2 >>> '\b') & 15];
                                int i29 = i19 + 5;
                                cArr9[i19 + 4] = cArr10[(cCharAt2 >>> 4) & 15];
                                i19 += 6;
                                cArr9[i29] = cArr10[cCharAt2 & 15];
                            } else {
                                i19 += 2;
                                cArr9[i28] = replaceChars[cCharAt2];
                            }
                        } else if (cCharAt2 == 8232) {
                            char[] cArr11 = this.buf;
                            cArr11[i19] = '\\';
                            cArr11[i19 + 1] = 'u';
                            char[] cArr12 = DIGITS;
                            cArr11[i19 + 2] = cArr12[(cCharAt2 >>> CsvReader.Letters.FORM_FEED) & 15];
                            cArr11[i19 + 3] = cArr12[(cCharAt2 >>> '\b') & 15];
                            int i32 = i19 + 5;
                            cArr11[i19 + 4] = cArr12[(cCharAt2 >>> 4) & 15];
                            i19 += 6;
                            cArr11[i32] = cArr12[cCharAt2 & 15];
                        } else {
                            this.buf[i19] = cCharAt2;
                            i19++;
                        }
                    }
                }
            }
        }
        if (c12 == 0) {
            this.buf[this.count - 1] = '\"';
            return;
        }
        char[] cArr13 = this.buf;
        int i33 = this.count;
        cArr13[i33 - 2] = '\"';
        cArr13[i33 - 1] = c12;
    }

    public void writeStringWithSingleQuote(String str) {
        int i12 = 0;
        if (str == null) {
            int i13 = this.count + 4;
            if (i13 > this.buf.length) {
                expandCapacity(i13);
            }
            "null".getChars(0, 4, this.buf, this.count);
            this.count = i13;
            return;
        }
        int length = str.length();
        int i14 = this.count + length + 2;
        if (i14 > this.buf.length) {
            if (this.writer != null) {
                write(39);
                while (i12 < str.length()) {
                    char cCharAt = str.charAt(i12);
                    if (cCharAt <= '\r' || cCharAt == '\\' || cCharAt == '\'' || (cCharAt == '/' && (this.features & SerializerFeature.WriteSlashAsSpecial.mask) != 0)) {
                        write(92);
                        write(replaceChars[cCharAt]);
                    } else {
                        write(cCharAt);
                    }
                    i12++;
                }
                write(39);
                return;
            }
            expandCapacity(i14);
        }
        int i15 = this.count;
        int i16 = i15 + 1;
        int i17 = i16 + length;
        char[] cArr = this.buf;
        cArr[i15] = '\'';
        str.getChars(0, length, cArr, i16);
        this.count = i14;
        char c12 = 0;
        int i18 = -1;
        for (int i19 = i16; i19 < i17; i19++) {
            char c13 = this.buf[i19];
            if (c13 <= '\r' || c13 == '\\' || c13 == '\'' || (c13 == '/' && (this.features & SerializerFeature.WriteSlashAsSpecial.mask) != 0)) {
                i12++;
                i18 = i19;
                c12 = c13;
            }
        }
        int i22 = i14 + i12;
        if (i22 > this.buf.length) {
            expandCapacity(i22);
        }
        this.count = i22;
        if (i12 == 1) {
            char[] cArr2 = this.buf;
            int i23 = i18 + 1;
            System.arraycopy(cArr2, i23, cArr2, i18 + 2, (i17 - i18) - 1);
            char[] cArr3 = this.buf;
            cArr3[i18] = '\\';
            cArr3[i23] = replaceChars[c12];
        } else if (i12 > 1) {
            char[] cArr4 = this.buf;
            int i24 = i18 + 1;
            System.arraycopy(cArr4, i24, cArr4, i18 + 2, (i17 - i18) - 1);
            char[] cArr5 = this.buf;
            cArr5[i18] = '\\';
            cArr5[i24] = replaceChars[c12];
            int i25 = i17 + 1;
            for (int i26 = i18 - 1; i26 >= i16; i26--) {
                char[] cArr6 = this.buf;
                char c14 = cArr6[i26];
                if (c14 <= '\r' || c14 == '\\' || c14 == '\'' || (c14 == '/' && (this.features & SerializerFeature.WriteSlashAsSpecial.mask) != 0)) {
                    int i27 = i26 + 1;
                    System.arraycopy(cArr6, i27, cArr6, i26 + 2, (i25 - i26) - 1);
                    char[] cArr7 = this.buf;
                    cArr7[i26] = '\\';
                    cArr7[i27] = replaceChars[c14];
                    i25++;
                }
            }
        }
        this.buf[this.count - 1] = '\'';
    }

    public void writeTo(Writer writer) throws IOException {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        writer.write(this.buf, 0, this.count);
    }

    public SerializeWriter(Writer writer) {
        this.writer = writer;
        this.features = JSON.DEFAULT_GENERATE_FEATURE;
        ThreadLocal<char[]> threadLocal = bufLocal;
        this.buf = threadLocal.get();
        if (threadLocal != null) {
            threadLocal.set(null);
        }
        if (this.buf == null) {
            this.buf = new char[1024];
        }
    }

    public void writeTo(OutputStream outputStream, String str) throws IOException {
        writeTo(outputStream, Charset.forName(str));
    }

    public void writeTo(OutputStream outputStream, Charset charset) throws IOException {
        if (this.writer == null) {
            outputStream.write(new String(this.buf, 0, this.count).getBytes(charset.name()));
            return;
        }
        throw new UnsupportedOperationException("writer not null");
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(CharSequence charSequence) {
        String string = charSequence == null ? "null" : charSequence.toString();
        write(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i12, int i13) {
        int i14;
        if (i12 < 0 || i12 > cArr.length || i13 < 0 || (i14 = i12 + i13) > cArr.length || i14 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i13 == 0) {
            return;
        }
        int i15 = this.count + i13;
        if (i15 > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i15);
            } else {
                do {
                    char[] cArr2 = this.buf;
                    int length = cArr2.length;
                    int i16 = this.count;
                    int i17 = length - i16;
                    System.arraycopy(cArr, i12, cArr2, i16, i17);
                    this.count = this.buf.length;
                    flush();
                    i13 -= i17;
                    i12 += i17;
                } while (i13 > this.buf.length);
                i15 = i13;
            }
        }
        System.arraycopy(cArr, i12, this.buf, this.count, i13);
        this.count = i15;
    }

    public SerializeWriter(SerializerFeature... serializerFeatureArr) {
        this(null, 0, serializerFeatureArr);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(CharSequence charSequence, int i12, int i13) {
        if (charSequence == null) {
            charSequence = "null";
        }
        String string = charSequence.subSequence(i12, i13).toString();
        write(string, 0, string.length());
        return this;
    }

    public SerializeWriter(Writer writer, int i12, SerializerFeature[] serializerFeatureArr) {
        this.writer = writer;
        ThreadLocal<char[]> threadLocal = bufLocal;
        char[] cArr = threadLocal.get();
        this.buf = cArr;
        if (cArr != null) {
            threadLocal.set(null);
        }
        if (this.buf == null) {
            this.buf = new char[1024];
        }
        for (SerializerFeature serializerFeature : serializerFeatureArr) {
            i12 |= serializerFeature.mask;
        }
        this.features = i12;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(char c12) {
        write(c12);
        return this;
    }

    public SerializeWriter(int i12) {
        this(null, i12);
    }

    public SerializeWriter(Writer writer, int i12) {
        this.writer = writer;
        if (i12 > 0) {
            this.buf = new char[i12];
            return;
        }
        throw new IllegalArgumentException(c.a(i12, "Negative initial size: "));
    }

    @Override // java.io.Writer
    public void write(String str, int i12, int i13) {
        int i14;
        int i15 = this.count + i13;
        if (i15 > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i15);
            } else {
                while (true) {
                    char[] cArr = this.buf;
                    int length = cArr.length;
                    int i16 = this.count;
                    int i17 = length - i16;
                    i14 = i12 + i17;
                    str.getChars(i12, i14, cArr, i16);
                    this.count = this.buf.length;
                    flush();
                    i13 -= i17;
                    if (i13 <= this.buf.length) {
                        break;
                    } else {
                        i12 = i14;
                    }
                }
                i15 = i13;
                i12 = i14;
            }
        }
        str.getChars(i12, i13 + i12, this.buf, this.count);
        this.count = i15;
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str == null) {
            writeNull();
        } else {
            write(str, 0, str.length());
        }
    }

    public void write(boolean z12) {
        write(z12 ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false");
    }
}
