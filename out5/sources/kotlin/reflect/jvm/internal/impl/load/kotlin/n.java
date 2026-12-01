package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Set;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDeserializedDescriptorResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedDescriptorResolver.kt\norg/jetbrains/kotlin/load/kotlin/DeserializedDescriptorResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n124#1,14:153\n124#1,14:167\n1#2:181\n*S KotlinDebug\n*F\n+ 1 DeserializedDescriptorResolver.kt\norg/jetbrains/kotlin/load/kotlin/DeserializedDescriptorResolver\n*L\n55#1:153,14\n67#1:167,14\n*E\n"})
public final class n {

    @NotNull
    public static final Set<KotlinClassHeader.Kind> b = o0.e(KotlinClassHeader.Kind.CLASS);

    @NotNull
    public static final Set<KotlinClassHeader.Kind> c = kotlin.collections.o.A(new KotlinClassHeader.Kind[]{KotlinClassHeader.Kind.FILE_FACADE, KotlinClassHeader.Kind.MULTIFILE_CLASS_PART});

    @NotNull
    public static final gw1.c d;

    @NotNull
    public static final gw1.c e;
    public kotlin.reflect.jvm.internal.impl.serialization.deserialization.m a;

    static {
        new gw1.c(new int[]{1, 1, 2}, false);
        d = new gw1.c(new int[]{1, 1, 11}, false);
        e = new gw1.c(new int[]{1, 1, 13}, false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.x a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d0 descriptor, @NotNull v kotlinClass) {
        String[] strArr;
        Pair<hw1.e, ProtoBuf$Package> pairH;
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        kotlin.jvm.internal.i.f(kotlinClass, "kotlinClass");
        KotlinClassHeader kotlinClassHeaderC = kotlinClass.c();
        String[] strArr2 = kotlinClassHeaderC.c;
        if (strArr2 == null) {
            strArr2 = kotlinClassHeaderC.d;
        }
        if (strArr2 == null) {
            strArr2 = null;
        } else if (!c.contains(kotlinClassHeaderC.a)) {
            strArr2 = null;
        }
        if (strArr2 != null && (strArr = kotlinClass.c().e) != null) {
            try {
                try {
                    pairH = hw1.g.h(strArr2, strArr);
                } catch (InvalidProtocolBufferException e2) {
                    throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e2);
                }
            } catch (Throwable th) {
                c().c.getClass();
                gw1.c cVar = kotlinClass.c().b;
                c().c.getClass();
                if (cVar.b(gw1.c.g)) {
                    throw th;
                }
                pairH = null;
            }
            if (pairH != null) {
                hw1.e eVarComponent1 = pairH.component1();
                ProtoBuf$Package protoBuf$PackageComponent2 = pairH.component2();
                d(kotlinClass);
                e(kotlinClass);
                q qVar = new q(kotlinClass, protoBuf$PackageComponent2, eVarComponent1, b(kotlinClass));
                return new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.x(descriptor, protoBuf$PackageComponent2, eVarComponent1, kotlinClass.c().b, qVar, c(), "scope for " + qVar + " in " + descriptor, m.a);
            }
        }
        return null;
    }

    public final DeserializedContainerAbiStability b(v vVar) {
        c().c.getClass();
        int i = vVar.c().g;
        return ((i & 16) == 0 || (i & 32) != 0) ? DeserializedContainerAbiStability.STABLE : DeserializedContainerAbiStability.UNSTABLE;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.m c() {
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.m mVar = this.a;
        if (mVar != null) {
            return mVar;
        }
        kotlin.jvm.internal.i.o("components");
        throw null;
    }

    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.w<gw1.c> d(v vVar) {
        c().c.getClass();
        gw1.c cVar = vVar.c().b;
        c().c.getClass();
        gw1.c cVar2 = gw1.c.g;
        if (cVar.b(cVar2)) {
            return null;
        }
        gw1.c cVar3 = vVar.c().b;
        c().c.getClass();
        c().c.getClass();
        gw1.c cVar4 = vVar.c().b;
        cVar2.getClass();
        gw1.c cVar5 = cVar4.f ? cVar2 : gw1.c.h;
        cVar5.getClass();
        int i = cVar2.b;
        int i2 = cVar5.b;
        return new kotlin.reflect.jvm.internal.impl.serialization.deserialization.w<>(cVar3, cVar2, cVar2, (i2 <= i && (i2 < i || cVar5.c <= cVar2.c)) ? cVar2 : cVar5, vVar.getLocation(), vVar.d());
    }

    public final boolean e(v vVar) {
        c().c.getClass();
        c().c.getClass();
        return (vVar.c().g & 2) != 0 && vVar.c().b.equals(d);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.h f(@NotNull v vVar) {
        String[] strArr;
        Pair<hw1.e, ProtoBuf$Class> pairF;
        KotlinClassHeader kotlinClassHeaderC = vVar.c();
        String[] strArr2 = kotlinClassHeaderC.c;
        if (strArr2 == null) {
            strArr2 = kotlinClassHeaderC.d;
        }
        if (strArr2 == null) {
            strArr2 = null;
        } else if (!b.contains(kotlinClassHeaderC.a)) {
            strArr2 = null;
        }
        if (strArr2 != null && (strArr = vVar.c().e) != null) {
            try {
                try {
                    pairF = hw1.g.f(strArr2, strArr);
                } catch (InvalidProtocolBufferException e2) {
                    throw new IllegalStateException("Could not read data from " + vVar.getLocation(), e2);
                }
            } catch (Throwable th) {
                c().c.getClass();
                gw1.c cVar = vVar.c().b;
                c().c.getClass();
                if (cVar.b(gw1.c.g)) {
                    throw th;
                }
                pairF = null;
            }
            if (pairF != null) {
                hw1.e eVarComponent1 = pairF.component1();
                ProtoBuf$Class protoBuf$ClassComponent2 = pairF.component2();
                d(vVar);
                e(vVar);
                return new kotlin.reflect.jvm.internal.impl.serialization.deserialization.h(eVarComponent1, protoBuf$ClassComponent2, vVar.c().b, new x(vVar, b(vVar)));
            }
        }
        return null;
    }
}
