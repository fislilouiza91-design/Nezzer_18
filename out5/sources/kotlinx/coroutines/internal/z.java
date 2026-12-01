package kotlinx.coroutines.internal;

import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class z<T> extends kotlinx.coroutines.a<T> implements gv1.b {

    @JvmField
    @NotNull
    public final kotlin.coroutines.e<T> d;

    public z(@NotNull kotlin.coroutines.e eVar, @NotNull kotlin.coroutines.h hVar) {
        super(hVar, true);
        this.d = eVar;
    }

    @Override // kotlinx.coroutines.n1
    public final boolean T() {
        return true;
    }

    @Override // gv1.b
    @Nullable
    public final gv1.b getCallerFrame() {
        kotlin.coroutines.e<T> eVar = this.d;
        if (eVar instanceof gv1.b) {
            return (gv1.b) eVar;
        }
        return null;
    }

    @Override // gv1.b
    @Nullable
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.n1
    public void u(@Nullable Object obj) {
        k.a(kotlinx.coroutines.w.a(obj), IntrinsicsKt__IntrinsicsJvmKt.c(this.d));
    }

    @Override // kotlinx.coroutines.n1
    public void v(@Nullable Object obj) {
        this.d.resumeWith(kotlinx.coroutines.w.a(obj));
    }
}
