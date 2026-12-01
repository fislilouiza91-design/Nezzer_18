package androidx.p002lifecycle;

import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.l;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f;
import kotlinx.coroutines.i1;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/e0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.kt", i = {0}, l = {203}, m = "invokeSuspend", n = {"controller"}, s = {"L$0"})
final class PausingDispatcherKt$whenStateAtLeast$2 extends SuspendLambda implements p<e0, e<Object>, Object> {
    final /* synthetic */ p<e0, e<Object>, Object> $block;
    final /* synthetic */ Lifecycle.State $minState;
    final /* synthetic */ Lifecycle $this_whenStateAtLeast;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PausingDispatcherKt$whenStateAtLeast$2(Lifecycle lifecycle, Lifecycle.State state, p<? super e0, ? super e<Object>, ? extends Object> pVar, e<? super PausingDispatcherKt$whenStateAtLeast$2> eVar) {
        super(2, eVar);
        this.$this_whenStateAtLeast = lifecycle;
        this.$minState = state;
        this.$block = pVar;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        PausingDispatcherKt$whenStateAtLeast$2 pausingDispatcherKt$whenStateAtLeast$2 = new PausingDispatcherKt$whenStateAtLeast$2(this.$this_whenStateAtLeast, this.$minState, this.$block, eVar);
        pausingDispatcherKt$whenStateAtLeast$2.L$0 = obj;
        return pausingDispatcherKt$whenStateAtLeast$2;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        s sVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar = (s) this.L$0;
            try {
                g.b(obj);
                sVar.a();
                return obj;
            } catch (Throwable th2) {
                th = th2;
                sVar.a();
                throw th;
            }
        }
        g.b(obj);
        i1 i1Var = ((e0) this.L$0).z().get(i1.b.a);
        if (i1Var == null) {
            throw new IllegalStateException("when[State] methods should have a parent job");
        }
        g0 g0Var = new g0();
        s sVar2 = new s(this.$this_whenStateAtLeast, this.$minState, g0Var.f2909c, i1Var);
        try {
            p<e0, e<Object>, Object> pVar = this.$block;
            this.L$0 = sVar2;
            this.label = 1;
            obj = f.c(g0Var, pVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            sVar = sVar2;
            sVar.a();
            return obj;
        } catch (Throwable th3) {
            th = th3;
            sVar = sVar2;
            sVar.a();
            throw th;
        }
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable e<Object> eVar) {
        return create(e0Var, eVar).invokeSuspend(l.a);
    }
}
