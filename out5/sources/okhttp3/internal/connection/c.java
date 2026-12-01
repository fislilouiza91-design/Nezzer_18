package okhttp3.internal.connection;

import gz1.b0;
import gz1.d0;
import gz1.l;
import gz1.m;
import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {

    @NotNull
    public final h a;

    @NotNull
    public final e b;

    @NotNull
    public final q c;

    @NotNull
    public final d d;
    public final yy1.d e;

    public final class a extends l {
        public boolean b;
        public long c;
        public boolean d;
        public final long e;
        public final /* synthetic */ c f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull c cVar, b0 delegate, long j) {
            super(delegate);
            kotlin.jvm.internal.i.f(delegate, "delegate");
            this.f = cVar;
            this.e = j;
        }

        @Override // gz1.l, gz1.b0
        public final void a0(@NotNull gz1.g source, long j) throws IOException {
            kotlin.jvm.internal.i.f(source, "source");
            if (this.d) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.e;
            if (j2 != -1 && this.c + j > j2) {
                StringBuilder sbA = androidx.concurrent.futures.a.a(j2, "expected ", " bytes but received ");
                sbA.append(this.c + j);
                throw new ProtocolException(sbA.toString());
            }
            try {
                super.a0(source, j);
                this.c += j;
            } catch (IOException e) {
                throw f(e);
            }
        }

        @Override // gz1.l, gz1.b0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.d) {
                return;
            }
            this.d = true;
            long j = this.e;
            if (j != -1 && this.c != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                f(null);
            } catch (IOException e) {
                throw f(e);
            }
        }

        public final <E extends IOException> E f(E e) {
            if (this.b) {
                return e;
            }
            this.b = true;
            return (E) this.f.a(this.c, false, true, e);
        }

        @Override // gz1.l, gz1.b0, java.io.Flushable
        public final void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e) {
                throw f(e);
            }
        }
    }

    public final class b extends m {
        public long b;
        public boolean c;
        public boolean d;
        public boolean e;
        public final long f;
        public final /* synthetic */ c g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull c cVar, d0 delegate, long j) {
            super(delegate);
            kotlin.jvm.internal.i.f(delegate, "delegate");
            this.g = cVar;
            this.f = j;
            this.c = true;
            if (j == 0) {
                f(null);
            }
        }

        @Override // gz1.m, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.e) {
                return;
            }
            this.e = true;
            try {
                super.close();
                f(null);
            } catch (IOException e) {
                throw f(e);
            }
        }

        public final <E extends IOException> E f(E e) {
            if (this.d) {
                return e;
            }
            this.d = true;
            if (e == null && this.c) {
                this.c = false;
                c cVar = this.g;
                cVar.c.p(cVar.b);
            }
            return (E) this.g.a(this.b, true, false, e);
        }

        @Override // gz1.m, gz1.d0
        public final long v(@NotNull gz1.g sink, long j) throws IOException {
            kotlin.jvm.internal.i.f(sink, "sink");
            if (this.e) {
                throw new IllegalStateException("closed");
            }
            try {
                long jV = this.a.v(sink, j);
                if (this.c) {
                    this.c = false;
                    c cVar = this.g;
                    cVar.c.p(cVar.b);
                }
                if (jV == -1) {
                    f(null);
                    return -1L;
                }
                long j2 = this.b + jV;
                long j3 = this.f;
                if (j3 == -1 || j2 <= j3) {
                    this.b = j2;
                    if (j2 == j3) {
                        f(null);
                    }
                    return jV;
                }
                throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
            } catch (IOException e) {
                throw f(e);
            }
        }
    }

    public c(@NotNull e call, @NotNull q eventListener, @NotNull d finder, @NotNull yy1.d dVar) {
        kotlin.jvm.internal.i.f(call, "call");
        kotlin.jvm.internal.i.f(eventListener, "eventListener");
        kotlin.jvm.internal.i.f(finder, "finder");
        this.b = call;
        this.c = eventListener;
        this.d = finder;
        this.e = dVar;
        this.a = dVar.c();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final <E extends IOException> E a(long j, boolean z, boolean z2, E e) {
        if (e != null) {
            c(e);
        }
        q qVar = this.c;
        e call = this.b;
        if (z2) {
            if (e != null) {
                qVar.getClass();
                kotlin.jvm.internal.i.f(call, "call");
            } else {
                qVar.k(call, j);
            }
        }
        if (z) {
            if (e != null) {
                qVar.getClass();
                kotlin.jvm.internal.i.f(call, "call");
            } else {
                qVar.o(call, j);
            }
        }
        return (E) call.e(this, z2, z, e);
    }

    @Nullable
    public final okhttp3.d0.a b(boolean z) throws IOException {
        try {
            okhttp3.d0.a aVarG = this.e.g(z);
            if (aVarG != null) {
                aVarG.m = this;
            }
            return aVarG;
        } catch (IOException e) {
            this.c.getClass();
            e call = this.b;
            kotlin.jvm.internal.i.f(call, "call");
            c(e);
            throw e;
        }
    }

    public final void c(IOException iOException) {
        this.d.c(iOException);
        h hVarC = this.e.c();
        e call = this.b;
        synchronized (hVarC) {
            try {
                kotlin.jvm.internal.i.f(call, "call");
                if (!(iOException instanceof StreamResetException)) {
                    if (!(hVarC.f != null) || (iOException instanceof ConnectionShutdownException)) {
                        hVarC.i = true;
                        if (hVarC.l == 0) {
                            h.e(call.o, hVarC.r, iOException);
                            hVarC.k++;
                        }
                    }
                } else if (((StreamResetException) iOException).errorCode == ErrorCode.REFUSED_STREAM) {
                    int i = hVarC.m + 1;
                    hVarC.m = i;
                    if (i > 1) {
                        hVarC.i = true;
                        hVarC.k++;
                    }
                } else if (((StreamResetException) iOException).errorCode != ErrorCode.CANCEL || !call.l) {
                    hVarC.i = true;
                    hVarC.k++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
