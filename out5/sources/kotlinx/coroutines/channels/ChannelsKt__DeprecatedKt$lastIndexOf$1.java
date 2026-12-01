package kotlinx.coroutines.channels;

import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0, 0}, l = {487}, m = "lastIndexOf", n = {"element", "lastIndex", PowerMsg4WW.KEY_INDEX, "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3"})
final class ChannelsKt__DeprecatedKt$lastIndexOf$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$lastIndexOf$1(kotlin.coroutines.e<? super ChannelsKt__DeprecatedKt$lastIndexOf$1> eVar) {
        super(eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        this.result = obj;
        int i = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        p pVar = null;
        if (i == 0) {
            kotlin.g.b(obj);
            new Ref$IntRef().element = -1;
            new Ref$IntRef();
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e eVar = (e) this.L$4;
            p pVar2 = (p) this.L$3;
            Ref$IntRef ref$IntRef = (Ref$IntRef) this.L$2;
            Ref$IntRef ref$IntRef2 = (Ref$IntRef) this.L$1;
            Object obj2 = this.L$0;
            try {
                kotlin.g.b(obj);
                while (((Boolean) obj).booleanValue()) {
                    if (kotlin.jvm.internal.i.a(obj2, eVar.next())) {
                        ref$IntRef2.element = ref$IntRef.element;
                    }
                    ref$IntRef.element++;
                    this.L$0 = obj2;
                    this.L$1 = ref$IntRef2;
                    this.L$2 = ref$IntRef;
                    this.L$3 = pVar2;
                    this.L$4 = eVar;
                    this.label = 1;
                    obj = eVar.b(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                kotlin.l lVar = kotlin.l.a;
                pVar2.f(null);
                return new Integer(ref$IntRef2.element);
            } catch (Throwable th2) {
                th = th2;
                pVar = pVar2;
            }
        }
        try {
            throw th;
        } catch (Throwable th3) {
            i.a(pVar, th);
            throw th3;
        }
    }
}
