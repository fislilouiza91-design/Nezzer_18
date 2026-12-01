package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface n0 extends CallableMemberDescriptor, g1 {
    @Nullable
    tv1.w K();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.a, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    n0 w0();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.w0
    n0 b(@NotNull TypeSubstitutor typeSubstitutor);

    @Nullable
    tv1.n0 getGetter();

    @Nullable
    p0 getSetter();

    @Nullable
    tv1.w p0();

    @NotNull
    ArrayList s();

    boolean x();
}
