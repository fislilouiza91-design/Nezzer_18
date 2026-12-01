package tv1;

import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface k0 {

    @NotNull
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.descriptors.y<k0> b = new kotlin.reflect.jvm.internal.impl.descriptors.y<>("PackageViewDescriptorFactory");
    }

    public static final class b implements k0 {

        @NotNull
        public static final b b = new b();

        @Override // tv1.k0
        @NotNull
        public final b0 a(@NotNull h0 module, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull LockBasedStorageManager storageManager) {
            kotlin.jvm.internal.i.f(module, "module");
            kotlin.jvm.internal.i.f(fqName, "fqName");
            kotlin.jvm.internal.i.f(storageManager, "storageManager");
            return new b0(module, fqName, storageManager);
        }
    }

    @NotNull
    b0 a(@NotNull h0 h0Var, @NotNull kotlin.reflect.jvm.internal.impl.name.c cVar, @NotNull LockBasedStorageManager lockBasedStorageManager);
}
