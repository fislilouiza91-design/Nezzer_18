package dw1;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ q(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                k1.a.C0067a function = (k1.a.C0067a) obj;
                kotlin.jvm.internal.i.f(function, "$this$function");
                function.a((String) obj2, c1.b);
                return kotlin.l.a;
            default:
                ProtoBuf$Type it = (ProtoBuf$Type) obj;
                kotlin.jvm.internal.i.f(it, "it");
                return gw1.g.a(it, ((TypeDeserializer) obj2).a.d);
        }
    }
}
