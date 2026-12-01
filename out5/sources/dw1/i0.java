package dw1;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i0 implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ i0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0045  */
    @Override // kv1.l
    public final Object invoke(Object obj) {
        Collection<ProtoBuf$Property> collection;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                k1.a.C0067a function = (k1.a.C0067a) obj;
                kotlin.jvm.internal.i.f(function, "$this$function");
                function.b((String) obj2, c1.b, c1.c);
                return kotlin.l.a;
            case 1:
                kotlin.jvm.internal.i.f((CallableMemberDescriptor) obj, "it");
                return Boolean.valueOf(SpecialGenericSignatures.i.containsKey(kotlin.reflect.jvm.internal.impl.load.kotlin.a0.b((kotlin.reflect.jvm.internal.impl.descriptors.t0) obj2)));
            default:
                kotlin.reflect.jvm.internal.impl.name.f it = (kotlin.reflect.jvm.internal.impl.name.f) obj;
                kotlin.jvm.internal.i.f(it, "it");
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.b bVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.b) obj2;
                LinkedHashMap linkedHashMap = bVar.b;
                kotlin.reflect.jvm.internal.impl.protobuf.o<ProtoBuf$Property> PARSER = ProtoBuf$Property.PARSER;
                kotlin.jvm.internal.i.e(PARSER, "PARSER");
                byte[] bArr = (byte[]) linkedHashMap.get(it);
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t tVar = kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.this;
                if (bArr != null) {
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.b.a aVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.b.a(PARSER, new ByteArrayInputStream(bArr), tVar);
                    List listL = kotlin.sequences.v.l(new kotlin.sequences.a(new kotlin.sequences.g(aVar, new kotlin.sequences.o(aVar))));
                    if (listL != null) {
                        collection = listL;
                    } else {
                        collection = EmptyList.INSTANCE;
                    }
                } else {
                    collection = EmptyList.INSTANCE;
                }
                ArrayList arrayList = new ArrayList(collection.size());
                for (ProtoBuf$Property protoBuf$Property : collection) {
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.h0 h0Var = tVar.b.i;
                    kotlin.jvm.internal.i.c(protoBuf$Property);
                    arrayList.add(h0Var.f(protoBuf$Property));
                }
                tVar.k(arrayList, it);
                return xw1.a.b(arrayList);
        }
    }
}
