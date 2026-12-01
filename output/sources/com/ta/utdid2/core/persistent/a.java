package com.ta.utdid2.core.persistent;

import aq0.a0;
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

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f48881h = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&quot;", null, null, null, "&amp;", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&lt;", null, "&gt;", null};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f48883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Writer f48884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OutputStream f48885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharsetEncoder f48886e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f48888g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f48882a = new char[8192];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ByteBuffer f48887f = ByteBuffer.allocate(8192);

    public final void a(char c12) throws IOException {
        int i12 = this.f48883b;
        if (i12 >= 8191) {
            flush();
            i12 = this.f48883b;
        }
        this.f48882a[i12] = c12;
        this.f48883b = i12 + 1;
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

    public final void b(int i12, int i13, String str) throws IOException {
        if (i13 > 8192) {
            int i14 = i13 + i12;
            while (i12 < i14) {
                int i15 = i12 + 8192;
                b(i12, i15 < i14 ? 8192 : i14 - i12, str);
                i12 = i15;
            }
            return;
        }
        int i16 = this.f48883b;
        if (i16 + i13 > 8192) {
            flush();
            i16 = this.f48883b;
        }
        str.getChars(i12, i12 + i13, this.f48882a, i16);
        this.f48883b = i16 + i13;
    }

    public final void c(char[] cArr, int i12, int i13) throws IOException {
        if (i13 > 8192) {
            int i14 = i13 + i12;
            while (i12 < i14) {
                int i15 = i12 + 8192;
                c(cArr, i12, i15 < i14 ? 8192 : i14 - i12);
                i12 = i15;
            }
            return;
        }
        int i16 = this.f48883b;
        if (i16 + i13 > 8192) {
            flush();
            i16 = this.f48883b;
        }
        System.arraycopy(cArr, i12, this.f48882a, i16, i13);
        this.f48883b = i16 + i13;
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
        char c12 = (char) 64;
        String[] strArr = f48881h;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            char cCharAt = str.charAt(i12);
            if (cCharAt < c12 && (str2 = strArr[cCharAt]) != null) {
                if (i13 < i12) {
                    b(i13, i12 - i13, str);
                }
                i13 = i12 + 1;
                b(0, str2.length(), str2);
            }
            i12++;
        }
        if (i13 < i12) {
            b(i13, i12 - i13, str);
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
        if (this.f48888g) {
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
        this.f48888g = false;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void entityRef(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void flush() throws IOException {
        int i12 = this.f48883b;
        if (i12 > 0) {
            OutputStream outputStream = this.f48885d;
            char[] cArr = this.f48882a;
            if (outputStream != null) {
                CharBuffer charBufferWrap = CharBuffer.wrap(cArr, 0, i12);
                CharsetEncoder charsetEncoder = this.f48886e;
                ByteBuffer byteBuffer = this.f48887f;
                CoderResult coderResultEncode = charsetEncoder.encode(charBufferWrap, byteBuffer, true);
                while (!coderResultEncode.isError()) {
                    if (coderResultEncode.isOverflow()) {
                        ByteBuffer byteBuffer2 = this.f48887f;
                        int iPosition = byteBuffer2.position();
                        if (iPosition > 0) {
                            byteBuffer2.flip();
                            this.f48885d.write(byteBuffer2.array(), 0, iPosition);
                            byteBuffer2.clear();
                        }
                        coderResultEncode = this.f48886e.encode(charBufferWrap, byteBuffer, true);
                    } else {
                        ByteBuffer byteBuffer3 = this.f48887f;
                        int iPosition2 = byteBuffer3.position();
                        if (iPosition2 > 0) {
                            byteBuffer3.flip();
                            this.f48885d.write(byteBuffer3.array(), 0, iPosition2);
                            byteBuffer3.clear();
                        }
                        this.f48885d.flush();
                    }
                }
                throw new IOException(coderResultEncode.toString());
            }
            this.f48884c.write(cArr, 0, i12);
            this.f48884c.flush();
            this.f48883b = 0;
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
    public final String getPrefix(String str, boolean z12) throws IllegalArgumentException {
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
    public final void setFeature(String str, boolean z12) throws IllegalStateException, IllegalArgumentException {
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
            this.f48886e = Charset.forName(str).newEncoder();
            this.f48885d = outputStream;
        } catch (IllegalCharsetNameException e12) {
            throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e12));
        } catch (UnsupportedCharsetException e13) {
            throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e13));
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
        if (this.f48888g) {
            b(0, 2, ">\n");
        }
        a('<');
        if (str != null) {
            b(0, str.length(), str);
            a(':');
        }
        b(0, str2.length(), str2);
        this.f48888g = true;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final XmlSerializer text(char[] cArr, int i12, int i13) throws IllegalStateException, IOException, IllegalArgumentException {
        String str;
        if (this.f48888g) {
            b(0, 1, ">");
            this.f48888g = false;
        }
        char c12 = (char) 64;
        String[] strArr = f48881h;
        int i14 = i13 + i12;
        int i15 = i12;
        while (i12 < i14) {
            char c13 = cArr[i12];
            if (c13 < c12 && (str = strArr[c13]) != null) {
                if (i15 < i12) {
                    c(cArr, i15, i12 - i15);
                }
                i15 = i12 + 1;
                b(0, str.length(), str);
            }
            i12++;
        }
        if (i15 < i12) {
            c(cArr, i15, i12 - i15);
        }
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final void setOutput(Writer writer) throws IllegalStateException, IOException, IllegalArgumentException {
        this.f48884c = writer;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public final XmlSerializer text(String str) throws IllegalStateException, IOException, IllegalArgumentException {
        if (this.f48888g) {
            b(0, 1, ">");
            this.f48888g = false;
        }
        d(str);
        return this;
    }
}
