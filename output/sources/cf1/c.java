package cf1;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileInputStream f6718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Charset f6719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f6720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6722e;

    public class a extends ByteArrayOutputStream {
        public a(int i12) {
            super(i12);
        }

        @Override // java.io.ByteArrayOutputStream
        public final String toString() {
            int i12 = ((ByteArrayOutputStream) this).count;
            if (i12 > 0 && ((ByteArrayOutputStream) this).buf[i12 - 1] == 13) {
                i12--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i12, c.this.f6719b.name());
            } catch (UnsupportedEncodingException e12) {
                throw new AssertionError(e12);
            }
        }
    }

    public c(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(d.f6724a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f6718a = fileInputStream;
        this.f6719b = charset;
        this.f6720c = new byte[8192];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        synchronized (this.f6718a) {
            try {
                if (this.f6720c != null) {
                    this.f6720c = null;
                    this.f6718a.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    public final String f() throws IOException {
        int i12;
        synchronized (this.f6718a) {
            try {
                byte[] bArr = this.f6720c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f6721d >= this.f6722e) {
                    int i13 = this.f6718a.read(bArr, 0, bArr.length);
                    if (i13 == -1) {
                        throw new EOFException();
                    }
                    this.f6721d = 0;
                    this.f6722e = i13;
                }
                for (int i14 = this.f6721d; i14 != this.f6722e; i14++) {
                    byte[] bArr2 = this.f6720c;
                    if (bArr2[i14] == 10) {
                        int i15 = this.f6721d;
                        if (i14 != i15) {
                            i12 = i14 - 1;
                            if (bArr2[i12] != 13) {
                                i12 = i14;
                            }
                        } else {
                            i12 = i14;
                        }
                        String str = new String(bArr2, i15, i12 - i15, this.f6719b.name());
                        this.f6721d = i14 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f6722e - this.f6721d) + 80);
                while (true) {
                    byte[] bArr3 = this.f6720c;
                    int i16 = this.f6721d;
                    aVar.write(bArr3, i16, this.f6722e - i16);
                    this.f6722e = -1;
                    byte[] bArr4 = this.f6720c;
                    int i17 = this.f6718a.read(bArr4, 0, bArr4.length);
                    if (i17 == -1) {
                        throw new EOFException();
                    }
                    this.f6721d = 0;
                    this.f6722e = i17;
                    for (int i18 = 0; i18 != this.f6722e; i18++) {
                        byte[] bArr5 = this.f6720c;
                        if (bArr5[i18] == 10) {
                            int i19 = this.f6721d;
                            if (i18 != i19) {
                                aVar.write(bArr5, i19, i18 - i19);
                            }
                            this.f6721d = i18 + 1;
                            return aVar.toString();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
