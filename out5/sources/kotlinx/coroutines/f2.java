package kotlinx.coroutines;

import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCoroutineContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContext.kt\nkotlinx/coroutines/UndispatchedCoroutine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,314:1\n1#2:315\n107#3,13:316\n*S KotlinDebug\n*F\n+ 1 CoroutineContext.kt\nkotlinx/coroutines/UndispatchedCoroutine\n*L\n269#1:316,13\n*E\n"})
public final class f2<T> extends kotlinx.coroutines.internal.z<T> {

    @NotNull
    public final ThreadLocal<Pair<kotlin.coroutines.h, Object>> e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public f2(@NotNull kotlin.coroutines.e eVar, @NotNull kotlin.coroutines.h hVar) {
        g2 g2Var = g2.a;
        super(eVar, hVar.get(g2Var) == null ? hVar.plus(g2Var) : hVar);
        this.e = new ThreadLocal<>();
        if (eVar.getContext().get(kotlin.coroutines.f.a.a) instanceof z) {
            return;
        }
        Object objC = ThreadContextKt.c(hVar, null);
        ThreadContextKt.a(hVar, objC);
        j0(hVar, objC);
    }

    public final boolean i0() {
        boolean z = this.threadLocalIsSet && this.e.get() == null;
        this.e.remove();
        return !z;
    }

    public final void j0(@NotNull kotlin.coroutines.h hVar, @Nullable Object obj) {
        this.threadLocalIsSet = true;
        this.e.set(new Pair<>(hVar, obj));
    }

    @Override // kotlinx.coroutines.internal.z, kotlinx.coroutines.n1
    public final void v(@Nullable Object obj) {
        if (this.threadLocalIsSet) {
            Pair<kotlin.coroutines.h, Object> pair = this.e.get();
            if (pair != null) {
                ThreadContextKt.a(pair.component1(), pair.component2());
            }
            this.e.remove();
        }
        Object objA = w.a(obj);
        kotlin.coroutines.e<T> eVar = this.d;
        kotlin.coroutines.h context = eVar.getContext();
        Object objC = ThreadContextKt.c(context, null);
        f2<?> f2VarD = objC != ThreadContextKt.a ? CoroutineContextKt.d(eVar, context, objC) : null;
        try {
            this.d.resumeWith(objA);
            kotlin.l lVar = kotlin.l.a;
        } finally {
            if (f2VarD == null || f2VarD.i0()) {
                ThreadContextKt.a(context, objC);
            }
        }
    }
}
