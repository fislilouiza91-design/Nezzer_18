package kotlinx.coroutines.internal;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nOnUndeliveredElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnUndeliveredElement.kt\nkotlinx/coroutines/internal/OnUndeliveredElementKt\n+ 2 Exceptions.kt\nkotlinx/coroutines/ExceptionsKt\n*L\n1#1,44:1\n75#2:45\n*S KotlinDebug\n*F\n+ 1 OnUndeliveredElement.kt\nkotlinx/coroutines/internal/OnUndeliveredElementKt\n*L\n22#1:45\n*E\n"})
public final class v {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <E> void a(@NotNull kv1.l<? super E, kotlin.l> lVar, E e, @NotNull kotlin.coroutines.h hVar) {
        UndeliveredElementException undeliveredElementException = null;
        try {
            lVar.invoke(e);
        } catch (Throwable th) {
            undeliveredElementException = new UndeliveredElementException(com.alibaba.fastjson.serializer.a.c(e, "Exception in undelivered element handler for "), th);
        }
        if (undeliveredElementException != null) {
            kotlinx.coroutines.b0.a(undeliveredElementException, hVar);
        }
    }
}
