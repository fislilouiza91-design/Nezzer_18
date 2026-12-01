package yy1;

import gz1.s;
import gz1.x;
import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.q;
import okhttp3.u;
import okhttp3.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements u {
    /* JADX WARN: Code duplicated, block: B:28:0x00a7 A[PHI: r9
      0x00a7: PHI (r9v4 okhttp3.d0$a) = (r9v3 okhttp3.d0$a), (r9v12 okhttp3.d0$a) binds: [B:24:0x0096, B:26:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0133  */
    @Override // okhttp3.u
    @NotNull
    public final d0 a(@NotNull g gVar) throws Throwable {
        String str;
        boolean z;
        d0.a aVarB;
        boolean z2;
        boolean z3;
        okhttp3.internal.connection.c cVar = gVar.e;
        kotlin.jvm.internal.i.c(cVar);
        q qVar = cVar.c;
        okhttp3.internal.connection.e call = cVar.b;
        d dVar = cVar.e;
        y yVar = gVar.f;
        c0 c0Var = yVar.e;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            qVar.n(call);
            dVar.f(yVar);
            qVar.m(call, yVar);
            boolean zA = f.a(yVar.c);
            boolean z4 = true;
            okhttp3.internal.connection.h hVar = cVar.a;
            if (!zA || c0Var == null) {
                str = null;
                z = false;
                call.e(cVar, true, false, null);
                aVarB = null;
            } else {
                if ("100-continue".equalsIgnoreCase(yVar.d.a("Expect"))) {
                    try {
                        dVar.h();
                        aVarB = cVar.b(true);
                        qVar.r(call);
                        z3 = false;
                    } catch (IOException e) {
                        qVar.getClass();
                        kotlin.jvm.internal.i.f(call, "call");
                        cVar.c(e);
                        throw e;
                    }
                } else {
                    aVarB = null;
                    z3 = true;
                }
                if (aVarB == null) {
                    c0 c0Var2 = yVar.e;
                    kotlin.jvm.internal.i.c(c0Var2);
                    long jA = c0Var2.a();
                    qVar.l(call);
                    x xVarA = s.a(new okhttp3.internal.connection.c.a(cVar, dVar.e(yVar, jA), jA));
                    c0Var.d(xVarA);
                    xVarA.close();
                } else {
                    call.e(cVar, true, false, null);
                    if (hVar.f == null) {
                        dVar.c().m();
                    }
                }
                z4 = z3;
                str = null;
                z = false;
            }
            try {
                dVar.a();
                if (aVarB == null) {
                    aVarB = cVar.b(z);
                    kotlin.jvm.internal.i.c(aVarB);
                    if (z4) {
                        qVar.r(call);
                        z2 = false;
                    } else {
                        z2 = z4;
                    }
                } else {
                    z2 = z4;
                }
                aVarB.a = yVar;
                aVarB.e = hVar.d;
                aVarB.k = jCurrentTimeMillis;
                aVarB.l = System.currentTimeMillis();
                d0 d0VarA = aVarB.a();
                int i = d0VarA.e;
                if (i == 100) {
                    d0.a aVarB2 = cVar.b(false);
                    kotlin.jvm.internal.i.c(aVarB2);
                    if (z2) {
                        qVar.r(call);
                    }
                    aVarB2.a = yVar;
                    aVarB2.e = hVar.d;
                    aVarB2.k = jCurrentTimeMillis;
                    aVarB2.l = System.currentTimeMillis();
                    d0VarA = aVarB2.a();
                    i = d0VarA.e;
                }
                qVar.q(call, d0VarA);
                d0.a aVarI = d0VarA.i();
                try {
                    String strA = d0VarA.g.a("Content-Type");
                    if (strA == null) {
                        strA = str;
                    }
                    long jD = dVar.d(d0VarA);
                    aVarI.g = new h(strA, jD, s.b(new okhttp3.internal.connection.c.b(cVar, dVar.b(d0VarA), jD)));
                    d0 d0VarA2 = aVarI.a();
                    if ("close".equalsIgnoreCase(d0VarA2.b.d.a("Connection"))) {
                        dVar.c().m();
                    } else {
                        String strA2 = d0VarA2.g.a("Connection");
                        if (strA2 == null) {
                            strA2 = str;
                        }
                        if ("close".equalsIgnoreCase(strA2)) {
                            dVar.c().m();
                        }
                    }
                    if (i == 204 || i == 205) {
                        e0 e0Var = d0VarA2.h;
                        if ((e0Var != null ? e0Var.h() : -1L) > 0) {
                            StringBuilder sbA = androidx.core.app.q.a(i, "HTTP ", " had non-zero Content-Length: ");
                            sbA.append(e0Var != null ? Long.valueOf(e0Var.h()) : str);
                            throw new ProtocolException(sbA.toString());
                        }
                    }
                    return d0VarA2;
                } catch (IOException e2) {
                    kotlin.jvm.internal.i.f(call, "call");
                    cVar.c(e2);
                    throw e2;
                }
            } catch (IOException e3) {
                kotlin.jvm.internal.i.f(call, "call");
                cVar.c(e3);
                throw e3;
            }
        } catch (IOException e4) {
            qVar.getClass();
            kotlin.jvm.internal.i.f(call, "call");
            cVar.c(e4);
            throw e4;
        }
    }
}
