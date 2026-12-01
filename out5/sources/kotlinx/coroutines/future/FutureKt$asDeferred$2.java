package kotlinx.coroutines.future;

import java.util.concurrent.CompletionException;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.q;
import kv1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u00032\u000e\u0010\u0004\u001a\n \u0002*\u0004\u0018\u0001H\u0003H\u00032\u000e\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "T", "value", "exception", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class FutureKt$asDeferred$2 extends Lambda implements p<Object, Throwable, Object> {
    final /* synthetic */ q<Object> $result;

    public FutureKt$asDeferred$2(q<Object> qVar) {
        super(2);
    }

    @Override // kv1.p
    public final Object invoke(Object obj, Throwable th) {
        try {
            if (th == null) {
                throw null;
            }
            CompletionException completionExceptionA = a.a(th) ? b.a(th) : null;
            if (completionExceptionA == null) {
                throw null;
            }
            cd0.d.b(completionExceptionA);
            throw null;
        } catch (Throwable th2) {
            b0.a(th2, EmptyCoroutineContext.INSTANCE);
            return l.a;
        }
    }
}
