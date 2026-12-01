package com.facebook.internal;

import android.net.Uri;
import com.facebook.LoggingBehavior;
import com.taobao.accs.data.Message;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y {

    @NotNull
    public static final y a = new y();
    public static final String b = y.class.getSimpleName();
    public static r c;

    public static final class a extends BufferedInputStream {

        @NotNull
        public HttpURLConnection a;

        @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            super.close();
            p0 p0Var = p0.a;
            p0.k(this.a);
        }
    }

    @JvmStatic
    @NotNull
    public static final synchronized r a() throws IOException {
        r rVar;
        try {
            if (c == null) {
                String str = b;
                kotlin.jvm.internal.i.e(str, "TAG");
                c = new r(str, new r.d());
            }
            rVar = c;
            if (rVar == null) {
                kotlin.jvm.internal.i.o("imageCache");
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return rVar;
    }

    @JvmStatic
    @Nullable
    public static final BufferedInputStream b(@Nullable Uri uri) {
        a.getClass();
        if (d(uri)) {
            try {
                r rVarA = a();
                String string = uri.toString();
                kotlin.jvm.internal.i.e(string, "uri.toString()");
                AtomicLong atomicLong = r.g;
                return rVarA.a(string, null);
            } catch (IOException e) {
                d0.a aVar = d0.d;
                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                String str = b;
                kotlin.jvm.internal.i.e(str, "TAG");
                d0.a.c(loggingBehavior, str, e.toString());
            }
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final InputStream c(@NotNull HttpURLConnection httpURLConnection) throws IOException {
        if (httpURLConnection.getResponseCode() != 200) {
            return null;
        }
        Uri uri = Uri.parse(httpURLConnection.getURL().toString());
        InputStream inputStream = httpURLConnection.getInputStream();
        try {
            a.getClass();
            if (d(uri)) {
                r rVarA = a();
                String string = uri.toString();
                kotlin.jvm.internal.i.e(string, "uri.toString()");
                a aVar = new a(inputStream, Message.FLAG_REQ_BIT2);
                aVar.a = httpURLConnection;
                return new r.c(aVar, rVarA.b(string, null));
            }
        } catch (IOException unused) {
        }
        return inputStream;
    }

    public static boolean d(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            if (host.equals("fbcdn.net") || kotlin.text.t.l(host, ".fbcdn.net", false)) {
                return true;
            }
            if (kotlin.text.t.t(host, "fbcdn", false) && kotlin.text.t.l(host, ".akamaihd.net", false)) {
                return true;
            }
        }
        return false;
    }
}
