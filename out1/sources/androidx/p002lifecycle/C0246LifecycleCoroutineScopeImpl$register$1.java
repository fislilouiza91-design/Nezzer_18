package androidx.p002lifecycle;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.l;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.l1;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", f = "Lifecycle.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class C0246LifecycleCoroutineScopeImpl$register$1 extends SuspendLambda implements p<e0, e<? super l>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LifecycleCoroutineScopeImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0246LifecycleCoroutineScopeImpl$register$1(LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl, e<? super C0246LifecycleCoroutineScopeImpl$register$1> eVar) {
        super(2, eVar);
        this.this$0 = lifecycleCoroutineScopeImpl;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        C0246LifecycleCoroutineScopeImpl$register$1 c0246LifecycleCoroutineScopeImpl$register$1 = new C0246LifecycleCoroutineScopeImpl$register$1(this.this$0, eVar);
        c0246LifecycleCoroutineScopeImpl$register$1.L$0 = obj;
        return c0246LifecycleCoroutineScopeImpl$register$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        e0 e0Var = (e0) this.L$0;
        if (this.this$0.f2827a.b().compareTo(Lifecycle.State.INITIALIZED) >= 0) {
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl = this.this$0;
            lifecycleCoroutineScopeImpl.f2827a.a(lifecycleCoroutineScopeImpl);
        } else {
            l1.b(e0Var.z(), (CancellationException) null);
        }
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
        return create(e0Var, eVar).invokeSuspend(l.a);
    }
}
