package okhttp3;

import gz1.g.a;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.JvmStatic;
import okhttp3.internal.cache.DiskLruCache;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Closeable, Flushable {
    public static final b b = new b();

    @NotNull
    public final DiskLruCache a;

    public static final class a extends e0 {
        public final gz1.y c;

        @NotNull
        public final DiskLruCache.b d;
        public final String e;
        public final String f;

        /* JADX INFO: renamed from: okhttp3.d$a$a, reason: collision with other inner class name */
        public static final class C0134a extends gz1.m {
            public final /* synthetic */ gz1.d0 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0134a(gz1.d0 d0Var, gz1.d0 d0Var2) {
                super(d0Var2);
                this.c = d0Var;
            }

            @Override // gz1.m, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                a.this.d.close();
                super.close();
            }
        }

        public a(@NotNull DiskLruCache.b bVar, @Nullable String str, @Nullable String str2) {
            this.d = bVar;
            this.e = str;
            this.f = str2;
            gz1.d0 d0Var = (gz1.d0) bVar.c.get(1);
            this.c = gz1.s.b(new C0134a(d0Var, d0Var));
        }

        @Override // okhttp3.e0
        public final long h() {
            String str = this.f;
            if (str == null) {
                return -1L;
            }
            byte[] bArr = wy1.d.a;
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // okhttp3.e0
        @Nullable
        public final v i() {
            String str = this.e;
            if (str == null) {
                return null;
            }
            v.f.getClass();
            return v.a.b(str);
        }

        @Override // okhttp3.e0
        @NotNull
        public final gz1.j n() {
            return this.c;
        }
    }

    public static final class b {
        @JvmStatic
        @NotNull
        public static String a(@NotNull t url) {
            kotlin.jvm.internal.i.f(url, "url");
            ByteString.Companion companion = ByteString.INSTANCE;
            String str = url.j;
            companion.getClass();
            return ByteString.Companion.c(str).md5().hex();
        }

        public static int b(@NotNull gz1.y yVar) throws IOException {
            try {
                long jS = yVar.s();
                String strB = yVar.B(Long.MAX_VALUE);
                if (jS >= 0 && jS <= Integer.MAX_VALUE && strB.length() <= 0) {
                    return (int) jS;
                }
                throw new IOException("expected an int but was \"" + jS + strB + '\"');
            } catch (NumberFormatException e) {
                throw new IOException(e.getMessage());
            }
        }

        public static Set c(s sVar) {
            int size = sVar.size();
            TreeSet treeSet = null;
            for (int i = 0; i < size; i++) {
                if ("Vary".equalsIgnoreCase(sVar.c(i))) {
                    String strJ = sVar.j(i);
                    if (treeSet == null) {
                        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
                        kotlin.jvm.internal.i.e(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
                        treeSet = new TreeSet(CASE_INSENSITIVE_ORDER);
                    }
                    for (String str : kotlin.text.w.N(strJ, new char[]{','})) {
                        if (str == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        treeSet.add(kotlin.text.w.X(str).toString());
                    }
                }
            }
            return treeSet != null ? treeSet : EmptySet.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: okhttp3.d$d, reason: collision with other inner class name */
    public final class C0135d {
        public final gz1.b0 a;
        public final a b;
        public boolean c;
        public final DiskLruCache.Editor d;

        /* JADX INFO: renamed from: okhttp3.d$d$a */
        public static final class a extends gz1.l {
            public a(gz1.b0 b0Var) {
                super(b0Var);
            }

            @Override // gz1.l, gz1.b0, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                synchronized (d.this) {
                    C0135d c0135d = C0135d.this;
                    if (c0135d.c) {
                        return;
                    }
                    c0135d.c = true;
                    d.this.getClass();
                    super.close();
                    C0135d.this.d.b();
                }
            }
        }

        public C0135d(DiskLruCache.Editor editor) {
            this.d = editor;
            gz1.b0 b0VarD = editor.d(1);
            this.a = b0VarD;
            this.b = new a(b0VarD);
        }

        public final void a() {
            synchronized (d.this) {
                if (this.c) {
                    return;
                }
                this.c = true;
                d.this.getClass();
                wy1.d.c(this.a);
                try {
                    this.d.a();
                } catch (IOException unused) {
                }
            }
        }
    }

    public d(@NotNull File file, long j) {
        this.a = new DiskLruCache(file, j, xy1.e.h);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    public final void f(@NotNull y request) throws IOException {
        kotlin.jvm.internal.i.f(request, "request");
        DiskLruCache diskLruCache = this.a;
        b bVar = b;
        t tVar = request.b;
        bVar.getClass();
        String key = b.a(tVar);
        synchronized (diskLruCache) {
            kotlin.jvm.internal.i.f(key, "key");
            diskLruCache.n();
            diskLruCache.f();
            DiskLruCache.E(key);
            DiskLruCache.a aVar = diskLruCache.g.get(key);
            if (aVar != null) {
                diskLruCache.B(aVar);
                if (diskLruCache.e <= diskLruCache.a) {
                    diskLruCache.m = false;
                }
            }
        }
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        this.a.flush();
    }

    public final synchronized void h() {
    }

    public static final class c {
        public static final String k;
        public static final String l;
        public final String a;
        public final s b;
        public final String c;
        public final Protocol d;
        public final int e;
        public final String f;
        public final s g;
        public final Handshake h;
        public final long i;
        public final long j;

        static {
            okhttp3.internal.platform.i.a aVar = okhttp3.internal.platform.i.c;
            aVar.getClass();
            okhttp3.internal.platform.i.a.getClass();
            k = "OkHttp-Sent-Millis";
            aVar.getClass();
            okhttp3.internal.platform.i.a.getClass();
            l = "OkHttp-Received-Millis";
        }

        public c(@NotNull gz1.d0 rawSource) throws IOException {
            TlsVersion tlsVersion;
            kotlin.jvm.internal.i.f(rawSource, "rawSource");
            try {
                gz1.y yVarB = gz1.s.b(rawSource);
                this.a = yVarB.B(Long.MAX_VALUE);
                this.c = yVarB.B(Long.MAX_VALUE);
                s.a aVar = new s.a();
                d.b.getClass();
                int iB = b.b(yVarB);
                for (int i = 0; i < iB; i++) {
                    aVar.b(yVarB.B(Long.MAX_VALUE));
                }
                this.b = aVar.d();
                yy1.j jVarA = yy1.j.a.a(yVarB.B(Long.MAX_VALUE));
                this.d = jVarA.a;
                this.e = jVarA.b;
                this.f = jVarA.c;
                s.a aVar2 = new s.a();
                d.b.getClass();
                int iB2 = b.b(yVarB);
                for (int i2 = 0; i2 < iB2; i2++) {
                    aVar2.b(yVarB.B(Long.MAX_VALUE));
                }
                String str = k;
                String strE = aVar2.e(str);
                String str2 = l;
                String strE2 = aVar2.e(str2);
                aVar2.f(str);
                aVar2.f(str2);
                this.i = strE != null ? Long.parseLong(strE) : 0L;
                this.j = strE2 != null ? Long.parseLong(strE2) : 0L;
                this.g = aVar2.d();
                if (kotlin.text.t.t(this.a, "https://", false)) {
                    String strB = yVarB.B(Long.MAX_VALUE);
                    if (strB.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strB + '\"');
                    }
                    h hVarB = h.t.b(yVarB.B(Long.MAX_VALUE));
                    List peerCertificates = a(yVarB);
                    List localCertificates = a(yVarB);
                    if (yVarB.f()) {
                        tlsVersion = TlsVersion.SSL_3_0;
                    } else {
                        TlsVersion.Companion companion = TlsVersion.INSTANCE;
                        String strB2 = yVarB.B(Long.MAX_VALUE);
                        companion.getClass();
                        tlsVersion = TlsVersion.Companion.a(strB2);
                    }
                    Handshake.e.getClass();
                    kotlin.jvm.internal.i.f(tlsVersion, "tlsVersion");
                    kotlin.jvm.internal.i.f(peerCertificates, "peerCertificates");
                    kotlin.jvm.internal.i.f(localCertificates, "localCertificates");
                    final List listW = wy1.d.w(peerCertificates);
                    this.h = new Handshake(tlsVersion, hVarB, wy1.d.w(localCertificates), new kv1.a<List<? extends Certificate>>() { // from class: okhttp3.Handshake$Companion$get$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kv1.a
                        @NotNull
                        public final List<? extends Certificate> invoke() {
                            return listW;
                        }
                    });
                } else {
                    this.h = null;
                }
                rawSource.close();
            } catch (Throwable th) {
                rawSource.close();
                throw th;
            }
        }

        public static List a(gz1.y yVar) throws IOException {
            d.b.getClass();
            int iB = b.b(yVar);
            if (iB == -1) {
                return EmptyList.INSTANCE;
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iB);
                for (int i = 0; i < iB; i++) {
                    String strB = yVar.B(Long.MAX_VALUE);
                    gz1.g gVar = new gz1.g();
                    ByteString.INSTANCE.getClass();
                    ByteString byteStringA = ByteString.Companion.a(strB);
                    kotlin.jvm.internal.i.c(byteStringA);
                    gVar.o0(byteStringA);
                    arrayList.add(certificateFactory.generateCertificate(gVar.new a()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        public static void b(gz1.x xVar, List list) throws IOException {
            try {
                xVar.J(list.size());
                xVar.Q(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    byte[] bytes = ((Certificate) list.get(i)).getEncoded();
                    ByteString.Companion companion = ByteString.INSTANCE;
                    kotlin.jvm.internal.i.e(bytes, "bytes");
                    int length = bytes.length;
                    companion.getClass();
                    gz1.b.b(bytes.length, 0, length);
                    xVar.u(new ByteString(kotlin.collections.l.d(0, length, bytes)).base64());
                    xVar.Q(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        public final void c(@NotNull DiskLruCache.Editor editor) throws Throwable {
            String str = this.a;
            Handshake handshake = this.h;
            s sVar = this.g;
            s sVar2 = this.b;
            gz1.x xVarA = gz1.s.a(editor.d(0));
            try {
                xVarA.u(str);
                xVarA.Q(10);
                xVarA.u(this.c);
                xVarA.Q(10);
                xVarA.J(sVar2.size());
                xVarA.Q(10);
                int size = sVar2.size();
                for (int i = 0; i < size; i++) {
                    xVarA.u(sVar2.c(i));
                    xVarA.u(": ");
                    xVarA.u(sVar2.j(i));
                    xVarA.Q(10);
                }
                Protocol protocol = this.d;
                int i2 = this.e;
                String message = this.f;
                kotlin.jvm.internal.i.f(protocol, "protocol");
                kotlin.jvm.internal.i.f(message, "message");
                StringBuilder sb = new StringBuilder();
                if (protocol == Protocol.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(i2);
                sb.append(' ');
                sb.append(message);
                String string = sb.toString();
                kotlin.jvm.internal.i.e(string, "StringBuilder().apply(builderAction).toString()");
                xVarA.u(string);
                xVarA.Q(10);
                xVarA.J(sVar.size() + 2);
                xVarA.Q(10);
                int size2 = sVar.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    xVarA.u(sVar.c(i3));
                    xVarA.u(": ");
                    xVarA.u(sVar.j(i3));
                    xVarA.Q(10);
                }
                xVarA.u(k);
                xVarA.u(": ");
                xVarA.J(this.i);
                xVarA.Q(10);
                xVarA.u(l);
                xVarA.u(": ");
                xVarA.J(this.j);
                xVarA.Q(10);
                if (kotlin.text.t.t(str, "https://", false)) {
                    xVarA.Q(10);
                    kotlin.jvm.internal.i.c(handshake);
                    xVarA.u(handshake.c.a);
                    xVarA.Q(10);
                    b(xVarA, handshake.a());
                    b(xVarA, handshake.d);
                    xVarA.u(handshake.b.javaName());
                    xVarA.Q(10);
                }
                kotlin.l lVar = kotlin.l.a;
                xVarA.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlin.io.b.a(xVarA, th);
                    throw th2;
                }
            }
        }

        public c(@NotNull d0 d0Var) {
            s sVarD;
            y yVar = d0Var.b;
            this.a = yVar.b.j;
            d.b.getClass();
            d0 d0Var2 = d0Var.i;
            kotlin.jvm.internal.i.c(d0Var2);
            s sVar = d0Var2.b.d;
            s sVar2 = d0Var.g;
            Set setC = b.c(sVar2);
            if (setC.isEmpty()) {
                sVarD = wy1.d.b;
            } else {
                s.a aVar = new s.a();
                int size = sVar.size();
                for (int i = 0; i < size; i++) {
                    String strC = sVar.c(i);
                    if (setC.contains(strC)) {
                        aVar.a(strC, sVar.j(i));
                    }
                }
                sVarD = aVar.d();
            }
            this.b = sVarD;
            this.c = yVar.c;
            this.d = d0Var.c;
            this.e = d0Var.e;
            this.f = d0Var.d;
            this.g = sVar2;
            this.h = d0Var.f;
            this.i = d0Var.l;
            this.j = d0Var.m;
        }
    }
}
