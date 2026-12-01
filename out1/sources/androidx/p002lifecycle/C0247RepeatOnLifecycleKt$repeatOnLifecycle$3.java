package androidx.p002lifecycle;

import android.taobao.windvane.view.AbstractNaviBar;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.j;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.s1;
import kotlinx.coroutines.sync.a;
import kotlinx.coroutines.sync.b;
import kotlinx.coroutines.z;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
final class C0247RepeatOnLifecycleKt$repeatOnLifecycle$3 extends SuspendLambda implements p<e0, e<? super l>, Object> {
    final /* synthetic */ p<e0, e<? super l>, Object> $block;
    final /* synthetic */ Lifecycle.State $state;
    final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: from Kotlin metadata and collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", i = {0, 0}, l = {166}, m = "invokeSuspend", n = {"launchedJob", "observer"}, s = {"L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,165:1\n314#2,11:166\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n*L\n97#1:166,11\n*E\n"})
    public static final class C00241 extends SuspendLambda implements p<e0, e<? super l>, Object> {
        final /* synthetic */ e0 $$this$coroutineScope;
        final /* synthetic */ p<e0, e<? super l>, Object> $block;
        final /* synthetic */ Lifecycle.State $state;
        final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00241(Lifecycle lifecycle, Lifecycle.State state, e0 e0Var, p<? super e0, ? super e<? super l>, ? extends Object> pVar, e<? super C00241> eVar) {
            super(2, eVar);
            this.$this_repeatOnLifecycle = lifecycle;
            this.$state = state;
            this.$$this$coroutineScope = e0Var;
            this.$block = pVar;
        }

