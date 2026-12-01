package yy1;

import gz1.p;
import java.io.IOException;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.l;
import okhttp3.m;
import okhttp3.s;
import okhttp3.t;
import okhttp3.u;
import okhttp3.v;
import okhttp3.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements u {
    public final m a;

    public a(@NotNull m cookieJar) {
        kotlin.jvm.internal.i.f(cookieJar, "cookieJar");
        this.a = cookieJar;
    }

    @Override // okhttp3.u
    @NotNull
    public final d0 a(@NotNull g gVar) throws IOException {
        boolean z;
        e0 e0Var;
        y yVar = gVar.f;
        y.a aVarA = yVar.a();
        c0 c0Var = yVar.e;
        if (c0Var != null) {
            v vVarB = c0Var.b();
            if (vVarB != null) {
                aVarA.c("Content-Type", vVarB.a);
            }
            long jA = c0Var.a();
            if (jA != -1) {
                aVarA.c("Content-Length", String.valueOf(jA));
                aVarA.c.f("Transfer-Encoding");
            } else {
                aVarA.c("Transfer-Encoding", "chunked");
                aVarA.c.f("Content-Length");
            }
        }
        s sVar = yVar.d;
        String strA = sVar.a("Host");
        int i = 0;
        t url = yVar.b;
        if (strA == null) {
            aVarA.c("Host", wy1.d.v(url, false));
        }
        if (sVar.a("Connection") == null) {
            aVarA.c("Connection", "Keep-Alive");
        }
        if (sVar.a("Accept-Encoding") == null && sVar.a("Range") == null) {
            aVarA.c("Accept-Encoding", "gzip");
            z = true;
        } else {
            z = false;
        }
        m mVar = this.a;
        mVar.getClass();
        kotlin.jvm.internal.i.f(url, "url");
        EmptyList emptyList = EmptyList.INSTANCE;
        if (!emptyList.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : emptyList) {
                int i2 = i + 1;
                if (i < 0) {
                    r.l();
                    throw null;
                }
                l lVar = (l) obj;
                if (i > 0) {
                    sb.append("; ");
                }
                sb.append(lVar.a);
                sb.append('=');
                sb.append(lVar.b);
                i = i2;
            }
            String string = sb.toString();
            kotlin.jvm.internal.i.e(string, "StringBuilder().apply(builderAction).toString()");
            aVarA.c("Cookie", string);
        }
        if (sVar.a("User-Agent") == null) {
            aVarA.c("User-Agent", "okhttp/4.9.0");
        }
        d0 d0VarC = gVar.c(aVarA.b());
        s sVar2 = d0VarC.g;
        e.b(mVar, url, sVar2);
        d0.a aVarI = d0VarC.i();
        aVarI.a = yVar;
        if (z) {
            String strA2 = sVar2.a("Content-Encoding");
            if (strA2 == null) {
                strA2 = null;
            }
            if ("gzip".equalsIgnoreCase(strA2) && e.a(d0VarC) && (e0Var = d0VarC.h) != null) {
                p pVar = new p(e0Var.n());
                s.a aVarE = sVar2.e();
                aVarE.f("Content-Encoding");
                aVarE.f("Content-Length");
                aVarI.c(aVarE.d());
                String strA3 = sVar2.a("Content-Type");
                if (strA3 == null) {
                    strA3 = null;
                }
                aVarI.g = new h(strA3, -1L, gz1.s.b(pVar));
            }
        }
        return aVarI.a();
    }
}
