package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.h;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.j;
import kotlinx.coroutines.l1;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.s1;
import kotlinx.coroutines.u1;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nHandlerDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,217:1\n1#2:218\n17#3:219\n*S KotlinDebug\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n*L\n147#1:219\n*E\n"})
public final class d extends e {

    @Nullable
    private volatile d _immediate;

    @NotNull
    public final Handler c;
    public final boolean d;

    @NotNull
    public final d e;

    public d(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this._immediate = z ? this : null;
        d dVar = this._immediate;
        if (dVar == null) {
            dVar = new d(handler, true);
            this._immediate = dVar;
        }
        this.e = dVar;
    }

    @Override // kotlinx.coroutines.l0
    public final void S(long j, @NotNull j jVar) {
        final c cVar = new c(jVar, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(cVar, j)) {
            jVar.t(new l<Throwable, kotlin.l>() { // from class: kotlinx.coroutines.android.HandlerContext$scheduleResumeAfterDelay$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
                    invoke2(th);
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Throwable th) {
                    this.this$0.c.removeCallbacks(cVar);
                }
            });
        } else {
            n0(jVar.e, cVar);
        }
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof d) && ((d) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // kotlinx.coroutines.z
    public final void j0(@NotNull h hVar, @NotNull Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        n0(hVar, runnable);
    }

    @Override // kotlinx.coroutines.z
    public final boolean l0(@NotNull h hVar) {
        return (this.d && i.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.s1
    public final s1 m0() {
        return this.e;
    }

    public final void n0(h hVar, Runnable runnable) {
        l1.b(hVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        q0.b.j0(hVar, runnable);
    }

    @Override // kotlinx.coroutines.s1, kotlinx.coroutines.z
    @NotNull
    public final String toString() {
        s1 s1VarM0;
        String str;
        ax1.b bVar = q0.a;
        s1 s1Var = u.a;
        if (this == s1Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                s1VarM0 = s1Var.m0();
            } catch (UnsupportedOperationException unused) {
                s1VarM0 = null;
            }
            str = this == s1VarM0 ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.c.toString();
        return this.d ? android.taobao.windvane.jsbridge.api.d.b(string, ".immediate") : string;
    }

    @Override // kotlinx.coroutines.android.e, kotlinx.coroutines.l0
    @NotNull
    public final s0 z(long j, @NotNull final Runnable runnable, @NotNull h hVar) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(runnable, j)) {
            return new s0() { // from class: kotlinx.coroutines.android.b
                @Override // kotlinx.coroutines.s0
                public final void dispose() {
                    this.a.c.removeCallbacks(runnable);
                }
            };
        }
        n0(hVar, runnable);
        return u1.a;
    }
}
