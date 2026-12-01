package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,113:1\n33#2,2:114\n*E\n"})
public final class g1 implements c<Object> {
    public final /* synthetic */ w1 a;
    public final /* synthetic */ w1 b;
    public final /* synthetic */ SuspendLambda c;

    /* JADX WARN: Multi-variable type inference failed */
    public g1(w1 w1Var, w1 w1Var2, kv1.q qVar) {
        this.a = w1Var;
        this.b = w1Var2;
        this.c = (SuspendLambda) qVar;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kv1.q] */
    @Override // kotlinx.coroutines.flow.c
    @Nullable
    public final Object d(@NotNull d<? super Object> dVar, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        Object objA = CombineKt.a(new c[]{this.a, this.b}, FlowKt__ZipKt$nullArrayFactory$1.INSTANCE, new FlowKt__ZipKt$combine$1$1(this.c, null), dVar, eVar);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : kotlin.l.a;
    }
}
