package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements kv1.a {
    public final DeserializedClassDescriptor a;

    public d(DeserializedClassDescriptor deserializedClassDescriptor) {
        this.a = deserializedClassDescriptor;
    }

    @Override // kv1.a
    public final Object invoke() {
        Object next;
        kotlin.reflect.jvm.internal.impl.descriptors.q qVar;
        DeserializedClassDescriptor deserializedClassDescriptor = this.a;
        if (!deserializedClassDescriptor.k.isSingleton()) {
            List<ProtoBuf$Constructor> constructorList = deserializedClassDescriptor.e.getConstructorList();
            kotlin.jvm.internal.i.e(constructorList, "getConstructorList(...)");
            Iterator<T> it = constructorList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (gw1.b.n.c(((ProtoBuf$Constructor) next).getFlags()).booleanValue());
            ProtoBuf$Constructor protoBuf$Constructor = (ProtoBuf$Constructor) next;
            if (protoBuf$Constructor != null) {
                return deserializedClassDescriptor.l.i.d(protoBuf$Constructor, true);
            }
            return null;
        }
        iw1.g.a aVar = new iw1.g.a(deserializedClassDescriptor, null, rv1.g.a.a, true, CallableMemberDescriptor.Kind.DECLARATION, u0.a);
        List list = Collections.EMPTY_LIST;
        int i = iw1.h.a;
        ClassKind classKind = ClassKind.ENUM_CLASS;
        ClassKind classKind2 = deserializedClassDescriptor.k;
        if (classKind2 == classKind || classKind2.isSingleton()) {
            qVar = kotlin.reflect.jvm.internal.impl.descriptors.p.a;
            if (qVar == null) {
                iw1.h.a(49);
                throw null;
            }
        } else if (iw1.h.q(deserializedClassDescriptor)) {
            qVar = kotlin.reflect.jvm.internal.impl.descriptors.p.a;
            if (qVar == null) {
                iw1.h.a(51);
                throw null;
            }
        } else if (iw1.h.k(deserializedClassDescriptor)) {
            qVar = kotlin.reflect.jvm.internal.impl.descriptors.p.k;
            if (qVar == null) {
                iw1.h.a(52);
                throw null;
            }
        } else {
            qVar = kotlin.reflect.jvm.internal.impl.descriptors.p.e;
            if (qVar == null) {
                iw1.h.a(53);
                throw null;
            }
        }
        aVar.O0(list, qVar);
        aVar.L0(deserializedClassDescriptor.n());
        return aVar;
    }
}
