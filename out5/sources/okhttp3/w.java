package okhttp3;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w extends c0 {

    @JvmField
    @NotNull
    public static final v f;

    @JvmField
    @NotNull
    public static final v g;
    public static final byte[] h;
    public static final byte[] i;
    public static final byte[] j;
    public final v b;
    public long c;
    public final ByteString d;

    @NotNull
    public final List<c> e;

    public static final class a {
        public final ByteString a;
        public v b;
        public final ArrayList c;

        @JvmOverloads
        public a() {
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.i.e(string, "UUID.randomUUID().toString()");
            ByteString.INSTANCE.getClass();
            this.a = ByteString.Companion.c(string);
            this.b = w.f;
            this.c = new ArrayList();
        }

        @NotNull
        public final void a(@NotNull v type) {
            kotlin.jvm.internal.i.f(type, "type");
            if (type.b.equals("multipart")) {
                this.b = type;
            } else {
                throw new IllegalArgumentException(("multipart != " + type).toString());
            }
        }
    }

    public static final class b {
        public static void a(@NotNull String key, @NotNull StringBuilder sb) {
            kotlin.jvm.internal.i.f(key, "key");
            sb.append('\"');
            int length = key.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = key.charAt(i);
                if (cCharAt == '\n') {
                    sb.append("%0A");
                } else if (cCharAt == '\r') {
                    sb.append("%0D");
                } else if (cCharAt != '\"') {
                    sb.append(cCharAt);
                } else {
                    sb.append("%22");
                }
            }
            sb.append('\"');
        }
    }

    public static final class c {
        public static final a c = new a();

        @Nullable
        public final s a;

        @NotNull
        public final c0 b;

        public static final class a {
            @JvmStatic
            @NotNull
            public static c a(@Nullable s sVar, @NotNull c0 body) {
                kotlin.jvm.internal.i.f(body, "body");
                if (sVar.a("Content-Type") != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if (sVar.a("Content-Length") == null) {
                    return new c(sVar, body);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            @JvmStatic
            @NotNull
            public static c b(@NotNull String str, @Nullable String str2, @NotNull c0 c0Var) {
                StringBuilder sbA = m0.b.a("form-data; name=");
                v vVar = w.f;
                b.a(str, sbA);
                if (str2 != null) {
                    sbA.append("; filename=");
                    b.a(str2, sbA);
                }
                String string = sbA.toString();
                kotlin.jvm.internal.i.e(string, "StringBuilder().apply(builderAction).toString()");
                s.a aVar = new s.a();
                s.b.getClass();
                s.b.a("Content-Disposition");
                aVar.c("Content-Disposition", string);
                return a(aVar.d(), c0Var);
            }
        }

        public c(s sVar, c0 c0Var) {
            this.a = sVar;
            this.b = c0Var;
        }
    }

    static {
        v.f.getClass();
        f = v.a.a("multipart/mixed");
        v.a.a("multipart/alternative");
        v.a.a("multipart/digest");
        v.a.a("multipart/parallel");
        g = v.a.a("multipart/form-data");
        h = new byte[]{(byte) 58, (byte) 32};
        i = new byte[]{(byte) 13, (byte) 10};
        byte b2 = (byte) 45;
        j = new byte[]{b2, b2};
    }

    public w(@NotNull ByteString boundaryByteString, @NotNull v type, @NotNull List<c> list) {
        kotlin.jvm.internal.i.f(boundaryByteString, "boundaryByteString");
        kotlin.jvm.internal.i.f(type, "type");
        this.d = boundaryByteString;
        this.e = list;
        v.a aVar = v.f;
        String str = type + "; boundary=" + boundaryByteString.utf8();
        aVar.getClass();
        this.b = v.a.a(str);
        this.c = -1L;
    }

    @Override // okhttp3.c0
    public final long a() throws IOException {
        long j2 = this.c;
        if (j2 != -1) {
            return j2;
        }
        long jE = e(null, true);
        this.c = jE;
        return jE;
    }

    @Override // okhttp3.c0
    @NotNull
    public final v b() {
        return this.b;
    }

    @Override // okhttp3.c0
    public final void d(@NotNull gz1.i iVar) throws IOException {
        e(iVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long e(gz1.i iVar, boolean z) throws IOException {
        gz1.g gVar;
        gz1.i gVar2;
        if (z) {
            gVar2 = new gz1.g();
            gVar = gVar2;
        } else {
            gVar = 0;
            gVar2 = iVar;
        }
        List<c> list = this.e;
        int size = list.size();
        long j2 = 0;
        int i2 = 0;
        while (true) {
            ByteString byteString = this.d;
            byte[] bArr = j;
            byte[] bArr2 = i;
            if (i2 >= size) {
                kotlin.jvm.internal.i.c(gVar2);
                gVar2.D(bArr);
                gVar2.d0(byteString);
                gVar2.D(bArr);
                gVar2.D(bArr2);
                if (!z) {
                    return j2;
                }
                kotlin.jvm.internal.i.c(gVar);
                long j3 = j2 + gVar.b;
                gVar.f();
                return j3;
            }
            c cVar = list.get(i2);
            s sVar = cVar.a;
            kotlin.jvm.internal.i.c(gVar2);
            gVar2.D(bArr);
            gVar2.d0(byteString);
            gVar2.D(bArr2);
            int size2 = sVar.size();
            for (int i3 = 0; i3 < size2; i3++) {
                gVar2.u(sVar.c(i3)).D(h).u(sVar.j(i3)).D(bArr2);
            }
            c0 c0Var = cVar.b;
            v vVarB = c0Var.b();
            if (vVarB != null) {
                gVar2.u("Content-Type: ").u(vVarB.a).D(bArr2);
            }
            long jA = c0Var.a();
            if (jA != -1) {
                gVar2.u("Content-Length: ").J(jA).D(bArr2);
            } else if (z) {
                kotlin.jvm.internal.i.c(gVar);
                gVar.f();
                return -1L;
            }
            gVar2.D(bArr2);
            if (z) {
                j2 += jA;
            } else {
                c0Var.d(gVar2);
            }
            gVar2.D(bArr2);
            i2++;
        }
    }
}
