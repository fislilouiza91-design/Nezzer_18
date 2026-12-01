package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface d extends e, g {
    boolean B0();

    @NotNull
    q0 C0();

    @NotNull
    nw1.j N();

    @Nullable
    d1<kotlin.reflect.jvm.internal.impl.types.n0> O();

    @NotNull
    nw1.j Q();

    @NotNull
    List<q0> S();

    boolean T();

    boolean W();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    d a();

    @NotNull
    nw1.j d0();

    @Nullable
    d e0();

    @NotNull
    ClassKind getKind();

    @NotNull
    q getVisibility();

    @NotNull
    Collection<c> h();

    @NotNull
    nw1.j h0(@NotNull l1 l1Var);

    boolean isInline();

    boolean isValue();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    kotlin.reflect.jvm.internal.impl.types.n0 n();

    @NotNull
    List<z0> o();

    @NotNull
    Modality p();

    @NotNull
    Collection<d> u();

    @Nullable
    c z();
}
