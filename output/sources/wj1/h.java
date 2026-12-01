package wj1;

import java.io.IOException;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f72154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashSet f72155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f72156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f72157d;

    public h(n nVar, r rVar, HashSet hashSet, AtomicBoolean atomicBoolean) {
        this.f72157d = nVar;
        this.f72154a = rVar;
        this.f72155b = hashSet;
        this.f72156c = atomicBoolean;
    }

    @Override // wj1.k
    public final void a(ZipFile zipFile, HashSet hashSet) throws IOException {
        this.f72157d.c(this.f72154a, hashSet, new g(this));
    }
}
