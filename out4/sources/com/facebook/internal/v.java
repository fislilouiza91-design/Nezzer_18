package com.facebook.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.result.widget.ProfilePictureView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v {

    @Nullable
    public static Handler b;

    @NotNull
    public static final v a = new v();

    @NotNull
    public static final u0 c = new u0(8);

    @NotNull
    public static final u0 d = new u0(2);

    @NotNull
    public static final HashMap e = new HashMap();

    public static final class a implements Runnable {

        @NotNull
        public final d a;
        public final boolean b;

        public a(@NotNull d dVar, boolean z) {
            this.a = dVar;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (dh1.a.b(this)) {
                return;
            }
            try {
                v vVar = v.a;
                v.b(this.a, this.b);
            } catch (Throwable th) {
                dh1.a.a(this, th);
            }
        }
    }

    public static final class b implements Runnable {

        @NotNull
        public final d a;

        public b(@NotNull d dVar) {
            this.a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (dh1.a.b(this)) {
                return;
            }
            try {
                v vVar = v.a;
                v.a(this.a);
            } catch (Throwable th) {
                dh1.a.a(this, th);
            }
        }
    }

    @VisibleForTesting(otherwise = 2)
    public static final class c {

        @NotNull
        public w a;

        @Nullable
        public u0.b b;
        public boolean c;
    }

    @VisibleForTesting(otherwise = 2)
    public static final class d {

        @NotNull
        public Uri a;

        @NotNull
        public Object b;

        public final boolean equals(@Nullable Object obj) {
            if (obj != null && (obj instanceof d)) {
                d dVar = (d) obj;
                if (dVar.a == this.a && dVar.b == this.b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + ((this.a.hashCode() + 1073) * 37);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [int] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(d dVar) throws Throwable {
        HttpURLConnection httpURLConnection;
        ?? r5;
        Exception facebookException;
        InputStream inputStreamC;
        Bitmap bitmapDecodeStream;
        v vVar = a;
        ?? r2 = 0;
        InputStream inputStream = null;
        r2 = 0;
        Bitmap bitmap = null;
        boolean z = true;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(dVar.a.toString()).openConnection();
            if (uRLConnectionOpenConnection == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                try {
                    httpURLConnection.setInstanceFollowRedirects(false);
                    ?? responseCode = httpURLConnection.getResponseCode();
                    try {
                        if (responseCode != 200) {
                            if (responseCode == 301 || responseCode == 302) {
                                try {
                                    String headerField = httpURLConnection.getHeaderField(FirebaseAnalytics.Param.LOCATION);
                                    if (!p0.A(headerField)) {
                                        Uri uri = Uri.parse(headerField);
                                        String str = k0.a;
                                        k0.a(dVar.a, uri);
                                        c cVarG = g(dVar);
                                        if (cVarG != null && !cVarG.c) {
                                            w wVar = cVarG.a;
                                            kotlin.jvm.internal.i.e(uri, "redirectUri");
                                            Object obj = dVar.b;
                                            try {
                                                d dVar2 = new d();
                                                dVar2.a = uri;
                                                dVar2.b = obj;
                                                try {
                                                    e(wVar, dVar2, d, new a(dVar2, false));
                                                } catch (IOException e2) {
                                                    e = e2;
                                                    e = e;
                                                    r5 = 0;
                                                    z = false;
                                                    p0.d(r5);
                                                    p0.k(httpURLConnection);
                                                    facebookException = e;
                                                }
                                            } catch (IOException e3) {
                                                e = e3;
                                            }
                                        }
                                    }
                                    bitmapDecodeStream = null;
                                    facebookException = null;
                                    z = false;
                                } catch (IOException e4) {
                                    e = e4;
                                }
                            } else {
                                inputStreamC = httpURLConnection.getErrorStream();
                                StringBuilder sb = new StringBuilder();
                                if (inputStreamC != null) {
                                    InputStreamReader inputStreamReader = new InputStreamReader(inputStreamC);
                                    char[] cArr = new char[128];
                                    while (true) {
                                        int i = inputStreamReader.read(cArr, 0, 128);
                                        if (i <= 0) {
                                            break;
                                        } else {
                                            sb.append(cArr, 0, i);
                                        }
                                    }
                                    p0.d(inputStreamReader);
                                } else {
                                    sb.append("Unexpected error while downloading an image.");
                                }
                                facebookException = new FacebookException(sb.toString());
                                bitmapDecodeStream = null;
                            }
                            p0.d(inputStream);
                            p0.k(httpURLConnection);
                            bitmap = bitmapDecodeStream;
                            if (z) {
                                vVar.f(dVar, facebookException, bitmap, false);
                            }
                        }
                        inputStreamC = y.c(httpURLConnection);
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamC);
                        facebookException = null;
                        inputStream = inputStreamC;
                        p0.d(inputStream);
                        p0.k(httpURLConnection);
                        bitmap = bitmapDecodeStream;
                    } catch (IOException e5) {
                        e = e5;
                        r5 = responseCode;
                    } catch (Throwable th) {
                        th = th;
                        r2 = responseCode;
                        p0.d(r2);
                        p0.k(httpURLConnection);
                        throw th;
                    }
                } catch (IOException e6) {
                    e = e6;
                    r5 = 0;
                }
                if (z) {
                    vVar.f(dVar, facebookException, bitmap, false);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e7) {
            e = e7;
            httpURLConnection = null;
            r5 = 0;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    public static final void b(d dVar, boolean z) throws Throwable {
        BufferedInputStream bufferedInputStreamB;
        InputStreamReader inputStreamReader;
        Uri uri;
        v vVar = a;
        InputStreamReader inputStreamReader2 = null;
        boolean z2 = false;
        if (z) {
            String str = k0.a;
            Uri uri2 = dVar.a;
            String str2 = k0.a;
            String str3 = k0.b;
            String string = uri2.toString();
            kotlin.jvm.internal.i.e(string, "uri.toString()");
            HashSet hashSet = new HashSet();
            hashSet.add(string);
            try {
                r rVarB = k0.b();
                BufferedInputStream bufferedInputStreamA = rVarB.a(string, str3);
                inputStreamReader = null;
                boolean z3 = false;
                String str4 = string;
                while (true) {
                    if (bufferedInputStreamA != null) {
                        try {
                            try {
                                InputStreamReader inputStreamReader3 = new InputStreamReader(bufferedInputStreamA);
                                try {
                                    char[] cArr = new char[128];
                                    StringBuilder sb = new StringBuilder();
                                    for (int i = inputStreamReader3.read(cArr, 0, 128); i > 0; i = inputStreamReader3.read(cArr, 0, 128)) {
                                        sb.append(cArr, 0, i);
                                    }
                                    p0.d(inputStreamReader3);
                                    String string2 = sb.toString();
                                    kotlin.jvm.internal.i.e(string2, "urlBuilder.toString()");
                                    if (hashSet.contains(string2)) {
                                        if (string2.equals(str4)) {
                                            inputStreamReader = inputStreamReader3;
                                            z3 = true;
                                        } else {
                                            d0.a aVar = d0.d;
                                            d0.a.c(LoggingBehavior.CACHE, str2, "A loop detected in UrlRedirectCache");
                                            p0.d(inputStreamReader3);
                                        }
                                        uri = null;
                                        if (uri != null) {
                                            bufferedInputStreamB = y.b(uri);
                                            if (bufferedInputStreamB != null) {
                                                z2 = true;
                                            }
                                        } else {
                                            bufferedInputStreamB = null;
                                        }
                                    } else {
                                        hashSet.add(string2);
                                        bufferedInputStreamA = rVarB.a(string2, str3);
                                        str4 = string2;
                                        inputStreamReader = inputStreamReader3;
                                        z3 = true;
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    inputStreamReader = inputStreamReader3;
                                    d0.a aVar2 = d0.d;
                                    d0.a.c(LoggingBehavior.CACHE, str2, kotlin.jvm.internal.i.l(e.getMessage(), "IOException when accessing cache: "));
                                } catch (Throwable th) {
                                    th = th;
                                    inputStreamReader2 = inputStreamReader3;
                                    p0.d(inputStreamReader2);
                                    throw th;
                                }
                            } catch (IOException e3) {
                                e = e3;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            inputStreamReader2 = inputStreamReader;
                        }
                    }
                    if (z3) {
                        uri = Uri.parse(str4);
                        p0.d(inputStreamReader);
                    } else {
                        p0.d(inputStreamReader);
                        uri = null;
                    }
                    if (uri != null) {
                        bufferedInputStreamB = y.b(uri);
                        if (bufferedInputStreamB != null) {
                            z2 = true;
                        }
                    } else {
                        bufferedInputStreamB = null;
                    }
                }
            } catch (IOException e4) {
                e = e4;
                inputStreamReader = null;
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            bufferedInputStreamB = null;
        }
        if (!z2) {
            y yVar = y.a;
            bufferedInputStreamB = y.b(dVar.a);
        }
        if (bufferedInputStreamB != null) {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStreamB);
            p0.d(bufferedInputStreamB);
            vVar.f(dVar, null, bitmapDecodeStream, z2);
            return;
        }
        c cVarG = g(dVar);
        w wVar = cVarG != null ? cVarG.a : null;
        if (cVarG == null || cVarG.c || wVar == null) {
            return;
        }
        e(wVar, dVar, c, new b(dVar));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d A[Catch: all -> 0x0053, TryCatch #0 {, blocks: (B:4:0x0016, B:6:0x001e, B:8:0x0023, B:12:0x0036, B:19:0x0045, B:17:0x003f, B:20:0x0049, B:21:0x004c, B:22:0x004d, B:23:0x004f, B:9:0x002a, B:11:0x002e, B:16:0x003d), top: B:29:0x0016, inners: #1 }] */
    @JvmStatic
    public static final void c(@NotNull w wVar) {
        boolean z;
        kotlin.jvm.internal.i.f(wVar, ProtocolConst.KEY_REQUEST);
        Uri uri = wVar.a;
        Object obj = wVar.d;
        d dVar = new d();
        dVar.a = uri;
        dVar.b = obj;
        HashMap map = e;
        synchronized (map) {
            c cVar = (c) map.get(dVar);
            if (cVar != null) {
                u0.b bVar = cVar.b;
                if (bVar != null) {
                    u0 u0Var = bVar.e;
                    ReentrantLock reentrantLock = u0Var.c;
                    reentrantLock.lock();
                    try {
                        if (bVar.d) {
                            kotlin.l lVar = kotlin.l.a;
                            reentrantLock.unlock();
                            z = false;
                        } else {
                            u0Var.d = bVar.b(u0Var.d);
                            reentrantLock.unlock();
                            z = true;
                        }
                        if (z) {
                            map.remove(dVar);
                        } else {
                            cVar.c = true;
                        }
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                } else {
                    cVar.c = true;
                }
            }
            kotlin.l lVar2 = kotlin.l.a;
        }
    }

    @JvmStatic
    public static final void d(@Nullable w wVar) {
        Uri uri = wVar.a;
        Object obj = wVar.d;
        d dVar = new d();
        dVar.a = uri;
        dVar.b = obj;
        HashMap map = e;
        synchronized (map) {
            c cVar = (c) map.get(dVar);
            if (cVar != null) {
                cVar.a = wVar;
                cVar.c = false;
                u0.b bVar = cVar.b;
                if (bVar != null) {
                    u0 u0Var = bVar.e;
                    ReentrantLock reentrantLock = u0Var.c;
                    reentrantLock.lock();
                    try {
                        if (!bVar.d) {
                            u0.b bVarB = bVar.b(u0Var.d);
                            u0Var.d = bVarB;
                            u0Var.d = bVar.a(bVarB, true);
                        }
                        kotlin.l lVar = kotlin.l.a;
                        reentrantLock.unlock();
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
            } else {
                e(wVar, dVar, d, new a(dVar, wVar.c));
                kotlin.l lVar2 = kotlin.l.a;
            }
        }
    }

    public static void e(w wVar, d dVar, u0 u0Var, Runnable runnable) {
        HashMap map = e;
        synchronized (map) {
            kotlin.jvm.internal.i.f(wVar, ProtocolConst.KEY_REQUEST);
            c cVar = new c();
            cVar.a = wVar;
            map.put(dVar, cVar);
            u0Var.getClass();
            u0.b bVar = new u0.b(u0Var, runnable);
            ReentrantLock reentrantLock = u0Var.c;
            reentrantLock.lock();
            try {
                u0Var.d = bVar.a(u0Var.d, true);
                kotlin.l lVar = kotlin.l.a;
                reentrantLock.unlock();
                u0Var.a(null);
                cVar.b = bVar;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public static c g(d dVar) {
        c cVar;
        HashMap map = e;
        synchronized (map) {
            cVar = (c) map.remove(dVar);
        }
        return cVar;
    }

    public final void f(d dVar, final Exception exc, final Bitmap bitmap, final boolean z) {
        Handler handler;
        c cVarG = g(dVar);
        if (cVarG == null || cVarG.c) {
            return;
        }
        final w wVar = cVarG.a;
        final com.aliexpress.android.aehome.page.repo.w wVar2 = wVar == null ? null : wVar.b;
        if (wVar2 != null) {
            synchronized (this) {
                try {
                    if (b == null) {
                        b = new Handler(Looper.getMainLooper());
                    }
                    handler = b;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (handler == null) {
                return;
            }
            handler.post(new Runnable() { // from class: com.facebook.internal.u
                @Override // java.lang.Runnable
                public final void run() {
                    w wVar3 = wVar;
                    kotlin.jvm.internal.i.f(wVar3, "$request");
                    ProfilePictureView.a((ProfilePictureView) wVar2.a, new x(wVar3, exc, z, bitmap));
                }
            });
        }
    }
}
