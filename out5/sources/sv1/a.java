package sv1;

import java.util.Collection;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.name.f;
import kotlin.reflect.jvm.internal.impl.types.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface a {

    /* JADX INFO: renamed from: sv1.a$a, reason: collision with other inner class name */
    public static final class C0155a implements a {

        @NotNull
        public static final C0155a a = new C0155a();

        @Override // sv1.a
        @NotNull
        public final Collection<t0> a(@NotNull f name, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor) {
            i.f(name, "name");
            i.f(classDescriptor, "classDescriptor");
            return EmptyList.INSTANCE;
        }

        @Override // sv1.a
        @NotNull
        public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.c> c(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor) {
            i.f(classDescriptor, "classDescriptor");
            return EmptyList.INSTANCE;
        }

        @Override // sv1.a
        @NotNull
        public final Collection<e0> d(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor) {
            i.f(classDescriptor, "classDescriptor");
            return EmptyList.INSTANCE;
        }

        @Override // sv1.a
        @NotNull
        public final Collection<f> e(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor) {
            i.f(classDescriptor, "classDescriptor");
            return EmptyList.INSTANCE;
        }
    }

    @NotNull
    Collection<t0> a(@NotNull f fVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar);

    @NotNull
    Collection<kotlin.reflect.jvm.internal.impl.descriptors.c> c(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar);

    @NotNull
    Collection<e0> d(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar);

    @NotNull
    Collection<f> e(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar);
}
