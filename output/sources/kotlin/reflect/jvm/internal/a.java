package kotlin.reflect.jvm.internal;

import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCacheByClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheByClass.kt\nkotlin/reflect/jvm/internal/CacheByClassKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f58075a = 0;

    static {
        Object objM197constructorimpl;
        try {
            objM197constructorimpl = Result.m197constructorimpl(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        if (Result.m204isSuccessimpl(objM197constructorimpl)) {
            objM197constructorimpl = Boolean.TRUE;
        }
        Object objM197constructorimpl2 = Result.m197constructorimpl(objM197constructorimpl);
        Boolean bool = Boolean.FALSE;
        if (Result.m203isFailureimpl(objM197constructorimpl2)) {
            objM197constructorimpl2 = bool;
        }
        ((Boolean) objM197constructorimpl2).getClass();
    }
}
