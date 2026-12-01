package gf1;

import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class d implements gf1.a.InterfaceC0559a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f53653a;

    public interface a {
        File a();
    }

    public d(a aVar) {
        this.f53653a = aVar;
    }

    @Override // gf1.a.InterfaceC0559a
    public gf1.a build() {
        File fileA = this.f53653a.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return new e(fileA, 262144000L);
        }
        return null;
    }
}
