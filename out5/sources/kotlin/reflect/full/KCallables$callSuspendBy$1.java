package kotlin.reflect.full;

import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.l;
import kotlin.reflect.KFunction;
import kotlin.reflect.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class KCallables$callSuspendBy$1<R> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public KCallables$callSuspendBy$1(e<? super KCallables$callSuspendBy$1> eVar) {
        super(eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        KCallables$callSuspendBy$1<R> kCallables$callSuspendBy$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            kCallables$callSuspendBy$1 = this;
        } else {
            kCallables$callSuspendBy$1 = new KCallables$callSuspendBy$1<>(this);
        }
        Object obj2 = kCallables$callSuspendBy$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = kCallables$callSuspendBy$1.label;
        if (i2 == 0) {
            g.b(obj2);
            throw null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c cVar = (c) kCallables$callSuspendBy$1.L$0;
        g.b(obj2);
        KFunction kFunction = (KFunction) cVar;
        return (!i.a(kFunction.getReturnType().a(), l.a.getOrCreateKotlinClass(kotlin.l.class)) || kFunction.getReturnType().c()) ? obj2 : kotlin.l.a;
    }
}
