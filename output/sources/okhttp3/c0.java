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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f64421a = new a();

    public static final class a {
        @JvmStatic
        @JvmName(name = "create")
        @NotNull
        public static b0 a(@NotNull String toRequestBody, @Nullable v vVar) {
            kotlin.jvm.internal.i.f(toRequestBody, "$this$toRequestBody");
            Charset charset = kotlin.text.d.f59761b;
            if (vVar != null) {
                Pattern pattern = v.f64766d;
                Charset charsetA = vVar.a(null);
                if (charsetA == null) {
                    v.f64768f.getClass();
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
        public static b0 b(@NotNull byte[] toRequestBody, @Nullable v vVar, int i12) {
            kotlin.jvm.internal.i.f(toRequestBody, "$this$toRequestBody");
            long length = toRequestBody.length;
            long j12 = 0;
            long j13 = i12;
            byte[] bArr = wy1.d.f72604a;
            if ((j12 | j13) < 0 || j12 > length || length - j12 < j13) {
                throw new ArrayIndexOutOfBoundsException();
            }
            return new b0(toRequestBody, vVar, i12);
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmStatic
    @NotNull
    public static final b0 c(@NotNull String content, @Nullable v vVar) {
        f64421a.getClass();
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
