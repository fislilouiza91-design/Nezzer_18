package androidx.p002lifecycle;

import ax1.b;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.f;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.z;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class EmittedSource implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LiveData<?> f2812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final d0<?> f2813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2814c;

    /* JADX INFO: renamed from: androidx.lifecycle.EmittedSource$dispose$1, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.lifecycle.EmittedSource$dispose$1", f = "CoroutineLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e0 extends SuspendLambda implements p<kotlinx.coroutines.e0, e<? super l>, Object> {
        int label;

        public e0(e<? super e0> eVar) {
            super(2, eVar);
        }

        @NotNull
        public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
            return EmittedSource.this.new e0(eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
            EmittedSource emittedSource = EmittedSource.this;
            if (!emittedSource.f2814c) {
                emittedSource.f2813b.o(emittedSource.f2812a);
                emittedSource.f2814c = true;
            }
            return l.a;
        }

        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable e<? super l> eVar) {
            return create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    public EmittedSource(@NotNull LiveData<?> liveData, @NotNull d0<?> d0Var) {
        i.f(liveData, "source");
        i.f(d0Var, "mediator");
        this.f2812a = liveData;
        this.f2813b = d0Var;
    }

    public final void dispose() {
        b bVar = q0.a;
        f.a(f0.a(u.a.m0()), (z) null, (CoroutineStart) null, new e0(null), 3);
    }
}
