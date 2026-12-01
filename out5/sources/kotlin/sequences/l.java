package kotlin.sequences;

import java.util.Iterator;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 SequenceBuilder.kt\nkotlin/sequences/SequencesKt__SequenceBuilderKt\n*L\n1#1,22:1\n26#2:23\n*E\n"})
public final class l implements i<Object> {
    public final /* synthetic */ RestrictedSuspendLambda a;

    /* JADX WARN: Multi-variable type inference failed */
    public l(kv1.p pVar) {
        this.a = (RestrictedSuspendLambda) pVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, kv1.p] */
    @Override // kotlin.sequences.i
    public final Iterator<Object> iterator() {
        return m.a(this.a);
    }
}
