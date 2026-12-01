package kotlinx.coroutines.flow.internal;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.q1;
import kotlinx.coroutines.flow.w1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAbstractSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/SubscriptionCountStateFlow\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,132:1\n28#2,4:133\n28#2,4:138\n20#3:137\n20#3:142\n*S KotlinDebug\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/SubscriptionCountStateFlow\n*L\n126#1:133,4\n128#1:138,4\n126#1:137\n128#1:142\n*E\n"})
public final class r extends q1<Integer> implements w1<Integer> {
    @Override // kotlinx.coroutines.flow.w1
    public final Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.h;
            kotlin.jvm.internal.i.c(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[(objArr.length - 1) & ((int) ((this.i + ((long) ((int) ((p() + ((long) this.k)) - this.i)))) - 1))]).intValue());
        }
        return numValueOf;
    }

    public final void w(int i) {
        synchronized (this) {
            Object[] objArr = this.h;
            kotlin.jvm.internal.i.c(objArr);
            a(Integer.valueOf(((Number) objArr[(objArr.length - 1) & ((int) ((this.i + ((long) ((int) ((p() + ((long) this.k)) - this.i)))) - 1))]).intValue() + i));
        }
    }
}
