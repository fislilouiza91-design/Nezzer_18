package nw1;

import java.util.Collection;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface j extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f63467a = a.f63468a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f63468a = new a();
    }

    public static final class b extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final b f63469b = new b();

        @Override // nw1.k, nw1.j
        @NotNull
        public final Set<kotlin.reflect.jvm.internal.impl.name.f> a() {
            return EmptySet.INSTANCE;
        }

        @Override // nw1.k, nw1.j
        @NotNull
        public final Set<kotlin.reflect.jvm.internal.impl.name.f> c() {
            return EmptySet.INSTANCE;
        }

        @Override // nw1.k, nw1.j
        @NotNull
        public final Set<kotlin.reflect.jvm.internal.impl.name.f> f() {
            return EmptySet.INSTANCE;
        }
    }

    @NotNull
    Set<kotlin.reflect.jvm.internal.impl.name.f> a();

    @NotNull
    Collection b(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull NoLookupLocation noLookupLocation);

    @NotNull
    Set<kotlin.reflect.jvm.internal.impl.name.f> c();

    @Nullable
    Set<kotlin.reflect.jvm.internal.impl.name.f> f();

    @NotNull
    Collection<? extends t0> g(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull xv1.b bVar);
}
