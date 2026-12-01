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

/* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
public final class C0248RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 extends SuspendLambda implements p<e0, e<? super l>, Object> {
    final /* synthetic */ p<e0, e<? super l>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0248RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(p<? super e0, ? super e<? super l>, ? extends Object> pVar, e<? super C0248RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1> eVar) {
        super(2, eVar);
        this.$block = pVar;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        C0248RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 c0248RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new C0248RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(this.$block, eVar);
        c0248RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1.L$0 = obj;
        return c0248RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            g.b(obj);
            e0 e0Var = (e0) this.L$0;
            p<e0, e<? super l>, Object> pVar = this.$block;
            this.label = 1;
            if (pVar.invoke(e0Var, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
        return create(e0Var, eVar).invokeSuspend(l.a);
    }
}
