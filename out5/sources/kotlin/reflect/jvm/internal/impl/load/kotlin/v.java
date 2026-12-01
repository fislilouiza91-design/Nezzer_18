package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface v {

    public interface a {
        void a();

        @Nullable
        a b(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar);

        void c(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar2);

        void d(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar2);

        void e(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @Nullable Object obj);

        @Nullable
        b f(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar);
    }

    public interface b {
        void a();

        @Nullable
        a b(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar);

        void c(@Nullable Object obj);

        void d(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar);

        void e(@NotNull kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar);
    }

    public interface c {
        void a();

        @Nullable
        a b(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull vv1.b bVar2);
    }

    void a(@NotNull d dVar);

    void b(@NotNull c cVar);

    @NotNull
    KotlinClassHeader c();

    @NotNull
    kotlin.reflect.jvm.internal.impl.name.b d();

    @NotNull
    String getLocation();
}
