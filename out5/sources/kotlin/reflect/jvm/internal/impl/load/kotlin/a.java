package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements kv1.l {
    public final e a;

    public a(e eVar) {
        this.a = eVar;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        v kotlinClass = (v) obj;
        kotlin.jvm.internal.i.f(kotlinClass, "kotlinClass");
        e eVar = this.a;
        eVar.getClass();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        kotlinClass.a(new d(eVar, map, kotlinClass, map2));
        return new h(map, map2, map3);
    }
}
