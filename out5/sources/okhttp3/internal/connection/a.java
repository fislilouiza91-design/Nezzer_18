package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.l;
import okhttp3.d0;
import okhttp3.u;
import okhttp3.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements u {
    public static final a a = new a();

    @Override // okhttp3.u
    @NotNull
    public final d0 a(@NotNull yy1.g gVar) throws IOException {
        e eVar = gVar.b;
        eVar.getClass();
        synchronized (eVar) {
            if (!eVar.k) {
                throw new IllegalStateException("released");
            }
            if (eVar.j) {
                throw new IllegalStateException("Check failed.");
            }
            if (eVar.i) {
                throw new IllegalStateException("Check failed.");
            }
            l lVar = l.a;
        }
        d dVar = eVar.f;
        kotlin.jvm.internal.i.c(dVar);
        x client = eVar.o;
        kotlin.jvm.internal.i.f(client, "client");
        try {
            c cVar = new c(eVar, eVar.b, dVar, dVar.a(gVar.g, gVar.h, gVar.i, client.f, !kotlin.jvm.internal.i.a(gVar.f.c, "GET")).l(client, gVar));
            eVar.h = cVar;
            eVar.m = cVar;
            synchronized (eVar) {
                eVar.i = true;
                eVar.j = true;
            }
            if (eVar.l) {
                throw new IOException("Canceled");
            }
            return yy1.g.b(gVar, 0, cVar, null, 61).c(gVar.f);
        } catch (IOException e) {
            dVar.c(e);
            throw new RouteException(e);
        } catch (RouteException e2) {
            dVar.c(e2.getLastConnectException());
            throw e2;
        }
    }
}
