package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements kv1.a {
    public final DeserializedClassDescriptor a;

    public e(DeserializedClassDescriptor deserializedClassDescriptor) {
        this.a = deserializedClassDescriptor;
    }

    @Override // kv1.a
    public final Object invoke() {
        DeserializedClassDescriptor deserializedClassDescriptor = this.a;
        List<ProtoBuf$Constructor> constructorList = deserializedClassDescriptor.e.getConstructorList();
        kotlin.jvm.internal.i.e(constructorList, "getConstructorList(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : constructorList) {
            if (gw1.b.n.c(((ProtoBuf$Constructor) obj).getFlags()).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = deserializedClassDescriptor.l;
            if (!zHasNext) {
                return kotlin.collections.y.V(kotlin.collections.y.V(arrayList2, kotlin.collections.r.h(deserializedClassDescriptor.z())), oVar.a.n.c(deserializedClassDescriptor));
            }
            ProtoBuf$Constructor protoBuf$Constructor = (ProtoBuf$Constructor) it.next();
            h0 h0Var = oVar.i;
            kotlin.jvm.internal.i.c(protoBuf$Constructor);
            arrayList2.add(h0Var.d(protoBuf$Constructor, false));
        }
    }
}
