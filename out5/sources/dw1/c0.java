package dw1;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c0 implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ c0(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (this.a) {
            case 0:
                k1.a.C0067a function = (k1.a.C0067a) obj;
                kotlin.jvm.internal.i.f(function, "$this$function");
                h hVar = c1.b;
                String str = (String) obj3;
                function.a(str, hVar);
                function.a((String) obj2, hVar, hVar, hVar);
                function.b(str, hVar);
                return kotlin.l.a;
            default:
                kotlin.reflect.jvm.internal.impl.name.f name = (kotlin.reflect.jvm.internal.impl.name.f) obj;
                kotlin.jvm.internal.i.f(name, "name");
                DeserializedClassDescriptor.c cVar = (DeserializedClassDescriptor.c) obj3;
                ProtoBuf$EnumEntry protoBuf$EnumEntry = (ProtoBuf$EnumEntry) cVar.a.get(name);
                if (protoBuf$EnumEntry == null) {
                    return null;
                }
                DeserializedClassDescriptor deserializedClassDescriptor = (DeserializedClassDescriptor) obj2;
                return tv1.v.D0(deserializedClassDescriptor.l.a.a, deserializedClassDescriptor, name, cVar.c, new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a(deserializedClassDescriptor.l.a.a, new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.o(deserializedClassDescriptor, protoBuf$EnumEntry)), kotlin.reflect.jvm.internal.impl.descriptors.u0.a);
        }
    }
}
