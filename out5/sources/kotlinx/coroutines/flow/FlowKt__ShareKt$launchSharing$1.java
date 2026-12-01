package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", i = {}, l = {214, 218, 219, 225}, m = "invokeSuspend", n = {}, s = {})
final class FlowKt__ShareKt$launchSharing$1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ Object $initialValue;
    final /* synthetic */ k1<Object> $shared;
    final /* synthetic */ t1 $started;
    final /* synthetic */ c<Object> $upstream;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "T", "it", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements kv1.p<Integer, kotlin.coroutines.e<? super Boolean>, Object> {
        /* synthetic */ int I$0;
        int label;

        public AnonymousClass1(kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(eVar);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        @Nullable
        public final Object invoke(int i, @Nullable kotlin.coroutines.e<? super Boolean> eVar) {
            return ((AnonymousClass1) create(Integer.valueOf(i), eVar)).invokeSuspend(kotlin.l.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            return Boolean.valueOf(this.I$0 > 0);
        }

        @Override // kv1.p
        public /* bridge */ /* synthetic */ Object invoke(Integer num, kotlin.coroutines.e<? super Boolean> eVar) {
            return invoke(num.intValue(), eVar);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlinx/coroutines/flow/SharingCommand;", "it", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/flow/SharingCommand;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements kv1.p<SharingCommand, kotlin.coroutines.e<? super kotlin.l>, Object> {
        final /* synthetic */ Object $initialValue;
        final /* synthetic */ k1<Object> $shared;
        final /* synthetic */ c<Object> $upstream;
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2$a */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[SharingCommand.values().length];
                try {
                    iArr[SharingCommand.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SharingCommand.STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SharingCommand.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(c<Object> cVar, k1<Object> k1Var, Object obj, kotlin.coroutines.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.$upstream = cVar;
            this.$shared = k1Var;
            this.$initialValue = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$upstream, this.$shared, this.$initialValue, eVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                kotlin.g.b(obj);
                int i2 = a.a[((SharingCommand) this.L$0).ordinal()];
                if (i2 == 1) {
                    c<Object> cVar = this.$upstream;
                    k1<Object> k1Var = this.$shared;
                    this.label = 1;
                    if (cVar.d(k1Var, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i2 == 3) {
                    Object obj2 = this.$initialValue;
                    if (obj2 == r1.a) {
                        this.$shared.f();
                    } else {
                        this.$shared.a(obj2);
                    }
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
        public final Object invoke(@NotNull SharingCommand sharingCommand, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
            return ((AnonymousClass2) create(sharingCommand, eVar)).invokeSuspend(kotlin.l.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ShareKt$launchSharing$1(t1 t1Var, c<Object> cVar, k1<Object> k1Var, Object obj, kotlin.coroutines.e<? super FlowKt__ShareKt$launchSharing$1> eVar) {
        super(2, eVar);
        this.$started = t1Var;
        this.$upstream = cVar;
        this.$shared = k1Var;
        this.$initialValue = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        return new FlowKt__ShareKt$launchSharing$1(this.$started, this.$upstream, this.$shared, this.$initialValue, eVar);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        if (r8.d(r1, r7) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r8.d(r1, r7) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009e, code lost:
    
        if (kotlinx.coroutines.flow.e.b(r8, r1, r7) == r0) goto L39;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L24
            if (r1 == r5) goto L1f
            if (r1 == r4) goto L1b
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L13
            goto L1f
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            kotlin.g.b(r8)
            goto L53
        L1f:
            kotlin.g.b(r8)
            goto La1
        L24:
            kotlin.g.b(r8)
            kotlinx.coroutines.flow.t1 r8 = r7.$started
            kotlinx.coroutines.flow.u1 r1 = kotlinx.coroutines.flow.t1.a.a
            if (r8 != r1) goto L3a
            kotlinx.coroutines.flow.c<java.lang.Object> r8 = r7.$upstream
            kotlinx.coroutines.flow.k1<java.lang.Object> r1 = r7.$shared
            r7.label = r5
            java.lang.Object r8 = r8.d(r1, r7)
            if (r8 != r0) goto La1
            goto La0
        L3a:
            kotlinx.coroutines.flow.StartedLazily r1 = kotlinx.coroutines.flow.t1.a.b
            r5 = 0
            if (r8 != r1) goto L60
            kotlinx.coroutines.flow.k1<java.lang.Object> r8 = r7.$shared
            kotlinx.coroutines.flow.internal.r r8 = r8.b()
            kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1 r1 = new kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1
            r1.<init>(r5)
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.flow.e.c(r8, r1, r7)
            if (r8 != r0) goto L53
            goto La0
        L53:
            kotlinx.coroutines.flow.c<java.lang.Object> r8 = r7.$upstream
            kotlinx.coroutines.flow.k1<java.lang.Object> r1 = r7.$shared
            r7.label = r3
            java.lang.Object r8 = r8.d(r1, r7)
            if (r8 != r0) goto La1
            goto La0
        L60:
            kotlinx.coroutines.flow.k1<java.lang.Object> r1 = r7.$shared
            kotlinx.coroutines.flow.internal.r r1 = r1.b()
            kotlinx.coroutines.flow.c r8 = r8.a(r1)
            kv1.l<java.lang.Object, java.lang.Object> r1 = kotlinx.coroutines.flow.FlowKt__DistinctKt.a
            boolean r1 = r8 instanceof kotlinx.coroutines.flow.w1
            if (r1 == 0) goto L71
            goto L8d
        L71:
            kv1.l<java.lang.Object, java.lang.Object> r1 = kotlinx.coroutines.flow.FlowKt__DistinctKt.a
            kv1.p<java.lang.Object, java.lang.Object, java.lang.Boolean> r3 = kotlinx.coroutines.flow.FlowKt__DistinctKt.b
            boolean r4 = r8 instanceof kotlinx.coroutines.flow.DistinctFlowImpl
            if (r4 == 0) goto L87
            r4 = r8
            kotlinx.coroutines.flow.DistinctFlowImpl r4 = (kotlinx.coroutines.flow.DistinctFlowImpl) r4
            kv1.l<T, java.lang.Object> r6 = r4.b
            if (r6 != r1) goto L87
            kotlin.jvm.internal.Lambda r4 = r4.c
            if (r4 != r3) goto L87
            kotlinx.coroutines.flow.DistinctFlowImpl r8 = (kotlinx.coroutines.flow.DistinctFlowImpl) r8
            goto L8d
        L87:
            kotlinx.coroutines.flow.DistinctFlowImpl r4 = new kotlinx.coroutines.flow.DistinctFlowImpl
            r4.<init>(r8, r1, r3)
            r8 = r4
        L8d:
            kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2 r1 = new kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2
            kotlinx.coroutines.flow.c<java.lang.Object> r3 = r7.$upstream
            kotlinx.coroutines.flow.k1<java.lang.Object> r4 = r7.$shared
            java.lang.Object r6 = r7.$initialValue
            r1.<init>(r3, r4, r6, r5)
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.flow.e.b(r8, r1, r7)
            if (r8 != r0) goto La1
        La0:
            return r0
        La1:
            kotlin.l r8 = kotlin.l.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kv1.p
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        return ((FlowKt__ShareKt$launchSharing$1) create(e0Var, eVar)).invokeSuspend(kotlin.l.a);
    }
}
