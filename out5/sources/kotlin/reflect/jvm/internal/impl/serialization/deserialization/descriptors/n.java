package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.i0;
import kotlin.reflect.jvm.internal.impl.types.e0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ n(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                DeserializedClassDescriptor.c cVar = (DeserializedClassDescriptor.c) this.b;
                cVar.getClass();
                HashSet hashSet = new HashSet();
                DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
                Iterator<e0> it = deserializedClassDescriptor.n.getSupertypes().iterator();
                while (it.hasNext()) {
                    for (kotlin.reflect.jvm.internal.impl.descriptors.i iVar : nw1.m.a.a(it.next().l(), null, 3)) {
                        if ((iVar instanceof t0) || (iVar instanceof n0)) {
                            hashSet.add(((CallableMemberDescriptor) iVar).getName());
                        }
                    }
                }
                ProtoBuf$Class protoBuf$Class = deserializedClassDescriptor.e;
                List<ProtoBuf$Function> functionList = protoBuf$Class.getFunctionList();
                kotlin.jvm.internal.i.e(functionList, "getFunctionList(...)");
                Iterator<T> it2 = functionList.iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = deserializedClassDescriptor.l;
                    if (!zHasNext) {
                        List<ProtoBuf$Property> propertyList = protoBuf$Class.getPropertyList();
                        kotlin.jvm.internal.i.e(propertyList, "getPropertyList(...)");
                        Iterator<T> it3 = propertyList.iterator();
                        while (it3.hasNext()) {
                            hashSet.add(i0.b(oVar.b, ((ProtoBuf$Property) it3.next()).getName()));
                        }
                        return o0.c(hashSet, hashSet);
                    }
                    hashSet.add(i0.b(oVar.b, ((ProtoBuf$Function) it2.next()).getName()));
                }
                break;
            default:
                nw1.o oVar2 = (nw1.o) this.b;
                return oVar2.c ? kotlin.collections.r.h(iw1.g.e(oVar2.b)) : EmptyList.INSTANCE;
        }
    }
}
