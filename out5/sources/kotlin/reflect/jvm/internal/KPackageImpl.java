package kotlin.reflect.jvm.internal;

import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Triple;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class KPackageImpl extends KDeclarationContainerImpl {

    @NotNull
    public final Class<?> a;

    @NotNull
    public final Object b;

    public final class a extends KDeclarationContainerImpl.b {
        public static final /* synthetic */ kotlin.reflect.l<Object>[] g;

        @NotNull
        public final t2.a c;

        @NotNull
        public final t2.a d;

        @NotNull
        public final Object e;

        @NotNull
        public final Object f;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(a.class, "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", 0);
            kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
            g = new kotlin.reflect.l[]{mVar.property1(propertyReference1Impl), androidx.core.app.q.c(a.class, "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0, mVar), androidx.core.app.q.c(a.class, "members", "getMembers()Ljava/util/Collection;", 0, mVar)};
        }

        public a(KPackageImpl kPackageImpl) {
            super(kPackageImpl);
            this.c = t2.a(null, new l1(kPackageImpl));
            this.d = t2.a(null, new m1(this));
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
            this.e = kotlin.f.a(lazyThreadSafetyMode, new n1(this, kPackageImpl));
            this.f = kotlin.f.a(lazyThreadSafetyMode, new o1(this));
            t2.a(null, new p1(this, kPackageImpl));
        }
    }

    public KPackageImpl(@NotNull Class<?> jClass) {
        kotlin.jvm.internal.i.f(jClass, "jClass");
        this.a = jClass;
        this.b = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new k1(this));
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof KPackageImpl) {
            return kotlin.jvm.internal.i.a(this.a, ((KPackageImpl) obj).a);
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.h> getConstructorDescriptors() {
        return EmptyList.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.t> getFunctions(@NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        a aVar = (a) this.b.getValue();
        aVar.getClass();
        kotlin.reflect.l<Object> lVar = a.g[1];
        Object objInvoke = aVar.d.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return ((nw1.j) objInvoke).g(name, NoLookupLocation.FROM_REFLECTION);
    }

    @Override // kotlin.jvm.internal.c
    @NotNull
    public final Class<?> getJClass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.n0 getLocalProperty(int i) {
        Triple triple = (Triple) ((a) this.b.getValue()).f.getValue();
        if (triple != null) {
            hw1.e eVar = (hw1.e) triple.component1();
            ProtoBuf$Package protoBuf$Package = (ProtoBuf$Package) triple.component2();
            gw1.c cVar = (gw1.c) triple.component3();
            GeneratedMessageLite.e<ProtoBuf$Package, List<ProtoBuf$Property>> packageLocalVariable = JvmProtoBuf.n;
            kotlin.jvm.internal.i.e(packageLocalVariable, "packageLocalVariable");
            kotlin.jvm.internal.i.f(protoBuf$Package, "<this>");
            ProtoBuf$Property protoBuf$Property = (ProtoBuf$Property) (i < protoBuf$Package.getExtensionCount(packageLocalVariable) ? protoBuf$Package.getExtension(packageLocalVariable, i) : null);
            if (protoBuf$Property != null) {
                ProtoBuf$TypeTable typeTable = protoBuf$Package.getTypeTable();
                kotlin.jvm.internal.i.e(typeTable, "getTypeTable(...)");
                return (kotlin.reflect.jvm.internal.impl.descriptors.n0) z2.f(this.a, protoBuf$Property, eVar, new gw1.h(typeTable), cVar, KPackageImpl$getLocalProperty$1$1$1.INSTANCE);
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Class<?> getMethodOwner() {
        Class<?> cls = (Class) ((a) this.b.getValue()).e.getValue();
        return cls == null ? this.a : cls;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.n0> getProperties(@NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
        a aVar = (a) this.b.getValue();
        aVar.getClass();
        kotlin.reflect.l<Object> lVar = a.g[1];
        Object objInvoke = aVar.d.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        return ((nw1.j) objInvoke).b(name, NoLookupLocation.FROM_REFLECTION);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "file class " + kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(this.a).a();
    }
}
