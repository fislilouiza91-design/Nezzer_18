package com.ta.utdid2.core.persistent;

import aq0.a0;
import com.taobao.accs.data.Message;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements XmlSerializer {
    public static final String[] h = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&quot;", null, null, null, "&amp;", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&lt;", null, "&gt;", null};
    public int b;
    public Writer c;
    public OutputStream d;
    public CharsetEncoder e;
    public boolean g;
    public final char[] a = new char[Message.FLAG_REQ_BIT2];
    public final ByteBuffer f = ByteBuffer.allocate(Message.FLAG_REQ_BIT2);

    public final void a(char c) throws IOException {
        int i = this.b;
        if (i >= 8191) {
            flush();
            i = this.b;
        }
        this.a[i] = c;
        this.b = i + 1;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final XmlSerializer attribute(String str, String str2, String str3) throws IllegalStateException, IOException, IllegalArgumentException {
        a(' ');
        if (str != null) {
            b(0, str.length(), str);
            a(':');
        }
        b(0, str2.length(), str2);
        b(0, 2, "=\"");
        d(str3);
        a('\"');
        return this;
    }

    public final void b(int i, int i2, String str) throws IOException {
        if (i2 > 8192) {
            int i3 = i2 + i;
            while (i < i3) {
                int i4 = i + Message.FLAG_REQ_BIT2;
                b(i, i4 < i3 ? Message.FLAG_REQ_BIT2 : i3 - i, str);
                i = i4;
            }
            return;
        }
        int i5 = this.b;
        if (i5 + i2 > 8192) {
            flush();
            i5 = this.b;
        }
        str.getChars(i, i + i2, this.a, i5);
        this.b = i5 + i2;
    }

    public final void c(char[] cArr, int i, int i2) throws IOException {
        if (i2 > 8192) {
            int i3 = i2 + i;
            while (i < i3) {
                int i4 = i + Message.FLAG_REQ_BIT2;
                c(cArr, i, i4 < i3 ? Message.FLAG_REQ_BIT2 : i3 - i);
                i = i4;
            }
            return;
        }
        int i5 = this.b;
        if (i5 + i2 > 8192) {
            flush();
            i5 = this.b;
        }
        System.arraycopy(cArr, i, this.a, i5, i2);
        this.b = i5 + i2;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void cdsect(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void comment(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    public final void d(String str) throws IOException {
        String str2;
        int length = str.length();
        char c = (char) 64;
        String[] strArr = h;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt < c && (str2 = strArr[cCharAt]) != null) {
                if (i2 < i) {
                    b(i2, i - i2, str);
                }
                i2 = i + 1;
                b(0, str2.length(), str2);
            }
            i++;
        }
        if (i2 < i) {
            b(i2, i - i2, str);
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void docdecl(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void endDocument() throws IllegalStateException, IOException, IllegalArgumentException {
        flush();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final XmlSerializer endTag(String str, String str2) throws IllegalStateException, IOException, IllegalArgumentException {
        if (this.g) {
            b(0, 4, " />\n");
        } else {
            b(0, 2, "</");
            if (str != null) {
                b(0, str.length(), str);
                a(':');
            }
            b(0, str2.length(), str2);
            b(0, 2, ">\n");
        }
        this.g = false;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void entityRef(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void flush() throws IOException {
        int i = this.b;
        if (i > 0) {
            OutputStream outputStream = this.d;
            char[] cArr = this.a;
            if (outputStream != null) {
                CharBuffer charBufferWrap = CharBuffer.wrap(cArr, 0, i);
                CharsetEncoder charsetEncoder = this.e;
                ByteBuffer byteBuffer = this.f;
                CoderResult coderResultEncode = charsetEncoder.encode(charBufferWrap, byteBuffer, true);
                while (!coderResultEncode.isError()) {
                    if (coderResultEncode.isOverflow()) {
                        ByteBuffer byteBuffer2 = this.f;
                        int iPosition = byteBuffer2.position();
                        if (iPosition > 0) {
                            byteBuffer2.flip();
                            this.d.write(byteBuffer2.array(), 0, iPosition);
                            byteBuffer2.clear();
                        }
                        coderResultEncode = this.e.encode(charBufferWrap, byteBuffer, true);
                    } else {
                        ByteBuffer byteBuffer3 = this.f;
                        int iPosition2 = byteBuffer3.position();
                        if (iPosition2 > 0) {
                            byteBuffer3.flip();
                            this.d.write(byteBuffer3.array(), 0, iPosition2);
                            byteBuffer3.clear();
                        }
                        this.d.flush();
                    }
                }
                throw new IOException(coderResultEncode.toString());
            }
            this.c.write(cArr, 0, i);
            this.c.flush();
            this.b = 0;
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final int getDepth() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final boolean getFeature(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final String getName() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final String getNamespace() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final String getPrefix(String str, boolean z) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final Object getProperty(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void ignorableWhitespace(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void processingInstruction(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void setFeature(String str, boolean z) throws IllegalStateException, IllegalArgumentException {
        if (!str.equals("http://xmlpull.org/v1/doc/features.html#indent-output")) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void setOutput(OutputStream outputStream, String str) throws IllegalStateException, IOException, IllegalArgumentException {
        if (outputStream == null) {
            throw new IllegalArgumentException();
        }
        try {
            this.e = Charset.forName(str).newEncoder();
            this.d = outputStream;
        } catch (IllegalCharsetNameException e) {
            throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e));
        } catch (UnsupportedCharsetException e2) {
            throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e2));
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void setPrefix(String str, String str2) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void setProperty(String str, Object obj) throws IllegalStateException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void startDocument(String str, Boolean bool) throws IllegalStateException, IOException, IllegalArgumentException {
        String strB = a0.b(new StringBuilder("<?xml version='1.0' encoding='utf-8' standalone='"), bool.booleanValue() ? "yes" : "no", "' ?>\n");
        b(0, strB.length(), strB);
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final XmlSerializer startTag(String str, String str2) throws IllegalStateException, IOException, IllegalArgumentException {
        if (this.g) {
            b(0, 2, ">\n");
        }
        a('<');
        if (str != null) {
            b(0, str.length(), str);
            a(':');
        }
        b(0, str2.length(), str2);
        this.g = true;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final XmlSerializer text(char[] cArr, int i, int i2) throws IllegalStateException, IOException, IllegalArgumentException {
        String str;
        if (this.g) {
            b(0, 1, ">");
            this.g = false;
        }
        char c = (char) 64;
        String[] strArr = h;
        int i3 = i2 + i;
        int i4 = i;
        while (i < i3) {
            char c2 = cArr[i];
            if (c2 < c && (str = strArr[c2]) != null) {
                if (i4 < i) {
                    c(cArr, i4, i - i4);
                }
                i4 = i + 1;
                b(0, str.length(), str);
            }
            i++;
        }
        if (i4 < i) {
            c(cArr, i4, i - i4);
        }
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void setOutput(Writer writer) throws IllegalStateException, IOException, IllegalArgumentException {
        this.c = writer;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final XmlSerializer text(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        if (this.g) {
            b(0, 1, ">");
            this.g = false;
        }
        d(str);
        return this;
    }
}
