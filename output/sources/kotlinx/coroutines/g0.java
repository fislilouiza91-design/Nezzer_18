package kotlinx.coroutines;

import com.taobao.tao.util.OssImageUrlStrategy;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDebugStrings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugStrings.kt\nkotlinx/coroutines/DebugStringsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n"})
public final class g0 {
    @NotNull
    public static final String a(@NotNull Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    @NotNull
    public static final String b(@NotNull kotlin.coroutines.e<?> eVar) {
        Object objM197constructorimpl;
        if (eVar instanceof kotlinx.coroutines.internal.j) {
            return eVar.toString();
        }
        try {
            objM197constructorimpl = Result.m197constructorimpl(eVar + OssImageUrlStrategy.FIRST_LEVEL_CONCAT + a(eVar));
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        if (Result.m200exceptionOrNullimpl(objM197constructorimpl) != null) {
            objM197constructorimpl = eVar.getClass().getName() + OssImageUrlStrategy.FIRST_LEVEL_CONCAT + a(eVar);
        }
        return (String) objM197constructorimpl;
    }
}
