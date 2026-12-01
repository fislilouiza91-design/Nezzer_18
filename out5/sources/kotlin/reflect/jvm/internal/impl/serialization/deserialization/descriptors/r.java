package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ r(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return kotlin.collections.y.m0((Iterable) ((kv1.a) this.b).invoke());
            default:
                nw1.q qVar = (nw1.q) this.b;
                return qVar.h(nw1.m.a.a(qVar.b, null, 3));
        }
    }
}
