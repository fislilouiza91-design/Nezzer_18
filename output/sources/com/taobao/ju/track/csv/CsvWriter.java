package com.taobao.ju.track.csv;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CsvWriter {
    public static final int ESCAPE_MODE_BACKSLASH = 2;
    public static final int ESCAPE_MODE_DOUBLED = 1;
    private Charset charset;
    private boolean closed;
    private String fileName;
    private boolean firstColumn;
    private boolean initialized;
    private Writer outputStream;
    private String systemRecordDelimiter;
    private boolean useCustomRecordDelimiter;
    private UserSettings userSettings;

    public class Letters {
        public static final char BACKSLASH = '\\';
        public static final char COMMA = ',';
        public static final char CR = '\r';
        public static final char LF = '\n';
        public static final char NULL = 0;
        public static final char POUND = '#';
        public static final char QUOTE = '\"';
        public static final char SPACE = ' ';
        public static final char TAB = '\t';

        private Letters() {
        }
    }

    public class UserSettings {
        public char TextQualifier = '\"';
        public boolean UseTextQualifier = true;
        public char Delimiter = ',';
        public char RecordDelimiter = 0;
        public char Comment = '#';
        public int EscapeMode = 1;
        public boolean ForceQualifier = false;

        public UserSettings() {
        }
    }

    public CsvWriter(String str, char c12, Charset charset) {
        this.outputStream = null;
        this.fileName = null;
        this.firstColumn = true;
        this.useCustomRecordDelimiter = false;
        this.charset = null;
        this.userSettings = new UserSettings();
        this.initialized = false;
        this.closed = false;
        this.systemRecordDelimiter = System.getProperty("line.separator");
        if (str == null) {
            throw new IllegalArgumentException("Parameter fileName can not be null.");
        }
        if (charset == null) {
            throw new IllegalArgumentException("Parameter charset can not be null.");
        }
        this.fileName = str;
        this.userSettings.Delimiter = c12;
        this.charset = charset;
    }

    private void checkClosed() throws IOException {
        if (this.closed) {
            throw new IOException("This instance of the CsvWriter class has already been closed.");
        }
    }

    private void checkInit() throws IOException {
        if (this.initialized) {
            return;
        }
        if (this.fileName != null) {
            this.outputStream = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.fileName), this.charset));
        }
        this.initialized = true;
    }

    public static String replace(String str, String str2, String str3) {
        int length = str2.length();
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf <= -1) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i12 = 0;
        while (iIndexOf != -1) {
            stringBuffer.append(str.substring(i12, iIndexOf));
            stringBuffer.append(str3);
            i12 = iIndexOf + length;
            iIndexOf = str.indexOf(str2, i12);
        }
        stringBuffer.append(str.substring(i12));
        return stringBuffer.toString();
    }

    public void close() {
        if (this.closed) {
            return;
        }
        close(true);
        this.closed = true;
    }

    public void endRecord() throws IOException {
        checkClosed();
        checkInit();
        if (this.useCustomRecordDelimiter) {
            this.outputStream.write(this.userSettings.RecordDelimiter);
        } else {
            this.outputStream.write(this.systemRecordDelimiter);
        }
        this.firstColumn = true;
    }

    public void finalize() {
        close(false);
    }

    public void flush() throws IOException {
        this.outputStream.flush();
    }

    public char getComment() {
        return this.userSettings.Comment;
    }

    public char getDelimiter() {
        return this.userSettings.Delimiter;
    }

    public int getEscapeMode() {
        return this.userSettings.EscapeMode;
    }

    public boolean getForceQualifier() {
        return this.userSettings.ForceQualifier;
    }

    public char getRecordDelimiter() {
        return this.userSettings.RecordDelimiter;
    }

    public char getTextQualifier() {
        return this.userSettings.TextQualifier;
    }

    public boolean getUseTextQualifier() {
        return this.userSettings.UseTextQualifier;
    }

    public void setComment(char c12) {
        this.userSettings.Comment = c12;
    }

    public void setDelimiter(char c12) {
        this.userSettings.Delimiter = c12;
    }

    public void setEscapeMode(int i12) {
        this.userSettings.EscapeMode = i12;
    }

    public void setForceQualifier(boolean z12) {
        this.userSettings.ForceQualifier = z12;
    }

    public void setRecordDelimiter(char c12) {
        this.useCustomRecordDelimiter = true;
        this.userSettings.RecordDelimiter = c12;
    }

    public void setTextQualifier(char c12) {
        this.userSettings.TextQualifier = c12;
    }

    public void setUseTextQualifier(boolean z12) {
        this.userSettings.UseTextQualifier = z12;
    }

    public void write(String str, boolean z12) throws IOException {
        char cCharAt;
        checkClosed();
        checkInit();
        if (str == null) {
            str = "";
        }
        if (!this.firstColumn) {
            this.outputStream.write(this.userSettings.Delimiter);
        }
        boolean z13 = this.userSettings.ForceQualifier;
        if (!z12 && str.length() > 0) {
            str = str.trim();
        }
        if (!z13) {
            UserSettings userSettings = this.userSettings;
            if (userSettings.UseTextQualifier && (str.indexOf(userSettings.TextQualifier) > -1 || str.indexOf(this.userSettings.Delimiter) > -1 || ((!this.useCustomRecordDelimiter && (str.indexOf(10) > -1 || str.indexOf(13) > -1)) || ((this.useCustomRecordDelimiter && str.indexOf(this.userSettings.RecordDelimiter) > -1) || ((this.firstColumn && str.length() > 0 && str.charAt(0) == this.userSettings.Comment) || (this.firstColumn && str.length() == 0)))))) {
                z13 = true;
            }
        }
        if (this.userSettings.UseTextQualifier && !z13 && str.length() > 0 && z12) {
            char cCharAt2 = str.charAt(0);
            if (cCharAt2 == ' ' || cCharAt2 == '\t') {
                z13 = true;
            }
            if (!z13 && str.length() > 1 && ((cCharAt = str.charAt(str.length() - 1)) == ' ' || cCharAt == '\t')) {
                z13 = true;
            }
        }
        if (z13) {
            this.outputStream.write(this.userSettings.TextQualifier);
            if (this.userSettings.EscapeMode == 2) {
                str = replace(replace(str, "\\", "\\\\"), "" + this.userSettings.TextQualifier, "\\" + this.userSettings.TextQualifier);
            } else {
                str = replace(str, "" + this.userSettings.TextQualifier, "" + this.userSettings.TextQualifier + this.userSettings.TextQualifier);
            }
        } else if (this.userSettings.EscapeMode == 2) {
            String strReplace = replace(replace(str, "\\", "\\\\"), "" + this.userSettings.Delimiter, "\\" + this.userSettings.Delimiter);
            if (this.useCustomRecordDelimiter) {
                str = replace(strReplace, "" + this.userSettings.RecordDelimiter, "\\" + this.userSettings.RecordDelimiter);
            } else {
                str = replace(replace(strReplace, "\r", "\\\r"), "\n", "\\\n");
            }
            if (this.firstColumn && str.length() > 0 && str.charAt(0) == this.userSettings.Comment) {
                if (str.length() > 1) {
                    str = "\\" + this.userSettings.Comment + str.substring(1);
                } else {
                    str = "\\" + this.userSettings.Comment;
                }
            }
        }
        this.outputStream.write(str);
        if (z13) {
            this.outputStream.write(this.userSettings.TextQualifier);
        }
        this.firstColumn = false;
    }

    public void writeComment(String str) throws IOException {
        checkClosed();
        checkInit();
        this.outputStream.write(this.userSettings.Comment);
        this.outputStream.write(str);
        if (this.useCustomRecordDelimiter) {
            this.outputStream.write(this.userSettings.RecordDelimiter);
        } else {
            this.outputStream.write(this.systemRecordDelimiter);
        }
        this.firstColumn = true;
    }

    public void writeRecord(String[] strArr, boolean z12) throws IOException {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        for (String str : strArr) {
            write(str, z12);
        }
        endRecord();
    }

    private void close(boolean z12) {
        if (this.closed) {
            return;
        }
        if (z12) {
            this.charset = null;
        }
        try {
            if (this.initialized) {
                this.outputStream.close();
            }
        } catch (Exception unused) {
        }
        this.outputStream = null;
        this.closed = true;
    }

    public void writeRecord(String[] strArr) throws IOException {
        writeRecord(strArr, false);
    }

    public CsvWriter(String str) {
        this(str, ',', Charset.forName("ISO-8859-1"));
    }

    public CsvWriter(Writer writer, char c12) {
        this.outputStream = null;
        this.fileName = null;
        this.firstColumn = true;
        this.useCustomRecordDelimiter = false;
        this.charset = null;
        this.userSettings = new UserSettings();
        this.initialized = false;
        this.closed = false;
        this.systemRecordDelimiter = System.getProperty("line.separator");
        if (writer != null) {
            this.outputStream = writer;
            this.userSettings.Delimiter = c12;
            this.initialized = true;
            return;
        }
        throw new IllegalArgumentException("Parameter outputStream can not be null.");
    }

    public CsvWriter(OutputStream outputStream, char c12, Charset charset) {
        this(new OutputStreamWriter(outputStream, charset), c12);
    }

    public void write(String str) throws IOException {
        write(str, false);
    }
}
