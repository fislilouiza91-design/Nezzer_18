package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,17:1\n24864#2:18\n*E\n"})
public final class n implements Iterable<Object>, lv1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object[] f57941a;

    public n(Object[] objArr) {
        this.f57941a = objArr;
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        return kotlin.jvm.internal.b.a(this.f57941a);
    }
}
