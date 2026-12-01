package com.taobao.ju.track.csv;

import android.taobao.windvane.extra.uc.i;
import android.taobao.windvane.extra.uc.u;
import com.taobao.tao.image.Logger;
import com.uc.crashsdk.export.CrashStatKey;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.text.NumberFormat;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CsvReader {
    public static final int ESCAPE_MODE_BACKSLASH = 2;
    public static final int ESCAPE_MODE_DOUBLED = 1;
    private Charset charset;
    private boolean closed;
    private ColumnBuffer columnBuffer;
    private int columnsCount;
    private long currentRecord;
    private DataBuffer dataBuffer;
    private String fileName;
    private boolean hasMoreData;
    private boolean hasReadNextLine;
    private HeadersHolder headersHolder;
    private boolean initialized;
    private Reader inputStream;
    private boolean[] isQualified;
    private char lastLetter;
    private RawRecordBuffer rawBuffer;
    private String rawRecord;
    private boolean startedColumn;
    private boolean startedWithQualifier;
    private boolean useCustomRecordDelimiter;
    private UserSettings userSettings;
    private String[] values;

    public class ColumnBuffer {
        public char[] Buffer = new char[50];
        public int Position = 0;

        public ColumnBuffer() {
        }
    }

    public class ComplexEscape {
        private static final int DECIMAL = 3;
        private static final int HEX = 4;
        private static final int OCTAL = 2;
        private static final int UNICODE = 1;

        private ComplexEscape() {
        }
    }

    public class DataBuffer {
        public char[] Buffer = new char[1024];
        public int Position = 0;
        public int Count = 0;
        public int ColumnStart = 0;
        public int LineStart = 0;

        public DataBuffer() {
        }
    }

    public class HeadersHolder {
        public String[] Headers = null;
        public int Length = 0;
        public HashMap IndexByName = new HashMap();

        public HeadersHolder() {
        }
    }

    public class Letters {
        public static final char ALERT = 7;
        public static final char BACKSLASH = '\\';
        public static final char BACKSPACE = '\b';
        public static final char COMMA = ',';
        public static final char CR = '\r';
        public static final char ESCAPE = 27;
        public static final char FORM_FEED = '\f';
        public static final char LF = '\n';
        public static final char NULL = 0;
        public static final char POUND = '#';
        public static final char QUOTE = '\"';
        public static final char SPACE = ' ';
        public static final char TAB = '\t';
        public static final char VERTICAL_TAB = 11;

        private Letters() {
        }
    }

    public class RawRecordBuffer {
        public char[] Buffer = new char[500];
        public int Position = 0;

        public RawRecordBuffer() {
        }
    }

    public class StaticSettings {
        public static final int INITIAL_COLUMN_BUFFER_SIZE = 50;
        public static final int INITIAL_COLUMN_COUNT = 10;
        public static final int MAX_BUFFER_SIZE = 1024;
        public static final int MAX_FILE_BUFFER_SIZE = 4096;

        private StaticSettings() {
        }
    }

    public class UserSettings {
        public boolean CaseSensitive = true;
        public char TextQualifier = '\"';
        public boolean TrimWhitespace = true;
        public boolean UseTextQualifier = true;
        public char Delimiter = ',';
        public char RecordDelimiter = 0;
        public char Comment = '#';
        public boolean UseComments = false;
        public int EscapeMode = 1;
        public boolean SafetySwitch = true;
        public boolean SkipEmptyRecords = true;
        public boolean CaptureRawRecord = true;

        public UserSettings() {
        }
    }

    public CsvReader(String str, char c12, Charset charset) throws FileNotFoundException {
        this.inputStream = null;
        this.fileName = null;
        this.userSettings = new UserSettings();
        this.charset = null;
        this.useCustomRecordDelimiter = false;
        this.dataBuffer = new DataBuffer();
        this.columnBuffer = new ColumnBuffer();
        this.rawBuffer = new RawRecordBuffer();
        this.isQualified = null;
        this.rawRecord = "";
        this.headersHolder = new HeadersHolder();
        this.startedColumn = false;
        this.startedWithQualifier = false;
        this.hasMoreData = true;
        this.lastLetter = (char) 0;
        this.hasReadNextLine = false;
        this.columnsCount = 0;
        this.currentRecord = 0L;
        this.values = new String[10];
        this.initialized = false;
        this.closed = false;
        if (str == null) {
            throw new IllegalArgumentException("Parameter fileName can not be null.");
        }
        if (charset == null) {
            throw new IllegalArgumentException("Parameter charset can not be null.");
        }
        if (!u.c(str)) {
            throw new FileNotFoundException(i.b("File ", str, " does not exist."));
        }
        this.fileName = str;
        this.userSettings.Delimiter = c12;
        this.charset = charset;
        this.isQualified = new boolean[this.values.length];
    }

    private void appendLetter(char c12) {
        ColumnBuffer columnBuffer = this.columnBuffer;
        int i12 = columnBuffer.Position;
        char[] cArr = columnBuffer.Buffer;
        if (i12 == cArr.length) {
            char[] cArr2 = new char[cArr.length * 2];
            System.arraycopy(cArr, 0, cArr2, 0, i12);
            this.columnBuffer.Buffer = cArr2;
        }
        ColumnBuffer columnBuffer2 = this.columnBuffer;
        char[] cArr3 = columnBuffer2.Buffer;
        int i13 = columnBuffer2.Position;
        columnBuffer2.Position = i13 + 1;
        cArr3[i13] = c12;
        DataBuffer dataBuffer = this.dataBuffer;
        dataBuffer.ColumnStart = dataBuffer.Position + 1;
    }

    private void checkClosed() throws IOException {
        if (this.closed) {
            throw new IOException("This instance of the CsvReader class has already been closed.");
        }
    }

    private void checkDataLength() throws IOException {
        DataBuffer dataBuffer;
        int i12;
        if (!this.initialized) {
            if (this.fileName != null) {
                this.inputStream = new BufferedReader(new InputStreamReader(new FileInputStream(this.fileName), this.charset), 4096);
            }
            this.charset = null;
            this.initialized = true;
        }
        updateCurrentValue();
        if (this.userSettings.CaptureRawRecord && (i12 = (dataBuffer = this.dataBuffer).Count) > 0) {
            RawRecordBuffer rawRecordBuffer = this.rawBuffer;
            char[] cArr = rawRecordBuffer.Buffer;
            int length = cArr.length - rawRecordBuffer.Position;
            int i13 = dataBuffer.LineStart;
            if (length < i12 - i13) {
                char[] cArr2 = new char[Math.max(i12 - i13, cArr.length) + cArr.length];
                RawRecordBuffer rawRecordBuffer2 = this.rawBuffer;
                System.arraycopy(rawRecordBuffer2.Buffer, 0, cArr2, 0, rawRecordBuffer2.Position);
                this.rawBuffer.Buffer = cArr2;
            }
            DataBuffer dataBuffer2 = this.dataBuffer;
            char[] cArr3 = dataBuffer2.Buffer;
            int i14 = dataBuffer2.LineStart;
            RawRecordBuffer rawRecordBuffer3 = this.rawBuffer;
            System.arraycopy(cArr3, i14, rawRecordBuffer3.Buffer, rawRecordBuffer3.Position, dataBuffer2.Count - i14);
            RawRecordBuffer rawRecordBuffer4 = this.rawBuffer;
            int i15 = rawRecordBuffer4.Position;
            DataBuffer dataBuffer3 = this.dataBuffer;
            rawRecordBuffer4.Position = (dataBuffer3.Count - dataBuffer3.LineStart) + i15;
        }
        try {
            DataBuffer dataBuffer4 = this.dataBuffer;
            Reader reader = this.inputStream;
            char[] cArr4 = dataBuffer4.Buffer;
            dataBuffer4.Count = reader.read(cArr4, 0, cArr4.length);
            DataBuffer dataBuffer5 = this.dataBuffer;
            if (dataBuffer5.Count == -1) {
                this.hasMoreData = false;
            }
            dataBuffer5.Position = 0;
            dataBuffer5.LineStart = 0;
            dataBuffer5.ColumnStart = 0;
        } catch (IOException e12) {
            close();
            throw e12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    private void endColumn() throws IOException {
        String str;
        char c12;
        if (!this.startedColumn) {
            str = "";
        } else if (this.columnBuffer.Position == 0) {
            DataBuffer dataBuffer = this.dataBuffer;
            int i12 = dataBuffer.ColumnStart;
            int i13 = dataBuffer.Position;
            if (i12 < i13) {
                int i14 = i13 - 1;
                if (this.userSettings.TrimWhitespace && !this.startedWithQualifier) {
                    while (true) {
                        DataBuffer dataBuffer2 = this.dataBuffer;
                        if (i14 < dataBuffer2.ColumnStart || !((c12 = dataBuffer2.Buffer[i14]) == ' ' || c12 == '\t')) {
                            break;
                        } else {
                            i14--;
                        }
                    }
                }
                DataBuffer dataBuffer3 = this.dataBuffer;
                char[] cArr = dataBuffer3.Buffer;
                int i15 = dataBuffer3.ColumnStart;
                str = new String(cArr, i15, (i14 - i15) + 1);
            } else {
                str = "";
            }
        } else {
            updateCurrentValue();
            int i16 = this.columnBuffer.Position - 1;
            if (this.userSettings.TrimWhitespace && !this.startedWithQualifier) {
                while (i16 >= 0) {
                    char c13 = this.columnBuffer.Buffer[i16];
                    if (c13 != ' ' && c13 != ' ') {
                        break;
                    } else {
                        i16--;
                    }
                }
            }
            str = new String(this.columnBuffer.Buffer, 0, i16 + 1);
        }
        this.columnBuffer.Position = 0;
        this.startedColumn = false;
        int i17 = this.columnsCount;
        if (i17 >= 100000 && this.userSettings.SafetySwitch) {
            close();
            throw new IOException("Maximum column count of 100,000 exceeded in record " + NumberFormat.getIntegerInstance().format(this.currentRecord) + ". Set the SafetySwitch property to false if you're expecting more than 100,000 columns per record to avoid this error.");
        }
        String[] strArr = this.values;
        if (i17 == strArr.length) {
            int length = strArr.length * 2;
            String[] strArr2 = new String[length];
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
            this.values = strArr2;
            boolean[] zArr = new boolean[length];
            boolean[] zArr2 = this.isQualified;
            System.arraycopy(zArr2, 0, zArr, 0, zArr2.length);
            this.isQualified = zArr;
        }
        String[] strArr3 = this.values;
        int i18 = this.columnsCount;
        strArr3[i18] = str;
        this.isQualified[i18] = this.startedWithQualifier;
        this.columnsCount = i18 + 1;
    }

    private void endRecord() throws IOException {
        this.hasReadNextLine = true;
        this.currentRecord++;
    }

    private static char hexToDec(char c12) {
        int i12;
        if (c12 >= 'a') {
            i12 = c12 - 'W';
        } else {
            i12 = c12 >= 'A' ? c12 - '7' : c12 - '0';
        }
        return (char) i12;
    }

    public static CsvReader parse(String str) {
        if (str != null) {
            return new CsvReader(new StringReader(str));
        }
        throw new IllegalArgumentException("Parameter data can not be null.");
    }

    private void updateCurrentValue() {
        DataBuffer dataBuffer;
        int i12;
        int i13;
        if (this.startedColumn && (i12 = (dataBuffer = this.dataBuffer).ColumnStart) < (i13 = dataBuffer.Position)) {
            ColumnBuffer columnBuffer = this.columnBuffer;
            char[] cArr = columnBuffer.Buffer;
            if (cArr.length - columnBuffer.Position < i13 - i12) {
                char[] cArr2 = new char[Math.max(i13 - i12, cArr.length) + cArr.length];
                ColumnBuffer columnBuffer2 = this.columnBuffer;
                System.arraycopy(columnBuffer2.Buffer, 0, cArr2, 0, columnBuffer2.Position);
                this.columnBuffer.Buffer = cArr2;
            }
            DataBuffer dataBuffer2 = this.dataBuffer;
            char[] cArr3 = dataBuffer2.Buffer;
            int i14 = dataBuffer2.ColumnStart;
            ColumnBuffer columnBuffer3 = this.columnBuffer;
            System.arraycopy(cArr3, i14, columnBuffer3.Buffer, columnBuffer3.Position, dataBuffer2.Position - i14);
            ColumnBuffer columnBuffer4 = this.columnBuffer;
            int i15 = columnBuffer4.Position;
            DataBuffer dataBuffer3 = this.dataBuffer;
            columnBuffer4.Position = (dataBuffer3.Position - dataBuffer3.ColumnStart) + i15;
        }
        DataBuffer dataBuffer4 = this.dataBuffer;
        dataBuffer4.ColumnStart = dataBuffer4.Position + 1;
    }

    public void close() {
        if (this.closed) {
            return;
        }
        close(true);
        this.closed = true;
    }

    public void finalize() {
        close(false);
    }

    public String get(int i12) throws IOException {
        checkClosed();
        return (i12 <= -1 || i12 >= this.columnsCount) ? "" : this.values[i12];
    }

    public boolean getCaptureRawRecord() {
        return this.userSettings.CaptureRawRecord;
    }

    public int getColumnCount() {
        return this.columnsCount;
    }

    public char getComment() {
        return this.userSettings.Comment;
    }

    public long getCurrentRecord() {
        return this.currentRecord - 1;
    }

    public char getDelimiter() {
        return this.userSettings.Delimiter;
    }

    public int getEscapeMode() {
        return this.userSettings.EscapeMode;
    }

    public String getHeader(int i12) throws IOException {
        checkClosed();
        if (i12 <= -1) {
            return "";
        }
        HeadersHolder headersHolder = this.headersHolder;
        return i12 < headersHolder.Length ? headersHolder.Headers[i12] : "";
    }

    public int getHeaderCount() {
        return this.headersHolder.Length;
    }

    public String[] getHeaders() throws IOException {
        checkClosed();
        HeadersHolder headersHolder = this.headersHolder;
        String[] strArr = headersHolder.Headers;
        if (strArr == null) {
            return null;
        }
        int i12 = headersHolder.Length;
        String[] strArr2 = new String[i12];
        System.arraycopy(strArr, 0, strArr2, 0, i12);
        return strArr2;
    }

    public int getIndex(String str) throws IOException {
        checkClosed();
        Object obj = this.headersHolder.IndexByName.get(str);
        if (obj != null) {
            return ((Integer) obj).intValue();
        }
        return -1;
    }

    public String getRawRecord() {
        return this.rawRecord;
    }

    public char getRecordDelimiter() {
        return this.userSettings.RecordDelimiter;
    }

    public boolean getSafetySwitch() {
        return this.userSettings.SafetySwitch;
    }

    public boolean getSkipEmptyRecords() {
        return this.userSettings.SkipEmptyRecords;
    }

    public char getTextQualifier() {
        return this.userSettings.TextQualifier;
    }

    public boolean getTrimWhitespace() {
        return this.userSettings.TrimWhitespace;
    }

    public boolean getUseComments() {
        return this.userSettings.UseComments;
    }

    public boolean getUseTextQualifier() {
        return this.userSettings.UseTextQualifier;
    }

    public String[] getValues() throws IOException {
        checkClosed();
        int i12 = this.columnsCount;
        String[] strArr = new String[i12];
        System.arraycopy(this.values, 0, strArr, 0, i12);
        return strArr;
    }

    public boolean isQualified(int i12) throws IOException {
        checkClosed();
        if (i12 >= this.columnsCount || i12 <= -1) {
            return false;
        }
        return this.isQualified[i12];
    }

    public boolean readHeaders() throws IOException {
        boolean record = readRecord();
        HeadersHolder headersHolder = this.headersHolder;
        int i12 = this.columnsCount;
        headersHolder.Length = i12;
        headersHolder.Headers = new String[i12];
        for (int i13 = 0; i13 < this.headersHolder.Length; i13++) {
            String str = get(i13);
            HeadersHolder headersHolder2 = this.headersHolder;
            headersHolder2.Headers[i13] = str;
            headersHolder2.IndexByName.put(str, Integer.valueOf(i13));
        }
        if (record) {
            this.currentRecord--;
        }
        this.columnsCount = 0;
        return record;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0175  */
    /* JADX WARN: Code duplicated, block: B:103:0x0179  */
    /* JADX WARN: Code duplicated, block: B:105:0x017d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0181  */
    /* JADX WARN: Code duplicated, block: B:109:0x0185  */
    /* JADX WARN: Code duplicated, block: B:111:0x0189  */
    /* JADX WARN: Code duplicated, block: B:113:0x018d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0192  */
    /* JADX WARN: Code duplicated, block: B:117:0x0194  */
    /* JADX WARN: Code duplicated, block: B:118:0x0196  */
    /* JADX WARN: Code duplicated, block: B:119:0x0198  */
    /* JADX WARN: Code duplicated, block: B:205:0x02ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:219:0x0326  */
    /* JADX WARN: Code duplicated, block: B:221:0x032a  */
    /* JADX WARN: Code duplicated, block: B:223:0x032e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x0330  */
    /* JADX WARN: Code duplicated, block: B:226:0x0333  */
    /* JADX WARN: Code duplicated, block: B:230:0x0339  */
    /* JADX WARN: Code duplicated, block: B:232:0x0344  */
    /* JADX WARN: Code duplicated, block: B:233:0x0346  */
    /* JADX WARN: Code duplicated, block: B:235:0x0351 A[PHI: r7
      0x0351: PHI (r7v16 char) = (r7v15 char), (r7v21 char) binds: [B:237:0x035c, B:234:0x034f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:236:0x0353  */
    /* JADX WARN: Code duplicated, block: B:239:0x035f  */
    /* JADX WARN: Code duplicated, block: B:241:0x036c  */
    /* JADX WARN: Code duplicated, block: B:243:0x036f  */
    /* JADX WARN: Code duplicated, block: B:244:0x0373  */
    /* JADX WARN: Code duplicated, block: B:245:0x037b  */
    /* JADX WARN: Code duplicated, block: B:247:0x0381 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:300:0x0431  */
    /* JADX WARN: Code duplicated, block: B:301:0x0434  */
    /* JADX WARN: Code duplicated, block: B:313:0x0474  */
    /* JADX WARN: Code duplicated, block: B:314:0x0478  */
    /* JADX WARN: Code duplicated, block: B:316:0x047c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:318:0x0480 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:324:0x0492  */
    /* JADX WARN: Code duplicated, block: B:326:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:340:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae A[PHI: r12
      0x00ae: PHI (r12v13 char) = (r12v12 char), (r12v18 char), (r12v22 char), (r12v26 char) binds: [B:48:0x00cf, B:45:0x00c3, B:42:0x00b8, B:39:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19, types: [int] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    public boolean readRecord() throws IOException {
        UserSettings userSettings;
        boolean z12;
        boolean z13;
        int i12;
        char c12;
        char c13;
        char cHexToDec;
        checkClosed();
        boolean z14 = false;
        this.columnsCount = 0;
        this.rawBuffer.Position = 0;
        DataBuffer dataBuffer = this.dataBuffer;
        dataBuffer.LineStart = dataBuffer.Position;
        this.hasReadNextLine = false;
        boolean z15 = true;
        if (this.hasMoreData) {
            while (true) {
                DataBuffer dataBuffer2 = this.dataBuffer;
                int i13 = dataBuffer2.Position;
                if (i13 == dataBuffer2.Count) {
                    checkDataLength();
                } else {
                    this.startedWithQualifier = z14;
                    char c14 = dataBuffer2.Buffer[i13];
                    UserSettings userSettings2 = this.userSettings;
                    int i14 = 4;
                    int i15 = 3;
                    if (userSettings2.UseTextQualifier && c14 == (c13 = userSettings2.TextQualifier)) {
                        this.lastLetter = c14;
                        this.startedColumn = z15;
                        dataBuffer2.ColumnStart = i13 + 1;
                        this.startedWithQualifier = z15;
                        if (userSettings2.EscapeMode == 2) {
                            c13 = '\\';
                        }
                        dataBuffer2.Position = i13 + 1;
                        int i16 = 1;
                        boolean z16 = false;
                        boolean z17 = false;
                        int i17 = 0;
                        boolean z18 = false;
                        char c15 = 0;
                        boolean z19 = false;
                        while (true) {
                            DataBuffer dataBuffer3 = this.dataBuffer;
                            int i18 = dataBuffer3.Position;
                            if (i18 == dataBuffer3.Count) {
                                checkDataLength();
                            } else {
                                char c16 = dataBuffer3.Buffer[i18];
                                if (z16) {
                                    dataBuffer3.ColumnStart = i18 + 1;
                                    UserSettings userSettings3 = this.userSettings;
                                    if (c16 == userSettings3.Delimiter) {
                                        endColumn();
                                    } else {
                                        boolean z22 = this.useCustomRecordDelimiter;
                                        if ((!z22 && (c16 == '\r' || c16 == '\n')) || (z22 && c16 == userSettings3.RecordDelimiter)) {
                                            endColumn();
                                            endRecord();
                                        }
                                    }
                                } else if (z17) {
                                    i17++;
                                    if (i16 == z15) {
                                        cHexToDec = (char) (((char) (c15 * 16)) + hexToDec(c16));
                                        if (i17 == i14) {
                                            z17 = false;
                                        }
                                    } else if (i16 == 2) {
                                        cHexToDec = (char) (((char) (c15 * '\b')) + ((char) (c16 - '0')));
                                        if (i17 == i15) {
                                            z17 = false;
                                        }
                                    } else if (i16 == i15) {
                                        cHexToDec = (char) (((char) (c15 * '\n')) + ((char) (c16 - '0')));
                                        if (i17 == i15) {
                                            z17 = false;
                                        }
                                    } else if (i16 != i14) {
                                        cHexToDec = c15;
                                    } else {
                                        cHexToDec = (char) (((char) (c15 * 16)) + hexToDec(c16));
                                        if (i17 == 2) {
                                            z17 = false;
                                        }
                                    }
                                    if (z17) {
                                        DataBuffer dataBuffer4 = this.dataBuffer;
                                        dataBuffer4.ColumnStart = dataBuffer4.Position + (z15 ? 1 : 0);
                                    } else {
                                        appendLetter(cHexToDec);
                                    }
                                    c15 = cHexToDec;
                                } else {
                                    UserSettings userSettings4 = this.userSettings;
                                    if (c16 == userSettings4.TextQualifier) {
                                        if (z18) {
                                            z18 = false;
                                            z19 = false;
                                        } else {
                                            updateCurrentValue();
                                            if (this.userSettings.EscapeMode == z15) {
                                                z18 = true;
                                            }
                                            z19 = true;
                                        }
                                    } else if (userSettings4.EscapeMode == 2 && z18) {
                                        char c17 = Logger.LEVEL_D;
                                        if (c16 == 'D') {
                                            if (c16 == c17) {
                                                i16 = 3;
                                            } else if (c16 == 'O') {
                                                i16 = 2;
                                            } else if (c16 == 'U') {
                                                i16 = 1;
                                            } else if (c16 == 'X') {
                                                i16 = 4;
                                            } else if (c16 != 'd') {
                                                i16 = 3;
                                            } else if (c16 != 'o') {
                                                i16 = 2;
                                            } else if (c16 != 'u') {
                                                i16 = 1;
                                            } else if (c16 == 'x') {
                                                i16 = 4;
                                            }
                                            dataBuffer3.ColumnStart = i18 + 1;
                                            z17 = true;
                                            i17 = 0;
                                            c15 = 0;
                                        } else {
                                            if (c16 != 'O' && c16 != 'U' && c16 != 'X') {
                                                if (c16 == 'r') {
                                                    appendLetter('\r');
                                                } else if (c16 != 'x') {
                                                    if (c16 == 'a') {
                                                        appendLetter((char) 7);
                                                    } else if (c16 == 'b') {
                                                        appendLetter('\b');
                                                    } else if (c16 == 'n') {
                                                        appendLetter('\n');
                                                    } else if (c16 != 'o') {
                                                        switch (c16) {
                                                            case '0':
                                                            case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
                                                            case '2':
                                                            case '3':
                                                            case '4':
                                                            case '5':
                                                            case '6':
                                                            case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
                                                                dataBuffer3.ColumnStart = i18 + 1;
                                                                c15 = (char) (c16 - '0');
                                                                i16 = 2;
                                                                z17 = true;
                                                                i17 = 1;
                                                                break;
                                                            default:
                                                                switch (c16) {
                                                                    case 'd':
                                                                        break;
                                                                    case 'e':
                                                                        appendLetter(Letters.ESCAPE);
                                                                        break;
                                                                    case 'f':
                                                                        appendLetter(Letters.FORM_FEED);
                                                                        break;
                                                                    default:
                                                                        switch (c16) {
                                                                            case 't':
                                                                                appendLetter('\t');
                                                                                break;
                                                                            case 'v':
                                                                                appendLetter(Letters.VERTICAL_TAB);
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                }
                                            }
                                            c17 = Logger.LEVEL_D;
                                            if (c16 == c17) {
                                                i16 = 3;
                                            } else if (c16 == 'O') {
                                                i16 = 2;
                                            } else if (c16 == 'U') {
                                                i16 = 1;
                                            } else if (c16 == 'X') {
                                                i16 = 4;
                                            } else if (c16 != 'd') {
                                                i16 = 3;
                                            } else if (c16 != 'o') {
                                                i16 = 2;
                                            } else if (c16 != 'u') {
                                                i16 = 1;
                                            } else if (c16 == 'x') {
                                                i16 = 4;
                                            }
                                            dataBuffer3.ColumnStart = i18 + 1;
                                            z17 = true;
                                            i17 = 0;
                                            c15 = 0;
                                        }
                                        z18 = false;
                                    } else if (c16 == c13) {
                                        updateCurrentValue();
                                        z18 = true;
                                    } else if (z19) {
                                        if (c16 == userSettings4.Delimiter) {
                                            endColumn();
                                        } else {
                                            boolean z23 = this.useCustomRecordDelimiter;
                                            if ((z23 || !(c16 == '\r' || c16 == '\n')) && !(z23 && c16 == userSettings4.RecordDelimiter)) {
                                                dataBuffer3.ColumnStart = i18 + 1;
                                                z16 = true;
                                            } else {
                                                endColumn();
                                                endRecord();
                                            }
                                        }
                                        z19 = false;
                                    }
                                }
                                this.lastLetter = c16;
                                if (this.startedColumn) {
                                    DataBuffer dataBuffer5 = this.dataBuffer;
                                    int i19 = dataBuffer5.Position + (z15 ? 1 : 0);
                                    dataBuffer5.Position = i19;
                                    if (this.userSettings.SafetySwitch && (i19 - dataBuffer5.ColumnStart) + this.columnBuffer.Position > 100000) {
                                        close();
                                        throw new IOException("Maximum column length of 100,000 exceeded in column " + NumberFormat.getIntegerInstance().format(this.columnsCount) + " in record " + NumberFormat.getIntegerInstance().format(this.currentRecord) + ". Set the SafetySwitch property to false if you're expecting column lengths greater than 100,000 characters to avoid this error.");
                                    }
                                }
                            }
                            if (this.hasMoreData && this.startedColumn) {
                                i14 = 4;
                                i15 = 3;
                            }
                        }
                    } else if (c14 == userSettings2.Delimiter) {
                        this.lastLetter = c14;
                        endColumn();
                    } else {
                        boolean z24 = this.useCustomRecordDelimiter;
                        if (z24 && c14 == userSettings2.RecordDelimiter) {
                            if (this.startedColumn || this.columnsCount > 0 || !userSettings2.SkipEmptyRecords) {
                                endColumn();
                                endRecord();
                            } else {
                                dataBuffer2.LineStart = i13 + 1;
                            }
                            this.lastLetter = c14;
                        } else if (!z24 && (c14 == '\r' || c14 == '\n')) {
                            if (this.startedColumn || this.columnsCount > 0 || (!userSettings2.SkipEmptyRecords && (c14 == '\r' || this.lastLetter != '\r'))) {
                                endColumn();
                                endRecord();
                            } else {
                                dataBuffer2.LineStart = i13 + 1;
                            }
                            this.lastLetter = c14;
                        } else if (userSettings2.UseComments && this.columnsCount == 0 && c14 == userSettings2.Comment) {
                            this.lastLetter = c14;
                            skipLine();
                        } else {
                            if (userSettings2.TrimWhitespace && (c14 == ' ' || c14 == '\t')) {
                                this.startedColumn = z15;
                                dataBuffer2.ColumnStart = i13 + 1;
                            } else {
                                this.startedColumn = z15;
                                dataBuffer2.ColumnStart = i13;
                                boolean z25 = true;
                                boolean z26 = false;
                                boolean z27 = false;
                                int i22 = 0;
                                char cHexToDec2 = 0;
                                char c18 = 1;
                                ?? r6 = z15;
                                while (true) {
                                    if (z25) {
                                        if (!z25) {
                                            DataBuffer dataBuffer6 = this.dataBuffer;
                                            c14 = dataBuffer6.Buffer[dataBuffer6.Position];
                                        }
                                        userSettings = this.userSettings;
                                        if (!userSettings.UseTextQualifier) {
                                            if (z27) {
                                                i22++;
                                                if (c18 == r6) {
                                                    cHexToDec2 = (char) (((char) (cHexToDec2 * 16)) + hexToDec(c14));
                                                    if (i22 == 4) {
                                                        z27 = false;
                                                    }
                                                } else if (c18 == 2) {
                                                    cHexToDec2 = (char) (((char) (cHexToDec2 * '\b')) + ((char) (c14 - '0')));
                                                    if (i22 == 3) {
                                                        z27 = false;
                                                    }
                                                } else if (c18 == 3) {
                                                    cHexToDec2 = (char) (((char) (cHexToDec2 * '\n')) + ((char) (c14 - '0')));
                                                    if (i22 == 3) {
                                                        z27 = false;
                                                    }
                                                } else if (c18 == 4) {
                                                    cHexToDec2 = (char) (((char) (cHexToDec2 * 16)) + hexToDec(c14));
                                                    if (i22 == 2) {
                                                        z27 = false;
                                                    }
                                                }
                                                if (z27) {
                                                    DataBuffer dataBuffer7 = this.dataBuffer;
                                                    dataBuffer7.ColumnStart = dataBuffer7.Position + r6;
                                                } else {
                                                    appendLetter(cHexToDec2);
                                                }
                                            } else {
                                                if (userSettings.EscapeMode != 2) {
                                                }
                                                if (c14 == userSettings.Delimiter) {
                                                    endColumn();
                                                } else {
                                                    z12 = this.useCustomRecordDelimiter;
                                                    if (z12) {
                                                        endColumn();
                                                        endRecord();
                                                    } else {
                                                        endColumn();
                                                        endRecord();
                                                    }
                                                }
                                            }
                                            this.lastLetter = c14;
                                            if (this.startedColumn) {
                                                DataBuffer dataBuffer8 = this.dataBuffer;
                                                int i23 = dataBuffer8.Position + 1;
                                                dataBuffer8.Position = i23;
                                                if (this.userSettings.SafetySwitch) {
                                                    close();
                                                    throw new IOException("Maximum column length of 100,000 exceeded in column " + NumberFormat.getIntegerInstance().format(this.columnsCount) + " in record " + NumberFormat.getIntegerInstance().format(this.currentRecord) + ". Set the SafetySwitch property to false if you're expecting column lengths greater than 100,000 characters to avoid this error.");
                                                }
                                            }
                                            z25 = false;
                                        } else {
                                            if (z27) {
                                                i22++;
                                                if (c18 == r6) {
                                                    cHexToDec2 = (char) (((char) (cHexToDec2 * 16)) + hexToDec(c14));
                                                    if (i22 == 4) {
                                                        z27 = false;
                                                    }
                                                } else if (c18 == 2) {
                                                    cHexToDec2 = (char) (((char) (cHexToDec2 * '\b')) + ((char) (c14 - '0')));
                                                    if (i22 == 3) {
                                                        z27 = false;
                                                    }
                                                } else if (c18 == 3) {
                                                    cHexToDec2 = (char) (((char) (cHexToDec2 * '\n')) + ((char) (c14 - '0')));
                                                    if (i22 == 3) {
                                                        z27 = false;
                                                    }
                                                } else if (c18 == 4) {
                                                    cHexToDec2 = (char) (((char) (cHexToDec2 * 16)) + hexToDec(c14));
                                                    if (i22 == 2) {
                                                        z27 = false;
                                                    }
                                                }
                                                if (z27) {
                                                    appendLetter(cHexToDec2);
                                                } else {
                                                    DataBuffer dataBuffer9 = this.dataBuffer;
                                                    dataBuffer9.ColumnStart = dataBuffer9.Position + r6;
                                                }
                                            } else {
                                                if (userSettings.EscapeMode != 2) {
                                                }
                                                if (c14 == userSettings.Delimiter) {
                                                    endColumn();
                                                } else {
                                                    z12 = this.useCustomRecordDelimiter;
                                                    if (z12) {
                                                        endColumn();
                                                        endRecord();
                                                    } else {
                                                        endColumn();
                                                        endRecord();
                                                    }
                                                }
                                            }
                                            this.lastLetter = c14;
                                            if (this.startedColumn) {
                                                DataBuffer dataBuffer10 = this.dataBuffer;
                                                int i24 = dataBuffer10.Position + 1;
                                                dataBuffer10.Position = i24;
                                                if (this.userSettings.SafetySwitch) {
                                                    close();
                                                    throw new IOException("Maximum column length of 100,000 exceeded in column " + NumberFormat.getIntegerInstance().format(this.columnsCount) + " in record " + NumberFormat.getIntegerInstance().format(this.currentRecord) + ". Set the SafetySwitch property to false if you're expecting column lengths greater than 100,000 characters to avoid this error.");
                                                }
                                            }
                                            z25 = false;
                                        }
                                        this.lastLetter = c14;
                                        if (this.startedColumn) {
                                            DataBuffer dataBuffer11 = this.dataBuffer;
                                            int i25 = dataBuffer11.Position + 1;
                                            dataBuffer11.Position = i25;
                                            if (this.userSettings.SafetySwitch) {
                                                close();
                                                throw new IOException("Maximum column length of 100,000 exceeded in column " + NumberFormat.getIntegerInstance().format(this.columnsCount) + " in record " + NumberFormat.getIntegerInstance().format(this.currentRecord) + ". Set the SafetySwitch property to false if you're expecting column lengths greater than 100,000 characters to avoid this error.");
                                            }
                                        }
                                        z25 = false;
                                    } else {
                                        DataBuffer dataBuffer12 = this.dataBuffer;
                                        if (dataBuffer12.Position == dataBuffer12.Count) {
                                            checkDataLength();
                                        } else {
                                            if (!z25) {
                                                DataBuffer dataBuffer13 = this.dataBuffer;
                                                c14 = dataBuffer13.Buffer[dataBuffer13.Position];
                                            }
                                            userSettings = this.userSettings;
                                            if (!userSettings.UseTextQualifier && userSettings.EscapeMode == 2) {
                                                if (c14 == '\\') {
                                                    if (z26) {
                                                        z26 = false;
                                                    } else {
                                                        updateCurrentValue();
                                                        z26 = true;
                                                    }
                                                }
                                                this.lastLetter = c14;
                                                if (this.startedColumn) {
                                                    DataBuffer dataBuffer14 = this.dataBuffer;
                                                    int i26 = dataBuffer14.Position + 1;
                                                    dataBuffer14.Position = i26;
                                                    if (this.userSettings.SafetySwitch && (i26 - dataBuffer14.ColumnStart) + this.columnBuffer.Position > 100000) {
                                                        close();
                                                        throw new IOException("Maximum column length of 100,000 exceeded in column " + NumberFormat.getIntegerInstance().format(this.columnsCount) + " in record " + NumberFormat.getIntegerInstance().format(this.currentRecord) + ". Set the SafetySwitch property to false if you're expecting column lengths greater than 100,000 characters to avoid this error.");
                                                    }
                                                }
                                                z25 = false;
                                            }
                                            if (z27) {
                                                i22++;
                                                if (c18 == r6) {
                                                    cHexToDec2 = (char) (((char) (cHexToDec2 * 16)) + hexToDec(c14));
                                                    if (i22 == 4) {
                                                        z27 = false;
                                                    }
                                                } else if (c18 == 2) {
                                                    cHexToDec2 = (char) (((char) (cHexToDec2 * '\b')) + ((char) (c14 - '0')));
                                                    if (i22 == 3) {
                                                        z27 = false;
                                                    }
                                                } else if (c18 == 3) {
                                                    cHexToDec2 = (char) (((char) (cHexToDec2 * '\n')) + ((char) (c14 - '0')));
                                                    if (i22 == 3) {
                                                        z27 = false;
                                                    }
                                                } else if (c18 == 4) {
                                                    cHexToDec2 = (char) (((char) (cHexToDec2 * 16)) + hexToDec(c14));
                                                    if (i22 == 2) {
                                                        z27 = false;
                                                    }
                                                }
                                                if (z27) {
                                                    appendLetter(cHexToDec2);
                                                } else {
                                                    DataBuffer dataBuffer15 = this.dataBuffer;
                                                    dataBuffer15.ColumnStart = dataBuffer15.Position + r6;
                                                }
                                            } else if (userSettings.EscapeMode != 2 && z26) {
                                                if (c14 != 'D' && c14 != 'O' && c14 != 'U' && c14 != 'X') {
                                                    if (c14 == 'r') {
                                                        appendLetter('\r');
                                                    } else if (c14 != 'x') {
                                                        if (c14 == 'a') {
                                                            appendLetter((char) 7);
                                                        } else if (c14 == 'b') {
                                                            appendLetter('\b');
                                                        } else if (c14 != 'n') {
                                                            if (c14 != 'o') {
                                                                switch (c14) {
                                                                    case '0':
                                                                    case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
                                                                    case '2':
                                                                    case '3':
                                                                    case '4':
                                                                    case '5':
                                                                    case '6':
                                                                    case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
                                                                        DataBuffer dataBuffer16 = this.dataBuffer;
                                                                        dataBuffer16.ColumnStart = dataBuffer16.Position + r6;
                                                                        c12 = (char) (c14 - '0');
                                                                        z13 = true;
                                                                        i12 = 1;
                                                                        c18 = 2;
                                                                        break;
                                                                    default:
                                                                        switch (c14) {
                                                                            case 'd':
                                                                                break;
                                                                            case 'e':
                                                                                appendLetter(Letters.ESCAPE);
                                                                                break;
                                                                            case 'f':
                                                                                appendLetter(Letters.FORM_FEED);
                                                                                break;
                                                                            default:
                                                                                switch (c14) {
                                                                                    case 't':
                                                                                        appendLetter('\t');
                                                                                        break;
                                                                                    case 'v':
                                                                                        appendLetter(Letters.VERTICAL_TAB);
                                                                                        break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                            z27 = z13;
                                                            i22 = i12;
                                                            cHexToDec2 = c12;
                                                            z26 = false;
                                                        } else {
                                                            appendLetter('\n');
                                                        }
                                                    }
                                                    z13 = z27;
                                                    i12 = i22;
                                                    c12 = cHexToDec2;
                                                    z27 = z13;
                                                    i22 = i12;
                                                    cHexToDec2 = c12;
                                                    z26 = false;
                                                }
                                                if (c14 != 'D') {
                                                    if (c14 == 'O') {
                                                        c18 = 2;
                                                    } else if (c14 == 'U') {
                                                        c18 = 1;
                                                    } else {
                                                        if (c14 != 'X') {
                                                            if (c14 != 'd') {
                                                                if (c14 == 'o') {
                                                                    c18 = 2;
                                                                } else if (c14 == 'u') {
                                                                    c18 = 1;
                                                                } else if (c14 == 'x') {
                                                                }
                                                            }
                                                        }
                                                        c18 = 4;
                                                    }
                                                    DataBuffer dataBuffer17 = this.dataBuffer;
                                                    dataBuffer17.ColumnStart = dataBuffer17.Position + r6;
                                                    z13 = true;
                                                    i12 = 0;
                                                    c12 = 0;
                                                    z27 = z13;
                                                    i22 = i12;
                                                    cHexToDec2 = c12;
                                                    z26 = false;
                                                }
                                                c18 = 3;
                                                DataBuffer dataBuffer18 = this.dataBuffer;
                                                dataBuffer18.ColumnStart = dataBuffer18.Position + r6;
                                                z13 = true;
                                                i12 = 0;
                                                c12 = 0;
                                                z27 = z13;
                                                i22 = i12;
                                                cHexToDec2 = c12;
                                                z26 = false;
                                            } else if (c14 == userSettings.Delimiter) {
                                                endColumn();
                                            } else {
                                                z12 = this.useCustomRecordDelimiter;
                                                if ((z12 && (c14 == '\r' || c14 == '\n')) || (z12 && c14 == userSettings.RecordDelimiter)) {
                                                    endColumn();
                                                    endRecord();
                                                }
                                            }
                                            this.lastLetter = c14;
                                            if (this.startedColumn) {
                                                DataBuffer dataBuffer19 = this.dataBuffer;
                                                int i27 = dataBuffer19.Position + 1;
                                                dataBuffer19.Position = i27;
                                                if (this.userSettings.SafetySwitch) {
                                                    close();
                                                    throw new IOException("Maximum column length of 100,000 exceeded in column " + NumberFormat.getIntegerInstance().format(this.columnsCount) + " in record " + NumberFormat.getIntegerInstance().format(this.currentRecord) + ". Set the SafetySwitch property to false if you're expecting column lengths greater than 100,000 characters to avoid this error.");
                                                }
                                            }
                                            z25 = false;
                                        }
                                    }
                                    if (this.hasMoreData && this.startedColumn) {
                                        r6 = 1;
                                    }
                                }
                            }
                            if (this.hasMoreData) {
                                this.dataBuffer.Position++;
                            }
                        }
                    }
                    if (this.hasMoreData) {
                        this.dataBuffer.Position++;
                    }
                }
                if (this.hasMoreData && !this.hasReadNextLine) {
                    z14 = false;
                    z15 = true;
                }
            }
            if (this.startedColumn || this.lastLetter == this.userSettings.Delimiter) {
                endColumn();
                endRecord();
            }
        }
        if (!this.userSettings.CaptureRawRecord) {
            this.rawRecord = "";
        } else if (this.hasMoreData) {
            RawRecordBuffer rawRecordBuffer = this.rawBuffer;
            int i28 = rawRecordBuffer.Position;
            if (i28 == 0) {
                DataBuffer dataBuffer20 = this.dataBuffer;
                char[] cArr = dataBuffer20.Buffer;
                int i29 = dataBuffer20.LineStart;
                this.rawRecord = new String(cArr, i29, (dataBuffer20.Position - i29) - 1);
            } else {
                String str = new String(rawRecordBuffer.Buffer, 0, i28);
                DataBuffer dataBuffer21 = this.dataBuffer;
                char[] cArr2 = dataBuffer21.Buffer;
                int i32 = dataBuffer21.LineStart;
                this.rawRecord = str.concat(new String(cArr2, i32, (dataBuffer21.Position - i32) - 1));
            }
        } else {
            RawRecordBuffer rawRecordBuffer2 = this.rawBuffer;
            this.rawRecord = new String(rawRecordBuffer2.Buffer, 0, rawRecordBuffer2.Position);
        }
        return this.hasReadNextLine;
    }

    public void setCaptureRawRecord(boolean z12) {
        this.userSettings.CaptureRawRecord = z12;
    }

    public void setComment(char c12) {
        this.userSettings.Comment = c12;
    }

    public void setDelimiter(char c12) {
        this.userSettings.Delimiter = c12;
    }

    public void setEscapeMode(int i12) throws IllegalArgumentException {
        if (i12 != 1 && i12 != 2) {
            throw new IllegalArgumentException("Parameter escapeMode must be a valid value.");
        }
        this.userSettings.EscapeMode = i12;
    }

    public void setHeaders(String[] strArr) {
        HeadersHolder headersHolder = this.headersHolder;
        headersHolder.Headers = strArr;
        headersHolder.IndexByName.clear();
        int i12 = 0;
        if (strArr != null) {
            this.headersHolder.Length = strArr.length;
        } else {
            this.headersHolder.Length = 0;
        }
        while (true) {
            HeadersHolder headersHolder2 = this.headersHolder;
            if (i12 >= headersHolder2.Length) {
                return;
            }
            headersHolder2.IndexByName.put(strArr[i12], Integer.valueOf(i12));
            i12++;
        }
    }

    public void setRecordDelimiter(char c12) {
        this.useCustomRecordDelimiter = true;
        this.userSettings.RecordDelimiter = c12;
    }

    public void setSafetySwitch(boolean z12) {
        this.userSettings.SafetySwitch = z12;
    }

    public void setSkipEmptyRecords(boolean z12) {
        this.userSettings.SkipEmptyRecords = z12;
    }

    public void setTextQualifier(char c12) {
        this.userSettings.TextQualifier = c12;
    }

    public void setTrimWhitespace(boolean z12) {
        this.userSettings.TrimWhitespace = z12;
    }

    public void setUseComments(boolean z12) {
        this.userSettings.UseComments = z12;
    }

    public void setUseTextQualifier(boolean z12) {
        this.userSettings.UseTextQualifier = z12;
    }

    public boolean skipLine() throws IOException {
        boolean z12;
        checkClosed();
        this.columnsCount = 0;
        if (this.hasMoreData) {
            boolean z13 = false;
            z12 = false;
            do {
                DataBuffer dataBuffer = this.dataBuffer;
                int i12 = dataBuffer.Position;
                if (i12 == dataBuffer.Count) {
                    checkDataLength();
                } else {
                    char c12 = dataBuffer.Buffer[i12];
                    if (c12 == '\r' || c12 == '\n') {
                        z13 = true;
                    }
                    this.lastLetter = c12;
                    if (!z13) {
                        dataBuffer.Position = i12 + 1;
                    }
                    z12 = true;
                }
                if (!this.hasMoreData) {
                    break;
                }
            } while (!z13);
            this.columnBuffer.Position = 0;
            DataBuffer dataBuffer2 = this.dataBuffer;
            dataBuffer2.LineStart = dataBuffer2.Position + 1;
        } else {
            z12 = false;
        }
        this.rawBuffer.Position = 0;
        this.rawRecord = "";
        return z12;
    }

    public boolean skipRecord() throws IOException {
        checkClosed();
        if (!this.hasMoreData) {
            return false;
        }
        boolean record = readRecord();
        if (record) {
            this.currentRecord--;
        }
        return record;
    }

    private void close(boolean z12) {
        if (this.closed) {
            return;
        }
        if (z12) {
            this.charset = null;
            HeadersHolder headersHolder = this.headersHolder;
            headersHolder.Headers = null;
            headersHolder.IndexByName = null;
            this.dataBuffer.Buffer = null;
            this.columnBuffer.Buffer = null;
            this.rawBuffer.Buffer = null;
        }
        try {
            if (this.initialized) {
                this.inputStream.close();
            }
        } catch (Exception unused) {
        }
        this.inputStream = null;
        this.closed = true;
    }

    public String get(String str) throws IOException {
        checkClosed();
        return get(getIndex(str));
    }

    public CsvReader(String str, char c12) throws FileNotFoundException {
        this(str, c12, Charset.forName("ISO-8859-1"));
    }

    public CsvReader(String str) throws FileNotFoundException {
        this(str, ',');
    }

    public CsvReader(Reader reader, char c12) {
        this.inputStream = null;
        this.fileName = null;
        this.userSettings = new UserSettings();
        this.charset = null;
        this.useCustomRecordDelimiter = false;
        this.dataBuffer = new DataBuffer();
        this.columnBuffer = new ColumnBuffer();
        this.rawBuffer = new RawRecordBuffer();
        this.isQualified = null;
        this.rawRecord = "";
        this.headersHolder = new HeadersHolder();
        this.startedColumn = false;
        this.startedWithQualifier = false;
        this.hasMoreData = true;
        this.lastLetter = (char) 0;
        this.hasReadNextLine = false;
        this.columnsCount = 0;
        this.currentRecord = 0L;
        String[] strArr = new String[10];
        this.values = strArr;
        this.initialized = false;
        this.closed = false;
        if (reader != null) {
            this.inputStream = reader;
            this.userSettings.Delimiter = c12;
            this.initialized = true;
            this.isQualified = new boolean[strArr.length];
            return;
        }
        throw new IllegalArgumentException("Parameter inputStream can not be null.");
    }

    public CsvReader(Reader reader) {
        this(reader, ',');
    }

    public CsvReader(InputStream inputStream, char c12, Charset charset) {
        this(new InputStreamReader(inputStream, charset), c12);
    }

    public CsvReader(InputStream inputStream, Charset charset) {
        this(new InputStreamReader(inputStream, charset));
    }
}
