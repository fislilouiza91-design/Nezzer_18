package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.PropertyReference;
import kotlin.jvm.internal.RepeatableContainer;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KVisibility;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nutil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 util.kt\nkotlin/reflect/jvm/internal/UtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,330:1\n1617#2,9:331\n1869#2:340\n1870#2:342\n1626#2:343\n1761#2,3:344\n1374#2:347\n1460#2,5:348\n1617#2,9:353\n1869#2:362\n1870#2:365\n1626#2:366\n1563#2:367\n1634#2,3:368\n1#3:341\n1#3:363\n1#3:364\n1#3:371\n*S KotlinDebug\n*F\n+ 1 util.kt\nkotlin/reflect/jvm/internal/UtilKt\n*L\n134#1:331,9\n134#1:340\n134#1:342\n134#1:343\n143#1:344,3\n144#1:347\n144#1:348,5\n164#1:353,9\n164#1:362\n164#1:365\n164#1:366\n194#1:367\n194#1:368,3\n134#1:341\n164#1:364\n*E\n"})
public final class z2 {

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c a = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.JvmStatic");

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PrimitiveType.values().length];
            try {
                iArr[PrimitiveType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrimitiveType.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrimitiveType.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PrimitiveType.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PrimitiveType.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PrimitiveType.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PrimitiveType.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PrimitiveType.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            a = iArr;
        }
    }

    @Nullable
    public static final y a(@Nullable kotlin.reflect.c cVar) {
        y yVar = cVar instanceof y ? (y) cVar : null;
        if (yVar != null) {
            return yVar;
        }
        d1 d1VarB = b(cVar);
        return d1VarB != null ? d1VarB : c(cVar);
    }

    @Nullable
    public static final d1 b(@Nullable Object obj) {
        d1 d1Var = obj instanceof d1 ? (d1) obj : null;
        if (d1Var != null) {
            return d1Var;
        }
        FunctionReference functionReference = obj instanceof FunctionReference ? (FunctionReference) obj : null;
        kotlin.reflect.c cVarCompute = functionReference != null ? functionReference.compute() : null;
        if (cVarCompute instanceof d1) {
            return (d1) cVarCompute;
        }
        return null;
    }

    @Nullable
    public static final e2<?> c(@Nullable Object obj) {
        e2<?> e2Var = obj instanceof e2 ? (e2) obj : null;
        if (e2Var != null) {
            return e2Var;
        }
        PropertyReference propertyReference = obj instanceof PropertyReference ? (PropertyReference) obj : null;
        kotlin.reflect.c cVarCompute = propertyReference != null ? propertyReference.compute() : null;
        if (cVarCompute instanceof e2) {
            return (e2) cVarCompute;
        }
        return null;
    }

    @NotNull
    public static final ArrayList d(@NotNull rv1.a aVar) throws IllegalAccessException, InvocationTargetException {
        List listB;
        Annotation annotationJ;
        kotlin.jvm.internal.i.f(aVar, "<this>");
        rv1.g annotations = aVar.getAnnotations();
        ArrayList<Annotation> arrayList = new ArrayList();
        for (rv1.c cVar : annotations) {
            kotlin.reflect.jvm.internal.impl.descriptors.u0 u0VarF = cVar.f();
            if (u0VarF instanceof vv1.b) {
                annotationJ = ((vv1.b) u0VarF).b;
            } else if (u0VarF instanceof vv1.k.a) {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s sVar = ((vv1.k.a) u0VarF).b;
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g gVar = sVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g ? (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g) sVar : null;
                annotationJ = gVar != null ? gVar.a : null;
            } else {
                annotationJ = j(cVar);
            }
            if (annotationJ != null) {
                arrayList.add(annotationJ);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (jv1.a.b(jv1.a.a((Annotation) it.next())).getSimpleName().equals("Container")) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Annotation annotation : arrayList) {
                        Class clsB = jv1.a.b(jv1.a.a(annotation));
                        if (!clsB.getSimpleName().equals("Container") || clsB.getAnnotation(RepeatableContainer.class) == null) {
                            listB = kotlin.collections.q.b(annotation);
                        } else {
                            Object objInvoke = clsB.getDeclaredMethod("value", new Class[0]).invoke(annotation, new Object[0]);
                            kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                            listB = kotlin.collections.l.a((Annotation[]) objInvoke);
                        }
                        kotlin.collections.v.q(arrayList2, listB);
                    }
                    return arrayList2;
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public static final Object e(@NotNull Type type) {
        kotlin.jvm.internal.i.f(type, "type");
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!cls.isPrimitive()) {
            return null;
        }
        if (cls.equals(Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (cls.equals(Character.TYPE)) {
            return (char) 0;
        }
        if (cls.equals(Byte.TYPE)) {
            return (byte) 0;
        }
        if (cls.equals(Short.TYPE)) {
            return (short) 0;
        }
        if (cls.equals(Integer.TYPE)) {
            return 0;
        }
        if (cls.equals(Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (cls.equals(Long.TYPE)) {
            return 0L;
        }
        if (cls.equals(Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (cls.equals(Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.descriptors.a f(@NotNull Class moduleAnchor, @NotNull GeneratedMessageLite.ExtendableMessage proto, @NotNull gw1.d nameResolver, @NotNull gw1.h hVar, @NotNull gw1.a metadataVersion, @NotNull kv1.p createDescriptor) {
        List<ProtoBuf$TypeParameter> typeParameterList;
        kotlin.jvm.internal.i.f(moduleAnchor, "moduleAnchor");
        kotlin.jvm.internal.i.f(proto, "proto");
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.i.f(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.i.f(createDescriptor, "createDescriptor");
        vv1.j jVarA = s2.a(moduleAnchor);
        if (proto instanceof ProtoBuf$Function) {
            typeParameterList = ((ProtoBuf$Function) proto).getTypeParameterList();
        } else {
            if (!(proto instanceof ProtoBuf$Property)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            typeParameterList = ((ProtoBuf$Property) proto).getTypeParameterList();
        }
        List<ProtoBuf$TypeParameter> list = typeParameterList;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.m mVar = jVarA.a;
        gw1.i iVar = gw1.i.b;
        kotlin.jvm.internal.i.c(list);
        return (kotlin.reflect.jvm.internal.impl.descriptors.a) createDescriptor.invoke(new kotlin.reflect.jvm.internal.impl.serialization.deserialization.h0(new kotlin.reflect.jvm.internal.impl.serialization.deserialization.o(mVar, nameResolver, mVar.b, hVar, iVar, metadataVersion, null, null, list)), proto);
    }

    @Nullable
    public static final kotlin.reflect.jvm.internal.impl.descriptors.q0 g(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        kotlin.jvm.internal.i.f(callableMemberDescriptor, "<this>");
        if (callableMemberDescriptor.G() == null) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = callableMemberDescriptor.d();
        kotlin.jvm.internal.i.d(iVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD).C0();
    }

    public static final boolean h(@NotNull kotlin.reflect.p pVar) {
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var;
        kotlin.jvm.internal.i.f(pVar, "<this>");
        o2 o2Var = pVar instanceof o2 ? (o2) pVar : null;
        return (o2Var == null || (e0Var = o2Var.a) == null || !iw1.i.h(e0Var)) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class<?> i(ClassLoader classLoader, kotlin.reflect.jvm.internal.impl.name.b bVar, int i) {
        String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a;
        kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f(bVar.a().a);
        if (bVarF != null) {
            bVar = bVarF;
        }
        String str2 = bVar.a.a.a;
        String str3 = bVar.b.a.a;
        if (kotlin.jvm.internal.i.a(str2, "kotlin")) {
            switch (str3.hashCode()) {
                case -901856463:
                    if (str3.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str3.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str3.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str3.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str3.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str3.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str3.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str3.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str3.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                sb.append("[");
            }
            sb.append("L");
        }
        if (str2.length() > 0) {
            sb.append(str2.concat("."));
        }
        sb.append(kotlin.text.t.q(str3, '.', '$'));
        if (i > 0) {
            sb.append(";");
        }
        return vv1.e.a(classLoader, sb.toString());
    }

    public static final Annotation j(rv1.c cVar) {
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarD = DescriptorUtilsKt.d(cVar);
        Class<?> clsK = dVarD != null ? k(dVarD) : null;
        if (clsK == null) {
            clsK = null;
        }
        if (clsK == null) {
            return null;
        }
        Set<Map.Entry<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>>> setEntrySet = cVar.a().entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            kotlin.reflect.jvm.internal.impl.name.f fVar = (kotlin.reflect.jvm.internal.impl.name.f) entry.getKey();
            kotlin.reflect.jvm.internal.impl.resolve.constants.g gVar = (kotlin.reflect.jvm.internal.impl.resolve.constants.g) entry.getValue();
            ClassLoader classLoader = clsK.getClassLoader();
            kotlin.jvm.internal.i.e(classLoader, "getClassLoader(...)");
            Object objM = m(gVar, classLoader);
            Pair pair = objM != null ? new Pair(fVar.b(), objM) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapP = kotlin.collections.i0.p(arrayList);
        Set setKeySet = mapP.keySet();
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(setKeySet));
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsK.getDeclaredMethod((String) it2.next(), new Class[0]));
        }
        return (Annotation) kotlin.reflect.jvm.internal.calls.d.a(clsK, mapP, arrayList2);
    }

    @Nullable
    public static final Class<?> k(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        kotlin.jvm.internal.i.f(dVar, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.u0 u0VarF = dVar.f();
        kotlin.jvm.internal.i.e(u0VarF, "getSource(...)");
        if (u0VarF instanceof kotlin.reflect.jvm.internal.impl.load.kotlin.x) {
            return ((vv1.f) ((kotlin.reflect.jvm.internal.impl.load.kotlin.x) u0VarF).b).a;
        }
        if (u0VarF instanceof vv1.k.a) {
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s sVar = ((vv1.k.a) u0VarF).b;
            kotlin.jvm.internal.i.d(sVar, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o) sVar).a;
        }
        kotlin.reflect.jvm.internal.impl.name.b bVarF = DescriptorUtilsKt.f(dVar);
        if (bVarF == null) {
            return null;
        }
        return i(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.d(dVar.getClass()), bVarF, 0);
    }

    @Nullable
    public static final KVisibility l(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.q qVar) {
        if (qVar.equals(kotlin.reflect.jvm.internal.impl.descriptors.p.e)) {
            return KVisibility.PUBLIC;
        }
        if (qVar.equals(kotlin.reflect.jvm.internal.impl.descriptors.p.c)) {
            return KVisibility.PROTECTED;
        }
        if (qVar.equals(kotlin.reflect.jvm.internal.impl.descriptors.p.d)) {
            return KVisibility.INTERNAL;
        }
        if (qVar.equals(kotlin.reflect.jvm.internal.impl.descriptors.p.a) || qVar.equals(kotlin.reflect.jvm.internal.impl.descriptors.p.b)) {
            return KVisibility.PRIVATE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object m(kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> gVar, ClassLoader classLoader) {
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var;
        Class<?> clsI;
        if (gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.a) {
            return j((rv1.c) ((kotlin.reflect.jvm.internal.impl.resolve.constants.a) gVar).a);
        }
        int i = 0;
        if (gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.b) {
            kotlin.reflect.jvm.internal.impl.resolve.constants.b bVar = (kotlin.reflect.jvm.internal.impl.resolve.constants.b) gVar;
            kotlin.reflect.jvm.internal.impl.resolve.constants.x xVar = bVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.x ? (kotlin.reflect.jvm.internal.impl.resolve.constants.x) bVar : null;
            if (xVar != null && (e0Var = xVar.c) != null) {
                Iterable iterable = (Iterable) bVar.a;
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(iterable));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(m((kotlin.reflect.jvm.internal.impl.resolve.constants.g) it.next(), classLoader));
                }
                kotlin.reflect.jvm.internal.impl.name.f fVar = qv1.l.e;
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
                PrimitiveType primitiveTypeR = fVarB == null ? null : qv1.l.r(fVarB);
                int i2 = primitiveTypeR == null ? -1 : a.a[primitiveTypeR.ordinal()];
                T t = bVar.a;
                switch (i2) {
                    case -1:
                        if (!qv1.l.y(e0Var)) {
                            throw new IllegalStateException(("Not an array type: " + e0Var).toString());
                        }
                        kotlin.reflect.jvm.internal.impl.types.e0 type = ((kotlin.reflect.jvm.internal.impl.types.i1) kotlin.collections.y.Z(e0Var.D0())).getType();
                        kotlin.jvm.internal.i.e(type, "getType(...)");
                        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB2 = type.F0().b();
                        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = fVarB2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB2 : null;
                        if (dVar == null) {
                            throw new IllegalStateException(("Not a class type: " + type).toString());
                        }
                        if (qv1.l.H(type)) {
                            int size = ((List) t).size();
                            String[] strArr = new String[size];
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.String");
                                strArr[i] = obj;
                                i++;
                            }
                            return strArr;
                        }
                        if (qv1.l.b(dVar, qv1.n.a.Q)) {
                            int size2 = ((List) t).size();
                            Class[] clsArr = new Class[size2];
                            while (i < size2) {
                                Object obj2 = arrayList.get(i);
                                kotlin.jvm.internal.i.d(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                clsArr[i] = obj2;
                                i++;
                            }
                            return clsArr;
                        }
                        kotlin.reflect.jvm.internal.impl.name.b bVarF = DescriptorUtilsKt.f(dVar);
                        if (bVarF != null && (clsI = i(classLoader, bVarF, 0)) != null) {
                            Object objNewInstance = Array.newInstance(clsI, ((List) t).size());
                            kotlin.jvm.internal.i.d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                            Object[] objArr = (Object[]) objNewInstance;
                            int size3 = arrayList.size();
                            while (i < size3) {
                                objArr[i] = arrayList.get(i);
                                i++;
                            }
                            return objArr;
                        }
                        break;
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                        int size4 = ((List) t).size();
                        boolean[] zArr = new boolean[size4];
                        while (i < size4) {
                            Object obj3 = arrayList.get(i);
                            kotlin.jvm.internal.i.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            zArr[i] = ((Boolean) obj3).booleanValue();
                            i++;
                        }
                        return zArr;
                    case 2:
                        int size5 = ((List) t).size();
                        char[] cArr = new char[size5];
                        while (i < size5) {
                            Object obj4 = arrayList.get(i);
                            kotlin.jvm.internal.i.d(obj4, "null cannot be cast to non-null type kotlin.Char");
                            cArr[i] = ((Character) obj4).charValue();
                            i++;
                        }
                        return cArr;
                    case 3:
                        int size6 = ((List) t).size();
                        byte[] bArr = new byte[size6];
                        while (i < size6) {
                            Object obj5 = arrayList.get(i);
                            kotlin.jvm.internal.i.d(obj5, "null cannot be cast to non-null type kotlin.Byte");
                            bArr[i] = ((Byte) obj5).byteValue();
                            i++;
                        }
                        return bArr;
                    case 4:
                        int size7 = ((List) t).size();
                        short[] sArr = new short[size7];
                        while (i < size7) {
                            Object obj6 = arrayList.get(i);
                            kotlin.jvm.internal.i.d(obj6, "null cannot be cast to non-null type kotlin.Short");
                            sArr[i] = ((Short) obj6).shortValue();
                            i++;
                        }
                        return sArr;
                    case 5:
                        int size8 = ((List) t).size();
                        int[] iArr = new int[size8];
                        while (i < size8) {
                            Object obj7 = arrayList.get(i);
                            kotlin.jvm.internal.i.d(obj7, "null cannot be cast to non-null type kotlin.Int");
                            iArr[i] = ((Integer) obj7).intValue();
                            i++;
                        }
                        return iArr;
                    case 6:
                        int size9 = ((List) t).size();
                        float[] fArr = new float[size9];
                        while (i < size9) {
                            Object obj8 = arrayList.get(i);
                            kotlin.jvm.internal.i.d(obj8, "null cannot be cast to non-null type kotlin.Float");
                            fArr[i] = ((Float) obj8).floatValue();
                            i++;
                        }
                        return fArr;
                    case 7:
                        int size10 = ((List) t).size();
                        long[] jArr = new long[size10];
                        while (i < size10) {
                            Object obj9 = arrayList.get(i);
                            kotlin.jvm.internal.i.d(obj9, "null cannot be cast to non-null type kotlin.Long");
                            jArr[i] = ((Long) obj9).longValue();
                            i++;
                        }
                        return jArr;
                    case 8:
                        int size11 = ((List) t).size();
                        double[] dArr = new double[size11];
                        while (i < size11) {
                            Object obj10 = arrayList.get(i);
                            kotlin.jvm.internal.i.d(obj10, "null cannot be cast to non-null type kotlin.Double");
                            dArr[i] = ((Double) obj10).doubleValue();
                            i++;
                        }
                        return dArr;
                }
            }
        } else if (gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.k) {
            Pair pair = (Pair) ((kotlin.reflect.jvm.internal.impl.resolve.constants.k) gVar).a;
            kotlin.reflect.jvm.internal.impl.name.b bVar2 = (kotlin.reflect.jvm.internal.impl.name.b) pair.component1();
            kotlin.reflect.jvm.internal.impl.name.f fVar2 = (kotlin.reflect.jvm.internal.impl.name.f) pair.component2();
            Class<?> clsI2 = i(classLoader, bVar2, 0);
            if (clsI2 != null) {
                return Enum.valueOf(clsI2, fVar2.b());
            }
        } else {
            if (!(gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.r)) {
                if ((gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.l) || (gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.t)) {
                    return null;
                }
                return gVar.b();
            }
            kotlin.reflect.jvm.internal.impl.resolve.constants.r.a aVar = (kotlin.reflect.jvm.internal.impl.resolve.constants.r.a) ((kotlin.reflect.jvm.internal.impl.resolve.constants.r) gVar).a;
            if (aVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.b) {
                kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar3 = ((kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.b) aVar).a;
                return i(classLoader, fVar3.a, fVar3.b);
            }
            if (!(aVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.C0107a)) {
                throw new NoWhenBranchMatchedException();
            }
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarB3 = ((kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.C0107a) aVar).a.F0().b();
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar2 = fVarB3 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB3 : null;
            if (dVar2 != null) {
                return k(dVar2);
            }
        }
        return null;
    }
}
