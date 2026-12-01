package dw1;

import java.io.ByteArrayInputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h0 implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ h0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:9:0x0047  */
    @Override // kv1.l
    public final Object invoke(Object obj) {
        boolean zEquals;
        Collection<ProtoBuf$Function> collection;
        Object obj2 = this.b;
        boolean z = true;
        switch (this.a) {
            case 0:
                k1.a.C0067a function = (k1.a.C0067a) obj;
                kotlin.jvm.internal.i.f(function, "$this$function");
                h hVar = c1.b;
                String str = (String) obj2;
                function.a(str, hVar);
                function.a(str, hVar);
                function.b(str, c1.a);
                return kotlin.l.a;
            case 1:
                Method method = (Method) obj;
                if (method.isSynthetic()) {
                    z = false;
                } else if (((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o) obj2).a.isEnum()) {
                    String name = method.getName();
                    if (kotlin.jvm.internal.i.a(name, "values")) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        kotlin.jvm.internal.i.e(parameterTypes, "getParameterTypes(...)");
                        if (parameterTypes.length == 0) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (kotlin.jvm.internal.i.a(name, "valueOf")) {
                        zEquals = Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
                    } else {
                        zEquals = false;
                    }
                    if (zEquals) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            default:
                kotlin.reflect.jvm.internal.impl.name.f it = (kotlin.reflect.jvm.internal.impl.name.f) obj;
                kotlin.jvm.internal.i.f(it, "it");
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.b bVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t.b) obj2;
                LinkedHashMap linkedHashMap = bVar.a;
                kotlin.reflect.jvm.internal.impl.protobuf.o<ProtoBuf$Function> PARSER = ProtoBuf$Function.PARSER;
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
                for (ProtoBuf$Function protoBuf$Function : collection) {
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.h0 h0Var = tVar.b.i;
                    kotlin.jvm.internal.i.c(protoBuf$Function);
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.z zVarE = h0Var.e(protoBuf$Function);
                    if (!tVar.r(zVarE)) {
                        zVarE = null;
                    }
                    if (zVarE != null) {
                        arrayList.add(zVarE);
                    }
                }
                tVar.j(arrayList, it);
                return xw1.a.b(arrayList);
        }
    }
}
