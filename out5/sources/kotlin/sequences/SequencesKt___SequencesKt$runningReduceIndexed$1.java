package kotlin.sequences;

import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"S", "Lkotlin/sequences/k;", "Lkotlin/l;", "<anonymous>", "(Lkotlin/sequences/k;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1", f = "_Sequences.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {2509, 2513}, m = "invokeSuspend", n = {"$this$sequence", "iterator", "accumulator", "$this$sequence", "iterator", "accumulator", PowerMsg4WW.KEY_INDEX}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0"})
final class SequencesKt___SequencesKt$runningReduceIndexed$1 extends RestrictedSuspendLambda implements kv1.p<k<Object>, kotlin.coroutines.e<? super kotlin.l>, Object> {
    final /* synthetic */ kv1.q<Integer, Object, Object, Object> $operation;
    final /* synthetic */ i<Object> $this_runningReduceIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SequencesKt___SequencesKt$runningReduceIndexed$1(i<Object> iVar, kv1.q<? super Integer, Object, Object, Object> qVar, kotlin.coroutines.e<? super SequencesKt___SequencesKt$runningReduceIndexed$1> eVar) {
        super(2, eVar);
        this.$this_runningReduceIndexed = iVar;
        this.$operation = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<kotlin.l> create(Object obj, kotlin.coroutines.e<?> eVar) {
        SequencesKt___SequencesKt$runningReduceIndexed$1 sequencesKt___SequencesKt$runningReduceIndexed$1 = new SequencesKt___SequencesKt$runningReduceIndexed$1(this.$this_runningReduceIndexed, this.$operation, eVar);
        sequencesKt___SequencesKt$runningReduceIndexed$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningReduceIndexed$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        k kVar;
        Iterator<Object> it;
        Object next;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            kotlin.g.b(obj);
            kVar = (k) this.L$0;
            it = this.$this_runningReduceIndexed.iterator();
            if (it.hasNext()) {
                next = it.next();
                this.L$0 = kVar;
                this.L$1 = it;
                this.L$2 = next;
                this.label = 1;
                if (kVar.d(next, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return kotlin.l.a;
        }
        if (i == 1) {
            next = this.L$2;
            it = (Iterator) this.L$1;
            kVar = (k) this.L$0;
            kotlin.g.b(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = this.I$0;
            Object obj2 = this.L$2;
            it = (Iterator) this.L$1;
            kVar = (k) this.L$0;
            kotlin.g.b(obj);
            i2 = i3;
            next = obj2;
        }
        while (it.hasNext()) {
            kv1.q<Integer, Object, Object, Object> qVar = this.$operation;
            int i4 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            Object objInvoke = qVar.invoke(new Integer(i2), next, it.next());
            this.L$0 = kVar;
            this.L$1 = it;
            this.L$2 = objInvoke;
            this.I$0 = i4;
            this.label = 2;
            if (kVar.d(objInvoke, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            next = objInvoke;
            i2 = i4;
        }
        return kotlin.l.a;
    }

    @Override // kv1.p
    public final Object invoke(k<Object> kVar, kotlin.coroutines.e<? super kotlin.l> eVar) {
        return ((SequencesKt___SequencesKt$runningReduceIndexed$1) create(kVar, eVar)).invokeSuspend(kotlin.l.a);
    }
}
