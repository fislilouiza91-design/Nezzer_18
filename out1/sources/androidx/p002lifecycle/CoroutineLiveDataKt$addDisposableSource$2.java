package androidx.p002lifecycle;

import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.l;
import kotlinx.coroutines.e0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/e0;", "Landroidx/lifecycle/EmittedSource;", "<anonymous>", "(Lkotlinx/coroutines/e0;)Landroidx/lifecycle/EmittedSource;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2", f = "CoroutineLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CoroutineLiveDataKt$addDisposableSource$2 extends SuspendLambda implements p<e0, e<? super EmittedSource>, Object> {
    final /* synthetic */ LiveData<Object> $source;
    final /* synthetic */ d0<Object> $this_addDisposableSource;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineLiveDataKt$addDisposableSource$2(d0<Object> d0Var, LiveData<Object> liveData, e<? super CoroutineLiveDataKt$addDisposableSource$2> eVar) {
        super(2, eVar);
        this.$this_addDisposableSource = d0Var;
        this.$source = liveData;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        return new CoroutineLiveDataKt$addDisposableSource$2(this.$this_addDisposableSource, this.$source, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        final d0<Object> d0Var = this.$this_addDisposableSource;
        d0Var.n(this.$source, new h.a(new kv1.l<Object, l>() { // from class: androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                m80invoke(obj2);
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m80invoke(Object obj2) {
                d0Var.m(obj2);
            }
        }));
        return new EmittedSource(this.$source, this.$this_addDisposableSource);
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super EmittedSource> eVar) {
        return create(e0Var, eVar).invokeSuspend(l.a);
    }
}
