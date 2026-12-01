package wj1;

import java.io.IOException;
import java.util.HashSet;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashSet f72158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f72159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f72160c;

    public i(n nVar, HashSet hashSet, r rVar) {
        this.f72160c = nVar;
        this.f72158a = hashSet;
        this.f72159b = rVar;
    }

    @Override // wj1.k
    public final void a(ZipFile zipFile, HashSet hashSet) throws IOException {
        HashSet hashSet2 = new HashSet();
        r rVar = this.f72159b;
        this.f72160c.c(rVar, hashSet, new j(hashSet2, rVar, zipFile));
        this.f72158a.addAll(hashSet2);
    }
}
