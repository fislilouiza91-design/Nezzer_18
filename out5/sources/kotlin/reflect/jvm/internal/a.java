package kotlin.reflect.jvm.internal;

import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCacheByClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheByClass.kt\nkotlin/reflect/jvm/internal/CacheByClassKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
public final class a {
    public static final /* synthetic */ int a = 0;

    static {
        Object objM42constructorimpl;
        try {
            objM42constructorimpl = Result.m42constructorimpl(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            objM42constructorimpl = Result.m42constructorimpl(kotlin.g.a(th));
        }
        if (Result.m49isSuccessimpl(objM42constructorimpl)) {
            objM42constructorimpl = Boolean.TRUE;
        }
        Object objM42constructorimpl2 = Result.m42constructorimpl(objM42constructorimpl);
        Boolean bool = Boolean.FALSE;
        if (Result.m48isFailureimpl(objM42constructorimpl2)) {
            objM42constructorimpl2 = bool;
        }
        ((Boolean) objM42constructorimpl2).getClass();
    }
}
