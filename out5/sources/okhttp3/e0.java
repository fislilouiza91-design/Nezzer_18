package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class e0 implements Closeable {
    public static final b b = new b();
    public a a;

    public static final class a extends Reader {
        public boolean a;
        public InputStreamReader b;
        public final gz1.j c;
        public final Charset d;

        public a(@NotNull gz1.j source, @NotNull Charset charset) {
            kotlin.jvm.internal.i.f(source, "source");
            kotlin.jvm.internal.i.f(charset, "charset");
            this.c = source;
            this.d = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.a = true;
            InputStreamReader inputStreamReader = this.b;
            if (inputStreamReader != null) {
                inputStreamReader.close();
            } else {
                this.c.close();
            }
        }

        @Override // java.io.Reader
        public final int read(@NotNull char[] cbuf, int i, int i2) throws IOException {
            kotlin.jvm.internal.i.f(cbuf, "cbuf");
            if (this.a) {
                throw new IOException("Stream closed");
            }
            InputStreamReader inputStreamReader = this.b;
            if (inputStreamReader == null) {
                gz1.j jVar = this.c;
                inputStreamReader = new InputStreamReader(jVar.i0(), wy1.d.q(jVar, this.d));
                this.b = inputStreamReader;
            }
            return inputStreamReader.read(cbuf, i, i2);
        }
    }

    public static final class b {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
    @JvmStatic
    @NotNull
    public static final f0 k(@NotNull String string, @Nullable v vVar) {
        b.getClass();
        kotlin.jvm.internal.i.f(string, "content");
        Charset charset = kotlin.text.d.b;
        if (vVar != null) {
            Pattern pattern = v.d;
            Charset charsetA = vVar.a(null);
            if (charsetA == null) {
                v.f.getClass();
                vVar = v.a.b(vVar + "; charset=utf-8");
            } else {
                charset = charsetA;
            }
        }
        gz1.g gVar = new gz1.g();
        kotlin.jvm.internal.i.f(charset, "charset");
        int length = string.length();
        kotlin.jvm.internal.i.f(string, "string");
        if (length < 0) {
            throw new IllegalArgumentException(androidx.emoji2.text.flatbuffer.d.a(length, 0, "endIndex < beginIndex: ", " < ").toString());
        }
        if (length > string.length()) {
            StringBuilder sbA = androidx.core.app.q.a(length, "endIndex > string.length: ", " > ");
            sbA.append(string.length());
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        if (charset.equals(kotlin.text.d.b)) {
            gVar.v0(0, length, string);
        } else {
            String strSubstring = string.substring(0, length);
            kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
            gVar.p0(bytes, 0, bytes.length);
        }
        return new f0(gVar, vVar, gVar.b);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        wy1.d.c(n());
    }

    @NotNull
    public final byte[] f() throws IOException {
        long jH = h();
        if (jH > Integer.MAX_VALUE) {
            throw new IOException(androidx.credentials.e.b(jH, "Cannot buffer entire body for content length: "));
        }
        gz1.j jVarN = n();
        try {
            byte[] bArrO = jVarN.O();
            jVarN.close();
            int length = bArrO.length;
            if (jH == -1 || jH == length) {
                return bArrO;
            }
            throw new IOException("Content-Length (" + jH + ") and stream length (" + length + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.b.a(jVarN, th);
                throw th2;
            }
        }
    }

    public abstract long h();

    @Nullable
    public abstract v i();

    @NotNull
    public abstract gz1.j n();

    @NotNull
    public final String r() throws IOException {
        Charset charsetA;
        gz1.j jVarN = n();
        try {
            v vVarI = i();
            if (vVarI == null || (charsetA = vVarI.a(kotlin.text.d.b)) == null) {
                charsetA = kotlin.text.d.b;
            }
            String strZ = jVarN.Z(wy1.d.q(jVarN, charsetA));
            jVarN.close();
            return strZ;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.b.a(jVarN, th);
                throw th2;
            }
        }
    }
}
