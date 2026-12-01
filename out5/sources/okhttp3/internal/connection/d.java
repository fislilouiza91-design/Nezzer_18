package okhttp3.internal.connection;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.l;
import okhttp3.g0;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.q;
import okhttp3.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    public k.a a;
    public k b;
    public int c;
    public int d;
    public int e;
    public g0 f;
    public final i g;

    @NotNull
    public final okhttp3.a h;
    public final e i;
    public final q j;

    public d(@NotNull i connectionPool, @NotNull okhttp3.a aVar, @NotNull e call, @NotNull q eventListener) {
        kotlin.jvm.internal.i.f(connectionPool, "connectionPool");
        kotlin.jvm.internal.i.f(call, "call");
        kotlin.jvm.internal.i.f(eventListener, "eventListener");
        this.g = connectionPool;
        this.h = aVar;
        this.i = call;
        this.j = eventListener;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x012d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0147  */
    /* JADX WARN: Code duplicated, block: B:99:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final h a(int i, int i2, int i3, boolean z, boolean z2) throws IOException {
        g0 g0Var;
        k.a aVar;
        k kVar;
        k.a aVarB;
        ArrayList arrayList;
        h hVar;
        Socket socketG;
        while (!this.i.l) {
            h hVar2 = this.i.g;
            if (hVar2 != null) {
                synchronized (hVar2) {
                    try {
                        socketG = (hVar2.i || !b(hVar2.r.a.a)) ? this.i.g() : null;
                        l lVar = l.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.i.g == null) {
                    if (socketG != null) {
                        wy1.d.d(socketG);
                    }
                    this.j.h(this.i, hVar2);
                    this.c = 0;
                    this.d = 0;
                    this.e = 0;
                    if (this.g.a(this.h, this.i, null, false)) {
                        hVar2 = this.i.g;
                        kotlin.jvm.internal.i.c(hVar2);
                        this.j.g(this.i, hVar2);
                    } else {
                        g0Var = this.f;
                        try {
                            if (g0Var != null) {
                                this.f = null;
                            } else {
                                aVar = this.a;
                                if (aVar == null && aVar.a()) {
                                    k.a aVar2 = this.a;
                                    kotlin.jvm.internal.i.c(aVar2);
                                    if (!aVar2.a()) {
                                        throw new NoSuchElementException();
                                    }
                                    int i4 = aVar2.a;
                                    aVar2.a = i4 + 1;
                                    g0Var = (g0) aVar2.b.get(i4);
                                } else {
                                    kVar = this.b;
                                    if (kVar == null) {
                                        okhttp3.a aVar3 = this.h;
                                        e eVar = this.i;
                                        kVar = new k(aVar3, eVar.o.B, eVar, this.j);
                                        this.b = kVar;
                                    }
                                    aVarB = kVar.b();
                                    this.a = aVarB;
                                    arrayList = aVarB.b;
                                    if (!this.i.l) {
                                        throw new IOException("Canceled");
                                    }
                                    if (this.g.a(this.h, this.i, arrayList, false)) {
                                        hVar2 = this.i.g;
                                        kotlin.jvm.internal.i.c(hVar2);
                                        this.j.g(this.i, hVar2);
                                    } else {
                                        if (aVarB.a()) {
                                            throw new NoSuchElementException();
                                        }
                                        int i5 = aVarB.a;
                                        aVarB.a = i5 + 1;
                                        g0Var = (g0) aVarB.b.get(i5);
                                        hVar = new h(this.g, g0Var);
                                        this.i.n = hVar;
                                        hVar.d(i, i2, i3, z, this.i, this.j);
                                        this.i.n = null;
                                        this.i.o.B.a(hVar.r);
                                        if (this.g.a(this.h, this.i, arrayList, true)) {
                                            hVar2 = this.i.g;
                                            kotlin.jvm.internal.i.c(hVar2);
                                            this.f = g0Var;
                                            Socket socket = hVar.c;
                                            kotlin.jvm.internal.i.c(socket);
                                            wy1.d.d(socket);
                                            this.j.g(this.i, hVar2);
                                        } else {
                                            synchronized (hVar) {
                                                i iVar = this.g;
                                                iVar.getClass();
                                                byte[] bArr = wy1.d.a;
                                                iVar.d.add(hVar);
                                                iVar.b.c(iVar.c, 0L);
                                                this.i.a(hVar);
                                                l lVar2 = l.a;
                                            }
                                            this.j.g(this.i, hVar);
                                            hVar2 = hVar;
                                        }
                                    }
                                }
                            }
                            hVar.d(i, i2, i3, z, this.i, this.j);
                            this.i.n = null;
                            this.i.o.B.a(hVar.r);
                            if (this.g.a(this.h, this.i, arrayList, true)) {
                                hVar2 = this.i.g;
                                kotlin.jvm.internal.i.c(hVar2);
                                this.f = g0Var;
                                Socket socket2 = hVar.c;
                                kotlin.jvm.internal.i.c(socket2);
                                wy1.d.d(socket2);
                                this.j.g(this.i, hVar2);
                            } else {
                                synchronized (hVar) {
                                    i iVar2 = this.g;
                                    iVar2.getClass();
                                    byte[] bArr2 = wy1.d.a;
                                    iVar2.d.add(hVar);
                                    iVar2.b.c(iVar2.c, 0L);
                                    this.i.a(hVar);
                                    l lVar3 = l.a;
                                    this.j.g(this.i, hVar);
                                    hVar2 = hVar;
                                }
                            }
                        } catch (Throwable th2) {
                            this.i.n = null;
                            throw th2;
                        }
                        arrayList = null;
                        hVar = new h(this.g, g0Var);
                        this.i.n = hVar;
                    }
                } else if (socketG != null) {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                this.c = 0;
                this.d = 0;
                this.e = 0;
                if (this.g.a(this.h, this.i, null, false)) {
                    hVar2 = this.i.g;
                    kotlin.jvm.internal.i.c(hVar2);
                    this.j.g(this.i, hVar2);
                } else {
                    g0Var = this.f;
                    if (g0Var != null) {
                        this.f = null;
                    } else {
                        aVar = this.a;
                        if (aVar == null) {
                        }
                        kVar = this.b;
                        if (kVar == null) {
                            okhttp3.a aVar4 = this.h;
                            e eVar2 = this.i;
                            kVar = new k(aVar4, eVar2.o.B, eVar2, this.j);
                            this.b = kVar;
                        }
                        aVarB = kVar.b();
                        this.a = aVarB;
                        arrayList = aVarB.b;
                        if (!this.i.l) {
                            throw new IOException("Canceled");
                        }
                        if (this.g.a(this.h, this.i, arrayList, false)) {
                            hVar2 = this.i.g;
                            kotlin.jvm.internal.i.c(hVar2);
                            this.j.g(this.i, hVar2);
                        } else {
                            if (aVarB.a()) {
                                throw new NoSuchElementException();
                            }
                            int i6 = aVarB.a;
                            aVarB.a = i6 + 1;
                            g0Var = (g0) aVarB.b.get(i6);
                            hVar = new h(this.g, g0Var);
                            this.i.n = hVar;
                            hVar.d(i, i2, i3, z, this.i, this.j);
                            this.i.n = null;
                            this.i.o.B.a(hVar.r);
                            if (this.g.a(this.h, this.i, arrayList, true)) {
                                hVar2 = this.i.g;
                                kotlin.jvm.internal.i.c(hVar2);
                                this.f = g0Var;
                                Socket socket3 = hVar.c;
                                kotlin.jvm.internal.i.c(socket3);
                                wy1.d.d(socket3);
                                this.j.g(this.i, hVar2);
                            } else {
                                synchronized (hVar) {
                                    i iVar3 = this.g;
                                    iVar3.getClass();
                                    byte[] bArr3 = wy1.d.a;
                                    iVar3.d.add(hVar);
                                    iVar3.b.c(iVar3.c, 0L);
                                    this.i.a(hVar);
                                    l lVar4 = l.a;
                                    this.j.g(this.i, hVar);
                                    hVar2 = hVar;
                                }
                            }
                        }
                    }
                    arrayList = null;
                    hVar = new h(this.g, g0Var);
                    this.i.n = hVar;
                    hVar.d(i, i2, i3, z, this.i, this.j);
                    this.i.n = null;
                    this.i.o.B.a(hVar.r);
                    if (this.g.a(this.h, this.i, arrayList, true)) {
                        hVar2 = this.i.g;
                        kotlin.jvm.internal.i.c(hVar2);
                        this.f = g0Var;
                        Socket socket4 = hVar.c;
                        kotlin.jvm.internal.i.c(socket4);
                        wy1.d.d(socket4);
                        this.j.g(this.i, hVar2);
                    } else {
                        synchronized (hVar) {
                            i iVar4 = this.g;
                            iVar4.getClass();
                            byte[] bArr4 = wy1.d.a;
                            iVar4.d.add(hVar);
                            iVar4.b.c(iVar4.c, 0L);
                            this.i.a(hVar);
                            l lVar5 = l.a;
                            this.j.g(this.i, hVar);
                            hVar2 = hVar;
                        }
                    }
                }
            }
            if (hVar2.k(z2)) {
                return hVar2;
            }
            hVar2.m();
            if (this.f == null) {
                k.a aVar5 = this.a;
                if (aVar5 != null ? aVar5.a() : true) {
                    continue;
                } else {
                    k kVar2 = this.b;
                    if (!(kVar2 != null ? kVar2.a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
        throw new IOException("Canceled");
    }

    public final boolean b(@NotNull t url) {
        kotlin.jvm.internal.i.f(url, "url");
        t tVar = this.h.a;
        return url.f == tVar.f && kotlin.jvm.internal.i.a(url.e, tVar.e);
    }

    public final void c(@NotNull IOException e) {
        kotlin.jvm.internal.i.f(e, "e");
        this.f = null;
        if ((e instanceof StreamResetException) && ((StreamResetException) e).errorCode == ErrorCode.REFUSED_STREAM) {
            this.c++;
        } else if (e instanceof ConnectionShutdownException) {
            this.d++;
        } else {
            this.e++;
        }
    }
}
