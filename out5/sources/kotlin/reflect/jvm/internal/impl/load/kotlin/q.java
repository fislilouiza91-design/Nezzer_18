package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nJvmPackagePartSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmPackagePartSource.kt\norg/jetbrains/kotlin/load/kotlin/JvmPackagePartSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
public final class q implements kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p {

    @NotNull
    public final lw1.d b;

    @Nullable
    public final lw1.d c;

    @Nullable
    public final v d;

    public q() {
        throw null;
    }

    public q(@NotNull v kotlinClass, @NotNull ProtoBuf$Package packageProto, @NotNull hw1.e nameResolver, @NotNull DeserializedContainerAbiStability abiStability) {
        kotlin.jvm.internal.i.f(kotlinClass, "kotlinClass");
        kotlin.jvm.internal.i.f(packageProto, "packageProto");
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.i.f(abiStability, "abiStability");
        lw1.d dVar = new lw1.d(lw1.d.e(kotlinClass.d()));
        KotlinClassHeader kotlinClassHeaderC = kotlinClass.c();
        lw1.d dVarC = null;
        String str = kotlinClassHeaderC.a == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART ? kotlinClassHeaderC.f : null;
        if (str != null && str.length() > 0) {
            dVarC = lw1.d.c(str);
        }
        this.b = dVar;
        this.c = dVarC;
        this.d = kotlinClass;
        GeneratedMessageLite.e<ProtoBuf$Package, Integer> packageModuleName = JvmProtoBuf.m;
        kotlin.jvm.internal.i.e(packageModuleName, "packageModuleName");
        Integer num = (Integer) gw1.f.a(packageProto, packageModuleName);
        if (num != null) {
            nameResolver.getString(num.intValue());
        }
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.b b() {
        kotlin.reflect.jvm.internal.impl.name.c cVar;
        lw1.d dVar = this.b;
        String str = dVar.a;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            cVar = kotlin.reflect.jvm.internal.impl.name.c.c;
            if (cVar == null) {
                lw1.d.a(9);
                throw null;
            }
        } else {
            cVar = new kotlin.reflect.jvm.internal.impl.name.c(str.substring(0, iLastIndexOf).replace('/', '.'));
        }
        String strD = dVar.d();
        kotlin.jvm.internal.i.e(strD, "getInternalName(...)");
        return new kotlin.reflect.jvm.internal.impl.name.b(cVar, kotlin.reflect.jvm.internal.impl.name.f.i(kotlin.text.w.S(strD, '/')));
    }

    @NotNull
    public final String toString() {
        return q.class.getSimpleName() + ": " + this.b;
    }
}
