package wj1;

import java.io.IOException;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements k {
    public final /* synthetic */ r a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ n d;

    public h(n nVar, r rVar, HashSet hashSet, AtomicBoolean atomicBoolean) {
        this.d = nVar;
        this.a = rVar;
        this.b = hashSet;
        this.c = atomicBoolean;
    }

    @Override // wj1.k
    public final void a(ZipFile zipFile, HashSet hashSet) throws IOException {
        this.d.c(this.a, hashSet, new g(this));
    }
}
