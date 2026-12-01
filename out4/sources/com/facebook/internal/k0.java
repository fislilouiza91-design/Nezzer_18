package com.facebook.internal;

import android.net.Uri;
import com.facebook.LoggingBehavior;
import java.io.BufferedOutputStream;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k0 {

    @NotNull
    public static final String a;

    @NotNull
    public static final String b;

    @Nullable
    public static r c;

    static {
        new k0();
        String simpleName = kotlin.jvm.internal.l.a.getOrCreateKotlinClass(k0.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "UrlRedirectCache";
        }
        a = simpleName;
        b = kotlin.jvm.internal.i.l("_Redirect", simpleName);
    }

    @JvmStatic
    public static final void a(@Nullable Uri uri, @Nullable Uri uri2) {
        if (uri2 == null) {
            return;
        }
        BufferedOutputStream bufferedOutputStreamB = null;
        try {
            r rVarB = b();
            String string = uri.toString();
            kotlin.jvm.internal.i.e(string, "fromUri.toString()");
            bufferedOutputStreamB = rVarB.b(string, b);
            String string2 = uri2.toString();
            kotlin.jvm.internal.i.e(string2, "toUri.toString()");
            byte[] bytes = string2.getBytes(kotlin.text.d.b);
            kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
            bufferedOutputStreamB.write(bytes);
        } catch (IOException e) {
            d0.a aVar = d0.d;
            d0.a.c(LoggingBehavior.CACHE, a, kotlin.jvm.internal.i.l(e.getMessage(), "IOException when accessing cache: "));
        } finally {
            p0.d(bufferedOutputStreamB);
        }
    }

    @JvmStatic
    @NotNull
    public static final synchronized r b() throws IOException {
        r rVar;
        try {
            rVar = c;
            if (rVar == null) {
                rVar = new r(a, new r.d());
            }
            c = rVar;
        } catch (Throwable th) {
            throw th;
        }
        return rVar;
    }
}
