package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.h0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.i0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.m0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.n0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u implements kv1.l {
    public final t.b a;

    public u(t.b bVar) {
        this.a = bVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    @Override // kv1.l
    public final Object invoke(Object obj) throws IOException {
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar;
        ProtoBuf$Type protoBuf$TypeA;
        ProtoBuf$Type protoBuf$TypeA2;
        kotlin.reflect.jvm.internal.impl.name.f it = (kotlin.reflect.jvm.internal.impl.name.f) obj;
        kotlin.jvm.internal.i.f(it, "it");
        t.b bVar = this.a;
        byte[] bArr = (byte[]) bVar.c.get(it);
        if (bArr == null) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        t tVar = t.this;
        ProtoBuf$TypeAlias proto = ProtoBuf$TypeAlias.parseDelimitedFrom(byteArrayInputStream, tVar.b.a.p);
        if (proto == null) {
            return null;
        }
        h0 h0Var = tVar.b.i;
        h0Var.getClass();
        kotlin.jvm.internal.i.f(proto, "proto");
        List<ProtoBuf$Annotation> annotationList = proto.getAnnotationList();
        kotlin.jvm.internal.i.e(annotationList, "getAnnotationList(...)");
        List<ProtoBuf$Annotation> list = annotationList;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
        Iterator<T> it2 = list.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            oVar = h0Var.a;
            if (!zHasNext) {
                break;
            }
            ProtoBuf$Annotation protoBuf$Annotation = (ProtoBuf$Annotation) it2.next();
            kotlin.jvm.internal.i.c(protoBuf$Annotation);
            arrayList.add(h0Var.b.a(protoBuf$Annotation, oVar.b));
        }
        rv1.g hVar = arrayList.isEmpty() ? rv1.g.a.a : new rv1.h(arrayList);
        kotlin.reflect.jvm.internal.impl.descriptors.n nVarA = m0.a((ProtoBuf$Visibility) gw1.b.d.c(proto.getFlags()));
        LockBasedStorageManager lockBasedStorageManager = oVar.a.a;
        kotlin.reflect.jvm.internal.impl.name.f fVarB = i0.b(oVar.b, proto.getName());
        gw1.h hVar2 = oVar.d;
        a0 a0Var = new a0(lockBasedStorageManager, oVar.c, hVar, fVarB, nVarA, proto, oVar.b, hVar2, oVar.e, oVar.g);
        List<ProtoBuf$TypeParameter> typeParameterList = proto.getTypeParameterList();
        kotlin.jvm.internal.i.e(typeParameterList, "getTypeParameterList(...)");
        TypeDeserializer typeDeserializer = oVar.a(a0Var, typeParameterList, oVar.b, oVar.d, oVar.e, oVar.f).h;
        List<z0> listB = typeDeserializer.b();
        if (proto.hasUnderlyingType()) {
            protoBuf$TypeA = proto.getUnderlyingType();
            kotlin.jvm.internal.i.e(protoBuf$TypeA, "getUnderlyingType(...)");
        } else {
            if (!proto.hasUnderlyingTypeId()) {
                throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
            }
            protoBuf$TypeA = hVar2.a(proto.getUnderlyingTypeId());
        }
        n0 n0VarD = typeDeserializer.d(protoBuf$TypeA, false);
        if (proto.hasExpandedType()) {
            protoBuf$TypeA2 = proto.getExpandedType();
            kotlin.jvm.internal.i.e(protoBuf$TypeA2, "getExpandedType(...)");
        } else {
            if (!proto.hasExpandedTypeId()) {
                throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
            }
            protoBuf$TypeA2 = hVar2.a(proto.getExpandedTypeId());
        }
        a0Var.D0(listB, n0VarD, typeDeserializer.d(protoBuf$TypeA2, false));
        return a0Var;
    }
}
