package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r0 implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ r0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                return (nw1.j) s0Var.b.invoke(s0Var.c);
            case 1:
                DeserializedClassDescriptor.a aVar = (DeserializedClassDescriptor.a) this.b;
                return aVar.g.e(aVar.j);
            default:
                nw1.j jVar = (nw1.j) ((kv1.a) this.b).invoke();
                return jVar instanceof nw1.a ? ((nw1.a) jVar).h() : jVar;
        }
    }
}
