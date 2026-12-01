package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.q0;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$MemberKind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import org.jetbrains.annotations.NotNull;
import tv1.x0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nMemberDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemberDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/MemberDeserializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,371:1\n1#2:372\n1#2:391\n1573#3:373\n1604#3,4:374\n1583#3,11:378\n1878#3,2:389\n1880#3:392\n1594#3:393\n1563#3:394\n1634#3,3:395\n1573#3:398\n1604#3,4:399\n*S KotlinDebug\n*F\n+ 1 MemberDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/MemberDeserializer\n*L\n215#1:391\n63#1:373\n63#1:374,4\n215#1:378,11\n215#1:389,2\n215#1:392\n215#1:393\n243#1:394\n243#1:395,3\n327#1:398\n327#1:399,4\n*E\n"})
public final class h0 {

    @NotNull
    public final o a;

    @NotNull
    public final f b;

    public h0(@NotNull o c) {
        kotlin.jvm.internal.i.f(c, "c");
        this.a = c;
        m mVar = c.a;
        this.b = new f(mVar.b, mVar.l);
    }

    public final k0 a(kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d0) {
            kotlin.reflect.jvm.internal.impl.name.c cVarC = ((kotlin.reflect.jvm.internal.impl.descriptors.d0) iVar).c();
            o oVar = this.a;
            return new k0.b(cVarC, oVar.b, oVar.d, oVar.g);
        }
        if (iVar instanceof DeserializedClassDescriptor) {
            return ((DeserializedClassDescriptor) iVar).w;
        }
        return null;
    }

    public final rv1.g b(GeneratedMessageLite.ExtendableMessage extendableMessage, int i, AnnotatedCallableKind annotatedCallableKind) {
        return !gw1.b.c.c(i).booleanValue() ? rv1.g.a.a : new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.d0(this.a.a.a, new b0(this, extendableMessage, annotatedCallableKind));
    }

    public final rv1.g c(ProtoBuf$Property protoBuf$Property, boolean z) {
        return !gw1.b.c.c(protoBuf$Property.getFlags()).booleanValue() ? rv1.g.a.a : new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.d0(this.a.a.a, new c0(this, z, protoBuf$Property));
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c d(@NotNull ProtoBuf$Constructor protoBuf$Constructor, boolean z) {
        o oVar = this.a;
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar = oVar.c;
        kotlin.jvm.internal.i.d(iVar, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) iVar;
        int flags = protoBuf$Constructor.getFlags();
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c cVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c(dVar, null, b(protoBuf$Constructor, flags, annotatedCallableKind), z, CallableMemberDescriptor.Kind.DECLARATION, protoBuf$Constructor, oVar.b, oVar.d, oVar.e, oVar.g, null);
        o oVarA = oVar.a(cVar, EmptyList.INSTANCE, oVar.b, oVar.d, oVar.e, oVar.f);
        List<ProtoBuf$ValueParameter> valueParameterList = protoBuf$Constructor.getValueParameterList();
        kotlin.jvm.internal.i.e(valueParameterList, "getValueParameterList(...)");
        cVar.O0(oVarA.i.g(valueParameterList, protoBuf$Constructor, annotatedCallableKind), m0.a((ProtoBuf$Visibility) gw1.b.d.c(protoBuf$Constructor.getFlags())));
        cVar.L0(dVar.n());
        cVar.r = dVar.b0();
        cVar.w = !gw1.b.o.c(protoBuf$Constructor.getFlags()).booleanValue();
        return cVar;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.z e(@NotNull ProtoBuf$Function proto) {
        int flags;
        kotlin.reflect.jvm.internal.impl.types.e0 e0VarG;
        kotlin.jvm.internal.i.f(proto, "proto");
        if (proto.hasFlags()) {
            flags = proto.getFlags();
        } else {
            int oldFlags = proto.getOldFlags();
            flags = ((oldFlags >> 8) << 6) + (oldFlags & 63);
        }
        int i = flags;
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        rv1.g gVarB = b(proto, i, annotatedCallableKind);
        boolean zHasReceiverType = proto.hasReceiverType();
        rv1.g.a.C0153a c0153a = rv1.g.a.a;
        o oVar = this.a;
        rv1.g aVar = (zHasReceiverType || proto.hasReceiverTypeId()) ? new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a(oVar.a.a, new d0(this, proto, annotatedCallableKind)) : c0153a;
        kotlin.reflect.jvm.internal.impl.name.c cVarG = DescriptorUtilsKt.g(oVar.c);
        int name = proto.getName();
        gw1.d dVar = oVar.b;
        gw1.i iVar = cVarG.a(i0.b(dVar, name)).equals(n0.a) ? gw1.i.b : oVar.e;
        kotlin.reflect.jvm.internal.impl.name.f fVarB = i0.b(dVar, proto.getName());
        CallableMemberDescriptor.Kind kindB = m0.b((ProtoBuf$MemberKind) gw1.b.p.c(i));
        gw1.h hVar = oVar.d;
        rv1.g gVar = aVar;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.z zVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.z(oVar.c, null, gVarB, fVarB, kindB, proto, oVar.b, hVar, iVar, oVar.g, null);
        List<ProtoBuf$TypeParameter> typeParameterList = proto.getTypeParameterList();
        kotlin.jvm.internal.i.e(typeParameterList, "getTypeParameterList(...)");
        o oVarA = oVar.a(zVar, typeParameterList, oVar.b, oVar.d, oVar.e, oVar.f);
        ProtoBuf$Type protoBuf$TypeB = gw1.g.b(proto, hVar);
        TypeDeserializer typeDeserializer = oVarA.h;
        tv1.p0 p0VarH = (protoBuf$TypeB == null || (e0VarG = typeDeserializer.g(protoBuf$TypeB)) == null) ? null : iw1.g.h(zVar, e0VarG, gVar);
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar2 = oVar.c;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar2 = iVar2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) iVar2 : null;
        q0 q0VarC0 = dVar2 != null ? dVar2.C0() : null;
        List<ProtoBuf$Type> contextReceiverTypeList = proto.getContextReceiverTypeList();
        if (contextReceiverTypeList.isEmpty()) {
            contextReceiverTypeList = null;
        }
        if (contextReceiverTypeList == null) {
            List<Integer> contextReceiverTypeIdList = proto.getContextReceiverTypeIdList();
            kotlin.jvm.internal.i.e(contextReceiverTypeIdList, "getContextReceiverTypeIdList(...)");
            List<Integer> list = contextReceiverTypeIdList;
            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
            for (Integer num : list) {
                kotlin.jvm.internal.i.c(num);
                arrayList.add(hVar.a(num.intValue()));
            }
            contextReceiverTypeList = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        for (Object obj : contextReceiverTypeList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            tv1.p0 p0VarB = iw1.g.b(zVar, typeDeserializer.g((ProtoBuf$Type) obj), null, c0153a, i2);
            if (p0VarB != null) {
                arrayList2.add(p0VarB);
            }
            i2 = i3;
        }
        List<z0> listB = typeDeserializer.b();
        List<ProtoBuf$ValueParameter> valueParameterList = proto.getValueParameterList();
        kotlin.jvm.internal.i.e(valueParameterList, "getValueParameterList(...)");
        zVar.Q0(p0VarH, q0VarC0, arrayList2, listB, oVarA.i.g(valueParameterList, proto, AnnotatedCallableKind.FUNCTION), typeDeserializer.g(gw1.g.c(proto, hVar)), l0.a((ProtoBuf$Modality) gw1.b.e.c(i)), m0.a((ProtoBuf$Visibility) gw1.b.d.c(i)), kotlin.collections.i0.e());
        zVar.m = gw1.b.q.c(i).booleanValue();
        zVar.n = gw1.b.r.c(i).booleanValue();
        zVar.o = gw1.b.u.c(i).booleanValue();
        zVar.p = gw1.b.s.c(i).booleanValue();
        zVar.q = gw1.b.t.c(i).booleanValue();
        zVar.v = gw1.b.v.c(i).booleanValue();
        zVar.r = gw1.b.w.c(i).booleanValue();
        zVar.w = !gw1.b.x.c(i).booleanValue();
        oVar.a.m.getClass();
        return zVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [tv1.o0] */
    /* JADX WARN: Type inference failed for: r2v21, types: [kotlin.reflect.jvm.internal.impl.storage.j] */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.reflect.jvm.internal.impl.descriptors.a, kotlin.reflect.jvm.internal.impl.descriptors.n0, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.y, tv1.m0, tv1.p, tv1.z0] */
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.y f(@NotNull ProtoBuf$Property proto) throws Throwable {
        int flags;
        h0 h0Var;
        rv1.g aVar;
        Throwable th;
        gw1.b.a aVar2;
        tv1.n0 n0VarC;
        h0 h0Var2;
        tv1.n0 n0Var;
        boolean z;
        ?? D;
        kotlin.reflect.jvm.internal.impl.types.e0 e0VarG;
        kotlin.jvm.internal.i.f(proto, "proto");
        if (proto.hasFlags()) {
            flags = proto.getFlags();
        } else {
            int oldFlags = proto.getOldFlags();
            flags = ((oldFlags >> 8) << 6) + (oldFlags & 63);
        }
        o oVar = this.a;
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar = oVar.c;
        rv1.g gVarB = b(proto, flags, AnnotatedCallableKind.PROPERTY);
        Modality modalityA = l0.a((ProtoBuf$Modality) gw1.b.e.c(flags));
        kotlin.reflect.jvm.internal.impl.descriptors.n nVarA = m0.a((ProtoBuf$Visibility) gw1.b.d.c(flags));
        boolean zBooleanValue = gw1.b.y.c(flags).booleanValue();
        kotlin.reflect.jvm.internal.impl.name.f fVarB = i0.b(oVar.b, proto.getName());
        CallableMemberDescriptor.Kind kindB = m0.b((ProtoBuf$MemberKind) gw1.b.p.c(flags));
        boolean zBooleanValue2 = gw1.b.C.c(flags).booleanValue();
        boolean zBooleanValue3 = gw1.b.B.c(flags).booleanValue();
        boolean zBooleanValue4 = gw1.b.E.c(flags).booleanValue();
        boolean zBooleanValue5 = gw1.b.F.c(flags).booleanValue();
        boolean zBooleanValue6 = gw1.b.G.c(flags).booleanValue();
        int i = flags;
        gw1.h hVar = oVar.d;
        o oVar2 = oVar;
        ?? yVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.y(iVar, null, gVarB, modalityA, nVarA, zBooleanValue, fVarB, kindB, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, zBooleanValue6, proto, oVar.b, hVar, oVar.e, oVar.g);
        List<ProtoBuf$TypeParameter> typeParameterList = proto.getTypeParameterList();
        kotlin.jvm.internal.i.e(typeParameterList, "getTypeParameterList(...)");
        o oVarA = oVar2.a(yVar, typeParameterList, oVar2.b, oVar2.d, oVar2.e, oVar2.f);
        boolean zBooleanValue7 = gw1.b.z.c(i).booleanValue();
        rv1.g.a.C0153a c0153a = rv1.g.a.a;
        if (zBooleanValue7 && (proto.hasReceiverType() || proto.hasReceiverTypeId())) {
            h0Var = this;
            aVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a(oVar2.a.a, new d0(h0Var, proto, AnnotatedCallableKind.PROPERTY_GETTER));
        } else {
            h0Var = this;
            aVar = c0153a;
        }
        ProtoBuf$Type protoBuf$TypeD = gw1.g.d(proto, hVar);
        TypeDeserializer typeDeserializer = oVarA.h;
        kotlin.reflect.jvm.internal.impl.types.e0 e0VarG2 = typeDeserializer.g(protoBuf$TypeD);
        List<z0> listB = typeDeserializer.b();
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar2 = oVar2.c;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = iVar2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) iVar2 : null;
        q0 q0VarC0 = dVar != null ? dVar.C0() : null;
        ProtoBuf$Type receiverType = proto.hasReceiverType() ? proto.getReceiverType() : proto.hasReceiverTypeId() ? hVar.a(proto.getReceiverTypeId()) : null;
        tv1.p0 p0VarH = (receiverType == null || (e0VarG = typeDeserializer.g(receiverType)) == null) ? null : iw1.g.h(yVar, e0VarG, aVar);
        List<ProtoBuf$Type> contextReceiverTypeList = proto.getContextReceiverTypeList();
        if (contextReceiverTypeList.isEmpty()) {
            contextReceiverTypeList = null;
        }
        if (contextReceiverTypeList == null) {
            List<Integer> contextReceiverTypeIdList = proto.getContextReceiverTypeIdList();
            kotlin.jvm.internal.i.e(contextReceiverTypeIdList, "getContextReceiverTypeIdList(...)");
            List<Integer> list = contextReceiverTypeIdList;
            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
            for (Integer num : list) {
                kotlin.jvm.internal.i.c(num);
                arrayList.add(hVar.a(num.intValue()));
            }
            contextReceiverTypeList = arrayList;
        }
        List<ProtoBuf$Type> list2 = contextReceiverTypeList;
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var = e0VarG2;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(list2));
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            arrayList2.add(iw1.g.b(yVar, typeDeserializer.g((ProtoBuf$Type) obj), null, c0153a, i2));
            e0Var = e0Var;
            i2 = i3;
        }
        yVar.I0(e0Var, listB, q0VarC0, p0VarH, arrayList2);
        gw1.b.a aVar3 = gw1.b.c;
        boolean zBooleanValue8 = aVar3.c(i).booleanValue();
        gw1.b.C0071b c0071b = gw1.b.d;
        ProtoBuf$Visibility protoBuf$Visibility = (ProtoBuf$Visibility) c0071b.c(i);
        gw1.b.C0071b c0071b2 = gw1.b.e;
        ProtoBuf$Modality protoBuf$Modality = (ProtoBuf$Modality) c0071b2.c(i);
        if (protoBuf$Visibility == null) {
            gw1.b.a(10);
            throw null;
        }
        if (protoBuf$Modality == null) {
            gw1.b.a(11);
            throw null;
        }
        int number = (zBooleanValue8 ? 1 << aVar3.a : 0) | (protoBuf$Modality.getNumber() << c0071b2.a) | (protoBuf$Visibility.getNumber() << c0071b.a);
        gw1.b.a aVar4 = gw1.b.K;
        aVar4.getClass();
        gw1.b.a aVar5 = gw1.b.L;
        aVar5.getClass();
        gw1.b.a aVar6 = gw1.b.M;
        aVar6.getClass();
        u0.a aVar7 = u0.a;
        if (zBooleanValue7) {
            int getterFlags = proto.hasGetterFlags() ? proto.getGetterFlags() : number;
            boolean zBooleanValue9 = aVar4.c(getterFlags).booleanValue();
            boolean zBooleanValue10 = aVar5.c(getterFlags).booleanValue();
            boolean zBooleanValue11 = aVar6.c(getterFlags).booleanValue();
            rv1.g gVarB2 = h0Var.b(proto, getterFlags, AnnotatedCallableKind.PROPERTY_GETTER);
            if (zBooleanValue9) {
                th = null;
                aVar2 = aVar4;
                n0VarC = new tv1.n0(yVar, gVarB2, l0.a((ProtoBuf$Modality) c0071b2.c(getterFlags)), m0.a((ProtoBuf$Visibility) c0071b.c(getterFlags)), !zBooleanValue9, zBooleanValue10, zBooleanValue11, yVar.getKind(), null, aVar7);
            } else {
                aVar2 = aVar4;
                th = null;
                n0VarC = iw1.g.c(yVar, gVarB2);
            }
            n0VarC.F0(yVar.getReturnType());
        } else {
            oVar2 = oVar2;
            th = null;
            aVar2 = aVar4;
            c0071b = c0071b;
            aVar6 = aVar6;
            c0071b2 = c0071b2;
            oVarA = oVarA;
            aVar5 = aVar5;
            n0VarC = null;
        }
        if (gw1.b.A.c(i).booleanValue()) {
            if (proto.hasSetterFlags()) {
                number = proto.getSetterFlags();
            }
            int i4 = number;
            boolean zBooleanValue12 = aVar2.c(i4).booleanValue();
            boolean zBooleanValue13 = aVar5.c(i4).booleanValue();
            boolean zBooleanValue14 = aVar6.c(i4).booleanValue();
            AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.PROPERTY_SETTER;
            h0Var2 = this;
            rv1.g gVarB3 = h0Var2.b(proto, i4, annotatedCallableKind);
            if (zBooleanValue12) {
                n0Var = n0VarC;
                z = true;
                tv1.o0 o0Var = new tv1.o0(yVar, gVarB3, l0.a((ProtoBuf$Modality) c0071b2.c(i4)), m0.a((ProtoBuf$Visibility) c0071b.c(i4)), !zBooleanValue12, zBooleanValue13, zBooleanValue14, yVar.getKind(), null, aVar7);
                o oVar3 = oVarA;
                f1 f1Var = (f1) kotlin.collections.y.Z(oVar3.a(o0Var, EmptyList.INSTANCE, oVar3.b, oVar3.d, oVar3.e, oVar3.f).i.g(kotlin.collections.q.b(proto.getSetterValueParameter()), proto, annotatedCallableKind));
                if (f1Var == null) {
                    tv1.o0.Z(6);
                    throw th;
                }
                o0Var.m = f1Var;
                D = o0Var;
            } else {
                n0Var = n0VarC;
                z = true;
                D = iw1.g.d(yVar, gVarB3);
            }
        } else {
            h0Var2 = this;
            n0Var = n0VarC;
            z = true;
            D = th;
        }
        if (gw1.b.D.c(i).booleanValue()) {
            yVar.z0(th, new z(h0Var2, proto, yVar));
        }
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar3 = oVar2.c;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar2 = iVar3 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) iVar3 : null;
        if ((dVar2 != null ? dVar2.getKind() : null) == ClassKind.ANNOTATION_CLASS) {
            yVar.z0(null, new a0(h0Var2, proto, yVar));
        }
        yVar.G0(n0Var, D, new tv1.w(h0Var2.c(proto, false), yVar), new tv1.w(h0Var2.c(proto, z), yVar));
        return yVar;
    }

    public final List g(List list, GeneratedMessageLite.ExtendableMessage extendableMessage, AnnotatedCallableKind annotatedCallableKind) {
        h0 h0Var = this;
        o oVar = h0Var.a;
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar = oVar.c;
        kotlin.jvm.internal.i.d(iVar, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        kotlin.reflect.jvm.internal.impl.descriptors.a aVar = (kotlin.reflect.jvm.internal.impl.descriptors.a) iVar;
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = aVar.d();
        kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
        k0 k0VarA = h0Var.a(iVarD);
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list2));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            kotlin.reflect.jvm.internal.impl.types.e0 e0VarG = null;
            if (i < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            ProtoBuf$ValueParameter protoBuf$ValueParameter = (ProtoBuf$ValueParameter) obj;
            int flags = protoBuf$ValueParameter.hasFlags() ? protoBuf$ValueParameter.getFlags() : 0;
            rv1.g d0Var = (k0VarA == null || !gw1.b.c.c(flags).booleanValue()) ? rv1.g.a.a : new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.d0(oVar.a.a, new e0(h0Var, k0VarA, extendableMessage, annotatedCallableKind, i, protoBuf$ValueParameter));
            kotlin.reflect.jvm.internal.impl.name.f fVarB = i0.b(oVar.b, protoBuf$ValueParameter.getName());
            gw1.h hVar = oVar.d;
            ProtoBuf$Type protoBuf$TypeE = gw1.g.e(protoBuf$ValueParameter, hVar);
            TypeDeserializer typeDeserializer = oVar.h;
            kotlin.reflect.jvm.internal.impl.types.e0 e0VarG2 = typeDeserializer.g(protoBuf$TypeE);
            boolean zBooleanValue = gw1.b.H.c(flags).booleanValue();
            boolean zBooleanValue2 = gw1.b.I.c(flags).booleanValue();
            boolean zBooleanValue3 = gw1.b.J.c(flags).booleanValue();
            ProtoBuf$Type varargElementType = protoBuf$ValueParameter.hasVarargElementType() ? protoBuf$ValueParameter.getVarargElementType() : protoBuf$ValueParameter.hasVarargElementTypeId() ? hVar.a(protoBuf$ValueParameter.getVarargElementTypeId()) : null;
            if (varargElementType != null) {
                e0VarG = typeDeserializer.g(varargElementType);
            }
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new x0(aVar, null, i, d0Var, fVarB, e0VarG2, zBooleanValue, zBooleanValue2, zBooleanValue3, e0VarG, u0.a));
            h0Var = this;
            arrayList = arrayList2;
            i = i2;
        }
        return kotlin.collections.y.i0(arrayList);
    }
}
