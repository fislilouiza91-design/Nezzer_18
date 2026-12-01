package kotlin.sequences;

import kotlin.internal.LowPriorityInOverloadResolution;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class s extends m {
    @NotNull
    public static final f b(@NotNull i iVar) {
        p pVar = new p();
        if (!(iVar instanceof x)) {
            return new f(iVar, new q(), pVar);
        }
        x xVar = (x) iVar;
        return new f(xVar.a, xVar.b, pVar);
    }

    @LowPriorityInOverloadResolution
    @NotNull
    public static <T> i<T> c(@Nullable final T t, @NotNull kv1.l<? super T, ? extends T> nextFunction) {
        kotlin.jvm.internal.i.f(nextFunction, "nextFunction");
        return t == null ? d.a : new g(new kv1.a() { // from class: kotlin.sequences.n
            @Override // kv1.a
            public final Object invoke() {
                return t;
            }
        }, nextFunction);
    }
}
