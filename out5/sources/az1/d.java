package az1;

import aq0.a0;
import com.uc.webview.export.extension.UCExtension;
import gz1.x;
import gz1.y;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.JvmField;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Closeable {

    @NotNull
    public static final s z;

    @NotNull
    public final b a;

    @NotNull
    public final LinkedHashMap b = new LinkedHashMap();

    @NotNull
    public final String c;
    public int d;
    public int e;
    public boolean f;
    public final xy1.e g;
    public final xy1.d h;
    public final xy1.d i;
    public final xy1.d j;
    public final r k;
    public long l;
    public long m;
    public long n;
    public long o;

    @NotNull
    public final s p;

    @NotNull
    public s q;
    public long r;
    public long s;
    public long t;
    public long u;

    @NotNull
    public final Socket v;

    @NotNull
    public final p w;

    @NotNull
    public final c x;
    public final LinkedHashSet y;

    public static final class a {

        @NotNull
        public Socket a;

        @NotNull
        public String b;

        @NotNull
        public y c;

        @NotNull
        public x d;

        @NotNull
        public b e;

        @NotNull
        public final r f;

        @NotNull
        public final xy1.e g;

        public a(@NotNull xy1.e taskRunner) {
            kotlin.jvm.internal.i.f(taskRunner, "taskRunner");
            this.g = taskRunner;
            this.e = b.a;
            this.f = r.a;
        }
    }

    public static abstract class b {

        @JvmField
        @NotNull
        public static final a a = new a();

        public static final class a extends b {
            @Override // az1.d.b
            public final void c(@NotNull o oVar) throws IOException {
                oVar.c(ErrorCode.REFUSED_STREAM, null);
            }
        }

        public void b(@NotNull d connection, @NotNull s settings) {
            kotlin.jvm.internal.i.f(connection, "connection");
            kotlin.jvm.internal.i.f(settings, "settings");
        }

        public abstract void c(@NotNull o oVar) throws IOException;
    }

    public final class c implements kv1.a<kotlin.l> {

        @NotNull
        public final n a;

        public static final class a extends xy1.a {
            public final /* synthetic */ c e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, c cVar, int i, int i2) {
                super(str, true);
                this.e = cVar;
                this.f = i;
                this.g = i2;
            }

            @Override // xy1.a
            public final long a() {
                d dVar = d.this;
                int i = this.f;
                int i2 = this.g;
                dVar.getClass();
                try {
                    dVar.w.r(i, i2, true);
                    return -1L;
                } catch (IOException e) {
                    dVar.h(e);
                    return -1L;
                }
            }
        }

        public c(n nVar) {
            this.a = nVar;
        }

        public final void a(boolean z, int i, @NotNull y source, int i2) throws IOException {
            boolean z2;
            boolean z3;
            long j;
            kotlin.jvm.internal.i.f(source, "source");
            d.this.getClass();
            if (i != 0 && (i & 1) == 0) {
                d dVar = d.this;
                dVar.getClass();
                gz1.g gVar = new gz1.g();
                long j2 = i2;
                source.C(j2);
                source.v(gVar, j2);
                dVar.i.c(new h(dVar.c + '[' + i + "] onData", dVar, i, gVar, i2, z), 0L);
                return;
            }
            o oVarI = d.this.i(i);
            if (oVarI == null) {
                d.this.z(i, ErrorCode.PROTOCOL_ERROR);
                long j3 = i2;
                d.this.s(j3);
                source.E(j3);
                return;
            }
            byte[] bArr = wy1.d.a;
            o.b bVar = oVarI.g;
            long j4 = i2;
            bVar.getClass();
            while (j4 > 0) {
                synchronized (o.this) {
                    z2 = bVar.e;
                    z3 = bVar.b.b + j4 > bVar.d;
                    kotlin.l lVar = kotlin.l.a;
                }
                if (z3) {
                    source.E(j4);
                    o.this.e(ErrorCode.FLOW_CONTROL_ERROR);
                    break;
                }
                if (z2) {
                    source.E(j4);
                    break;
                }
                long jV = source.v(bVar.a, j4);
                if (jV == -1) {
                    throw new EOFException();
                }
                j4 -= jV;
                synchronized (o.this) {
                    try {
                        if (bVar.c) {
                            gz1.g gVar2 = bVar.a;
                            j = gVar2.b;
                            gVar2.f();
                        } else {
                            gz1.g gVar3 = bVar.b;
                            boolean z4 = gVar3.b == 0;
                            gVar3.K(bVar.a);
                            if (z4) {
                                o oVar = o.this;
                                if (oVar == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                                }
                                oVar.notifyAll();
                            }
                            j = 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (j > 0) {
                    bVar.f(j);
                }
            }
            if (z) {
                oVarI.j(wy1.d.b, true);
            }
        }

        public final void b(int i, @NotNull ErrorCode errorCode, @NotNull ByteString debugData) {
            int i2;
            o[] oVarArr;
            kotlin.jvm.internal.i.f(debugData, "debugData");
            debugData.size();
            synchronized (d.this) {
                Object[] array = d.this.b.values().toArray(new o[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                oVarArr = (o[]) array;
                d.this.f = true;
                kotlin.l lVar = kotlin.l.a;
            }
            for (o oVar : oVarArr) {
                if (oVar.m > i && oVar.h()) {
                    oVar.k(ErrorCode.REFUSED_STREAM);
                    d.this.n(oVar.m);
                }
            }
        }

        public final void c(int i, @NotNull List headerBlock, boolean z) {
            kotlin.jvm.internal.i.f(headerBlock, "headerBlock");
            d.this.getClass();
            if (i != 0 && (i & 1) == 0) {
                d dVar = d.this;
                dVar.getClass();
                dVar.i.c(new i(dVar.c + '[' + i + "] onHeaders", dVar, i, headerBlock, z), 0L);
                return;
            }
            synchronized (d.this) {
                o oVarI = d.this.i(i);
                if (oVarI != null) {
                    kotlin.l lVar = kotlin.l.a;
                    oVarI.j(wy1.d.u(headerBlock), z);
                    return;
                }
                d dVar2 = d.this;
                if (dVar2.f) {
                    return;
                }
                if (i <= dVar2.d) {
                    return;
                }
                if (i % 2 == dVar2.e % 2) {
                    return;
                }
                o oVar = new o(i, d.this, false, z, wy1.d.u(headerBlock));
                d dVar3 = d.this;
                dVar3.d = i;
                dVar3.b.put(Integer.valueOf(i), oVar);
                d.this.g.e().c(new f(d.this.c + '[' + i + "] onStream", oVar, this, headerBlock), 0L);
            }
        }

        public final void d(int i, int i2, boolean z) {
            if (!z) {
                d.this.h.c(new a(a0.b(new StringBuilder(), d.this.c, " ping"), this, i, i2), 0L);
                return;
            }
            synchronized (d.this) {
                try {
                    if (i == 1) {
                        d.this.l++;
                    } else if (i != 2) {
                        if (i == 3) {
                            d dVar = d.this;
                            dVar.getClass();
                            dVar.notifyAll();
                        }
                        kotlin.l lVar = kotlin.l.a;
                    } else {
                        d.this.n++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void e(int i, @NotNull List requestHeaders) {
            kotlin.jvm.internal.i.f(requestHeaders, "requestHeaders");
            d dVar = d.this;
            dVar.getClass();
            synchronized (dVar) {
                if (dVar.y.contains(Integer.valueOf(i))) {
                    dVar.z(i, ErrorCode.PROTOCOL_ERROR);
                    return;
                }
                dVar.y.add(Integer.valueOf(i));
                dVar.i.c(new j(dVar.c + '[' + i + "] onRequest", dVar, i, requestHeaders), 0L);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [az1.d] */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v14 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v5, types: [okhttp3.internal.http2.ErrorCode] */
        /* JADX WARN: Type inference failed for: r3v6 */
        /* JADX WARN: Type inference failed for: r3v8 */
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
        @Override // kv1.a
        public final kotlin.l invoke() throws Throwable {
            Throwable th;
            ErrorCode errorCode;
            ?? r0 = d.this;
            n nVar = this.a;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            ?? r3 = 1;
            IOException e = null;
            try {
                try {
                    try {
                        if (!nVar.f(true, this)) {
                            throw new IOException("Required SETTINGS preface not received");
                        }
                        do {
                            try {
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } while (nVar.f(false, this));
                        errorCode = ErrorCode.NO_ERROR;
                        try {
                            errorCode2 = ErrorCode.CANCEL;
                            r0.f(errorCode, errorCode2, null);
                            r3 = errorCode;
                        } catch (IOException e2) {
                            e = e2;
                            errorCode2 = ErrorCode.PROTOCOL_ERROR;
                            r0.f(errorCode2, errorCode2, e);
                            r3 = errorCode;
                        }
                        wy1.d.c(nVar);
                        return kotlin.l.a;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException e3) {
                    e = e3;
                    errorCode = errorCode2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            r3 = errorCode2;
            r0.f(r3, errorCode2, e);
            wy1.d.c(nVar);
            throw th;
        }
    }

    /* JADX INFO: renamed from: az1.d$d, reason: collision with other inner class name */
    public static final class C0002d extends xy1.a {
        public final /* synthetic */ d e;
        public final /* synthetic */ int f;
        public final /* synthetic */ ErrorCode g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0002d(String str, d dVar, int i, ErrorCode errorCode) {
            super(str, true);
            this.e = dVar;
            this.f = i;
            this.g = errorCode;
        }

        @Override // xy1.a
        public final long a() {
            d dVar = this.e;
            try {
                int i = this.f;
                ErrorCode statusCode = this.g;
                dVar.getClass();
                kotlin.jvm.internal.i.f(statusCode, "statusCode");
                dVar.w.s(i, statusCode);
                return -1L;
            } catch (IOException e) {
                dVar.h(e);
                return -1L;
            }
        }
    }

    public static final class e extends xy1.a {
        public final /* synthetic */ d e;
        public final /* synthetic */ int f;
        public final /* synthetic */ long g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, d dVar, int i, long j) {
            super(str, true);
            this.e = dVar;
            this.f = i;
            this.g = j;
        }

        @Override // xy1.a
        public final long a() {
            d dVar = this.e;
            try {
                dVar.w.z(this.f, this.g);
                return -1L;
            } catch (IOException e) {
                dVar.h(e);
                return -1L;
            }
        }
    }

    static {
        s sVar = new s();
        sVar.c(7, 65535);
        sVar.c(5, 16384);
        z = sVar;
    }

    public d(@NotNull a aVar) {
        this.a = aVar.e;
        String str = aVar.b;
        if (str == null) {
            kotlin.jvm.internal.i.o("connectionName");
            throw null;
        }
        this.c = str;
        this.e = 3;
        xy1.e eVar = aVar.g;
        this.g = eVar;
        this.h = eVar.e();
        this.i = eVar.e();
        this.j = eVar.e();
        this.k = aVar.f;
        s sVar = new s();
        sVar.c(7, UCExtension.EXTEND_INPUT_TYPE_DIGIT);
        kotlin.l lVar = kotlin.l.a;
        this.p = sVar;
        s sVar2 = z;
        this.q = sVar2;
        this.u = sVar2.a();
        Socket socket = aVar.a;
        if (socket == null) {
            kotlin.jvm.internal.i.o("socket");
            throw null;
        }
        this.v = socket;
        x xVar = aVar.d;
        if (xVar == null) {
            kotlin.jvm.internal.i.o("sink");
            throw null;
        }
        this.w = new p(xVar);
        y yVar = aVar.c;
        if (yVar == null) {
            kotlin.jvm.internal.i.o("source");
            throw null;
        }
        this.x = new c(new n(yVar));
        this.y = new LinkedHashSet();
    }

    public final void A(int i, long j) {
        this.h.c(new e(this.c + '[' + i + "] windowUpdate", this, i, j), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        f(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void f(@NotNull ErrorCode connectionCode, @NotNull ErrorCode streamCode, @Nullable IOException iOException) {
        int i;
        o[] oVarArr;
        kotlin.jvm.internal.i.f(connectionCode, "connectionCode");
        kotlin.jvm.internal.i.f(streamCode, "streamCode");
        byte[] bArr = wy1.d.a;
        try {
            r(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.b.isEmpty()) {
                    oVarArr = null;
                } else {
                    Object[] array = this.b.values().toArray(new o[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    oVarArr = (o[]) array;
                    this.b.clear();
                }
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (oVarArr != null) {
            for (o oVar : oVarArr) {
                try {
                    oVar.c(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.w.close();
        } catch (IOException unused3) {
        }
        try {
            this.v.close();
        } catch (IOException unused4) {
        }
        this.h.f();
        this.i.f();
        this.j.f();
    }

    public final void flush() throws IOException {
        this.w.flush();
    }

    public final void h(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        f(errorCode, errorCode, iOException);
    }

    @Nullable
    public final synchronized o i(int i) {
        return (o) this.b.get(Integer.valueOf(i));
    }

    public final synchronized boolean k(long j) {
        if (this.f) {
            return false;
        }
        return this.n >= this.m || j < this.o;
    }

    @Nullable
    public final synchronized o n(int i) {
        o oVar;
        oVar = (o) this.b.remove(Integer.valueOf(i));
        notifyAll();
        return oVar;
    }

    public final void r(@NotNull ErrorCode statusCode) throws IOException {
        kotlin.jvm.internal.i.f(statusCode, "statusCode");
        synchronized (this.w) {
            synchronized (this) {
                if (this.f) {
                    return;
                }
                this.f = true;
                int i = this.d;
                kotlin.l lVar = kotlin.l.a;
                this.w.k(i, statusCode, wy1.d.a);
            }
        }
    }

    public final synchronized void s(long j) {
        long j2 = this.r + j;
        this.r = j2;
        long j3 = j2 - this.s;
        if (j3 >= this.p.a() / 2) {
            A(0, j3);
            this.s += j3;
        }
    }

    public final void y(int i, boolean z2, @Nullable gz1.g gVar, long j) throws IOException {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.w.h(z2, i, gVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j2 = this.t;
                            j3 = this.u;
                            if (j2 >= j3) {
                                if (!this.b.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.w.b);
                j4 = iMin;
                this.t += j4;
                kotlin.l lVar = kotlin.l.a;
            }
            j -= j4;
            this.w.h(z2 && j == 0, i, gVar, iMin);
        }
    }

    public final void z(int i, @NotNull ErrorCode errorCode) {
        kotlin.jvm.internal.i.f(errorCode, "errorCode");
        this.h.c(new C0002d(this.c + '[' + i + "] writeSynReset", this, i, errorCode), 0L);
    }
}
