package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\n_CollectionsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _CollectionsJvm.kt\nkotlin/collections/CollectionsKt___CollectionsJvmKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n1999#2,14:169\n2423#2,14:183\n*S KotlinDebug\n*F\n+ 1 _CollectionsJvm.kt\nkotlin/collections/CollectionsKt___CollectionsJvmKt\n*L\n89#1:169,14\n126#1:183,14\n*E\n"})
public class v extends u {
    public static final int o(int i, List list) {
        if (i >= 0 && i <= r.f(list)) {
            return r.f(list) - i;
        }
        StringBuilder sbA = androidx.core.app.q.a(i, "Element index ", " must be in range [");
        sbA.append(new IntRange(0, r.f(list)));
        sbA.append("].");
        throw new IndexOutOfBoundsException(sbA.toString());
    }

    public static final int p(int i, List list) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        StringBuilder sbA = androidx.core.app.q.a(i, "Position index ", " must be in range [");
        sbA.append(new IntRange(0, list.size()));
        sbA.append("].");
        throw new IndexOutOfBoundsException(sbA.toString());
    }

    public static void q(@NotNull Collection collection, @NotNull Iterable elements) {
        kotlin.jvm.internal.i.f(collection, "<this>");
        kotlin.jvm.internal.i.f(elements, "elements");
        if (elements instanceof Collection) {
            collection.addAll((Collection) elements);
            return;
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    public static void r(@NotNull Collection collection, @NotNull Object[] elements) {
        kotlin.jvm.internal.i.f(collection, "<this>");
        kotlin.jvm.internal.i.f(elements, "elements");
        collection.addAll(l.a(elements));
    }

    public static final boolean s(Iterable iterable, kv1.l lVar, boolean z) {
        Iterator it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) lVar.invoke(it.next())).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    @NotNull
    public static ArrayList t(@NotNull Iterable iterable, @NotNull Class cls) {
        kotlin.jvm.internal.i.f(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (cls.isInstance(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static boolean u(@NotNull List list, @NotNull kv1.l predicate) {
        int i;
        kotlin.jvm.internal.i.f(list, "<this>");
        kotlin.jvm.internal.i.f(predicate, "predicate");
        if (!(list instanceof RandomAccess)) {
            if ((list instanceof lv1.a) && !(list instanceof lv1.b)) {
                kotlin.jvm.internal.p.i(list, "kotlin.collections.MutableIterable");
                throw null;
            }
            try {
                return s(list, predicate, true);
            } catch (ClassCastException e) {
                kotlin.jvm.internal.i.k(e, kotlin.jvm.internal.p.class.getName());
                throw e;
            }
        }
        int iF = r.f(list);
        if (iF >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                Object obj = list.get(i2);
                if (!((Boolean) predicate.invoke(obj)).booleanValue()) {
                    if (i != i2) {
                        list.set(i, obj);
                    }
                    i++;
                }
                if (i2 == iF) {
                    break;
                }
                i2++;
            }
        } else {
            i = 0;
        }
        if (i >= list.size()) {
            return false;
        }
        int iF2 = r.f(list);
        if (i <= iF2) {
            while (true) {
                list.remove(iF2);
                if (iF2 == i) {
                    break;
                }
                iF2--;
            }
        }
        return true;
    }

    @SinceKotlin(version = "1.4")
    public static Object v(@NotNull List list) {
        kotlin.jvm.internal.i.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(r.f(list));
    }

    public static void w(@NotNull List list) {
        kotlin.jvm.internal.i.f(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static void x(@NotNull List list, @NotNull Comparator comparator) {
        kotlin.jvm.internal.i.f(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
