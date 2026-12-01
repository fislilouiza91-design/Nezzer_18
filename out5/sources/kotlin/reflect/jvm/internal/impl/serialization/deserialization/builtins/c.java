package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.z;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment;
import kotlin.reflect.jvm.internal.impl.protobuf.e;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.s;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends s implements qv1.c {

    public static final class a {
        /* JADX WARN: Code duplicated, block: B:13:0x003a  */
        @NotNull
        public static c a(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull z module, @NotNull InputStream inputStream) throws IOException {
            ProtoBuf$PackageFragment from;
            i.f(fqName, "fqName");
            i.f(module, "module");
            try {
                fw1.a aVar = fw1.a.f;
                fw1.a aVarA = fw1.a.C0070a.a(inputStream);
                fw1.a ourVersion = fw1.a.f;
                i.f(ourVersion, "ourVersion");
                int i = aVarA.c;
                int i2 = ourVersion.c;
                int i3 = ourVersion.b;
                int i4 = aVarA.b;
                if (i4 == 0) {
                    if (i3 == 0 && i == i2) {
                        e eVar = new e();
                        fw1.b.a(eVar);
                        from = ProtoBuf$PackageFragment.parseFrom(inputStream, eVar);
                    } else {
                        from = null;
                    }
                } else if (i4 != i3 || i > i2) {
                    from = null;
                } else {
                    e eVar2 = new e();
                    fw1.b.a(eVar2);
                    from = ProtoBuf$PackageFragment.parseFrom(inputStream, eVar2);
                }
                Pair pair = new Pair(from, aVarA);
                inputStream.close();
                ProtoBuf$PackageFragment protoBuf$PackageFragment = (ProtoBuf$PackageFragment) pair.component1();
                fw1.a aVar2 = (fw1.a) pair.component2();
                if (protoBuf$PackageFragment != null) {
                    return new c(fqName, lockBasedStorageManager, module, protoBuf$PackageFragment, aVar2);
                }
                throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + ourVersion + ", actual " + aVar2 + ". Please update Kotlin");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlin.io.b.a(inputStream, th);
                    throw th2;
                }
            }
        }
    }

    @Override // tv1.j0, tv1.o
    @NotNull
    public final String toString() {
        return "builtins package fragment for " + this.e + " from " + DescriptorUtilsKt.j(this);
    }
}
