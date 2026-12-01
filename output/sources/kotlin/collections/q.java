package kotlin.collections;

import java.util.Collections;
import java.util.List;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCollectionsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionsJVM.kt\nkotlin/collections/CollectionsKt__CollectionsJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
public class q {
    @SinceKotlin(version = "1.3")
    @PublishedApi
    @NotNull
    public static ListBuilder a() {
        return new ListBuilder(0, 1, null);
    }

    @NotNull
    public static <T> List<T> b(T t7) {
        List<T> listSingletonList = Collections.singletonList(t7);
        kotlin.jvm.internal.i.e(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }
}
