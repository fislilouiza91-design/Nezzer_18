package androidx.coroutines;

import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.l0;
import androidx.p002lifecycle.x;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.l;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kv1.p;

/* JADX INFO: renamed from: androidx.databinding.ViewDataBindingKtx$StateFlowListener$startCollection$1, reason: from Kotlin metadata */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "androidx.databinding.ViewDataBindingKtx$StateFlowListener$startCollection$1", f = "ViewDataBindingKtx.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
final class e0 extends SuspendLambda implements p<kotlinx.coroutines.e0, e<? super l>, Object> {
    final /* synthetic */ c<Object> $flow;
    final /* synthetic */ x $owner;
    int label;
    final /* synthetic */ p this$0;

    /* JADX INFO: renamed from: androidx.databinding.ViewDataBindingKtx$StateFlowListener$startCollection$1$1, reason: from Kotlin metadata and collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.databinding.ViewDataBindingKtx$StateFlowListener$startCollection$1$1", f = "ViewDataBindingKtx.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
    public static final class C00211 extends SuspendLambda implements p<kotlinx.coroutines.e0, e<? super l>, Object> {
        final /* synthetic */ c<Object> $flow;
        int label;
        final /* synthetic */ p this$0;

        /* JADX INFO: renamed from: androidx.databinding.ViewDataBindingKtx$StateFlowListener$startCollection$1$1$a */
        public static final class a<T> implements d {
            public final Object emit(Object obj, e<? super l> eVar) {
                throw null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00211(c<? extends Object> cVar, p pVar, e<? super C00211> eVar) {
            super(2, eVar);
            this.$flow = cVar;
        }

        public final e<l> create(Object obj, e<?> eVar) {
            return new C00211(this.$flow, null, eVar);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                g.b(obj);
                c<Object> cVar = this.$flow;
                a aVar = new a();
                this.label = 1;
                if (cVar.d(aVar, this) == coroutineSingletons) {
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

        public final Object invoke(kotlinx.coroutines.e0 e0Var, e<? super l> eVar) {
            return create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(x xVar, c<? extends Object> cVar, p pVar, e<? super e0> eVar) {
        super(2, eVar);
        this.$owner = xVar;
        this.$flow = cVar;
    }

    public final e<l> create(Object obj, e<?> eVar) {
        return new e0(this.$owner, this.$flow, null, eVar);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            g.b(obj);
            Lifecycle lifecycle = this.$owner.getLifecycle();
            Lifecycle.State state = Lifecycle.State.STARTED;
            C00211 c00211 = new C00211(this.$flow, null, null);
            this.label = 1;
            if (l0.a(lifecycle, state, c00211, this) == coroutineSingletons) {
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

    public final Object invoke(kotlinx.coroutines.e0 e0Var, e<? super l> eVar) {
        return create(e0Var, eVar).invokeSuspend(l.a);
    }
}
