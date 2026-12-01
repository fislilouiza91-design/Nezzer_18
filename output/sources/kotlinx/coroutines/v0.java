package kotlinx.coroutines;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoop\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,543:1\n1#2:544\n*E\n"})
public abstract class v0 extends z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f60223f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f60224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f60225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public kotlin.collections.j<o0<?>> f60226e;

    public final void m0(boolean z12) {
        long j12 = this.f60224c - (z12 ? 4294967296L : 1L);
        this.f60224c = j12;
        if (j12 <= 0 && this.f60225d) {
            shutdown();
        }
    }

    public final void n0(@NotNull o0<?> o0Var) {
        kotlin.collections.j<o0<?>> jVar = this.f60226e;
        if (jVar == null) {
            jVar = new kotlin.collections.j<>();
            this.f60226e = jVar;
        }
        jVar.addLast(o0Var);
    }

    public final void o0(boolean z12) {
        this.f60224c = (z12 ? 4294967296L : 1L) + this.f60224c;
        if (z12) {
            return;
        }
        this.f60225d = true;
    }

    public long p0() {
        return !q0() ? Long.MAX_VALUE : 0L;
    }

    public final boolean q0() {
        kotlin.collections.j<o0<?>> jVar = this.f60226e;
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
