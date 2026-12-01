package kotlinx.coroutines;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nExecutors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Executors.kt\nkotlinx/coroutines/ResumeUndispatchedRunnable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n1#2:208\n*E\n"})
public final class y1 implements Runnable {

    @NotNull
    public final a1 a;

    @NotNull
    public final j b;

    public y1(@NotNull a1 a1Var, @NotNull j jVar) {
        this.a = a1Var;
        this.b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.z(this.a, kotlin.l.a);
    }
}
