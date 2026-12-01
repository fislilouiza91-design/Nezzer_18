package kotlinx.coroutines.channels;

import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0}, l = {38}, m = "elementAt", n = {"$this$consume$iv", PowerMsg4WW.KEY_INDEX, RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT}, s = {"L$0", "I$0", "I$1"})
final class ChannelsKt__DeprecatedKt$elementAt$1<E> extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$elementAt$1(kotlin.coroutines.e<? super ChannelsKt__DeprecatedKt$elementAt$1> eVar) {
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
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = this.I$1;
            int i3 = this.I$0;
            e eVar = (e) this.L$1;
            p pVar2 = (p) this.L$0;
            try {
                kotlin.g.b(obj);
                while (((Boolean) obj).booleanValue()) {
                    Object next = eVar.next();
                    int i4 = i2 + 1;
                    if (i3 == i2) {
                        pVar2.f(null);
                        return next;
                    }
                    this.L$0 = pVar2;
                    this.L$1 = eVar;
                    this.I$0 = i3;
                    this.I$1 = i4;
                    this.label = 1;
                    obj = eVar.b(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i2 = i4;
                }
                throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + i3 + '.');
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
