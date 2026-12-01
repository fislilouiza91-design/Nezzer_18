package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.i0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements kv1.a {
    public final DeserializedClassDescriptor a;

    public g(DeserializedClassDescriptor deserializedClassDescriptor) {
        this.a = deserializedClassDescriptor;
    }

    @Override // kv1.a
    public final Object invoke() {
        DeserializedClassDescriptor deserializedClassDescriptor = this.a;
        deserializedClassDescriptor.getClass();
        Modality modality = Modality.SEALED;
        Modality modality2 = deserializedClassDescriptor.i;
        if (modality2 != modality) {
            return EmptyList.INSTANCE;
        }
        List<Integer> sealedSubclassFqNameList = deserializedClassDescriptor.e.getSealedSubclassFqNameList();
        kotlin.jvm.internal.i.c(sealedSubclassFqNameList);
        if (sealedSubclassFqNameList.isEmpty()) {
            if (modality2 != modality) {
                return EmptyList.INSTANCE;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            kotlin.reflect.jvm.internal.impl.descriptors.i iVar = deserializedClassDescriptor.q;
            if (iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d0) {
                iw1.b.a(deserializedClassDescriptor, linkedHashSet, ((kotlin.reflect.jvm.internal.impl.descriptors.d0) iVar).l(), false);
            }
            nw1.j jVarN = deserializedClassDescriptor.N();
            kotlin.jvm.internal.i.e(jVarN, "getUnsubstitutedInnerClassesScope(...)");
            iw1.b.a(deserializedClassDescriptor, linkedHashSet, jVarN, true);
            return kotlin.collections.y.e0(linkedHashSet, new iw1.a());
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : sealedSubclassFqNameList) {
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = deserializedClassDescriptor.l;
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.m mVar = oVar.a;
            kotlin.jvm.internal.i.c(num);
            kotlin.reflect.jvm.internal.impl.descriptors.d dVarB = mVar.b(i0.a(oVar.b, num.intValue()));
            if (dVarB != null) {
                arrayList.add(dVarB);
            }
        }
        return arrayList;
    }
}
