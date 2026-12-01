package sv1;

import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface c {

    public static final class a implements c {

        @NotNull
        public static final a a = new a();

        @Override // sv1.c
        public final boolean b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor, @NotNull z zVar) {
            i.f(classDescriptor, "classDescriptor");
            return true;
        }
    }

    public static final class b implements c {

        @NotNull
        public static final b a = new b();

        @Override // sv1.c
        public final boolean b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor, @NotNull z zVar) {
            i.f(classDescriptor, "classDescriptor");
            return !zVar.getAnnotations().S(d.a);
        }
    }

    boolean b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull z zVar);
}
