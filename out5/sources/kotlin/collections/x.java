package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,22:1\n3641#2:23\n*E\n"})
public final class x implements kotlin.sequences.i<Object> {
    public final /* synthetic */ Iterable a;

    public x(Iterable iterable) {
        this.a = iterable;
    }

    @Override // kotlin.sequences.i
    public final Iterator<Object> iterator() {
        return this.a.iterator();
    }
}
