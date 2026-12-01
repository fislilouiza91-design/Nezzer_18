package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.z;
import kotlin.reflect.jvm.internal.impl.types.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class f extends kotlin.reflect.jvm.internal.impl.types.i {
    @Nullable
    public abstract void b(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar);

    public abstract void c(@NotNull z zVar);

    @Nullable
    public abstract void d(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar);

    @NotNull
    public abstract Collection<e0> e(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar);

    @Override // kotlin.reflect.jvm.internal.impl.types.i
    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public abstract e0 a(@NotNull rw1.d dVar);

    public static final class a extends f {

        @NotNull
        public static final a a = new a();

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.f
        public final void d(kotlin.reflect.jvm.internal.impl.descriptors.i descriptor) {
            kotlin.jvm.internal.i.f(descriptor, "descriptor");
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.f
        @NotNull
        public final Collection<e0> e(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor) {
            kotlin.jvm.internal.i.f(classDescriptor, "classDescriptor");
            Collection<e0> supertypes = classDescriptor.g().getSupertypes();
            kotlin.jvm.internal.i.e(supertypes, "getSupertypes(...)");
            return supertypes;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.f
        @NotNull
        /* JADX INFO: renamed from: f */
        public final e0 a(@NotNull rw1.d type) {
            kotlin.jvm.internal.i.f(type, "type");
            return (e0) type;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.f
        @Nullable
        public final void b(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.f
        public final void c(@NotNull z zVar) {
        }
    }
}
