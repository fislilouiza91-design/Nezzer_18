package wj1;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f72153a;

    public g(h hVar) {
        this.f72153a = hVar;
    }

    @Override // wj1.l
    public final void a(m mVar, File file, boolean z12) throws IOException {
        h hVar = this.f72153a;
        hVar.f72155b.add(file);
        if (z12) {
            return;
        }
        hVar.f72156c.set(false);
    }
}
