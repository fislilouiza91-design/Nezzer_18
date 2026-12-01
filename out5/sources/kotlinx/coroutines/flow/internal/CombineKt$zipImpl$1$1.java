package kotlinx.coroutines.flow.internal;

import com.taobao.monitor.impl.common.ThreadSwitcher;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.k1;
import kotlinx.coroutines.l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", f = "Combine.kt", i = {0}, l = {126}, m = "invokeSuspend", n = {"second"}, s = {"L$0"})
final class CombineKt$zipImpl$1$1 extends SuspendLambda implements kv1.p<e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ kotlinx.coroutines.flow.c<Object> $flow;
    final /* synthetic */ kotlinx.coroutines.flow.c<Object> $flow2;
    final /* synthetic */ kotlinx.coroutines.flow.d<Object> $this_unsafeFlow;
    final /* synthetic */ kv1.q<Object, Object, kotlin.coroutines.e<Object>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Lkotlin/l;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2", f = "Combine.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements kv1.p<kotlin.l, kotlin.coroutines.e<? super kotlin.l>, Object> {
        final /* synthetic */ Object $cnt;
        final /* synthetic */ kotlinx.coroutines.flow.c<Object> $flow;
        final /* synthetic */ kotlin.coroutines.h $scopeContext;
        final /* synthetic */ kotlinx.coroutines.channels.p<Object> $second;
        final /* synthetic */ kotlinx.coroutines.flow.d<Object> $this_unsafeFlow;
        final /* synthetic */ kv1.q<Object, Object, kotlin.coroutines.e<Object>, Object> $transform;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements kotlinx.coroutines.flow.d {
            public final /* synthetic */ kotlin.coroutines.h a;
            public final /* synthetic */ Object b;
            public final /* synthetic */ kotlinx.coroutines.channels.p<Object> c;
            public final /* synthetic */ kotlinx.coroutines.flow.d<Object> d;
            public final /* synthetic */ kv1.q<Object, Object, kotlin.coroutines.e<Object>, Object> e;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Lkotlin/l;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1", f = "Combine.kt", i = {}, l = {129, ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_RESUME, ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_RESUME}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nCombine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$2$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,143:1\n501#2,5:144\n18#3:149\n*S KotlinDebug\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$2$1$1\n*L\n129#1:144,5\n132#1:149\n*E\n"})
            public static final class C01141 extends SuspendLambda implements kv1.p<kotlin.l, kotlin.coroutines.e<? super kotlin.l>, Object> {
                final /* synthetic */ kotlinx.coroutines.channels.p<Object> $second;
                final /* synthetic */ kotlinx.coroutines.flow.d<Object> $this_unsafeFlow;
                final /* synthetic */ kv1.q<Object, Object, kotlin.coroutines.e<Object>, Object> $transform;
                final /* synthetic */ Object $value;
                Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C01141(kotlinx.coroutines.channels.p<? extends Object> pVar, kotlinx.coroutines.flow.d<Object> dVar, kv1.q<Object, Object, ? super kotlin.coroutines.e<Object>, ? extends Object> qVar, Object obj, kotlin.coroutines.e<? super C01141> eVar) {
                    super(2, eVar);
                    this.$second = pVar;
                    this.$this_unsafeFlow = dVar;
                    this.$transform = qVar;
                    this.$value = obj;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
                    return new C01141(this.$second, this.$this_unsafeFlow, this.$transform, this.$value, eVar);
                }

                /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
                
                    if (r1.emit(r9, r8) == r0) goto L29;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @org.jetbrains.annotations.Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) throws java.lang.Throwable {
                    /*
                        r8 = this;
                        kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                        int r1 = r8.label
                        r2 = 0
                        r3 = 3
                        r4 = 2
                        r5 = 1
                        if (r1 == 0) goto L2c
                        if (r1 == r5) goto L24
                        if (r1 == r4) goto L1c
                        if (r1 != r3) goto L14
                        kotlin.g.b(r9)
                        goto L6b
                    L14:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r0)
                        throw r9
                    L1c:
                        java.lang.Object r1 = r8.L$0
                        kotlinx.coroutines.flow.d r1 = (kotlinx.coroutines.flow.d) r1
                        kotlin.g.b(r9)
                        goto L60
                    L24:
                        kotlin.g.b(r9)
                        kotlinx.coroutines.channels.g r9 = (kotlinx.coroutines.channels.g) r9
                        java.lang.Object r9 = r9.a
                        goto L3a
                    L2c:
                        kotlin.g.b(r9)
                        kotlinx.coroutines.channels.p<java.lang.Object> r9 = r8.$second
                        r8.label = r5
                        java.lang.Object r9 = r9.a(r8)
                        if (r9 != r0) goto L3a
                        goto L6a
                    L3a:
                        kotlinx.coroutines.flow.d<java.lang.Object> r1 = r8.$this_unsafeFlow
                        boolean r5 = r9 instanceof kotlinx.coroutines.channels.g.b
                        if (r5 == 0) goto L4c
                        java.lang.Throwable r9 = kotlinx.coroutines.channels.g.a(r9)
                        if (r9 != 0) goto L4b
                        kotlinx.coroutines.flow.internal.AbortFlowException r9 = new kotlinx.coroutines.flow.internal.AbortFlowException
                        r9.<init>(r1)
                    L4b:
                        throw r9
                    L4c:
                        kv1.q<java.lang.Object, java.lang.Object, kotlin.coroutines.e<java.lang.Object>, java.lang.Object> r5 = r8.$transform
                        java.lang.Object r6 = r8.$value
                        kotlinx.coroutines.internal.c0 r7 = kotlinx.coroutines.flow.internal.n.a
                        if (r9 != r7) goto L55
                        r9 = r2
                    L55:
                        r8.L$0 = r1
                        r8.label = r4
                        java.lang.Object r9 = r5.invoke(r6, r9, r8)
                        if (r9 != r0) goto L60
                        goto L6a
                    L60:
                        r8.L$0 = r2
                        r8.label = r3
                        java.lang.Object r9 = r1.emit(r9, r8)
                        if (r9 != r0) goto L6b
                    L6a:
                        return r0
                    L6b:
                        kotlin.l r9 = kotlin.l.a
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.AnonymousClass2.AnonymousClass1.C01141.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kv1.p
                @Nullable
                public final Object invoke(@NotNull kotlin.l lVar, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
                    return ((C01141) create(lVar, eVar)).invokeSuspend(kotlin.l.a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(kotlin.coroutines.h hVar, Object obj, kotlinx.coroutines.channels.p<? extends Object> pVar, kotlinx.coroutines.flow.d<Object> dVar, kv1.q<Object, Object, ? super kotlin.coroutines.e<Object>, ? extends Object> qVar) {
                this.a = hVar;
                this.b = obj;
                this.c = pVar;
                this.d = dVar;
                this.e = qVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.d
            @Nullable
            public final Object emit(Object obj, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) throws Throwable {
                CombineKt$zipImpl$1$1$2$1$emit$1 combineKt$zipImpl$1$1$2$1$emit$1;
                if (eVar instanceof CombineKt$zipImpl$1$1$2$1$emit$1) {
                    combineKt$zipImpl$1$1$2$1$emit$1 = (CombineKt$zipImpl$1$1$2$1$emit$1) eVar;
                    int i = combineKt$zipImpl$1$1$2$1$emit$1.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        combineKt$zipImpl$1$1$2$1$emit$1.label = i - Integer.MIN_VALUE;
                    } else {
                        combineKt$zipImpl$1$1$2$1$emit$1 = new CombineKt$zipImpl$1$1$2$1$emit$1(this, eVar);
                    }
                } else {
                    combineKt$zipImpl$1$1$2$1$emit$1 = new CombineKt$zipImpl$1$1$2$1$emit$1(this, eVar);
                }
                Object obj2 = combineKt$zipImpl$1$1$2$1$emit$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = combineKt$zipImpl$1$1$2$1$emit$1.label;
                if (i2 == 0) {
                    kotlin.g.b(obj2);
                    kotlin.l lVar = kotlin.l.a;
                    C01141 c01141 = new C01141(this.c, this.d, this.e, obj, null);
                    combineKt$zipImpl$1$1$2$1$emit$1.label = 1;
                    if (e.a(this.a, lVar, this.b, c01141, combineKt$zipImpl$1$1$2$1$emit$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.g.b(obj2);
                }
                return kotlin.l.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(kotlinx.coroutines.flow.c<Object> cVar, kotlin.coroutines.h hVar, Object obj, kotlinx.coroutines.channels.p<? extends Object> pVar, kotlinx.coroutines.flow.d<Object> dVar, kv1.q<Object, Object, ? super kotlin.coroutines.e<Object>, ? extends Object> qVar, kotlin.coroutines.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.$flow = cVar;
            this.$scopeContext = hVar;
            this.$cnt = obj;
            this.$second = pVar;
            this.$this_unsafeFlow = dVar;
            this.$transform = qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            return new AnonymousClass2(this.$flow, this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                kotlin.g.b(obj);
                kotlinx.coroutines.flow.c<Object> cVar = this.$flow;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform);
                this.label = 1;
                if (cVar.d(anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.g.b(obj);
            }
            return kotlin.l.a;
        }

        @Override // kv1.p
        @Nullable
        public final Object invoke(@NotNull kotlin.l lVar, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
            return ((AnonymousClass2) create(lVar, eVar)).invokeSuspend(kotlin.l.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CombineKt$zipImpl$1$1(kotlinx.coroutines.flow.d<Object> dVar, kotlinx.coroutines.flow.c<Object> cVar, kotlinx.coroutines.flow.c<Object> cVar2, kv1.q<Object, Object, ? super kotlin.coroutines.e<Object>, ? extends Object> qVar, kotlin.coroutines.e<? super CombineKt$zipImpl$1$1> eVar) {
        super(2, eVar);
        this.$this_unsafeFlow = dVar;
        this.$flow2 = cVar;
        this.$flow = cVar2;
        this.$transform = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        CombineKt$zipImpl$1$1 combineKt$zipImpl$1$1 = new CombineKt$zipImpl$1$1(this.$this_unsafeFlow, this.$flow2, this.$flow, this.$transform, eVar);
        combineKt$zipImpl$1$1.L$0 = obj;
        return combineKt$zipImpl$1$1;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008a A[Catch: all -> 0x0013, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0013, blocks: (B:6:0x000f, B:26:0x0080, B:31:0x008a), top: B:34:0x0006 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.channels.p] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Throwable th;
        ?? r1;
        AbortFlowException abortFlowException;
        kotlinx.coroutines.channels.p pVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                kotlin.g.b(obj);
                e0 e0Var = (e0) this.L$0;
                kotlinx.coroutines.channels.m mVarB = kotlinx.coroutines.channels.l.b(e0Var, 0, new CombineKt$zipImpl$1$1$second$1(this.$flow2, null), 3);
                final k1 k1VarA = l1.a();
                final kotlinx.coroutines.flow.d<Object> dVar = this.$this_unsafeFlow;
                mVarB.b(new kv1.l<Throwable, kotlin.l>() { // from class: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kv1.l
                    public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th2) {
                        invoke2(th2);
                        return kotlin.l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@Nullable Throwable th2) {
                        if (k1VarA.isActive()) {
                            k1VarA.f(new AbortFlowException(dVar));
                        }
                    }
                });
                try {
                    kotlin.coroutines.h hVarZ = e0Var.z();
                    Object objB = ThreadContextKt.b(hVarZ);
                    kotlin.coroutines.h hVarPlus = e0Var.z().plus(k1VarA);
                    kotlin.l lVar = kotlin.l.a;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$flow, hVarZ, objB, mVarB, this.$this_unsafeFlow, this.$transform, null);
                    this.L$0 = mVarB;
                    this.label = 1;
                    if (e.a(hVarPlus, lVar, ThreadContextKt.b(hVarPlus), anonymousClass2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    pVar = mVarB;
                } catch (AbortFlowException e) {
                    abortFlowException = e;
                    pVar = mVarB;
                    if (abortFlowException.owner != this.$this_unsafeFlow) {
                        throw abortFlowException;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r1 = mVarB;
                    r1.f(null);
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pVar = (kotlinx.coroutines.channels.p) this.L$0;
                try {
                    kotlin.g.b(obj);
                } catch (AbortFlowException e2) {
                    abortFlowException = e2;
                    if (abortFlowException.owner != this.$this_unsafeFlow) {
                        throw abortFlowException;
                    }
                }
            }
            pVar.f(null);
            return kotlin.l.a;
        } catch (Throwable th3) {
            th = th3;
            r1 = i;
        }
    }

    @Override // kv1.p
    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        return ((CombineKt$zipImpl$1$1) create(e0Var, eVar)).invokeSuspend(kotlin.l.a);
    }
}
