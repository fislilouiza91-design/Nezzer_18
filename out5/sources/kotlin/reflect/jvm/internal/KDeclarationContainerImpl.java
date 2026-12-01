package kotlin.reflect.jvm.internal;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.phenix.cache.disk.DiskCachePriority;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u0000 K2\u00020\u0001:\u0004LMNOB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\r\u001a\u0004\u0018\u00010\f*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u000f\u001a\u0004\u0018\u00010\f*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012*\u0006\u0012\u0002\b\u00030\u00042\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u001a\u001a\u00020\u00192\u0010\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00152\u0010\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J+\u0010$\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u0006\u001a\u00020&H&¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0'2\u0006\u0010\u0006\u001a\u00020&H&¢\u0006\u0004\b,\u0010*J\u0019\u0010.\u001a\u0004\u0018\u00010(2\u0006\u0010-\u001a\u00020!H&¢\u0006\u0004\b.\u0010/J)\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003040'2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0004¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u00020(2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0005¢\u0006\u0004\b8\u00109J\u001d\u0010:\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0005¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b<\u0010=J'\u0010?\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\n¢\u0006\u0004\b?\u0010@J\u001b\u0010A\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\bA\u0010BJ\u001b\u0010C\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\bC\u0010BR\u0018\u0010F\u001a\u0006\u0012\u0002\b\u00030\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020G0'8&X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010I¨\u0006P"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/jvm/internal/c;", "<init>", "()V", "Ljava/lang/Class;", "", OfficialTabModelKey.NAME, "", "parameterTypes", "returnType", "", "isStaticDefault", "Ljava/lang/reflect/Method;", "lookupMethod", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/reflect/Method;", "tryGetMethod", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;", "", "Ljava/lang/reflect/Constructor;", "tryGetConstructor", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;", "", MtopConnection.KEY_RESULT, "valueParameters", "isConstructor", "Lkotlin/l;", "addParametersAndMasks", "(Ljava/util/List;Ljava/util/List;Z)V", "desc", "parseReturnType", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$c;", "parseJvmDescriptor", "(Ljava/lang/String;Z)Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$c;", "", "begin", "end", "parseType", "(Ljava/lang/String;II)Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/impl/name/f;", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/n0;", "getProperties", "(Lkotlin/reflect/jvm/internal/impl/name/f;)Ljava/util/Collection;", "Lkotlin/reflect/jvm/internal/impl/descriptors/t;", "getFunctions", PowerMsg4WW.KEY_INDEX, "getLocalProperty", "(I)Lkotlin/reflect/jvm/internal/impl/descriptors/n0;", "Lnw1/j;", "scope", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "belonginess", "Lkotlin/reflect/jvm/internal/y;", "getMembers", "(Lnw1/j;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;)Ljava/util/Collection;", "signature", "findPropertyDescriptor", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/descriptors/n0;", "findFunctionDescriptor", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/descriptors/t;", "findMethodBySignature", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;", "isMember", "findDefaultMethod", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;", "findConstructorBySignature", "(Ljava/lang/String;)Ljava/lang/reflect/Constructor;", "findDefaultConstructor", "getMethodOwner", "()Ljava/lang/Class;", "methodOwner", "Lkotlin/reflect/jvm/internal/impl/descriptors/h;", "getConstructorDescriptors", "()Ljava/util/Collection;", "constructorDescriptors", "Companion", "b", "MemberBelonginess", "c", "a", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKDeclarationContainerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KDeclarationContainerImpl.kt\nkotlin/reflect/jvm/internal/KDeclarationContainerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,316:1\n1617#2,9:317\n1869#2:326\n1870#2:328\n1626#2:329\n774#2:330\n865#2,2:331\n1491#2:333\n1516#2,3:334\n1519#2,3:344\n774#2:347\n865#2,2:348\n774#2:350\n865#2,2:351\n1#3:327\n1#3:353\n384#4,7:337\n1310#5,2:354\n37#6:356\n36#6,3:357\n37#6:360\n36#6,3:361\n37#6:364\n36#6,3:365\n*S KotlinDebug\n*F\n+ 1 KDeclarationContainerImpl.kt\nkotlin/reflect/jvm/internal/KDeclarationContainerImpl\n*L\n58#1:317,9\n58#1:326\n58#1:328\n58#1:329\n83#1:330\n83#1:331,2\n103#1:333\n103#1:334,3\n103#1:344,3\n128#1:347\n128#1:348,2\n142#1:350\n142#1:351,2\n58#1:327\n103#1:337,7\n197#1:354,2\n207#1:356\n207#1:357,3\n216#1:360\n216#1:361,3\n241#1:364\n241#1:365,3\n*E\n"})
public abstract class KDeclarationContainerImpl implements kotlin.jvm.internal.c {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private static final Class<?> DEFAULT_CONSTRUCTOR_MARKER = DefaultConstructorMarker.class;

