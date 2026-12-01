package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c0 {
    public static final a a = new a();

    public static final class a {
        @JvmStatic
        @JvmName(name = "create")
        @NotNull
        public static b0 a(@NotNull String toRequestBody, @Nullable v vVar) {
            kotlin.jvm.internal.i.f(toRequestBody, "$this$toRequestBody");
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
            byte[] bytes = toRequestBody.getBytes(charset);
            kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
            return b(bytes, vVar, bytes.length);
        }

        @JvmStatic
        @JvmName(name = "create")
        @NotNull
        @JvmOverloads
        public static b0 b(@NotNull byte[] toRequestBody, @Nullable v vVar, int i) {
            kotlin.jvm.internal.i.f(toRequestBody, "$this$toRequestBody");
            long length = toRequestBody.length;
            long j = 0;
            long j2 = i;
            byte[] bArr = wy1.d.a;
            if ((j | j2) < 0 || j > length || length - j < j2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            return new b0(toRequestBody, vVar, i);
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmStatic
    @NotNull
    public static final b0 c(@NotNull String content, @Nullable v vVar) {
        a.getClass();
        kotlin.jvm.internal.i.f(content, "content");
        return a.a(content, vVar);
    }

    public long a() throws IOException {
        return -1L;
    }

    @Nullable
    public abstract v b();

    public abstract void d(@NotNull gz1.i iVar) throws IOException;
}
