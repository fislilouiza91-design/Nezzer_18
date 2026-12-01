package kotlinx.coroutines.flow;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,731:1\n1#2:732\n*E\n"})
public final class s1 extends kotlinx.coroutines.flow.internal.c<q1<?>> {

    @JvmField
    public long a = -1;

    @JvmField
    @Nullable
    public kotlinx.coroutines.j b;

    @Override // kotlinx.coroutines.flow.internal.c
    public final boolean a(kotlinx.coroutines.flow.internal.a aVar) {
        q1 q1Var = (q1) aVar;
        if (this.a >= 0) {
            return false;
        }
        long j = q1Var.i;
        if (j < q1Var.j) {
            q1Var.j = j;
        }
        this.a = j;
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    public final kotlin.coroutines.e[] b(kotlinx.coroutines.flow.internal.a aVar) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((q1) aVar).v(j);
    }
}
