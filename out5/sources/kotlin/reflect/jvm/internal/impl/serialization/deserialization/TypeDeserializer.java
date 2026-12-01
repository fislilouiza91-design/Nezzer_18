package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.y0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.r0;
import kotlin.reflect.jvm.internal.impl.types.s0;
import kotlin.reflect.jvm.internal.impl.types.u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nTypeDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,300:1\n1563#2:301\n1634#2,3:302\n1573#2:305\n1604#2,4:306\n1563#2:311\n1634#2,3:312\n1#3:310\n*S KotlinDebug\n*F\n+ 1 TypeDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer\n*L\n76#1:301\n76#1:302,3\n105#1:305\n105#1:306,4\n246#1:311\n246#1:312,3\n*E\n"})
public final class TypeDeserializer {

    @NotNull
    public final o a;

    @Nullable
    public final TypeDeserializer b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.h e;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.h f;

    @NotNull
    public final Object g;

    public TypeDeserializer(@NotNull o c, @Nullable TypeDeserializer typeDeserializer, @NotNull List<ProtoBuf$TypeParameter> typeParameterProtos, @NotNull String debugName, @NotNull String str) {
        Map linkedHashMap;
        kotlin.jvm.internal.i.f(c, "c");
        kotlin.jvm.internal.i.f(typeParameterProtos, "typeParameterProtos");
        kotlin.jvm.internal.i.f(debugName, "debugName");
        this.a = c;
        this.b = typeDeserializer;
        this.c = debugName;
        this.d = str;
        m mVar = c.a;
        this.e = mVar.a.f(new dw1.n(this, 2));
        this.f = mVar.a.f(new dw1.o(this, 1));
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = kotlin.collections.i0.e();
        } else {
            linkedHashMap = new LinkedHashMap();
            int i = 0;
            for (ProtoBuf$TypeParameter protoBuf$TypeParameter : typeParameterProtos) {
                linkedHashMap.put(Integer.valueOf(protoBuf$TypeParameter.getId()), new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c0(this.a, protoBuf$TypeParameter, i));
                i++;
            }
        }
        this.g = linkedHashMap;
    }

    public static kotlin.reflect.jvm.internal.impl.types.n0 a(kotlin.reflect.jvm.internal.impl.types.n0 n0Var, kotlin.reflect.jvm.internal.impl.types.e0 e0Var) {
        qv1.l lVarE = sw1.c.e(n0Var);
        rv1.g annotations = n0Var.getAnnotations();
        kotlin.reflect.jvm.internal.impl.types.e0 e0VarF = qv1.i.f(n0Var);
        List<kotlin.reflect.jvm.internal.impl.types.e0> listD = qv1.i.d(n0Var);
        List listD2 = kotlin.collections.y.D(qv1.i.g(n0Var));
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(listD2));
        Iterator it = listD2.iterator();
        while (it.hasNext()) {
            arrayList.add(((i1) it.next()).getType());
        }
        return qv1.i.b(lVarE, annotations, e0VarF, listD, arrayList, e0Var, true).J0(n0Var.G0());
    }

    public static final ArrayList e(ProtoBuf$Type protoBuf$Type, TypeDeserializer typeDeserializer) {
        List<ProtoBuf$Type.Argument> argumentList = protoBuf$Type.getArgumentList();
        kotlin.jvm.internal.i.e(argumentList, "getArgumentList(...)");
        List<ProtoBuf$Type.Argument> list = argumentList;
        ProtoBuf$Type protoBuf$TypeA = gw1.g.a(protoBuf$Type, typeDeserializer.a.d);
        Iterable iterableE = protoBuf$TypeA != null ? e(protoBuf$TypeA, typeDeserializer) : null;
        if (iterableE == null) {
            iterableE = EmptyList.INSTANCE;
        }
        return kotlin.collections.y.V(list, iterableE);
    }

    public static c1 f(List list, rv1.g gVar, e1 e1Var, kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((b1) it.next()).a(gVar));
        }
        ArrayList arrayListN = kotlin.collections.s.n(arrayList);
        c1.b.getClass();
        return c1.a.a(arrayListN);
    }

    public static final kotlin.reflect.jvm.internal.impl.descriptors.d h(TypeDeserializer typeDeserializer, ProtoBuf$Type protoBuf$Type, int i) {
        kotlin.reflect.jvm.internal.impl.name.b bVarA = i0.a(typeDeserializer.a.b, i);
        kotlin.sequences.x xVarJ = kotlin.sequences.v.j(kotlin.sequences.s.c(protoBuf$Type, new dw1.q(typeDeserializer, 1)), o0.a);
        ArrayList arrayList = new ArrayList();
        Iterator it = xVarJ.iterator();
        while (true) {
            kotlin.sequences.x.a aVar = (kotlin.sequences.x.a) it;
            if (!aVar.hasNext()) {
                break;
            }
            arrayList.add(aVar.next());
        }
        int iD = kotlin.sequences.v.d(kotlin.sequences.s.c(bVarA, new PropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer$typeConstructor$notFoundClass$classNestingLevel$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.jvm.internal.PropertyReference1
            public Object get(Object obj) {
                return ((kotlin.reflect.jvm.internal.impl.name.b) obj).e();
            }
        }));
        while (arrayList.size() < iD) {
            arrayList.add(0);
        }
        return typeDeserializer.a.a.l.a(bVarA, arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @NotNull
    public final List<z0> b() {
        return kotlin.collections.y.i0(this.g.values());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final z0 c(int i) {
        z0 z0Var = (z0) this.g.get(Integer.valueOf(i));
        if (z0Var != null) {
            return z0Var;
        }
        TypeDeserializer typeDeserializer = this.b;
        if (typeDeserializer != null) {
            return typeDeserializer.c(i);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:103:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:105:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:108:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:110:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:111:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:112:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:114:0x0303  */
    /* JADX WARN: Code duplicated, block: B:115:0x0308  */
    /* JADX WARN: Code duplicated, block: B:119:0x0312  */
    /* JADX WARN: Code duplicated, block: B:126:0x032f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0334  */
    /* JADX WARN: Code duplicated, block: B:130:0x0340  */
    /* JADX WARN: Code duplicated, block: B:137:0x0368  */
    /* JADX WARN: Code duplicated, block: B:138:0x036c  */
    /* JADX WARN: Code duplicated, block: B:140:0x036f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0374  */
    /* JADX WARN: Code duplicated, block: B:144:0x037d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0382  */
    /* JADX WARN: Code duplicated, block: B:147:0x0388  */
    /* JADX WARN: Code duplicated, block: B:148:0x0395  */
    /* JADX WARN: Code duplicated, block: B:149:0x0398  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:153:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:154:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:158:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:159:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:161:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:162:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:164:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:166:0x03fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:167:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x011d  */
    /* JADX WARN: Code duplicated, block: B:46:0x013b  */
    /* JADX WARN: Code duplicated, block: B:49:0x016d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0175  */
    /* JADX WARN: Code duplicated, block: B:53:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0192  */
    /* JADX WARN: Code duplicated, block: B:55:0x019f  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:60:0x01be  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x01de  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:77:0x0200  */
    /* JADX WARN: Code duplicated, block: B:79:0x0204  */
    /* JADX WARN: Code duplicated, block: B:80:0x0218  */
    /* JADX WARN: Instruction removed from duplicated block: B:154:0x03ba, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x01ca, please report this as an issue */
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 d(@NotNull ProtoBuf$Type proto, boolean z) {
        e1 e1VarD;
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarH;
        Object next;
        m mVar;
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar;
        c1 c1VarF;
        ArrayList arrayList;
        Iterator it;
        int i;
        boolean zHasNext;
        gw1.h hVar;
        List arguments;
        ProtoBuf$Type protoBuf$Type;
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarC;
        kotlin.reflect.jvm.internal.impl.types.p pVarA;
        boolean nullable;
        int size;
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarC2;
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB;
        kotlin.reflect.jvm.internal.impl.builtins.functions.e eVarE;
        i1 i1Var;
        kotlin.reflect.jvm.internal.impl.types.e0 type;
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB2;
        kotlin.reflect.jvm.internal.impl.name.c cVarG;
        kotlin.reflect.jvm.internal.impl.types.e0 type2;
        kotlin.reflect.jvm.internal.impl.descriptors.a aVar;
        kotlin.reflect.jvm.internal.impl.name.c cVarC;
        int size2;
        ProtoBuf$Type protoBuf$TypeA;
        Object next2;
        int i2;
        ProtoBuf$Type.Argument argument;
        z0 z0Var;
        ProtoBuf$Type.Argument.Projection projection;
        int i3;
        Variance variance;
        ProtoBuf$Type protoBuf$TypeA2;
        j1 k1Var;
        int i4 = 1;
        kotlin.jvm.internal.i.f(proto, "proto");
        boolean zHasClassName = proto.hasClassName();
        o oVar = this.a;
        if (zHasClassName) {
            if (i0.a(oVar.b, proto.getClassName()).c) {
                oVar.a.g.getClass();
            }
        } else if (proto.hasTypeAliasName()) {
            if (i0.a(oVar.b, proto.getTypeAliasName()).c) {
                oVar.a.g.getClass();
            }
        }
        if (proto.hasClassName()) {
            fVarH = (kotlin.reflect.jvm.internal.impl.descriptors.f) this.e.invoke(Integer.valueOf(proto.getClassName()));
            if (fVarH == null) {
                fVarH = h(this, proto, proto.getClassName());
            }
        } else {
            if (proto.hasTypeParameter()) {
                fVarH = c(proto.getTypeParameter());
                if (fVarH == null) {
                    qw1.i iVar2 = qw1.i.a;
                    e1VarD = qw1.i.d(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(proto.getTypeParameter()), this.d);
                }
            } else if (proto.hasTypeParameterName()) {
                String string = oVar.b.getString(proto.getTypeParameterName());
                Iterator<T> it2 = b().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!kotlin.jvm.internal.i.a(((z0) next).getName().b(), string));
                z0 z0Var2 = (z0) next;
                if (z0Var2 == null) {
                    qw1.i iVar3 = qw1.i.a;
                    e1VarD = qw1.i.d(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, string, oVar.c.toString());
                } else {
                    fVarH = z0Var2;
                }
            } else if (proto.hasTypeAliasName()) {
                fVarH = (kotlin.reflect.jvm.internal.impl.descriptors.f) this.f.invoke(Integer.valueOf(proto.getTypeAliasName()));
                if (fVarH == null) {
                    fVarH = h(this, proto, proto.getTypeAliasName());
                }
            } else {
                qw1.i iVar4 = qw1.i.a;
                e1VarD = qw1.i.d(ErrorTypeKind.UNKNOWN_TYPE, new String[0]);
            }
            if (qw1.i.f(e1VarD.b())) {
                qw1.i iVar5 = qw1.i.a;
                ErrorTypeKind kind = ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
                String[] strArr = {e1VarD.toString()};
                kotlin.jvm.internal.i.f(kind, "kind");
                return qw1.i.e(kind, EmptyList.INSTANCE, e1VarD, (String[]) Arrays.copyOf(strArr, 1));
            }
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a aVar2 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a(oVar.a.a, new kotlin.reflect.jvm.internal.impl.builtins.jvm.n(this, proto, i4));
            mVar = oVar.a;
            List<b1> list = mVar.r;
            iVar = oVar.c;
            c1VarF = f(list, aVar2, e1VarD, iVar);
            ArrayList arrayListE = e(proto, this);
            arrayList = new ArrayList(kotlin.collections.s.m(arrayListE));
            it = arrayListE.iterator();
            i = 0;
            while (true) {
                zHasNext = it.hasNext();
                hVar = oVar.d;
                if (zHasNext) {
                    arguments = kotlin.collections.y.i0(arrayList);
                    kotlin.reflect.jvm.internal.impl.descriptors.f fVarB3 = e1VarD.b();
                    if (z || !(fVarB3 instanceof y0)) {
                        if (gw1.b.a.c(proto.getFlags()).booleanValue()) {
                            nullable = proto.getNullable();
                            size = e1VarD.getParameters().size() - arguments.size();
                            if (size == 0) {
                                n0VarC2 = kotlin.reflect.jvm.internal.impl.types.h0.c(c1VarF, e1VarD, arguments, nullable, null);
                                fVarB = n0VarC2.F0().b();
                                if (fVarB != null) {
                                    eVarE = qv1.i.e(fVarB);
                                } else {
                                    eVarE = null;
                                }
                                if (kotlin.jvm.internal.i.a(eVarE, kotlin.reflect.jvm.internal.impl.builtins.functions.e.a.c) || (i1Var = (i1) kotlin.collections.y.Q(qv1.i.g(n0VarC2))) == null || (type = i1Var.getType()) == null) {
                                    n0VarC2 = null;
                                } else {
                                    fVarB2 = type.F0().b();
                                    if (fVarB2 != null) {
                                        cVarG = DescriptorUtilsKt.g(fVarB2);
                                    } else {
                                        cVarG = null;
                                    }
                                    if (type.D0().size() == 1 && (kotlin.jvm.internal.i.a(cVarG, qv1.n.g) || kotlin.jvm.internal.i.a(cVarG, p0.a))) {
                                        type2 = ((i1) kotlin.collections.y.Z(type.D0())).getType();
                                        kotlin.jvm.internal.i.e(type2, "getType(...)");
                                        if (iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.a) {
                                            aVar = (kotlin.reflect.jvm.internal.impl.descriptors.a) iVar;
                                        } else {
                                            aVar = null;
                                        }
                                        if (aVar != null) {
                                            cVarC = DescriptorUtilsKt.c(aVar);
                                        } else {
                                            cVarC = null;
                                        }
                                        if (kotlin.jvm.internal.i.a(cVarC, n0.a)) {
                                            n0VarC2 = a(n0VarC2, type2);
                                        } else {
                                            n0VarC2 = a(n0VarC2, type2);
                                        }
                                    }
                                }
                            } else if (size != 1) {
                                n0VarC2 = null;
                            } else {
                                size2 = arguments.size() - 1;
                                if (size2 >= 0) {
                                    e1 e1VarG = e1VarD.j().v(size2).g();
                                    kotlin.jvm.internal.i.e(e1VarG, "getTypeConstructor(...)");
                                    n0VarC2 = kotlin.reflect.jvm.internal.impl.types.h0.c(c1VarF, e1VarG, arguments, nullable, null);
                                } else {
                                    n0VarC2 = null;
                                }
                            }
                            if (n0VarC2 == null) {
                                qw1.i iVar6 = qw1.i.a;
                                n0VarC = qw1.i.e(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, arguments, e1VarD, new String[0]);
                            } else {
                                n0VarC = n0VarC2;
                            }
                        } else {
                            protoBuf$Type = null;
                            n0VarC = kotlin.reflect.jvm.internal.impl.types.h0.c(c1VarF, e1VarD, arguments, proto.getNullable(), null);
                            if (gw1.b.b.c(proto.getFlags()).booleanValue()) {
                                pVarA = kotlin.reflect.jvm.internal.impl.types.p.a.a(n0VarC, true);
                                if (pVarA == null) {
                                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + n0VarC + '\'').toString());
                                }
                                n0VarC = pVarA;
                            }
                        }
                        if (proto.hasAbbreviatedType()) {
                            protoBuf$TypeA = proto.getAbbreviatedType();
                        } else if (proto.hasAbbreviatedTypeId()) {
                            protoBuf$TypeA = hVar.a(proto.getAbbreviatedTypeId());
                        } else {
                            protoBuf$TypeA = protoBuf$Type;
                        }
                        if (protoBuf$TypeA != null) {
                            return r0.c(n0VarC, d(protoBuf$TypeA, false));
                        }
                        return n0VarC;
                    }
                    y0 y0Var = (y0) fVarB3;
                    kotlin.jvm.internal.i.f(y0Var, "<this>");
                    kotlin.jvm.internal.i.f(arguments, "arguments");
                    kotlin.reflect.jvm.internal.impl.types.y0 y0Var2 = new kotlin.reflect.jvm.internal.impl.types.y0();
                    kotlin.reflect.jvm.internal.impl.types.z0 z0VarA = kotlin.reflect.jvm.internal.impl.types.z0.a.a(null, y0Var, arguments);
                    c1.b.getClass();
                    c1 attributes = c1.c;
                    kotlin.jvm.internal.i.f(attributes, "attributes");
                    kotlin.reflect.jvm.internal.impl.types.n0 n0VarC3 = y0Var2.c(z0VarA, attributes, false, 0, true);
                    List<b1> list2 = mVar.r;
                    ArrayList arrayListT = kotlin.collections.y.T(aVar2, n0VarC3.getAnnotations());
                    n0VarC = n0VarC3.J0(p1.e(n0VarC3) || proto.getNullable()).L0(f(list2, arrayListT.isEmpty() ? rv1.g.a.a : new rv1.h(arrayListT), e1VarD, iVar));
                    protoBuf$Type = null;
                    if (proto.hasAbbreviatedType()) {
                        protoBuf$TypeA = proto.getAbbreviatedType();
                    } else if (proto.hasAbbreviatedTypeId()) {
                        protoBuf$TypeA = hVar.a(proto.getAbbreviatedTypeId());
                    } else {
                        protoBuf$TypeA = protoBuf$Type;
                    }
                    if (protoBuf$TypeA != null) {
                        return r0.c(n0VarC, d(protoBuf$TypeA, false));
                    }
                    return n0VarC;
                }
                next2 = it.next();
                i2 = i + 1;
                if (i >= 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                argument = (ProtoBuf$Type.Argument) next2;
                List<z0> parameters = e1VarD.getParameters();
                kotlin.jvm.internal.i.e(parameters, "getParameters(...)");
                z0Var = (z0) kotlin.collections.y.J(i, parameters);
                if (argument.getProjection() == ProtoBuf$Type.Argument.Projection.STAR) {
                    projection = argument.getProjection();
                    kotlin.jvm.internal.i.e(projection, "getProjection(...)");
                    i3 = l0.a.d[projection.ordinal()];
                    if (i3 != 1) {
                        variance = Variance.IN_VARIANCE;
                    } else if (i3 != 2) {
                        variance = Variance.OUT_VARIANCE;
                    } else {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + projection);
                        }
                        variance = Variance.INVARIANT;
                    }
                    if (argument.hasType()) {
                        protoBuf$TypeA2 = argument.getType();
                    } else if (argument.hasTypeId()) {
                        protoBuf$TypeA2 = hVar.a(argument.getTypeId());
                    } else {
                        protoBuf$TypeA2 = null;
                    }
                    if (protoBuf$TypeA2 == null) {
                        k1Var = new k1(qw1.i.c(ErrorTypeKind.NO_RECORDED_TYPE, argument.toString()));
                    } else {
                        k1Var = new k1(g(protoBuf$TypeA2), variance);
                    }
                } else if (z0Var == null) {
                    k1Var = new s0(mVar.b.j());
                } else {
                    k1Var = new u0(z0Var);
                }
                arrayList.add(k1Var);
                i = i2;
            }
        }
        e1VarD = fVarH.g();
        kotlin.jvm.internal.i.e(e1VarD, "getTypeConstructor(...)");
        if (qw1.i.f(e1VarD.b())) {
            qw1.i iVar7 = qw1.i.a;
            ErrorTypeKind kind2 = ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
            String[] strArr2 = {e1VarD.toString()};
            kotlin.jvm.internal.i.f(kind2, "kind");
            return qw1.i.e(kind2, EmptyList.INSTANCE, e1VarD, (String[]) Arrays.copyOf(strArr2, 1));
        }
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a aVar3 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a(oVar.a.a, new kotlin.reflect.jvm.internal.impl.builtins.jvm.n(this, proto, i4));
        mVar = oVar.a;
        List<b1> list3 = mVar.r;
        iVar = oVar.c;
        c1VarF = f(list3, aVar3, e1VarD, iVar);
        ArrayList arrayListE2 = e(proto, this);
        arrayList = new ArrayList(kotlin.collections.s.m(arrayListE2));
        it = arrayListE2.iterator();
        i = 0;
        while (true) {
            zHasNext = it.hasNext();
            hVar = oVar.d;
            if (zHasNext) {
                arguments = kotlin.collections.y.i0(arrayList);
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB4 = e1VarD.b();
                if (z) {
                    if (gw1.b.a.c(proto.getFlags()).booleanValue()) {
                        nullable = proto.getNullable();
                        size = e1VarD.getParameters().size() - arguments.size();
                        if (size == 0) {
                            n0VarC2 = kotlin.reflect.jvm.internal.impl.types.h0.c(c1VarF, e1VarD, arguments, nullable, null);
                            fVarB = n0VarC2.F0().b();
                            if (fVarB != null) {
                                eVarE = qv1.i.e(fVarB);
                            } else {
                                eVarE = null;
                            }
                            if (kotlin.jvm.internal.i.a(eVarE, kotlin.reflect.jvm.internal.impl.builtins.functions.e.a.c)) {
                                n0VarC2 = null;
                            } else {
                                fVarB2 = type.F0().b();
                                if (fVarB2 != null) {
                                    cVarG = DescriptorUtilsKt.g(fVarB2);
                                } else {
                                    cVarG = null;
                                }
                                if (type.D0().size() == 1) {
                                    type2 = ((i1) kotlin.collections.y.Z(type.D0())).getType();
                                    kotlin.jvm.internal.i.e(type2, "getType(...)");
                                    if (iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.a) {
                                        aVar = (kotlin.reflect.jvm.internal.impl.descriptors.a) iVar;
                                    } else {
                                        aVar = null;
                                    }
                                    if (aVar != null) {
                                        cVarC = DescriptorUtilsKt.c(aVar);
                                    } else {
                                        cVarC = null;
                                    }
                                    if (kotlin.jvm.internal.i.a(cVarC, n0.a)) {
                                        n0VarC2 = a(n0VarC2, type2);
                                    } else {
                                        n0VarC2 = a(n0VarC2, type2);
                                    }
                                }
                            }
                        } else if (size != 1) {
                            n0VarC2 = null;
                        } else {
                            size2 = arguments.size() - 1;
                            if (size2 >= 0) {
                                e1 e1VarG2 = e1VarD.j().v(size2).g();
                                kotlin.jvm.internal.i.e(e1VarG2, "getTypeConstructor(...)");
                                n0VarC2 = kotlin.reflect.jvm.internal.impl.types.h0.c(c1VarF, e1VarG2, arguments, nullable, null);
                            } else {
                                n0VarC2 = null;
                            }
                        }
                        if (n0VarC2 == null) {
                            qw1.i iVar8 = qw1.i.a;
                            n0VarC = qw1.i.e(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, arguments, e1VarD, new String[0]);
                        } else {
                            n0VarC = n0VarC2;
                        }
                        protoBuf$Type = null;
                    } else {
                        protoBuf$Type = null;
                        n0VarC = kotlin.reflect.jvm.internal.impl.types.h0.c(c1VarF, e1VarD, arguments, proto.getNullable(), null);
                        if (gw1.b.b.c(proto.getFlags()).booleanValue()) {
                            pVarA = kotlin.reflect.jvm.internal.impl.types.p.a.a(n0VarC, true);
                            if (pVarA == null) {
                                throw new IllegalStateException(("null DefinitelyNotNullType for '" + n0VarC + '\'').toString());
                            }
                            n0VarC = pVarA;
                        }
                    }
                } else if (gw1.b.a.c(proto.getFlags()).booleanValue()) {
                    nullable = proto.getNullable();
                    size = e1VarD.getParameters().size() - arguments.size();
                    if (size == 0) {
                        n0VarC2 = kotlin.reflect.jvm.internal.impl.types.h0.c(c1VarF, e1VarD, arguments, nullable, null);
                        fVarB = n0VarC2.F0().b();
                        if (fVarB != null) {
                            eVarE = qv1.i.e(fVarB);
                        } else {
                            eVarE = null;
                        }
                        if (kotlin.jvm.internal.i.a(eVarE, kotlin.reflect.jvm.internal.impl.builtins.functions.e.a.c)) {
                            n0VarC2 = null;
                        } else {
                            fVarB2 = type.F0().b();
                            if (fVarB2 != null) {
                                cVarG = DescriptorUtilsKt.g(fVarB2);
                            } else {
                                cVarG = null;
                            }
                            if (type.D0().size() == 1) {
                                type2 = ((i1) kotlin.collections.y.Z(type.D0())).getType();
                                kotlin.jvm.internal.i.e(type2, "getType(...)");
                                if (iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.a) {
                                    aVar = (kotlin.reflect.jvm.internal.impl.descriptors.a) iVar;
                                } else {
                                    aVar = null;
                                }
                                if (aVar != null) {
                                    cVarC = DescriptorUtilsKt.c(aVar);
                                } else {
                                    cVarC = null;
                                }
                                if (kotlin.jvm.internal.i.a(cVarC, n0.a)) {
                                    n0VarC2 = a(n0VarC2, type2);
                                } else {
                                    n0VarC2 = a(n0VarC2, type2);
                                }
                            }
                        }
                    } else if (size != 1) {
                        n0VarC2 = null;
                    } else {
                        size2 = arguments.size() - 1;
                        if (size2 >= 0) {
                            e1 e1VarG3 = e1VarD.j().v(size2).g();
                            kotlin.jvm.internal.i.e(e1VarG3, "getTypeConstructor(...)");
                            n0VarC2 = kotlin.reflect.jvm.internal.impl.types.h0.c(c1VarF, e1VarG3, arguments, nullable, null);
                        } else {
                            n0VarC2 = null;
                        }
                    }
                    if (n0VarC2 == null) {
                        qw1.i iVar9 = qw1.i.a;
                        n0VarC = qw1.i.e(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, arguments, e1VarD, new String[0]);
                    } else {
                        n0VarC = n0VarC2;
                    }
                    protoBuf$Type = null;
                } else {
                    protoBuf$Type = null;
                    n0VarC = kotlin.reflect.jvm.internal.impl.types.h0.c(c1VarF, e1VarD, arguments, proto.getNullable(), null);
                    if (gw1.b.b.c(proto.getFlags()).booleanValue()) {
                        pVarA = kotlin.reflect.jvm.internal.impl.types.p.a.a(n0VarC, true);
                        if (pVarA == null) {
                            throw new IllegalStateException(("null DefinitelyNotNullType for '" + n0VarC + '\'').toString());
                        }
                        n0VarC = pVarA;
                    }
                }
                if (proto.hasAbbreviatedType()) {
                    protoBuf$TypeA = proto.getAbbreviatedType();
                } else if (proto.hasAbbreviatedTypeId()) {
                    protoBuf$TypeA = hVar.a(proto.getAbbreviatedTypeId());
                } else {
                    protoBuf$TypeA = protoBuf$Type;
                }
                if (protoBuf$TypeA != null) {
                    return r0.c(n0VarC, d(protoBuf$TypeA, false));
                }
                return n0VarC;
            }
            next2 = it.next();
            i2 = i + 1;
            if (i >= 0) {
                kotlin.collections.r.l();
                throw null;
            }
            argument = (ProtoBuf$Type.Argument) next2;
            List<z0> parameters2 = e1VarD.getParameters();
            kotlin.jvm.internal.i.e(parameters2, "getParameters(...)");
            z0Var = (z0) kotlin.collections.y.J(i, parameters2);
            if (argument.getProjection() == ProtoBuf$Type.Argument.Projection.STAR) {
                projection = argument.getProjection();
                kotlin.jvm.internal.i.e(projection, "getProjection(...)");
                i3 = l0.a.d[projection.ordinal()];
                if (i3 != 1) {
                    variance = Variance.IN_VARIANCE;
                } else if (i3 != 2) {
                    variance = Variance.OUT_VARIANCE;
                } else {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + projection);
                    }
                    variance = Variance.INVARIANT;
                }
                if (argument.hasType()) {
                    protoBuf$TypeA2 = argument.getType();
                } else if (argument.hasTypeId()) {
                    protoBuf$TypeA2 = hVar.a(argument.getTypeId());
                } else {
                    protoBuf$TypeA2 = null;
                }
                if (protoBuf$TypeA2 == null) {
                    k1Var = new k1(qw1.i.c(ErrorTypeKind.NO_RECORDED_TYPE, argument.toString()));
                } else {
                    k1Var = new k1(g(protoBuf$TypeA2), variance);
                }
            } else if (z0Var == null) {
                k1Var = new s0(mVar.b.j());
            } else {
                k1Var = new u0(z0Var);
            }
            arrayList.add(k1Var);
            i = i2;
        }
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.e0 g(@NotNull ProtoBuf$Type proto) {
        ProtoBuf$Type protoBuf$TypeA;
        kotlin.jvm.internal.i.f(proto, "proto");
        if (!proto.hasFlexibleTypeCapabilitiesId()) {
            return d(proto, true);
        }
        o oVar = this.a;
        String string = oVar.b.getString(proto.getFlexibleTypeCapabilitiesId());
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarD = d(proto, true);
        gw1.h hVar = oVar.d;
        if (proto.hasFlexibleUpperBound()) {
            protoBuf$TypeA = proto.getFlexibleUpperBound();
        } else {
            protoBuf$TypeA = proto.hasFlexibleUpperBoundId() ? hVar.a(proto.getFlexibleUpperBoundId()) : null;
        }
        kotlin.jvm.internal.i.c(protoBuf$TypeA);
        return oVar.a.j.a(proto, string, n0VarD, d(protoBuf$TypeA, true));
    }

    @NotNull
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.c);
        TypeDeserializer typeDeserializer = this.b;
        if (typeDeserializer == null) {
            str = "";
        } else {
            str = ". Child of " + typeDeserializer.c;
        }
        sb.append(str);
        return sb.toString();
    }
}