        @NotNull
        public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
            return new C00241(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, eVar);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x009a  */
        /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:42:? A[SYNTHETIC] */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Ref.ObjectRef objectRef;
            Throwable th2;
            Ref.ObjectRef objectRef2;
            i1 i1Var;
            v vVar;
            i1 i1Var2;
            v vVar2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$1;
                objectRef2 = (Ref.ObjectRef) this.L$0;
                try {
                    g.b(obj);
                    i1Var2 = (i1) objectRef2.element;
                    if (i1Var2 != null) {
                        i1Var2.f((CancellationException) null);
                    }
                    vVar2 = (v) objectRef.element;
                    if (vVar2 != null) {
                        this.$this_repeatOnLifecycle.c(vVar2);
                    }
                    return l.a;
                } catch (Throwable th3) {
                    th2 = th3;
                    i1Var = (i1) objectRef2.element;
                    if (i1Var != null) {
                        i1Var.f((CancellationException) null);
                    }
                    vVar = (v) objectRef.element;
                    if (vVar != null) {
                        throw th2;
                    }
                    this.$this_repeatOnLifecycle.c(vVar);
                    throw th2;
                }
            }
            g.b(obj);
            if (this.$this_repeatOnLifecycle.b() == Lifecycle.State.DESTROYED) {
                return l.a;
            }
            final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            objectRef = new Ref.ObjectRef();
            try {
                Lifecycle.State state = this.$state;
                Lifecycle lifecycle = this.$this_repeatOnLifecycle;
                final e0 e0Var = this.$$this$coroutineScope;
                final p<e0, e<? super l>, Object> pVar = this.$block;
                this.L$0 = objectRef3;
                this.L$1 = objectRef;
                this.L$2 = state;
                this.L$3 = lifecycle;
                this.L$4 = e0Var;
                this.L$5 = pVar;
                this.label = 1;
                final j jVar = new j(1, IntrinsicsKt__IntrinsicsJvmKt.c(this));
                jVar.r();
                Lifecycle.Event.INSTANCE.getClass();
                final Lifecycle.Event eventC = Lifecycle.Event.Companion.c(state);
                final Lifecycle.Event eventA = Lifecycle.Event.Companion.a(state);
                final b bVar = new b();
                v vVar3 = new v() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1

                    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1, reason: from Kotlin metadata */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 8, 0})
                    @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", i = {0, 1}, l = {171, AbstractNaviBar.NAVI_BAR_ID}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
                    @SourceDebugExtension({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,165:1\n107#2,10:166\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n*L\n109#1:166,10\n*E\n"})
                    public static final class e0 extends SuspendLambda implements p<kotlinx.coroutines.e0, e<? super l>, Object> {
                        final /* synthetic */ p<kotlinx.coroutines.e0, e<? super l>, Object> $block;
                        final /* synthetic */ a $mutex;
                        Object L$0;
                        Object L$1;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public e0(a aVar, p<? super kotlinx.coroutines.e0, ? super e<? super l>, ? extends Object> pVar, e<? super e0> eVar) {
                            super(2, eVar);
                            this.$mutex = aVar;
                            this.$block = pVar;
                        }

                        @NotNull
                        public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
                            return new e0(this.$mutex, this.$block, eVar);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                            a aVar;
                            p<kotlinx.coroutines.e0, e<? super l>, Object> pVar;
                            a aVar2;
                            Throwable th2;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i10 = this.label;
                            try {
                                if (i10 == 0) {
                                    g.b(obj);
                                    aVar = this.$mutex;
                                    pVar = this.$block;
                                    this.L$0 = aVar;
                                    this.L$1 = pVar;
                                    this.label = 1;
                                    if (aVar.a(this) != coroutineSingletons) {
                                    }
                                    return coroutineSingletons;
                                }
                                if (i10 != 1) {
                                    if (i10 != 2) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    aVar2 = (a) this.L$0;
                                    try {
                                        g.b(obj);
                                        l lVar = l.a;
                                        aVar2.b((Object) null);
                                        return l.a;
                                    } catch (Throwable th3) {
                                        th2 = th3;
                                        aVar2.b((Object) null);
                                        throw th2;
                                    }
                                }
                                pVar = (p) this.L$1;
                                a aVar3 = (a) this.L$0;
                                g.b(obj);
                                aVar = aVar3;
                                C0248RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 c0248RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new C0248RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(pVar, null);
                                this.L$0 = aVar;
                                this.L$1 = null;
                                this.label = 2;
                                if (f0.c(c0248RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, this) != coroutineSingletons) {
                                    aVar2 = aVar;
                                    l lVar2 = l.a;
                                    aVar2.b((Object) null);
                                    return l.a;
                                }
                                return coroutineSingletons;
                            } catch (Throwable th4) {
                                aVar2 = aVar;
                                th2 = th4;
                                aVar2.b((Object) null);
                                throw th2;
                            }
                        }

                        @Nullable
                        public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable e<? super l> eVar) {
                            return create(e0Var, eVar).invokeSuspend(l.a);
                        }
                    }

                    @Override // androidx.p002lifecycle.v
                    public final void r(@NotNull x xVar, @NotNull Lifecycle.Event event) {
                        Ref.ObjectRef<i1> objectRef4 = objectRef3;
                        if (event == eventC) {
                            objectRef4.element = f.a(e0Var, (z) null, (CoroutineStart) null, new e0(bVar, pVar, null), 3);
                            return;
                        }
                        if (event == eventA) {
                            i1 i1Var3 = (i1) objectRef4.element;
                            if (i1Var3 != null) {
                                i1Var3.f((CancellationException) null);
                            }
                            objectRef4.element = null;
                        }
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            jVar.resumeWith(Result.constructor-impl(l.a));
                        }
                    }
                };
                objectRef.element = vVar3;
                lifecycle.a(vVar3);
                if (jVar.p() == coroutineSingletons) {
                    return coroutineSingletons;
                }
                objectRef2 = objectRef3;
                i1Var2 = (i1) objectRef2.element;
                if (i1Var2 != null) {
                    i1Var2.f((CancellationException) null);
                }
                vVar2 = (v) objectRef.element;
                if (vVar2 != null) {
                    this.$this_repeatOnLifecycle.c(vVar2);
                }
                return l.a;
            } catch (Throwable th4) {
                th2 = th4;
                objectRef2 = objectRef3;
                i1Var = (i1) objectRef2.element;
                if (i1Var != null) {
                    i1Var.f((CancellationException) null);
                }
                vVar = (v) objectRef.element;
                if (vVar != null) {
                    throw th2;
                }
                this.$this_repeatOnLifecycle.c(vVar);
                throw th2;
            }
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
            return create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0247RepeatOnLifecycleKt$repeatOnLifecycle$3(Lifecycle lifecycle, Lifecycle.State state, p<? super e0, ? super e<? super l>, ? extends Object> pVar, e<? super C0247RepeatOnLifecycleKt$repeatOnLifecycle$3> eVar) {
        super(2, eVar);
        this.$this_repeatOnLifecycle = lifecycle;
        this.$state = state;
        this.$block = pVar;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        C0247RepeatOnLifecycleKt$repeatOnLifecycle$3 c0247RepeatOnLifecycleKt$repeatOnLifecycle$3 = new C0247RepeatOnLifecycleKt$repeatOnLifecycle$3(this.$this_repeatOnLifecycle, this.$state, this.$block, eVar);
        c0247RepeatOnLifecycleKt$repeatOnLifecycle$3.L$0 = obj;
        return c0247RepeatOnLifecycleKt$repeatOnLifecycle$3;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            g.b(obj);
            e0 e0Var = (e0) this.L$0;
            ax1.b bVar = q0.a;
            s1 s1VarM0 = u.a.m0();
            C00241 c00241 = new C00241(this.$this_repeatOnLifecycle, this.$state, e0Var, this.$block, null);
            this.label = 1;
            if (f.c(s1VarM0, c00241, this) == coroutineSingletons) {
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
