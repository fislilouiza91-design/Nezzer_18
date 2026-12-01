package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nFastServiceLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastServiceLoader.kt\nkotlinx/coroutines/internal/FastServiceLoaderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
public final class m {
    public static final /* synthetic */ int a = 0;

    static {
        Object objM42constructorimpl;
        try {
            objM42constructorimpl = Result.m42constructorimpl(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            objM42constructorimpl = Result.m42constructorimpl(kotlin.g.a(th));
        }
        Result.m49isSuccessimpl(objM42constructorimpl);
    }
}
