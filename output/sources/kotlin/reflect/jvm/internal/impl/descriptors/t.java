package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface t extends CallableMemberDescriptor {

    public interface a<D extends t> {
        @NotNull
        a a(@NotNull EmptyList emptyList);

        @NotNull
        a<D> b(@NotNull List<f1> list);

        @Nullable
        D build();

        @NotNull
        a<D> c(@Nullable q0 q0Var);

        @NotNull
        a<D> d();

        @NotNull
        a e();

        @NotNull
        a<D> f(@NotNull l1 l1Var);

        @NotNull
        a<D> g(@NotNull q qVar);

        @NotNull
        a<D> h();

        @NotNull
        a i(@NotNull d dVar);

        @NotNull
        a<D> j(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar);

        @NotNull
        a<D> k(@NotNull rv1.g gVar);

        @NotNull
        a l(@Nullable c cVar);

        @NotNull
        a<D> m(@NotNull Modality modality);

        @NotNull
        a<D> n();

        @NotNull
        a<D> o(@NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var);

        @NotNull
        a p();

        @NotNull
        a<D> q(@NotNull CallableMemberDescriptor.Kind kind);

        @NotNull
        a<D> r();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.a, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    t z0();

    @Nullable
    t b(@NotNull TypeSubstitutor typeSubstitutor);

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    boolean isSuspend();

    @Nullable
    t j0();

    boolean u0();

    boolean x0();

    boolean y();

    @NotNull
    a<? extends t> y0();
}
