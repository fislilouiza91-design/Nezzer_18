package kotlin.sequences;

import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlin/sequences/k;", "Lkotlin/l;", "<anonymous>", "(Lkotlin/sequences/k;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", f = "Sequences.kt", i = {0, 0}, l = {350}, m = "invokeSuspend", n = {"$this$sequence", PowerMsg4WW.KEY_INDEX}, s = {"L$0", "I$0"})
final class SequencesKt__SequencesKt$flatMapIndexed$1 extends RestrictedSuspendLambda implements kv1.p<k<Object>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ kv1.l<Object, Iterator<Object>> $iterator;
    final /* synthetic */ i<Object> $source;
    final /* synthetic */ kv1.p<Integer, Object, Object> $transform;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SequencesKt__SequencesKt$flatMapIndexed$1(i<Object> iVar, kv1.p<? super Integer, Object, Object> pVar, kv1.l<Object, ? extends Iterator<Object>> lVar, kotlin.coroutines.e<? super SequencesKt__SequencesKt$flatMapIndexed$1> eVar) {
        super(2, eVar);
        this.$source = iVar;
        this.$transform = pVar;
        this.$iterator = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<kotlin.l> create(Object obj, kotlin.coroutines.e<?> eVar) {
        SequencesKt__SequencesKt$flatMapIndexed$1 sequencesKt__SequencesKt$flatMapIndexed$1 = new SequencesKt__SequencesKt$flatMapIndexed$1(this.$source, this.$transform, this.$iterator, eVar);
        sequencesKt__SequencesKt$flatMapIndexed$1.L$0 = obj;
        return sequencesKt__SequencesKt$flatMapIndexed$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        k kVar;
        Iterator<Object> it;
        int i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.g.b(obj);
            kVar = (k) this.L$0;
            it = this.$source.iterator();
            i = 0;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = this.I$0;
            it = (Iterator) this.L$1;
            kVar = (k) this.L$0;
            kotlin.g.b(obj);
            i = i3;
        }
        while (it.hasNext()) {
            Object next = it.next();
            kv1.p<Integer, Object, Object> pVar = this.$transform;
            int i4 = i + 1;
            if (i < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            Iterator<Object> itInvoke = this.$iterator.invoke(pVar.invoke(new Integer(i), next));
            this.L$0 = kVar;
            this.L$1 = it;
            this.I$0 = i4;
            this.label = 1;
            if (kVar.f(itInvoke, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            i = i4;
        }
        return kotlin.l.a;
    }

    @Override // kv1.p
    public final Object invoke(k<Object> kVar, kotlin.coroutines.e<? super kotlin.l> eVar) {
        return ((SequencesKt__SequencesKt$flatMapIndexed$1) create(kVar, eVar)).invokeSuspend(kotlin.l.a);
    }
}