    @NotNull
    private static final Regex LOCAL_PROPERTY_SIGNATURE = new Regex("<v#(\\d+)>");

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tj\u0002\b\u0004j\u0002\b\u0005¨\u0006\n"}, d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "", "<init>", "(Ljava/lang/String;I)V", "DECLARED", "INHERITED", "accept", "", "member", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum MemberBelonginess {
        DECLARED,
        INHERITED;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

        public final boolean accept(@NotNull CallableMemberDescriptor member) {
            kotlin.jvm.internal.i.f(member, "member");
            return member.getKind().isReal() == (this == DECLARED);
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$a, reason: from kotlin metadata */
    public static final class Companion {
    }

    public abstract class b {
        public static final /* synthetic */ kotlin.reflect.l<Object>[] b = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(b.class, "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", 0))};

        @NotNull
        public final t2.a a;

        public b(KDeclarationContainerImpl kDeclarationContainerImpl) {
            this.a = t2.a(null, new z0(kDeclarationContainerImpl));
        }
    }

    public static final class c {

        @NotNull
        public final ArrayList a;

        @Nullable
        public final Class<?> b;

        public c(@Nullable Class cls, @NotNull ArrayList arrayList) {
            this.a = arrayList;
            this.b = cls;
        }
    }

    public static final class d extends i {
        @Override // kotlin.reflect.jvm.internal.i, kotlin.reflect.jvm.internal.impl.descriptors.k
        public final Object b(tv1.k kVar, Object obj) {
            kotlin.l data = (kotlin.l) obj;
            kotlin.jvm.internal.i.f(data, "data");
            throw new IllegalStateException("No constructors should appear here: " + kVar);
        }
    }

    private final void addParametersAndMasks(List<Class<?>> result, List<? extends Class<?>> valueParameters, boolean isConstructor) {
        if (kotlin.jvm.internal.i.a(kotlin.collections.y.Q(valueParameters), DEFAULT_CONSTRUCTOR_MARKER)) {
            valueParameters = valueParameters.subList(0, valueParameters.size() - 1);
        }
        result.addAll(valueParameters);
        int size = (valueParameters.size() + 31) / 32;
        for (int i = 0; i < size; i++) {
            Class<?> TYPE = Integer.TYPE;
            kotlin.jvm.internal.i.e(TYPE, "TYPE");
            result.add(TYPE);
        }
        Class<?> cls = isConstructor ? DEFAULT_CONSTRUCTOR_MARKER : Object.class;
        kotlin.jvm.internal.i.c(cls);
        result.add(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence findFunctionDescriptor$lambda$9(kotlin.reflect.jvm.internal.impl.descriptors.t descriptor) {
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        return kotlin.reflect.jvm.internal.impl.renderer.m.c.w(descriptor) + " | " + x2.c(descriptor).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findPropertyDescriptor$lambda$3(kotlin.reflect.jvm.internal.impl.descriptors.q qVar, kotlin.reflect.jvm.internal.impl.descriptors.q qVar2) {
        Integer numB = kotlin.reflect.jvm.internal.impl.descriptors.p.b(qVar, qVar2);
        if (numB != null) {
            return numB.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findPropertyDescriptor$lambda$4(kv1.p pVar, Object obj, Object obj2) {
        return ((Number) pVar.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence findPropertyDescriptor$lambda$5(kotlin.reflect.jvm.internal.impl.descriptors.n0 descriptor) {
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        return kotlin.reflect.jvm.internal.impl.renderer.m.c.w(descriptor) + " | " + x2.b(descriptor).a();
    }

    private final Method lookupMethod(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2, boolean z) {
        String str2;
        Class<?>[] clsArr2;
        Class<?> cls3;
        boolean z2;
        Class<?> clsA;
        if (z) {
            clsArr[0] = cls;
        }
        Method methodTryGetMethod = tryGetMethod(cls, str, clsArr, cls2);
        if (methodTryGetMethod != null) {
            return methodTryGetMethod;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null) {
            Method methodLookupMethod = lookupMethod(superclass, str, clsArr, cls2, z);
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z2 = z;
            if (methodLookupMethod != null) {
                return methodLookupMethod;
            }
        } else {
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z2 = z;
        }
        kotlin.jvm.internal.a aVarA = kotlin.jvm.internal.b.a(cls.getInterfaces());
        while (aVarA.hasNext()) {
            Class<?> cls4 = (Class) aVarA.next();
            kotlin.jvm.internal.i.c(cls4);
            Method methodLookupMethod2 = lookupMethod(cls4, str2, clsArr2, cls3, z2);
            if (methodLookupMethod2 != null) {
                return methodLookupMethod2;
            }
            if (z2 && (clsA = vv1.e.a(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.d(cls4), cls4.getName().concat("$DefaultImpls"))) != null) {
                clsArr2[0] = cls4;
                Method methodTryGetMethod2 = tryGetMethod(clsA, str2, clsArr2, cls3);
                if (methodTryGetMethod2 != null) {
                    return methodTryGetMethod2;
                }
            }
        }
        return null;
    }

    private final c parseJvmDescriptor(String desc, boolean parseReturnType) {
        int iB;
        ArrayList arrayList = new ArrayList();
        int i = 1;
        while (desc.charAt(i) != ')') {
            int i2 = i;
            while (desc.charAt(i2) == '[') {
                i2++;
            }
            char cCharAt = desc.charAt(i2);
            if (kotlin.text.w.v("VZCBSIFJD", cCharAt)) {
                iB = i2 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: ".concat(desc));
                }
                iB = kotlin.text.w.B(desc, ';', i, 4) + 1;
            }
            arrayList.add(parseType(desc, i, iB));
            i = iB;
        }
        return new c(parseReturnType ? parseType(desc, i + 1, desc.length()) : null, arrayList);
    }

    private final Class<?> parseType(String desc, int begin, int end) throws ClassNotFoundException {
        char cCharAt = desc.charAt(begin);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            ClassLoader classLoaderD = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.d(getJClass());
            String strSubstring = desc.substring(begin + 1, end - 1);
            kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderD.loadClass(kotlin.text.t.q(strSubstring, '/', '.'));
            kotlin.jvm.internal.i.e(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class<?> TYPE = Void.TYPE;
            kotlin.jvm.internal.i.e(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            Class<?> type = parseType(desc, begin + 1, end);
            kotlin.reflect.jvm.internal.impl.name.c cVar = z2.a;
            kotlin.jvm.internal.i.f(type, "<this>");
            return Array.newInstance(type, 0).getClass();
        }
        switch (cCharAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case DiskCachePriority.TOP_USED_4 /* 68 */:
                return Double.TYPE;
            default:
                throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: ".concat(desc));
        }
    }

    private final Constructor<?> tryGetConstructor(Class<?> cls, List<? extends Class<?>> list) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private final Method tryGetMethod(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (kotlin.jvm.internal.i.a(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            kotlin.jvm.internal.i.e(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (kotlin.jvm.internal.i.a(method.getName(), str) && kotlin.jvm.internal.i.a(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    @Nullable
    public final Constructor<?> findConstructorBySignature(@NotNull String desc) {
        kotlin.jvm.internal.i.f(desc, "desc");
        return tryGetConstructor(getJClass(), parseJvmDescriptor(desc, false).a);
    }

    @Nullable
    public final Constructor<?> findDefaultConstructor(@NotNull String desc) {
        kotlin.jvm.internal.i.f(desc, "desc");
        Class<?> jClass = getJClass();
        ArrayList arrayList = new ArrayList();
        addParametersAndMasks(arrayList, parseJvmDescriptor(desc, false).a, true);
        kotlin.l lVar = kotlin.l.a;
        return tryGetConstructor(jClass, arrayList);
    }

    @Nullable
    public final Method findDefaultMethod(@NotNull String name, @NotNull String desc, boolean isMember) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(desc, "desc");
        if (name.equals("<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (isMember) {
            arrayList.add(getJClass());
        }
        c jvmDescriptor = parseJvmDescriptor(desc, true);
        addParametersAndMasks(arrayList, jvmDescriptor.a, false);
        Class<?> methodOwner = getMethodOwner();
        String strConcat = name.concat("$default");
        Class<?>[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class<?> cls = jvmDescriptor.b;
        kotlin.jvm.internal.i.c(cls);
        return lookupMethod(methodOwner, strConcat, clsArr, cls, isMember);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00b1  */
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.t findFunctionDescriptor(@NotNull String name, @NotNull String signature) {
        List functions;
        ArrayList arrayList;
        String strA;
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(signature, "signature");
        if (name.equals("<init>")) {
            functions = kotlin.collections.y.i0(getConstructorDescriptors());
            arrayList = new ArrayList();
            for (Object obj : functions) {
                kotlin.reflect.jvm.internal.impl.descriptors.h hVar = (kotlin.reflect.jvm.internal.impl.descriptors.h) obj;
                if (hVar.U()) {
                    kotlin.reflect.jvm.internal.impl.descriptors.g gVarD = hVar.d();
                    kotlin.jvm.internal.i.e(gVarD, "getContainingDeclaration(...)");
                    if (iw1.i.d(gVarD)) {
                        String strA2 = x2.c(hVar).a();
                        if (!kotlin.text.t.t(strA2, "constructor-impl", false) || !kotlin.text.t.l(strA2, ")V", false)) {
                            throw new IllegalArgumentException(("Invalid signature of " + hVar + ": " + strA2).toString());
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(kotlin.text.w.J(strA2, "V"));
                        kotlin.reflect.jvm.internal.impl.descriptors.g gVarD2 = hVar.d();
                        kotlin.jvm.internal.i.e(gVarD2, "getContainingDeclaration(...)");
                        kotlin.reflect.jvm.internal.impl.name.b bVarF = DescriptorUtilsKt.f(gVarD2);
                        kotlin.jvm.internal.i.c(bVarF);
                        sb.append(hw1.b.b(bVarF.b()));
                        strA = sb.toString();
                    } else {
                        strA = x2.c(hVar).a();
                    }
                } else {
                    strA = x2.c(hVar).a();
                }
                if (kotlin.jvm.internal.i.a(strA, signature)) {
                    arrayList.add(obj);
                }
            }
        } else {
            functions = getFunctions(kotlin.reflect.jvm.internal.impl.name.f.i(name));
            arrayList = new ArrayList();
            for (Object obj2 : functions) {
                if (kotlin.jvm.internal.i.a(x2.c((kotlin.reflect.jvm.internal.impl.descriptors.t) obj2).a(), signature)) {
                    arrayList.add(obj2);
                }
            }
        }
        if (arrayList.size() == 1) {
            return (kotlin.reflect.jvm.internal.impl.descriptors.t) kotlin.collections.y.Z(arrayList);
        }
        String strN = kotlin.collections.y.N(functions, "\n", null, null, y0.a, 30);
        StringBuilder sbC = ag0.i.c("Function '", name, "' (JVM signature: ", signature, ") not resolved in ");
        sbC.append(this);
        sbC.append(':');
        sbC.append(strN.length() == 0 ? " no members found" : "\n".concat(strN));
        throw new KotlinReflectionInternalError(sbC.toString());
    }

    @Nullable
    public final Method findMethodBySignature(@NotNull String name, @NotNull String desc) {
        Method methodLookupMethod;
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(desc, "desc");
        if (name.equals("<init>")) {
            return null;
        }
        c jvmDescriptor = parseJvmDescriptor(desc, true);
        Class<?>[] clsArr = (Class[]) jvmDescriptor.a.toArray(new Class[0]);
        Class<?> cls = jvmDescriptor.b;
        kotlin.jvm.internal.i.c(cls);
        Method methodLookupMethod2 = lookupMethod(getMethodOwner(), name, clsArr, cls, false);
        if (methodLookupMethod2 != null) {
            return methodLookupMethod2;
        }
        if (!getMethodOwner().isInterface() || (methodLookupMethod = lookupMethod(Object.class, name, clsArr, cls, false)) == null) {
            return null;
        }
        return methodLookupMethod;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.n0 findPropertyDescriptor(@NotNull String name, @NotNull String signature) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(signature, "signature");
        kotlin.text.j jVarMatchEntire = LOCAL_PROPERTY_SIGNATURE.matchEntire(signature);
        if (jVarMatchEntire != null) {
            String str = (String) ((kotlin.text.k.a) jVarMatchEntire.a().a.b()).get(1);
            kotlin.reflect.jvm.internal.impl.descriptors.n0 localProperty = getLocalProperty(Integer.parseInt(str));
            if (localProperty != null) {
                return localProperty;
            }
            StringBuilder sbA = androidx.appcompat.view.a.a("Local property #", str, " not found in ");
            sbA.append(getJClass());
            throw new KotlinReflectionInternalError(sbA.toString());
        }
        Collection<kotlin.reflect.jvm.internal.impl.descriptors.n0> properties = getProperties(kotlin.reflect.jvm.internal.impl.name.f.i(name));
        ArrayList arrayList = new ArrayList();
        for (Object obj : properties) {
            if (kotlin.jvm.internal.i.a(x2.b((kotlin.reflect.jvm.internal.impl.descriptors.n0) obj).a(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            StringBuilder sbC = ag0.i.c("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
            sbC.append(this);
            throw new KotlinReflectionInternalError(sbC.toString());
        }
        if (arrayList.size() == 1) {
            return (kotlin.reflect.jvm.internal.impl.descriptors.n0) kotlin.collections.y.Z(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            kotlin.reflect.jvm.internal.impl.descriptors.q visibility = ((kotlin.reflect.jvm.internal.impl.descriptors.n0) obj2).getVisibility();
            Object arrayList2 = linkedHashMap.get(visibility);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(visibility, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        Collection collectionValues = kotlin.collections.h0.d(linkedHashMap, new w0()).values();
        kotlin.jvm.internal.i.e(collectionValues, "<get-values>(...)");
        List list = (List) kotlin.collections.y.O(collectionValues);
        if (list.size() == 1) {
            return (kotlin.reflect.jvm.internal.impl.descriptors.n0) kotlin.collections.y.G(list);
        }
        String strN = kotlin.collections.y.N(getProperties(kotlin.reflect.jvm.internal.impl.name.f.i(name)), "\n", null, null, x0.a, 30);
        StringBuilder sbC2 = ag0.i.c("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
        sbC2.append(this);
        sbC2.append(':');
        sbC2.append(strN.length() == 0 ? " no members found" : "\n".concat(strN));
        throw new KotlinReflectionInternalError(sbC2.toString());
    }

    @NotNull
    public abstract Collection<kotlin.reflect.jvm.internal.impl.descriptors.h> getConstructorDescriptors();

    @NotNull
    public abstract Collection<kotlin.reflect.jvm.internal.impl.descriptors.t> getFunctions(@NotNull kotlin.reflect.jvm.internal.impl.name.f name);

    @Nullable
    public abstract kotlin.reflect.jvm.internal.impl.descriptors.n0 getLocalProperty(int index);

    /* JADX WARN: Code duplicated, block: B:12:0x004e  */
    @NotNull
    public final Collection<y<?>> getMembers(@NotNull nw1.j scope, @NotNull MemberBelonginess belonginess) {
        y yVar;
        kotlin.jvm.internal.i.f(scope, "scope");
        kotlin.jvm.internal.i.f(belonginess, "belonginess");
        d dVar = new d(this);
        Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> collectionA = nw1.m.a.a(scope, null, 3);
        ArrayList arrayList = new ArrayList();
        for (kotlin.reflect.jvm.internal.impl.descriptors.i iVar : collectionA) {
            if (iVar instanceof CallableMemberDescriptor) {
                CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) iVar;
                if (kotlin.jvm.internal.i.a(callableMemberDescriptor.getVisibility(), kotlin.reflect.jvm.internal.impl.descriptors.p.h) || !belonginess.accept(callableMemberDescriptor)) {
                    yVar = null;
                } else {
                    yVar = (y) iVar.v(dVar, kotlin.l.a);
                }
            } else {
                yVar = null;
            }
            if (yVar != null) {
                arrayList.add(yVar);
            }
        }
        return kotlin.collections.y.i0(arrayList);
    }

    @NotNull
    public Class<?> getMethodOwner() {
        Class<?> jClass = getJClass();
        List<kotlin.reflect.d<? extends Object>> list = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a;
        kotlin.jvm.internal.i.f(jClass, "<this>");
        Class<? extends Object> cls = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.c.get(jClass);
        return cls == null ? getJClass() : cls;
    }

    @NotNull
    public abstract Collection<kotlin.reflect.jvm.internal.impl.descriptors.n0> getProperties(@NotNull kotlin.reflect.jvm.internal.impl.name.f name);
}
