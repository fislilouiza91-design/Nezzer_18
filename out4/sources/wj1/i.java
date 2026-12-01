package wj1;

import java.io.IOException;
import java.util.HashSet;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements k {
    public final /* synthetic */ HashSet a;
    public final /* synthetic */ r b;
    public final /* synthetic */ n c;

    public i(n nVar, HashSet hashSet, r rVar) {
        this.c = nVar;
        this.a = hashSet;
        this.b = rVar;
    }

    @Override // wj1.k
    public final void a(ZipFile zipFile, HashSet hashSet) throws IOException {
        HashSet hashSet2 = new HashSet();
        r rVar = this.b;
        this.c.c(rVar, hashSet, new j(hashSet2, rVar, zipFile));
        this.a.addAll(hashSet2);
    }
}
