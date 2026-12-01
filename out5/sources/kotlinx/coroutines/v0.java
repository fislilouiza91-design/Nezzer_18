package kotlinx.coroutines;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoop\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,543:1\n1#2:544\n*E\n"})
public abstract class v0 extends z {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;

    @Nullable
    public kotlin.collections.j<o0<?>> e;

    public final void m0(boolean z) {
        long j = this.c - (z ? 4294967296L : 1L);
        this.c = j;
        if (j <= 0 && this.d) {
            shutdown();
        }
    }

    public final void n0(@NotNull o0<?> o0Var) {
        kotlin.collections.j<o0<?>> jVar = this.e;
        if (jVar == null) {
            jVar = new kotlin.collections.j<>();
            this.e = jVar;
        }
        jVar.addLast(o0Var);
    }

    public final void o0(boolean z) {
        this.c = (z ? 4294967296L : 1L) + this.c;
        if (z) {
            return;
        }
        this.d = true;
    }

    public long p0() {
        return !q0() ? Long.MAX_VALUE : 0L;
    }

    public final boolean q0() {
        kotlin.collections.j<o0<?>> jVar = this.e;
        if (jVar == null) {
            return false;
        }
        o0<?> o0VarRemoveFirst = jVar.isEmpty() ? null : jVar.removeFirst();
        if (o0VarRemoveFirst == null) {
            return false;
        }
        o0VarRemoveFirst.run();
        return true;
    }

    public void shutdown() {
    }
}
