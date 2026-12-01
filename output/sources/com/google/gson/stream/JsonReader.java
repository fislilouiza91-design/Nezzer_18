package com.google.gson.stream;

import com.aliexpress.module.navigation.service.pojo.WeexUrlConvertRule;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.bind.JsonTreeReader;
import com.taobao.ju.track.csv.CsvReader;
import com.taobao.metrickit.event.EventCenter;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class JsonReader implements Closeable {
    private static final long MIN_INCOMPLETE_INTEGER = -922337203685477580L;
    private static final int NUMBER_CHAR_DECIMAL = 3;
    private static final int NUMBER_CHAR_DIGIT = 2;
    private static final int NUMBER_CHAR_EXP_DIGIT = 7;
    private static final int NUMBER_CHAR_EXP_E = 5;
    private static final int NUMBER_CHAR_EXP_SIGN = 6;
    private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
    private static final int NUMBER_CHAR_NONE = 0;
    private static final int NUMBER_CHAR_SIGN = 1;
    private static final int PEEKED_BEGIN_ARRAY = 3;
    private static final int PEEKED_BEGIN_OBJECT = 1;
    private static final int PEEKED_BUFFERED = 11;
    private static final int PEEKED_DOUBLE_QUOTED = 9;
    private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
    private static final int PEEKED_END_ARRAY = 4;
    private static final int PEEKED_END_OBJECT = 2;
    private static final int PEEKED_EOF = 17;
    private static final int PEEKED_FALSE = 6;
    private static final int PEEKED_LONG = 15;
    private static final int PEEKED_NONE = 0;
    private static final int PEEKED_NULL = 7;
    private static final int PEEKED_NUMBER = 16;
    private static final int PEEKED_SINGLE_QUOTED = 8;
    private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
    private static final int PEEKED_TRUE = 5;
    private static final int PEEKED_UNQUOTED = 10;
    private static final int PEEKED_UNQUOTED_NAME = 14;
    private final Reader in;
    private int[] pathIndices;
    private String[] pathNames;
    private long peekedLong;
    private int peekedNumberLength;
    private String peekedString;
    private int[] stack;
    private boolean lenient = false;
    private final char[] buffer = new char[1024];
    private int pos = 0;
    private int limit = 0;
    private int lineNumber = 0;
    private int lineStart = 0;
    int peeked = 0;
    private int stackSize = 1;

    static {
        JsonReaderInternalAccess.INSTANCE = new JsonReaderInternalAccess() { // from class: com.google.gson.stream.JsonReader.1
            @Override // com.google.gson.internal.JsonReaderInternalAccess
            public void promoteNameToValue(JsonReader jsonReader) throws IOException {
                if (jsonReader instanceof JsonTreeReader) {
                    ((JsonTreeReader) jsonReader).promoteNameToValue();
                    return;
                }
                int iDoPeek = jsonReader.peeked;
                if (iDoPeek == 0) {
                    iDoPeek = jsonReader.doPeek();
                }
                if (iDoPeek == 13) {
                    jsonReader.peeked = 9;
                    return;
                }
                if (iDoPeek == 12) {
                    jsonReader.peeked = 8;
                } else {
                    if (iDoPeek == 14) {
                        jsonReader.peeked = 10;
                        return;
                    }
                    throw new IllegalStateException("Expected a name but was " + jsonReader.peek() + jsonReader.locationString());
                }
            }
        };
    }

    public JsonReader(Reader reader) {
        int[] iArr = new int[32];
        this.stack = iArr;
        iArr[0] = 6;
        this.pathNames = new String[32];
        this.pathIndices = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.in = reader;
    }

    private void checkLenient() throws IOException {
        if (!this.lenient) {
            throw syntaxError("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void consumeNonExecutePrefix() throws IOException {
        nextNonWhitespace(true);
        int i12 = this.pos;
        int i13 = i12 - 1;
        this.pos = i13;
        if (i12 + 4 <= this.limit || fillBuffer(5)) {
            char[] cArr = this.buffer;
            if (cArr[i13] == ')' && cArr[i12] == ']' && cArr[i12 + 1] == '}' && cArr[i12 + 2] == '\'' && cArr[i12 + 3] == '\n') {
                this.pos += 5;
            }
        }
    }

    private boolean fillBuffer(int i12) throws IOException {
        int i13;
        int i14;
        char[] cArr = this.buffer;
        int i15 = this.lineStart;
        int i16 = this.pos;
        this.lineStart = i15 - i16;
        int i17 = this.limit;
        if (i17 != i16) {
            int i18 = i17 - i16;
            this.limit = i18;
            System.arraycopy(cArr, i16, cArr, 0, i18);
        } else {
            this.limit = 0;
        }
        this.pos = 0;
        do {
            Reader reader = this.in;
            int i19 = this.limit;
            int i22 = reader.read(cArr, i19, cArr.length - i19);
            if (i22 == -1) {
                return false;
            }
            i13 = this.limit + i22;
            this.limit = i13;
            if (this.lineNumber == 0 && (i14 = this.lineStart) == 0 && i13 > 0 && cArr[0] == 65279) {
                this.pos++;
                this.lineStart = i14 + 1;
                i12++;
            }
        } while (i13 < i12);
        return true;
    }

    private boolean isLiteral(char c12) throws IOException {
        if (c12 == '\t' || c12 == '\n' || c12 == '\f' || c12 == '\r' || c12 == ' ') {
            return false;
        }
        if (c12 != '#') {
            if (c12 == ',') {
                return false;
            }
            if (c12 != '/' && c12 != '=') {
                if (c12 == '{' || c12 == '}' || c12 == ':') {
                    return false;
                }
                if (c12 != ';') {
                    switch (c12) {
                        case EventCenter.EVENT_POWER_DISCONNECTED /* 91 */:
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        checkLenient();
        return false;
    }

    private int nextNonWhitespace(boolean z12) throws IOException {
        char[] cArr = this.buffer;
        int i12 = this.pos;
        int i13 = this.limit;
        while (true) {
            if (i12 == i13) {
                this.pos = i12;
                if (!fillBuffer(1)) {
                    if (!z12) {
                        return -1;
                    }
                    throw new EOFException("End of input" + locationString());
                }
                i12 = this.pos;
                i13 = this.limit;
            }
            int i14 = i12 + 1;
            char c12 = cArr[i12];
            if (c12 == '\n') {
                this.lineNumber++;
                this.lineStart = i14;
            } else if (c12 != ' ' && c12 != '\r' && c12 != '\t') {
                if (c12 == '/') {
                    this.pos = i14;
                    if (i14 == i13) {
                        this.pos = i12;
                        boolean zFillBuffer = fillBuffer(2);
                        this.pos++;
                        if (!zFillBuffer) {
                        }
                        return c12;
                    }
                    checkLenient();
                    int i15 = this.pos;
                    char c13 = cArr[i15];
                    if (c13 == '*') {
                        this.pos = i15 + 1;
                        if (!skipTo("*/")) {
                            throw syntaxError("Unterminated comment");
                        }
                        i12 = this.pos + 2;
                        i13 = this.limit;
                    } else {
                        if (c13 != '/') {
                            return c12;
                        }
                        this.pos = i15 + 1;
                        skipToEndOfLine();
                        i12 = this.pos;
                        i13 = this.limit;
                    }
                } else {
                    if (c12 != '#') {
                        this.pos = i14;
                        return c12;
                    }
                    this.pos = i14;
                    checkLenient();
                    skipToEndOfLine();
                    i12 = this.pos;
                    i13 = this.limit;
                }
            }
            i12 = i14;
        }
    }

    private String nextQuotedValue(char c12) throws IOException {
        int i12;
        char[] cArr = this.buffer;
        StringBuilder sb2 = null;
        do {
            int i13 = this.pos;
            int i14 = this.limit;
            while (true) {
                int i15 = i14;
                i12 = i13;
                while (true) {
                    if (i13 < i15) {
                        int i16 = i13 + 1;
                        char c13 = cArr[i13];
                        if (c13 == c12) {
                            this.pos = i16;
                            int i17 = (i16 - i12) - 1;
                            if (sb2 == null) {
                                return new String(cArr, i12, i17);
                            }
                            sb2.append(cArr, i12, i17);
                            return sb2.toString();
                        }
                        if (c13 == '\\') {
                            this.pos = i16;
                            int i18 = i16 - i12;
                            int i19 = i18 - 1;
                            if (sb2 == null) {
                                sb2 = new StringBuilder(Math.max(i18 * 2, 16));
                            }
                            sb2.append(cArr, i12, i19);
                            sb2.append(readEscapeCharacter());
                            i13 = this.pos;
                            i14 = this.limit;
                        } else {
                            if (c13 == '\n') {
                                this.lineNumber++;
                                this.lineStart = i16;
                            }
                            i13 = i16;
                        }
                    }
                }
            }
            if (sb2 == null) {
                sb2 = new StringBuilder(Math.max((i13 - i12) * 2, 16));
            }
            sb2.append(cArr, i12, i13 - i12);
            this.pos = i13;
        } while (fillBuffer(1));
        throw syntaxError("Unterminated string");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    private String nextUnquotedValue() throws IOException {
        String string;
        StringBuilder sb2 = null;
        int i12 = 0;
        while (true) {
            int i13 = 0;
            while (true) {
                int i14 = this.pos;
                if (i14 + i13 < this.limit) {
                    char c12 = this.buffer[i14 + i13];
                    if (c12 != '\t' && c12 != '\n' && c12 != '\f' && c12 != '\r' && c12 != ' ') {
                        if (c12 != '#') {
                            if (c12 != ',') {
                                if (c12 != '/' && c12 != '=') {
                                    if (c12 != '{' && c12 != '}' && c12 != ':') {
                                        if (c12 != ';') {
                                            switch (c12) {
                                                case EventCenter.EVENT_POWER_DISCONNECTED /* 91 */:
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i13++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        checkLenient();
                    }
                    i12 = i13;
                } else if (i13 >= this.buffer.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i13, 16));
                    }
                    sb2.append(this.buffer, this.pos, i13);
                    this.pos += i13;
                    if (!fillBuffer(1)) {
                    }
                } else if (!fillBuffer(i13 + 1)) {
                    i12 = i13;
                }
                if (sb2 == null) {
                    string = new String(this.buffer, this.pos, i12);
                } else {
                    sb2.append(this.buffer, this.pos, i12);
                    string = sb2.toString();
                }
                this.pos += i12;
                return string;
            }
        }
    }

    private int peekKeyword() throws IOException {
        String str;
        String str2;
        int i12;
        char c12 = this.buffer[this.pos];
        if (c12 == 't' || c12 == 'T') {
            str = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
            str2 = "TRUE";
            i12 = 5;
        } else if (c12 == 'f' || c12 == 'F') {
            str = "false";
            str2 = "FALSE";
            i12 = 6;
        } else {
            if (c12 != 'n' && c12 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i12 = 7;
        }
        int length = str.length();
        for (int i13 = 1; i13 < length; i13++) {
            if (this.pos + i13 >= this.limit && !fillBuffer(i13 + 1)) {
                return 0;
            }
            char c13 = this.buffer[this.pos + i13];
            if (c13 != str.charAt(i13) && c13 != str2.charAt(i13)) {
                return 0;
            }
        }
        if ((this.pos + length < this.limit || fillBuffer(length + 1)) && isLiteral(this.buffer[this.pos + length])) {
            return 0;
        }
        this.pos += length;
        this.peeked = i12;
        return i12;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:84:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00da  */
    /* JADX WARN: Code duplicated, block: B:90:0x00e1  */
    private int peekNumber() throws IOException {
        char c12;
        int i12;
        char[] cArr = this.buffer;
        int i13 = this.pos;
        int i14 = this.limit;
        int i15 = 0;
        int i16 = 0;
        char c13 = 0;
        boolean z12 = true;
        long j12 = 0;
        boolean z13 = false;
        while (true) {
            if (i13 + i16 != i14) {
                c12 = cArr[i13 + i16];
                i12 = 0;
                if (c12 != '+') {
                    if (c12 != 'E' || c12 == 'e') {
                        if (c13 == 2 && c13 != 4) {
                            return 0;
                        }
                        c13 = 5;
                    } else if (c12 != '-') {
                        if (c12 != '.') {
                            if (c12 < '0' || c12 > '9') {
                                if (!isLiteral(c12)) {
                                    break;
                                }
                                return 0;
                            }
                            if (c13 == 1 || c13 == 0) {
                                j12 = -(c12 - '0');
                                c13 = 2;
                            } else if (c13 == 2) {
                                if (j12 == 0) {
                                    return 0;
                                }
                                long j13 = (10 * j12) - ((long) (c12 - '0'));
                                z12 &= j12 > MIN_INCOMPLETE_INTEGER || (j12 == MIN_INCOMPLETE_INTEGER && j13 < j12);
                                j12 = j13;
                            } else if (c13 == 3) {
                                c13 = 4;
                            } else if (c13 == 5 || c13 == 6) {
                                c13 = 7;
                            }
                        } else {
                            if (c13 != 2) {
                                return 0;
                            }
                            c13 = 3;
                        }
                    } else if (c13 == 0) {
                        c13 = 1;
                        z13 = true;
                    } else if (c13 != 5) {
                        return 0;
                    }
                    i16++;
                    i15 = 0;
                } else if (c13 != 5) {
                    return 0;
                }
                c13 = 6;
                i16++;
                i15 = 0;
            } else {
                if (i16 == cArr.length) {
                    return i15;
                }
                if (!fillBuffer(i16 + 1)) {
                    i12 = 0;
                    break;
                }
                i13 = this.pos;
                i14 = this.limit;
                c12 = cArr[i13 + i16];
                i12 = 0;
                if (c12 != '+') {
                    if (c12 != 'E') {
                        if (c13 == 2) {
                        }
                        c13 = 5;
                    } else {
                        if (c13 == 2) {
                        }
                        c13 = 5;
                    }
                    i16++;
                    i15 = 0;
                } else if (c13 != 5) {
                    return 0;
                }
                c13 = 6;
                i16++;
                i15 = 0;
            }
        }
        if (c13 == 2 && z12 && ((j12 != Long.MIN_VALUE || z13) && (j12 != 0 || !z13))) {
            if (!z13) {
                j12 = -j12;
            }
            this.peekedLong = j12;
            this.pos += i16;
            this.peeked = 15;
            return 15;
        }
        if (c13 != 2 && c13 != 4 && c13 != 7) {
            return i12;
        }
        this.peekedNumberLength = i16;
        this.peeked = 16;
        return 16;
    }

    private void push(int i12) {
        int i13 = this.stackSize;
        int[] iArr = this.stack;
        if (i13 == iArr.length) {
            int i14 = i13 * 2;
            this.stack = Arrays.copyOf(iArr, i14);
            this.pathIndices = Arrays.copyOf(this.pathIndices, i14);
            this.pathNames = (String[]) Arrays.copyOf(this.pathNames, i14);
        }
        int[] iArr2 = this.stack;
        int i15 = this.stackSize;
        this.stackSize = i15 + 1;
        iArr2[i15] = i12;
    }

    private char readEscapeCharacter() throws IOException {
        int i12;
        if (this.pos == this.limit && !fillBuffer(1)) {
            throw syntaxError("Unterminated escape sequence");
        }
        char[] cArr = this.buffer;
        int i13 = this.pos;
        int i14 = i13 + 1;
        this.pos = i14;
        char c12 = cArr[i13];
        if (c12 == '\n') {
            this.lineNumber++;
            this.lineStart = i14;
            return c12;
        }
        if (c12 == '\"' || c12 == '\'' || c12 == '/' || c12 == '\\') {
            return c12;
        }
        if (c12 == 'b') {
            return '\b';
        }
        if (c12 == 'f') {
            return CsvReader.Letters.FORM_FEED;
        }
        if (c12 == 'n') {
            return '\n';
        }
        if (c12 == 'r') {
            return '\r';
        }
        if (c12 == 't') {
            return '\t';
        }
        if (c12 != 'u') {
            throw syntaxError("Invalid escape sequence");
        }
        if (i13 + 5 > this.limit && !fillBuffer(4)) {
            throw syntaxError("Unterminated escape sequence");
        }
        int i15 = this.pos;
        int i16 = i15 + 4;
        char c13 = 0;
        while (i15 < i16) {
            char c14 = this.buffer[i15];
            char c15 = (char) (c13 << 4);
            if (c14 >= '0' && c14 <= '9') {
                i12 = c14 - '0';
            } else if (c14 >= 'a' && c14 <= 'f') {
                i12 = c14 - 'W';
            } else {
                if (c14 < 'A' || c14 > 'F') {
                    throw new NumberFormatException("\\u".concat(new String(this.buffer, this.pos, 4)));
                }
                i12 = c14 - '7';
            }
            c13 = (char) (i12 + c15);
            i15++;
        }
        this.pos += 4;
        return c13;
    }

    private void skipQuotedValue(char c12) throws IOException {
        char[] cArr = this.buffer;
        do {
            int i12 = this.pos;
            int i13 = this.limit;
            while (i12 < i13) {
                int i14 = i12 + 1;
                char c13 = cArr[i12];
                if (c13 == c12) {
                    this.pos = i14;
                    return;
                }
                if (c13 == '\\') {
                    this.pos = i14;
                    readEscapeCharacter();
                    i12 = this.pos;
                    i13 = this.limit;
                } else {
                    if (c13 == '\n') {
                        this.lineNumber++;
                        this.lineStart = i14;
                    }
                    i12 = i14;
                }
            }
            this.pos = i12;
        } while (fillBuffer(1));
        throw syntaxError("Unterminated string");
    }

    private boolean skipTo(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.pos + length > this.limit && !fillBuffer(length)) {
                return false;
            }
            char[] cArr = this.buffer;
            int i12 = this.pos;
            if (cArr[i12] != '\n') {
                for (int i13 = 0; i13 < length; i13++) {
                    if (this.buffer[this.pos + i13] == str.charAt(i13)) {
                    }
                }
                return true;
            }
            this.lineNumber++;
            this.lineStart = i12 + 1;
            this.pos++;
        }
    }

    private void skipToEndOfLine() throws IOException {
        char c12;
        do {
            if (this.pos >= this.limit && !fillBuffer(1)) {
                return;
            }
            char[] cArr = this.buffer;
            int i12 = this.pos;
            int i13 = i12 + 1;
            this.pos = i13;
            c12 = cArr[i12];
            if (c12 == '\n') {
                this.lineNumber++;
                this.lineStart = i13;
                return;
            }
        } while (c12 != '\r');
    }

    private void skipUnquotedValue() throws IOException {
        do {
            int i12 = 0;
            while (true) {
                int i13 = this.pos;
                if (i13 + i12 < this.limit) {
                    char c12 = this.buffer[i13 + i12];
                    if (c12 != '\t' && c12 != '\n' && c12 != '\f' && c12 != '\r' && c12 != ' ') {
                        if (c12 != '#') {
                            if (c12 != ',') {
                                if (c12 != '/' && c12 != '=') {
                                    if (c12 != '{' && c12 != '}' && c12 != ':') {
                                        if (c12 != ';') {
                                            switch (c12) {
                                                case EventCenter.EVENT_POWER_DISCONNECTED /* 91 */:
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i12++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        checkLenient();
                    }
                    this.pos += i12;
                    return;
                }
                this.pos = i13 + i12;
            }
        } while (fillBuffer(1));
    }

    private IOException syntaxError(String str) throws IOException {
        StringBuilder sbA = b.a(str);
        sbA.append(locationString());
        throw new MalformedJsonException(sbA.toString());
    }

    public void beginArray() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 3) {
            push(1);
            this.pathIndices[this.stackSize - 1] = 0;
            this.peeked = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + peek() + locationString());
        }
    }

    public void beginObject() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 1) {
            push(3);
            this.peeked = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + peek() + locationString());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.peeked = 0;
        this.stack[0] = 8;
        this.stackSize = 1;
        this.in.close();
    }

    public int doPeek() throws IOException {
        int iNextNonWhitespace;
        int[] iArr = this.stack;
        int i12 = this.stackSize;
        int i13 = iArr[i12 - 1];
        if (i13 == 1) {
            iArr[i12 - 1] = 2;
        } else if (i13 == 2) {
            int iNextNonWhitespace2 = nextNonWhitespace(true);
            if (iNextNonWhitespace2 != 44) {
                if (iNextNonWhitespace2 != 59) {
                    if (iNextNonWhitespace2 != 93) {
                        throw syntaxError("Unterminated array");
                    }
                    this.peeked = 4;
                    return 4;
                }
                checkLenient();
            }
        } else {
            if (i13 == 3 || i13 == 5) {
                iArr[i12 - 1] = 4;
                if (i13 == 5 && (iNextNonWhitespace = nextNonWhitespace(true)) != 44) {
                    if (iNextNonWhitespace != 59) {
                        if (iNextNonWhitespace != 125) {
                            throw syntaxError("Unterminated object");
                        }
                        this.peeked = 2;
                        return 2;
                    }
                    checkLenient();
                }
                int iNextNonWhitespace3 = nextNonWhitespace(true);
                if (iNextNonWhitespace3 == 34) {
                    this.peeked = 13;
                    return 13;
                }
                if (iNextNonWhitespace3 == 39) {
                    checkLenient();
                    this.peeked = 12;
                    return 12;
                }
                if (iNextNonWhitespace3 == 125) {
                    if (i13 == 5) {
                        throw syntaxError("Expected name");
                    }
                    this.peeked = 2;
                    return 2;
                }
                checkLenient();
                this.pos--;
                if (!isLiteral((char) iNextNonWhitespace3)) {
                    throw syntaxError("Expected name");
                }
                this.peeked = 14;
                return 14;
            }
            if (i13 == 4) {
                iArr[i12 - 1] = 5;
                int iNextNonWhitespace4 = nextNonWhitespace(true);
                if (iNextNonWhitespace4 != 58) {
                    if (iNextNonWhitespace4 != 61) {
                        throw syntaxError("Expected ':'");
                    }
                    checkLenient();
                    if (this.pos < this.limit || fillBuffer(1)) {
                        char[] cArr = this.buffer;
                        int i14 = this.pos;
                        if (cArr[i14] == '>') {
                            this.pos = i14 + 1;
                        }
                    }
                }
            } else if (i13 == 6) {
                if (this.lenient) {
                    consumeNonExecutePrefix();
                }
                this.stack[this.stackSize - 1] = 7;
            } else if (i13 == 7) {
                if (nextNonWhitespace(false) == -1) {
                    this.peeked = 17;
                    return 17;
                }
                checkLenient();
                this.pos--;
            } else if (i13 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iNextNonWhitespace5 = nextNonWhitespace(true);
        if (iNextNonWhitespace5 == 34) {
            this.peeked = 9;
            return 9;
        }
        if (iNextNonWhitespace5 == 39) {
            checkLenient();
            this.peeked = 8;
            return 8;
        }
        if (iNextNonWhitespace5 != 44 && iNextNonWhitespace5 != 59) {
            if (iNextNonWhitespace5 == 91) {
                this.peeked = 3;
                return 3;
            }
            if (iNextNonWhitespace5 != 93) {
                if (iNextNonWhitespace5 == 123) {
                    this.peeked = 1;
                    return 1;
                }
                this.pos--;
                int iPeekKeyword = peekKeyword();
                if (iPeekKeyword != 0) {
                    return iPeekKeyword;
                }
                int iPeekNumber = peekNumber();
                if (iPeekNumber != 0) {
                    return iPeekNumber;
                }
                if (!isLiteral(this.buffer[this.pos])) {
                    throw syntaxError("Expected value");
                }
                checkLenient();
                this.peeked = 10;
                return 10;
            }
            if (i13 == 1) {
                this.peeked = 4;
                return 4;
            }
        }
        if (i13 != 1 && i13 != 2) {
            throw syntaxError("Unexpected value");
        }
        checkLenient();
        this.pos--;
        this.peeked = 7;
        return 7;
    }

    public void endArray() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + peek() + locationString());
        }
        int i12 = this.stackSize;
        this.stackSize = i12 - 1;
        int[] iArr = this.pathIndices;
        int i13 = i12 - 2;
        iArr[i13] = iArr[i13] + 1;
        this.peeked = 0;
    }

    public void endObject() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + peek() + locationString());
        }
        int i12 = this.stackSize;
        int i13 = i12 - 1;
        this.stackSize = i13;
        this.pathNames[i13] = null;
        int[] iArr = this.pathIndices;
        int i14 = i12 - 2;
        iArr[i14] = iArr[i14] + 1;
        this.peeked = 0;
    }

    public String getPath() {
        StringBuilder sb2 = new StringBuilder(WeexUrlConvertRule.KEY_QUERY_PATH_VALUE);
        int i12 = this.stackSize;
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = this.stack[i13];
            if (i14 == 1 || i14 == 2) {
                sb2.append('[');
                sb2.append(this.pathIndices[i13]);
                sb2.append(']');
            } else if (i14 == 3 || i14 == 4 || i14 == 5) {
                sb2.append('.');
                String str = this.pathNames[i13];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    public boolean hasNext() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        return (iDoPeek == 2 || iDoPeek == 4) ? false : true;
    }

    public final boolean isLenient() {
        return this.lenient;
    }

    public String locationString() {
        StringBuilder sbB = androidx.recyclerview.widget.b.b(this.lineNumber + 1, " at line ", (this.pos - this.lineStart) + 1, " column ", " path ");
        sbB.append(getPath());
        return sbB.toString();
    }

    public boolean nextBoolean() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 5) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i12 = this.stackSize - 1;
            iArr[i12] = iArr[i12] + 1;
            return true;
        }
        if (iDoPeek != 6) {
            throw new IllegalStateException("Expected a boolean but was " + peek() + locationString());
        }
        this.peeked = 0;
        int[] iArr2 = this.pathIndices;
        int i13 = this.stackSize - 1;
        iArr2[i13] = iArr2[i13] + 1;
        return false;
    }

    public double nextDouble() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 15) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i12 = this.stackSize - 1;
            iArr[i12] = iArr[i12] + 1;
            return this.peekedLong;
        }
        if (iDoPeek == 16) {
            this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else if (iDoPeek == 8 || iDoPeek == 9) {
            this.peekedString = nextQuotedValue(iDoPeek == 8 ? '\'' : '\"');
        } else if (iDoPeek == 10) {
            this.peekedString = nextUnquotedValue();
        } else if (iDoPeek != 11) {
            throw new IllegalStateException("Expected a double but was " + peek() + locationString());
        }
        this.peeked = 11;
        double d12 = Double.parseDouble(this.peekedString);
        if (!this.lenient && (Double.isNaN(d12) || Double.isInfinite(d12))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d12 + locationString());
        }
        this.peekedString = null;
        this.peeked = 0;
        int[] iArr2 = this.pathIndices;
        int i13 = this.stackSize - 1;
        iArr2[i13] = iArr2[i13] + 1;
        return d12;
    }

    public int nextInt() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 15) {
            long j12 = this.peekedLong;
            int i12 = (int) j12;
            if (j12 != i12) {
                throw new NumberFormatException("Expected an int but was " + this.peekedLong + locationString());
            }
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i13 = this.stackSize - 1;
            iArr[i13] = iArr[i13] + 1;
            return i12;
        }
        if (iDoPeek == 16) {
            this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else {
            if (iDoPeek != 8 && iDoPeek != 9 && iDoPeek != 10) {
                throw new IllegalStateException("Expected an int but was " + peek() + locationString());
            }
            if (iDoPeek == 10) {
                this.peekedString = nextUnquotedValue();
            } else {
                this.peekedString = nextQuotedValue(iDoPeek == 8 ? '\'' : '\"');
            }
            try {
                int i14 = Integer.parseInt(this.peekedString);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i15 = this.stackSize - 1;
                iArr2[i15] = iArr2[i15] + 1;
                return i14;
            } catch (NumberFormatException unused) {
            }
        }
        this.peeked = 11;
        double d12 = Double.parseDouble(this.peekedString);
        int i16 = (int) d12;
        if (i16 != d12) {
            throw new NumberFormatException("Expected an int but was " + this.peekedString + locationString());
        }
        this.peekedString = null;
        this.peeked = 0;
        int[] iArr3 = this.pathIndices;
        int i17 = this.stackSize - 1;
        iArr3[i17] = iArr3[i17] + 1;
        return i16;
    }

    public long nextLong() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 15) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i12 = this.stackSize - 1;
            iArr[i12] = iArr[i12] + 1;
            return this.peekedLong;
        }
        if (iDoPeek == 16) {
            this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else {
            if (iDoPeek != 8 && iDoPeek != 9 && iDoPeek != 10) {
                throw new IllegalStateException("Expected a long but was " + peek() + locationString());
            }
            if (iDoPeek == 10) {
                this.peekedString = nextUnquotedValue();
            } else {
                this.peekedString = nextQuotedValue(iDoPeek == 8 ? '\'' : '\"');
            }
            try {
                long j12 = Long.parseLong(this.peekedString);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i13 = this.stackSize - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return j12;
            } catch (NumberFormatException unused) {
            }
        }
        this.peeked = 11;
        double d12 = Double.parseDouble(this.peekedString);
        long j13 = (long) d12;
        if (j13 != d12) {
            throw new NumberFormatException("Expected a long but was " + this.peekedString + locationString());
        }
        this.peekedString = null;
        this.peeked = 0;
        int[] iArr3 = this.pathIndices;
        int i14 = this.stackSize - 1;
        iArr3[i14] = iArr3[i14] + 1;
        return j13;
    }

    public String nextName() throws IOException {
        String strNextQuotedValue;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 14) {
            strNextQuotedValue = nextUnquotedValue();
        } else if (iDoPeek == 12) {
            strNextQuotedValue = nextQuotedValue('\'');
        } else {
            if (iDoPeek != 13) {
                throw new IllegalStateException("Expected a name but was " + peek() + locationString());
            }
            strNextQuotedValue = nextQuotedValue('\"');
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = strNextQuotedValue;
        return strNextQuotedValue;
    }

    public void nextNull() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 7) {
            throw new IllegalStateException("Expected null but was " + peek() + locationString());
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i12 = this.stackSize - 1;
        iArr[i12] = iArr[i12] + 1;
    }

    public String nextString() throws IOException {
        String str;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 10) {
            str = nextUnquotedValue();
        } else if (iDoPeek == 8) {
            str = nextQuotedValue('\'');
        } else if (iDoPeek == 9) {
            str = nextQuotedValue('\"');
        } else if (iDoPeek == 11) {
            str = this.peekedString;
            this.peekedString = null;
        } else if (iDoPeek == 15) {
            str = Long.toString(this.peekedLong);
        } else {
            if (iDoPeek != 16) {
                throw new IllegalStateException("Expected a string but was " + peek() + locationString());
            }
            str = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i12 = this.stackSize - 1;
        iArr[i12] = iArr[i12] + 1;
        return str;
    }

    public JsonToken peek() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        switch (iDoPeek) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case 17:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void setLenient(boolean z12) {
        this.lenient = z12;
    }

    public void skipValue() throws IOException {
        int i12 = 0;
        do {
            int iDoPeek = this.peeked;
            if (iDoPeek == 0) {
                iDoPeek = doPeek();
            }
            if (iDoPeek == 3) {
                push(1);
            } else {
                if (iDoPeek == 1) {
                    push(3);
                } else if (iDoPeek == 4 || iDoPeek == 2) {
                    this.stackSize--;
                    i12--;
                } else if (iDoPeek == 14 || iDoPeek == 10) {
                    skipUnquotedValue();
                } else if (iDoPeek == 8 || iDoPeek == 12) {
                    skipQuotedValue('\'');
                } else if (iDoPeek == 9 || iDoPeek == 13) {
                    skipQuotedValue('\"');
                } else if (iDoPeek == 16) {
                    this.pos += this.peekedNumberLength;
                }
                this.peeked = 0;
            }
            i12++;
            this.peeked = 0;
        } while (i12 != 0);
        int[] iArr = this.pathIndices;
        int i13 = this.stackSize;
        int i14 = i13 - 1;
        iArr[i14] = iArr[i14] + 1;
        this.pathNames[i13 - 1] = "null";
    }

    public String toString() {
        return getClass().getSimpleName() + locationString();
    }
}
