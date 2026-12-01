package kotlinx.coroutines.flow;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nStateFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,428:1\n1#2:429\n*E\n"})
public final class x1 {

    @NotNull
    public static final kotlinx.coroutines.internal.c0 a = new kotlinx.coroutines.internal.c0("NONE");

    @NotNull
    public static final kotlinx.coroutines.internal.c0 b = new kotlinx.coroutines.internal.c0("PENDING");

    @NotNull
    public static final StateFlowImpl a(Object obj) {
        if (obj == null) {
            obj = kotlinx.coroutines.flow.internal.n.a;
        }
        return new StateFlowImpl(obj);
    }
}
