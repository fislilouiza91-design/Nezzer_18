package gf1;

import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class d implements gf1.a.InterfaceC0074a {
    public final a a;

    public interface a {
        File a();
    }

    public d(a aVar) {
        this.a = aVar;
    }

    @Override // gf1.a.InterfaceC0074a
    public gf1.a build() {
        File fileA = this.a.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return new e(fileA, 262144000L);
        }
        return null;
    }
}
