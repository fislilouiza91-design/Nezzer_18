package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/d;", "it", "Lkotlin/l;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapLatest$1", f = "Merge.kt", i = {}, l = {193, 193}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n*L\n1#1,218:1\n*E\n"})
public final class FlowKt__MergeKt$flatMapLatest$1 extends SuspendLambda implements kv1.q<d<Object>, Object, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ kv1.p<Object, kotlin.coroutines.e<? super c<Object>>, Object> $transform;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__MergeKt$flatMapLatest$1(kv1.p<Object, ? super kotlin.coroutines.e<? super c<Object>>, ? extends Object> pVar, kotlin.coroutines.e<? super FlowKt__MergeKt$flatMapLatest$1> eVar) {
        super(3, eVar);
        this.$transform = pVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r6 == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.g.b(r6)
            goto L4e
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            java.lang.Object r1 = r5.L$0
            kotlinx.coroutines.flow.d r1 = (kotlinx.coroutines.flow.d) r1
            kotlin.g.b(r6)
            goto L37
        L20:
            kotlin.g.b(r6)
            java.lang.Object r6 = r5.L$0
            r1 = r6
            kotlinx.coroutines.flow.d r1 = (kotlinx.coroutines.flow.d) r1
            java.lang.Object r6 = r5.L$1
            kv1.p<java.lang.Object, kotlin.coroutines.e<? super kotlinx.coroutines.flow.c<java.lang.Object>>, java.lang.Object> r4 = r5.$transform
            r5.L$0 = r1
            r5.label = r3
            java.lang.Object r6 = r4.invoke(r6, r5)
            if (r6 != r0) goto L37
            goto L4d
        L37:
            kotlinx.coroutines.flow.c r6 = (kotlinx.coroutines.flow.c) r6
            r3 = 0
            r5.L$0 = r3
            r5.label = r2
            boolean r2 = r1 instanceof kotlinx.coroutines.flow.b2
            if (r2 != 0) goto L51
            java.lang.Object r6 = r6.d(r1, r5)
            if (r6 != r0) goto L49
            goto L4b
        L49:
            kotlin.l r6 = kotlin.l.a
        L4b:
            if (r6 != r0) goto L4e
        L4d:
            return r0
        L4e:
            kotlin.l r6 = kotlin.l.a
            return r6
        L51:
            kotlinx.coroutines.flow.b2 r1 = (kotlinx.coroutines.flow.b2) r1
            r1.getClass()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapLatest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invokeSuspend$$forInline(@NotNull Object obj) {
        d dVar = (d) this.L$0;
        c cVar = (c) this.$transform.invoke(this.L$1, this);
        if (dVar instanceof b2) {
            ((b2) dVar).getClass();
            throw null;
        }
        if (cVar.d(dVar, this) != CoroutineSingletons.COROUTINE_SUSPENDED) {
            kotlin.l lVar = kotlin.l.a;
        }
        return kotlin.l.a;
    }

    @Override // kv1.q
    @Nullable
    public final Object invoke(@NotNull d<Object> dVar, Object obj, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        FlowKt__MergeKt$flatMapLatest$1 flowKt__MergeKt$flatMapLatest$1 = new FlowKt__MergeKt$flatMapLatest$1(this.$transform, eVar);
        flowKt__MergeKt$flatMapLatest$1.L$0 = dVar;
        flowKt__MergeKt$flatMapLatest$1.L$1 = obj;
        return flowKt__MergeKt$flatMapLatest$1.invokeSuspend(kotlin.l.a);
    }
}
