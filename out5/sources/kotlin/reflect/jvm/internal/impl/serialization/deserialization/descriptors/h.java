package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.i0;
import kotlin.reflect.jvm.internal.impl.types.n0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h implements kv1.a {
    public final DeserializedClassDescriptor a;

    public h(DeserializedClassDescriptor deserializedClassDescriptor) {
        this.a = deserializedClassDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.ArrayList] */
    @Override // kv1.a
    public final Object invoke() {
        Object uVar;
        n0 n0VarInvoke;
        Object multiFieldValueClassUnderlyingTypeList;
        DeserializedClassDescriptor deserializedClassDescriptor = this.a;
        if (deserializedClassDescriptor.isInline() || deserializedClassDescriptor.isValue()) {
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = deserializedClassDescriptor.l;
            gw1.d nameResolver = oVar.b;
            DeserializedClassDescriptor$computeValueClassRepresentation$1 deserializedClassDescriptor$computeValueClassRepresentation$1 = new DeserializedClassDescriptor$computeValueClassRepresentation$1(oVar.h);
            DeserializedClassDescriptor$computeValueClassRepresentation$2 deserializedClassDescriptor$computeValueClassRepresentation$2 = new DeserializedClassDescriptor$computeValueClassRepresentation$2(deserializedClassDescriptor);
            ProtoBuf$Class protoBuf$Class = deserializedClassDescriptor.e;
            kotlin.jvm.internal.i.f(protoBuf$Class, "<this>");
            kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
            gw1.h hVar = oVar.d;
            if (protoBuf$Class.getMultiFieldValueClassUnderlyingNameCount() > 0) {
                List<Integer> multiFieldValueClassUnderlyingNameList = protoBuf$Class.getMultiFieldValueClassUnderlyingNameList();
                kotlin.jvm.internal.i.e(multiFieldValueClassUnderlyingNameList, "getMultiFieldValueClassUnderlyingNameList(...)");
                List<Integer> list = multiFieldValueClassUnderlyingNameList;
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
                for (Integer num : list) {
                    kotlin.jvm.internal.i.c(num);
                    arrayList.add(i0.b(nameResolver, num.intValue()));
                }
                Pair pair = new Pair(Integer.valueOf(protoBuf$Class.getMultiFieldValueClassUnderlyingTypeIdCount()), Integer.valueOf(protoBuf$Class.getMultiFieldValueClassUnderlyingTypeCount()));
                if (pair.equals(new Pair(Integer.valueOf(arrayList.size()), 0))) {
                    List<Integer> multiFieldValueClassUnderlyingTypeIdList = protoBuf$Class.getMultiFieldValueClassUnderlyingTypeIdList();
                    kotlin.jvm.internal.i.e(multiFieldValueClassUnderlyingTypeIdList, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
                    List<Integer> list2 = multiFieldValueClassUnderlyingTypeIdList;
                    multiFieldValueClassUnderlyingTypeList = new ArrayList(kotlin.collections.s.m(list2));
                    for (Integer num2 : list2) {
                        kotlin.jvm.internal.i.c(num2);
                        multiFieldValueClassUnderlyingTypeList.add(hVar.a(num2.intValue()));
                    }
                } else {
                    if (!pair.equals(new Pair(0, Integer.valueOf(arrayList.size())))) {
                        throw new IllegalStateException(("class " + i0.b(nameResolver, protoBuf$Class.getFqName()) + " has illegal multi-field value class representation").toString());
                    }
                    multiFieldValueClassUnderlyingTypeList = protoBuf$Class.getMultiFieldValueClassUnderlyingTypeList();
                }
                Pair pair2 = new Pair(arrayList, multiFieldValueClassUnderlyingTypeList);
                List list3 = (List) pair2.component1();
                List list4 = (List) pair2.component2();
                ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(list4));
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    arrayList2.add(deserializedClassDescriptor$computeValueClassRepresentation$1.invoke(it.next()));
                }
                uVar = new kotlin.reflect.jvm.internal.impl.descriptors.a0(kotlin.collections.y.o0(list3, arrayList2));
            } else if (protoBuf$Class.hasInlineClassUnderlyingPropertyName()) {
                kotlin.reflect.jvm.internal.impl.name.f fVarB = i0.b(nameResolver, protoBuf$Class.getInlineClassUnderlyingPropertyName());
                ProtoBuf$Type inlineClassUnderlyingType = protoBuf$Class.hasInlineClassUnderlyingType() ? protoBuf$Class.getInlineClassUnderlyingType() : protoBuf$Class.hasInlineClassUnderlyingTypeId() ? hVar.a(protoBuf$Class.getInlineClassUnderlyingTypeId()) : null;
                if ((inlineClassUnderlyingType == null || (n0VarInvoke = deserializedClassDescriptor$computeValueClassRepresentation$1.invoke(inlineClassUnderlyingType)) == null) && (n0VarInvoke = deserializedClassDescriptor$computeValueClassRepresentation$2.invoke(fVarB)) == null) {
                    throw new IllegalStateException(("cannot determine underlying type for value class " + i0.b(nameResolver, protoBuf$Class.getFqName()) + " with property " + fVarB).toString());
                }
                uVar = new kotlin.reflect.jvm.internal.impl.descriptors.u(fVarB, n0VarInvoke);
            } else {
                uVar = null;
            }
            if (uVar != null) {
                return uVar;
            }
            if (!deserializedClassDescriptor.f.a(1, 5, 1)) {
                kotlin.reflect.jvm.internal.impl.descriptors.c cVarZ = deserializedClassDescriptor.z();
                if (cVarZ == null) {
                    throw new IllegalStateException(("Inline class has no primary constructor: " + deserializedClassDescriptor).toString());
                }
                List<f1> listE = cVarZ.e();
                kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
                kotlin.reflect.jvm.internal.impl.name.f name = ((f1) kotlin.collections.y.G(listE)).getName();
                kotlin.jvm.internal.i.e(name, "getName(...)");
                n0 n0VarE0 = deserializedClassDescriptor.E0(name);
                if (n0VarE0 != null) {
                    return new kotlin.reflect.jvm.internal.impl.descriptors.u(name, n0VarE0);
                }
                throw new IllegalStateException(("Value class has no underlying property: " + deserializedClassDescriptor).toString());
            }
        }
        return null;
    }
}
