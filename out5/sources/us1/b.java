package us1;

import java.io.IOException;
import okhttp3.d0;
import okhttp3.u;
import yy1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements u {
    @Override // okhttp3.u
    public final d0 a(g gVar) throws IOException {
        d0 d0VarC = gVar.c(gVar.f);
        if (d0VarC.e != 403) {
            return d0VarC;
        }
        d0.a aVarI = d0VarC.i();
        aVarI.c = 401;
        aVarI.d = "Unauthorized";
        return aVarI.a();
    }
}
