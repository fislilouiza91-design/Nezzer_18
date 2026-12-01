package kotlinx.coroutines.channels;

import kotlin.jvm.JvmField;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o<E> implements h2 {

    @JvmField
    @NotNull
    public final kotlinx.coroutines.j<g<? extends E>> a;

    /* JADX WARN: Multi-variable type inference failed */
    public o(@NotNull kotlinx.coroutines.j<? super g<? extends E>> jVar) {
        this.a = jVar;
    }

    @Override // kotlinx.coroutines.h2
    public final void a(@NotNull a0<?> a0Var, int i) {
        this.a.a(a0Var, i);
    }
}
