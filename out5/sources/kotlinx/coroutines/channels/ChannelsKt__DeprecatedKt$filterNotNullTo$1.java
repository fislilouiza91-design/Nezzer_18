package kotlinx.coroutines.channels;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {487}, m = "filterNotNullTo", n = {"destination", "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
final class ChannelsKt__DeprecatedKt$filterNotNullTo$1<E, C extends Collection<? super E>> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$filterNotNullTo$1(kotlin.coroutines.e<? super ChannelsKt__DeprecatedKt$filterNotNullTo$1> eVar) {
        super(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            e eVar = (e) this.L$2;
            p pVar2 = (p) this.L$1;
            Collection collection = (Collection) this.L$0;
            try {
                kotlin.g.b(obj);
                while (((Boolean) obj).booleanValue()) {
                    Object next = eVar.next();
                    if (next != null) {
                        collection.add(next);
                    }
                    this.L$0 = collection;
                    this.L$1 = pVar2;
                    this.L$2 = eVar;
                    this.label = 1;
                    obj = eVar.b(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                kotlin.l lVar = kotlin.l.a;
                pVar2.f(null);
                return collection;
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
