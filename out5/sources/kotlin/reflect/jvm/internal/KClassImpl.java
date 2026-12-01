package kotlin.reflect.jvm.internal;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.reflect.KVisibility;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u00052\u00020\u0006:\u0001lB\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020&2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b)\u0010(R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010,R'\u0010/\u001a\u0012\u0012\u000e\u0012\f0.R\b\u0012\u0004\u0012\u00028\u00000\u00000-8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000204038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u001e\u0010;\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003080\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020<0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010:R\u0016\u0010@\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010!R\u0016\u0010B\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010!R \u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000C0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010:R\u001e\u0010G\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010:R\u0016\u0010J\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020K038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u00106R\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020N038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u00106R\"\u0010R\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u00106R\u0016\u0010V\u001a\u0004\u0018\u00010S8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010Y\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010XR\u0014\u0010Z\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010XR\u0014\u0010[\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010XR\u0014\u0010\\\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010XR\u0014\u0010]\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010XR\u0014\u0010^\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010XR\u0014\u0010_\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010XR\u0014\u0010`\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010XR\u0014\u0010c\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0014\u0010#\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u0014\u0010i\u001a\u00020f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0014\u0010k\u001a\u00020f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bj\u0010h¨\u0006m"}, d2 = {"Lkotlin/reflect/jvm/internal/KClassImpl;", "", "T", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/reflect/d;", "Lkotlin/reflect/jvm/internal/u0;", "Lkotlin/reflect/jvm/internal/r2;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "Lkotlin/reflect/jvm/internal/impl/name/f;", OfficialTabModelKey.NAME, "", "Lkotlin/reflect/jvm/internal/impl/descriptors/n0;", "getProperties", "(Lkotlin/reflect/jvm/internal/impl/name/f;)Ljava/util/Collection;", "Lkotlin/reflect/jvm/internal/impl/descriptors/t;", "getFunctions", "", PowerMsg4WW.KEY_INDEX, "getLocalProperty", "(I)Lkotlin/reflect/jvm/internal/impl/descriptors/n0;", "value", "", "isInstance", "(Ljava/lang/Object;)Z", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/name/b;", "classId", "Lvv1/j;", "moduleData", "Lkotlin/reflect/jvm/internal/impl/descriptors/d;", "createSyntheticClassOrFail", "(Lkotlin/reflect/jvm/internal/impl/name/b;Lvv1/j;)Lkotlin/reflect/jvm/internal/impl/descriptors/d;", "createSyntheticClass", "Ljava/lang/Class;", "getJClass", "()Ljava/lang/Class;", "Lkotlin/e;", "Lkotlin/reflect/jvm/internal/KClassImpl$a;", "data", "Lkotlin/e;", "getData", "()Lkotlin/e;", "", "", "getAnnotations", "()Ljava/util/List;", "annotations", "Lkotlin/reflect/c;", "getMembers", "()Ljava/util/Collection;", "members", "Lkotlin/reflect/jvm/internal/impl/descriptors/h;", "getConstructorDescriptors", "constructorDescriptors", "getSimpleName", "simpleName", "getQualifiedName", "qualifiedName", "Lkotlin/reflect/KFunction;", "getConstructors", "constructors", "getNestedClasses", "nestedClasses", "getObjectInstance", "()Ljava/lang/Object;", "objectInstance", "Lkotlin/reflect/q;", "getTypeParameters", "typeParameters", "Lkotlin/reflect/p;", "getSupertypes", "supertypes", "getSealedSubclasses", "sealedSubclasses", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "visibility", "isFinal", "()Z", "isOpen", "isAbstract", "isSealed", "isData", TLogEventConst.PARAM_IS_INNER, "isCompanion", "isFun", "isValue", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "Lnw1/j;", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "memberScope", "getStaticScope$kotlin_reflection", "staticScope", "a", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KClassImpl<T> extends KDeclarationContainerImpl implements kotlin.reflect.d<T>, u0, r2 {
    public static final /* synthetic */ int a = 0;

    @NotNull
    private final kotlin.e<KClassImpl<T>.a> data;

    @NotNull
    private final Class<T> jClass;

    @SourceDebugExtension({"SMAP\nKClassImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KClassImpl.kt\nkotlin/reflect/jvm/internal/KClassImpl$Data\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,361:1\n1563#2:362\n1634#2,3:363\n827#2:366\n855#2,2:367\n1617#2,9:369\n1869#2:378\n1870#2:381\n1626#2:382\n1563#2:383\n1634#2,3:384\n1634#2,3:387\n1740#2,3:390\n1617#2,9:393\n1869#2:402\n1870#2:404\n1626#2:405\n1#3:379\n1#3:380\n1#3:403\n*S KotlinDebug\n*F\n+ 1 KClassImpl.kt\nkotlin/reflect/jvm/internal/KClassImpl$Data\n*L\n105#1:362\n105#1:363,3\n111#1:366\n111#1:367,2\n112#1:369,9\n112#1:378\n112#1:381\n112#1:382\n132#1:383\n132#1:384,3\n138#1:387,3\n155#1:390,3\n165#1:393,9\n165#1:402\n165#1:404\n165#1:405\n112#1:380\n165#1:403\n*E\n"})
    public final class a extends KDeclarationContainerImpl.b {
        public static final /* synthetic */ kotlin.reflect.l<Object>[] t;

        @NotNull
        public final t2.a c;

        @NotNull
        public final t2.a d;

        @NotNull
        public final t2.a e;

        @NotNull
        public final t2.a f;

        @NotNull
        public final t2.a g;

        @NotNull
        public final t2.a h;

        @NotNull
        public final Object i;

        @NotNull
        public final t2.a j;

        @NotNull
        public final t2.a k;

        @NotNull
        public final t2.a l;

        @NotNull
        public final t2.a m;

        @NotNull
        public final t2.a n;

        @NotNull
        public final t2.a o;

        @NotNull
        public final t2.a p;

        @NotNull
        public final t2.a q;

        @NotNull
        public final t2.a r;

        @NotNull
        public final t2.a s;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(a.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0);
            kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
            t = new kotlin.reflect.l[]{mVar.property1(propertyReference1Impl), androidx.core.app.q.c(a.class, "annotations", "getAnnotations()Ljava/util/List;", 0, mVar), androidx.core.app.q.c(a.class, "simpleName", "getSimpleName()Ljava/lang/String;", 0, mVar), androidx.core.app.q.c(a.class, "qualifiedName", "getQualifiedName()Ljava/lang/String;", 0, mVar), androidx.core.app.q.c(a.class, "constructors", "getConstructors()Ljava/util/Collection;", 0, mVar), androidx.core.app.q.c(a.class, "nestedClasses", "getNestedClasses()Ljava/util/Collection;", 0, mVar), androidx.core.app.q.c(a.class, "typeParameters", "getTypeParameters()Ljava/util/List;", 0, mVar), androidx.core.app.q.c(a.class, "supertypes", "getSupertypes()Ljava/util/List;", 0, mVar), androidx.core.app.q.c(a.class, "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;", 0, mVar), androidx.core.app.q.c(a.class, "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;", 0, mVar), androidx.core.app.q.c(a.class, "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;", 0, mVar), androidx.core.app.q.c(a.class, "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;", 0, mVar), androidx.core.app.q.c(a.class, "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;", 0, mVar), androidx.core.app.q.c(a.class, "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;", 0, mVar), androidx.core.app.q.c(a.class, "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;", 0, mVar), androidx.core.app.q.c(a.class, "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;", 0, mVar), androidx.core.app.q.c(a.class, "allMembers", "getAllMembers()Ljava/util/Collection;", 0, mVar)};
        }

        public a(KClassImpl kClassImpl) {
            super(kClassImpl);
            this.c = t2.a(null, new a0(kClassImpl));
            this.d = t2.a(null, new l0(this, 0));
            this.e = t2.a(null, new m0(this, kClassImpl));
            this.f = t2.a(null, new n0(kClassImpl, 0));
            this.g = t2.a(null, new o0(kClassImpl, 0));
            this.h = t2.a(null, new p0(this, 0));
            this.i = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new q0(this, kClassImpl));
            this.j = t2.a(null, new r0(this, kClassImpl));
            this.k = t2.a(null, new s0(this, kClassImpl));
            this.l = t2.a(null, new t0(this));
            this.m = t2.a(null, new b0(kClassImpl, 0));
            this.n = t2.a(null, new c0(kClassImpl));
            this.o = t2.a(null, new d0(kClassImpl, 0));
            this.p = t2.a(null, new e0(kClassImpl, 0));
            this.q = t2.a(null, new f0(this, 0));
            this.r = t2.a(null, new g0(this, 0));
            t2.a(null, new h0(this, 0));
            this.s = t2.a(null, new i0(this));
        }

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.descriptors.d a() {
            kotlin.reflect.l<Object> lVar = t[0];
            Object objInvoke = this.c.invoke();
            kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
            return (kotlin.reflect.jvm.internal.impl.descriptors.d) objInvoke;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            try {
                iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KotlinClassHeader.Kind.SYNTHETIC_CLASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[KotlinClassHeader.Kind.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[KotlinClassHeader.Kind.CLASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    public static final class c extends nw1.f {
        @Override // nw1.f
        public final List<kotlin.reflect.jvm.internal.impl.descriptors.t> h() {
            return EmptyList.INSTANCE;
        }
    }

    public KClassImpl(@NotNull Class<T> jClass) {
        kotlin.jvm.internal.i.f(jClass, "jClass");
        this.jClass = jClass;
        this.data = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new z(this, 0));
    }

    private final kotlin.reflect.jvm.internal.impl.descriptors.d createSyntheticClass(kotlin.reflect.jvm.internal.impl.name.b classId, vv1.j moduleData) {
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.m mVar = moduleData.a;
        tv1.q qVar = new tv1.q(mVar.b, classId.a);
        kotlin.reflect.jvm.internal.impl.name.f fVarF = classId.f();
        Modality modality = Modality.FINAL;
        ClassKind classKind = ClassKind.CLASS;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.m mVar2 = moduleData.a;
        List listB = kotlin.collections.q.b(mVar2.b.j().k("Any").n());
        LockBasedStorageManager lockBasedStorageManager = mVar2.a;
        tv1.m mVar3 = new tv1.m(qVar, fVarF, modality, classKind, listB, lockBasedStorageManager);
        mVar3.D0(new c(lockBasedStorageManager, mVar3), EmptySet.INSTANCE, null);
        return mVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlin.reflect.jvm.internal.impl.descriptors.d createSyntheticClassOrFail(kotlin.reflect.jvm.internal.impl.name.b classId, vv1.j moduleData) {
        KotlinClassHeader kotlinClassHeader;
        if (getJClass().isSynthetic()) {
            return createSyntheticClass(classId, moduleData);
        }
        vv1.f fVarA = vv1.f.a.a(getJClass());
        KotlinClassHeader.Kind kind = (fVarA == null || (kotlinClassHeader = fVarA.b) == null) ? null : kotlinClassHeader.a;
        switch (kind == null ? -1 : b.a[kind.ordinal()]) {
            case -1:
            case 6:
                throw new KotlinReflectionInternalError("Unresolved class: " + getJClass() + " (kind = " + kind + ')');
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
            case 3:
            case 4:
                return createSyntheticClass(classId, moduleData);
            case 5:
                throw new KotlinReflectionInternalError("Unknown class: " + getJClass() + " (kind = " + kind + ')');
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a data$lambda$0(KClassImpl kClassImpl) {
        return new a(kClassImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlin.reflect.jvm.internal.impl.name.b getClassId() {
        PrimitiveType primitiveType;
        kotlin.reflect.jvm.internal.impl.name.b bVar = x2.a;
        Class<T> klass = getJClass();
        kotlin.jvm.internal.i.f(klass, "klass");
        if (klass.isArray()) {
            Class<?> componentType = klass.getComponentType();
            kotlin.jvm.internal.i.e(componentType, "getComponentType(...)");
            primitiveType = componentType.isPrimitive() ? JvmPrimitiveType.get(componentType.getSimpleName()).getPrimitiveType() : null;
            if (primitiveType != null) {
                return new kotlin.reflect.jvm.internal.impl.name.b(qv1.n.l, primitiveType.getArrayTypeName());
            }
            kotlin.reflect.jvm.internal.impl.name.c cVarG = qv1.n.a.g.g();
            return new kotlin.reflect.jvm.internal.impl.name.b(cVarG.b(), cVarG.a.f());
        }
        if (klass.equals(Void.TYPE)) {
            return x2.a;
        }
        primitiveType = klass.isPrimitive() ? JvmPrimitiveType.get(klass.getSimpleName()).getPrimitiveType() : null;
        if (primitiveType != null) {
            return new kotlin.reflect.jvm.internal.impl.name.b(qv1.n.l, primitiveType.getTypeName());
        }
        kotlin.reflect.jvm.internal.impl.name.b bVarA = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(klass);
        if (!bVarA.c) {
            String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a;
            kotlin.reflect.jvm.internal.impl.name.c fqName = bVarA.a();
            kotlin.jvm.internal.i.f(fqName, "fqName");
            kotlin.reflect.jvm.internal.impl.name.b bVar2 = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.h.get(fqName.a);
            if (bVar2 != null) {
                return bVar2;
            }
        }
        return bVarA;
    }

    public boolean equals(@Nullable Object other) {
        return (other instanceof KClassImpl) && jv1.a.c(this).equals(jv1.a.c((kotlin.reflect.d) other));
    }

    @Override // kotlin.reflect.b
    @NotNull
    public List<Annotation> getAnnotations() {
        KClassImpl<T>.a value = this.data.getValue();
        value.getClass();
        kotlin.reflect.l<Object> lVar = a.t[1];
        Object objInvoke = value.d.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public Collection<kotlin.reflect.jvm.internal.impl.descriptors.h> getConstructorDescriptors() {
        kotlin.reflect.jvm.internal.impl.descriptors.d descriptor = getDescriptor();
        if (descriptor.getKind() == ClassKind.INTERFACE || descriptor.getKind() == ClassKind.OBJECT) {
            return EmptyList.INSTANCE;
        }
        Collection<kotlin.reflect.jvm.internal.impl.descriptors.c> collectionH = descriptor.h();
        kotlin.jvm.internal.i.e(collectionH, "getConstructors(...)");
        return collectionH;
    }

    @NotNull
    public Collection<KFunction<T>> getConstructors() {
        KClassImpl<T>.a value = this.data.getValue();
        value.getClass();
        kotlin.reflect.l<Object> lVar = a.t[4];
        Object objInvoke = value.g.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return (Collection) objInvoke;
    }

    @NotNull
    public final kotlin.e<KClassImpl<T>.a> getData() {
        return this.data;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public Collection<kotlin.reflect.jvm.internal.impl.descriptors.t> getFunctions(@NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        nw1.j memberScope$kotlin_reflection = getMemberScope$kotlin_reflection();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        return kotlin.collections.y.V(memberScope$kotlin_reflection.g(name, noLookupLocation), getStaticScope$kotlin_reflection().g(name, noLookupLocation));
    }

    @Override // kotlin.jvm.internal.c
    @NotNull
    public Class<T> getJClass() {
        return this.jClass;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @Nullable
    public kotlin.reflect.jvm.internal.impl.descriptors.n0 getLocalProperty(int index) {
        Class<?> declaringClass;
        if (getJClass().getSimpleName().equals("DefaultImpls") && (declaringClass = getJClass().getDeclaringClass()) != null && declaringClass.isInterface()) {
            kotlin.reflect.d dVarE = jv1.a.e(declaringClass);
            kotlin.jvm.internal.i.d(dVarE, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((KClassImpl) dVarE).getLocalProperty(index);
        }
        kotlin.reflect.jvm.internal.impl.descriptors.d descriptor = getDescriptor();
        DeserializedClassDescriptor deserializedClassDescriptor = descriptor instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) descriptor : null;
        if (deserializedClassDescriptor != null) {
            GeneratedMessageLite.e<ProtoBuf$Class, List<ProtoBuf$Property>> classLocalVariable = JvmProtoBuf.j;
            kotlin.jvm.internal.i.e(classLocalVariable, "classLocalVariable");
            ProtoBuf$Class protoBuf$Class = deserializedClassDescriptor.e;
            kotlin.jvm.internal.i.f(protoBuf$Class, "<this>");
            ProtoBuf$Property protoBuf$Property = (ProtoBuf$Property) (index < protoBuf$Class.getExtensionCount(classLocalVariable) ? protoBuf$Class.getExtension(classLocalVariable, index) : null);
            if (protoBuf$Property != null) {
                Class<T> jClass = getJClass();
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.o oVar = deserializedClassDescriptor.l;
                return (kotlin.reflect.jvm.internal.impl.descriptors.n0) z2.f(jClass, protoBuf$Property, oVar.b, oVar.d, deserializedClassDescriptor.f, KClassImpl$getLocalProperty$2$1$1.INSTANCE);
            }
        }
        return null;
    }

    @NotNull
    public final nw1.j getMemberScope$kotlin_reflection() {
        return getDescriptor().n().l();
    }

    @NotNull
    public Collection<kotlin.reflect.c<?>> getMembers() {
        KClassImpl<T>.a value = this.data.getValue();
        value.getClass();
        kotlin.reflect.l<Object> lVar = a.t[16];
        Object objInvoke = value.s.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return (Collection) objInvoke;
    }

    @NotNull
    public Collection<kotlin.reflect.d<?>> getNestedClasses() {
        KClassImpl<T>.a value = this.data.getValue();
        value.getClass();
        kotlin.reflect.l<Object> lVar = a.t[5];
        Object objInvoke = value.h.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return (Collection) objInvoke;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.e] */
    @Nullable
    public T getObjectInstance() {
        return (T) this.data.getValue().i.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public Collection<kotlin.reflect.jvm.internal.impl.descriptors.n0> getProperties(@NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        nw1.j memberScope$kotlin_reflection = getMemberScope$kotlin_reflection();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        return kotlin.collections.y.V(memberScope$kotlin_reflection.b(name, noLookupLocation), getStaticScope$kotlin_reflection().b(name, noLookupLocation));
    }

    @Override // kotlin.reflect.d
    @Nullable
    public String getQualifiedName() {
        KClassImpl<T>.a value = this.data.getValue();
        value.getClass();
        kotlin.reflect.l<Object> lVar = a.t[3];
        return (String) value.f.invoke();
    }

    @NotNull
    public List<kotlin.reflect.d<? extends T>> getSealedSubclasses() {
        KClassImpl<T>.a value = this.data.getValue();
        value.getClass();
        kotlin.reflect.l<Object> lVar = a.t[8];
        Object objInvoke = value.l.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.d
    @Nullable
    public String getSimpleName() {
        KClassImpl<T>.a value = this.data.getValue();
        value.getClass();
        kotlin.reflect.l<Object> lVar = a.t[2];
        return (String) value.e.invoke();
    }

    @NotNull
    public final nw1.j getStaticScope$kotlin_reflection() {
        nw1.j jVarD0 = getDescriptor().d0();
        kotlin.jvm.internal.i.e(jVarD0, "getStaticScope(...)");
        return jVarD0;
    }

    @Override // kotlin.reflect.d
    @NotNull
    public List<kotlin.reflect.p> getSupertypes() {
        KClassImpl<T>.a value = this.data.getValue();
        value.getClass();
        kotlin.reflect.l<Object> lVar = a.t[7];
        Object objInvoke = value.k.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.d
    @NotNull
    public List<kotlin.reflect.q> getTypeParameters() {
        KClassImpl<T>.a value = this.data.getValue();
        value.getClass();
        kotlin.reflect.l<Object> lVar = a.t[6];
        Object objInvoke = value.j.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    @Nullable
    public KVisibility getVisibility() {
        kotlin.reflect.jvm.internal.impl.descriptors.q visibility = getDescriptor().getVisibility();
        kotlin.jvm.internal.i.e(visibility, "getVisibility(...)");
        return z2.l(visibility);
    }

    public int hashCode() {
        return jv1.a.c(this).hashCode();
    }

    public boolean isAbstract() {
        return getDescriptor().p() == Modality.ABSTRACT;
    }

    public boolean isCompanion() {
        return getDescriptor().T();
    }

    public boolean isData() {
        return getDescriptor().B0();
    }

    public boolean isFinal() {
        return getDescriptor().p() == Modality.FINAL;
    }

    public boolean isFun() {
        return getDescriptor().W();
    }

    public boolean isInner() {
        return getDescriptor().w();
    }

    @Override // kotlin.reflect.d
    public boolean isInstance(@Nullable Object value) {
        Class<T> jClass = getJClass();
        List<kotlin.reflect.d<? extends Object>> list = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a;
        kotlin.jvm.internal.i.f(jClass, "<this>");
        Integer num = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.d.get(jClass);
        if (num != null) {
            return kotlin.jvm.internal.p.f(num.intValue(), value);
        }
        Class<T> jClass2 = getJClass();
        kotlin.jvm.internal.i.f(jClass2, "<this>");
        Class<T> jClass3 = (Class) kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.c.get(jClass2);
        if (jClass3 == null) {
            jClass3 = getJClass();
        }
        return jClass3.isInstance(value);
    }

    public boolean isOpen() {
        return getDescriptor().p() == Modality.OPEN;
    }

    public boolean isSealed() {
        return getDescriptor().p() == Modality.SEALED;
    }

    @Override // kotlin.reflect.d
    public boolean isValue() {
        return getDescriptor().isValue();
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("class ");
        kotlin.reflect.jvm.internal.impl.name.b classId = getClassId();
        kotlin.reflect.jvm.internal.impl.name.c cVar = classId.a;
        String strB = cVar.a.c() ? "" : aa0.z0.b(new StringBuilder(), cVar.a.a, '.');
        sb.append(strB + kotlin.text.t.q(classId.b.a.a, '.', '$'));
        return sb.toString();
    }

    @Override // kotlin.reflect.jvm.internal.u0
    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.d getDescriptor() {
        return this.data.getValue().a();
    }
}
