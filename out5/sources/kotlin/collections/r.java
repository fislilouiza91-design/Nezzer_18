package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\nkotlin/collections/CollectionsKt__CollectionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,526:1\n1#2:527\n*E\n"})
public class r extends q {
    @NotNull
    public static <T> ArrayList<T> c(@NotNull T... elements) {
        kotlin.jvm.internal.i.f(elements, "elements");
        return elements.length == 0 ? new ArrayList<>() : new ArrayList<>(new i(elements, true));
    }

    public static int d(List list, Comparable comparable) {
        int size = list.size();
        kotlin.jvm.internal.i.f(list, "<this>");
        int size2 = list.size();
        int i = 0;
        if (size < 0) {
            throw new IllegalArgumentException(androidx.room.j.d(0, "fromIndex (", size, ") is greater than toIndex (", ")."));
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException(androidx.room.j.d(size, "toIndex (", size2, ") is greater than size (", ")."));
        }
        int i2 = size - 1;
        while (i <= i2) {
            int i3 = (i + i2) >>> 1;
            int iA = fv1.a.a((Comparable) list.get(i3), comparable);
            if (iA < 0) {
                i = i3 + 1;
            } else {
                if (iA <= 0) {
                    return i3;
                }
                i2 = i3 - 1;
            }
        }
        return -(i + 1);
    }

    @NotNull
    public static IntRange e(@NotNull Collection<?> collection) {
        kotlin.jvm.internal.i.f(collection, "<this>");
        return new IntRange(0, collection.size() - 1);
    }

    public static <T> int f(@NotNull List<? extends T> list) {
        kotlin.jvm.internal.i.f(list, "<this>");
        return list.size() - 1;
    }

    @NotNull
    public static <T> List<T> g(@NotNull T... elements) {
        kotlin.jvm.internal.i.f(elements, "elements");
        return elements.length > 0 ? l.a(elements) : EmptyList.INSTANCE;
    }

    @NotNull
    public static <T> List<T> h(@Nullable T t) {
        return t != null ? q.b(t) : EmptyList.INSTANCE;
    }

    @NotNull
    public static ArrayList i(@NotNull Object... elements) {
        kotlin.jvm.internal.i.f(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new i(elements, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> List<T> j(@NotNull List<? extends T> list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : q.b(list.get(0));
        }
        return EmptyList.INSTANCE;
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    public static void k() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    public static void l() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
