package kotlinx.coroutines.android;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kotlinx.coroutines.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n148#2:19\n149#2:21\n1#3:20\n*E\n"})
public final class c implements Runnable {
    public final /* synthetic */ j a;
    public final /* synthetic */ d b;

    public c(j jVar, d dVar) {
        this.a = jVar;
        this.b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.z(this.b, l.a);
    }
}
