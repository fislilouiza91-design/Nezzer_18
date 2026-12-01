package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface a extends j, m, w0<a> {

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.a$a, reason: collision with other inner class name */
    public interface InterfaceC0093a<V> {
    }

    @Nullable
    q0 G();

    @Nullable
    q0 J();

    boolean Y();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    a w0();

    @NotNull
    List<f1> e();

    @Nullable
    kotlin.reflect.jvm.internal.impl.types.e0 getReturnType();

    @NotNull
    List<z0> getTypeParameters();

    @NotNull
    Collection<? extends a> k();

    @Nullable
    <V> V m0(InterfaceC0093a<V> interfaceC0093a);

    @NotNull
    List<q0> q0();
}
