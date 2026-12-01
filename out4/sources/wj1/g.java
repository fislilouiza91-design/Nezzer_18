package wj1;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements l {
    public final /* synthetic */ h a;

    public g(h hVar) {
        this.a = hVar;
    }

    @Override // wj1.l
    public final void a(m mVar, File file, boolean z) throws IOException {
        h hVar = this.a;
        hVar.b.add(file);
        if (z) {
            return;
        }
        hVar.c.set(false);
    }
}
