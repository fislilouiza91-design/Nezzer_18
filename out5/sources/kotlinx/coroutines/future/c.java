package kotlinx.coroutines.future;

import java.util.concurrent.CompletionException;
import java.util.function.BiFunction;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmField;
import kotlin.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c<T> implements BiFunction<T, Throwable, l> {

    @JvmField
    @Nullable
    public volatile kotlin.coroutines.e<? super T> cont;

    @Override // java.util.function.BiFunction
    public final l apply(Object obj, Throwable th) {
        Throwable thB;
        Throwable th2 = th;
        kotlin.coroutines.e<? super T> eVar = this.cont;
        if (eVar != null) {
            if (th2 == null) {
                eVar.resumeWith(Result.m42constructorimpl(obj));
            } else {
                CompletionException completionExceptionA = a.a(th2) ? b.a(th2) : null;
                if (completionExceptionA != null && (thB = cd0.d.b(completionExceptionA)) != null) {
                    th2 = thB;
                }
                eVar.resumeWith(Result.m42constructorimpl(g.a(th2)));
            }
        }
        return l.a;
    }
}
