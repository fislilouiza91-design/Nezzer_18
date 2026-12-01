package nh1;

import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements kh1.d {
    public final Set<kh1.b> a;
    public final j b;
    public final v c;

    public t(Set set, j jVar, v vVar) {
        this.a = set;
        this.b = jVar;
        this.c = vVar;
    }

    @Override // kh1.d
    public final u a(kh1.b bVar, android.taobao.windvane.jsbridge.api.a aVar) {
        Set<kh1.b> set = this.a;
        if (set.contains(bVar)) {
            return new u(this.b, bVar, aVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, set));
    }
}
