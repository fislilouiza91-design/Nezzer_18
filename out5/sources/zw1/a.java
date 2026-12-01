package zw1;

import kotlin.Result;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kotlinx.coroutines.internal.k;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCancellable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cancellable.kt\nkotlinx/coroutines/intrinsics/CancellableKt\n*L\n1#1,68:1\n49#1,6:69\n49#1,6:75\n49#1,6:81\n*S KotlinDebug\n*F\n+ 1 Cancellable.kt\nkotlinx/coroutines/intrinsics/CancellableKt\n*L\n17#1:69,6\n29#1:75,6\n38#1:81,6\n*E\n"})
public final class a {
    public static final void a(@NotNull e eVar, @NotNull kotlinx.coroutines.a aVar) {
        try {
            k.a(Result.m42constructorimpl(l.a), IntrinsicsKt__IntrinsicsJvmKt.c(eVar));
        } catch (Throwable th) {
            aVar.resumeWith(Result.m42constructorimpl(g.a(th)));
            throw th;
        }
    }

    public static void b(p pVar, Object obj, e eVar) {
        try {
            k.a(Result.m42constructorimpl(l.a), IntrinsicsKt__IntrinsicsJvmKt.c(IntrinsicsKt__IntrinsicsJvmKt.b(pVar, obj, eVar)));
        } catch (Throwable th) {
            eVar.resumeWith(Result.m42constructorimpl(g.a(th)));
            throw th;
        }
    }
}
