package kotlin.collections;

import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.1")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0006\n\u0002\u0010*\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b'\u0018\u0000 \"*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0004#$%&B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H¦\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0014J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001f¨\u0006'"}, d2 = {"Lkotlin/collections/d;", "E", "Lkotlin/collections/b;", "", "<init>", "()V", "", "index", "get", "(I)Ljava/lang/Object;", "", "iterator", "()Ljava/util/Iterator;", AHECanIUseDataParser.AHE_ELEMENT_TYPE, "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "getSize", "size", "Companion", "d", "b", "c", "a", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbstractList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractList.kt\nkotlin/collections/AbstractList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,175:1\n360#2,7:176\n388#2,7:183\n*S KotlinDebug\n*F\n+ 1 AbstractList.kt\nkotlin/collections/AbstractList\n*L\n27#1:176,7\n29#1:183,7\n*E\n"})
public abstract class d<E> extends kotlin.collections.b<E> implements List<E> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private static final int maxArraySize = 2147483639;

    /* JADX INFO: renamed from: kotlin.collections.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public static void a(int i12, int i13) {
            if (i12 < 0 || i12 >= i13) {
                throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, i13, "index: ", ", size: "));
            }
        }

        public static void b(int i12, int i13) {
            if (i12 < 0 || i12 > i13) {
                throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, i13, "index: ", ", size: "));
            }
        }

        public static void c(int i12, int i13, int i14) {
            if (i12 < 0 || i13 > i14) {
                StringBuilder sbB = androidx.recyclerview.widget.b.b(i12, "fromIndex: ", i13, ", toIndex: ", ", size: ");
                sbB.append(i14);
                throw new IndexOutOfBoundsException(sbB.toString());
            }
            if (i12 > i13) {
                throw new IllegalArgumentException(androidx.emoji2.text.flatbuffer.d.a(i12, i13, "fromIndex: ", " > toIndex: "));
            }
        }

        public static int d(int i12, int i13) {
            int i14 = i12 + (i12 >> 1);
            if (i14 - i13 < 0) {
                i14 = i13;
            }
            if (i14 - d.maxArraySize <= 0) {
                return i14;
            }
            if (i13 > d.maxArraySize) {
                return Integer.MAX_VALUE;
            }
            return d.maxArraySize;
        }
    }

    public class b implements Iterator<E>, lv1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f57921a;

        public b() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f57921a < d.this.size();
        }

        @Override // java.util.Iterator
        public final E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i12 = this.f57921a;
            this.f57921a = i12 + 1;
            return d.this.get(i12);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public class c extends d<E>.b implements ListIterator<E> {
        public c(int i12) {
            super();
            Companion companion = d.INSTANCE;
            int size = d.this.size();
            companion.getClass();
            Companion.b(i12, size);
            this.f57921a = i12;
        }

        @Override // java.util.ListIterator
        public final void add(E e12) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f57921a > 0;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f57921a;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            int i12 = this.f57921a - 1;
            this.f57921a = i12;
            return d.this.get(i12);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f57921a - 1;
        }

        @Override // java.util.ListIterator
        public final void set(E e12) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: kotlin.collections.d$d, reason: collision with other inner class name */
    public static final class C0689d<E> extends d<E> implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final d<E> f57924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f57926c;

        /* JADX WARN: Multi-variable type inference failed */
        public C0689d(@NotNull d<? extends E> dVar, int i12, int i13) {
            this.f57924a = dVar;
            this.f57925b = i12;
            Companion companion = d.INSTANCE;
            int size = dVar.size();
            companion.getClass();
            Companion.c(i12, i13, size);
            this.f57926c = i13 - i12;
        }

        @Override // kotlin.collections.d, java.util.List
        public final E get(int i12) {
            Companion companion = d.INSTANCE;
            int i13 = this.f57926c;
            companion.getClass();
            Companion.a(i12, i13);
            return this.f57924a.get(this.f57925b + i12);
        }

        @Override // kotlin.collections.d, kotlin.collections.b
        public final int getSize() {
            return this.f57926c;
        }
    }

    @Override // java.util.List
    public void add(int i12, E e12) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i12, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof List)) {
            return false;
        }
        Collection other2 = (Collection) other;
        INSTANCE.getClass();
        kotlin.jvm.internal.i.f(other2, "other");
        if (size() == other2.size()) {
            Iterator<E> it = other2.iterator();
            Iterator<E> it2 = iterator();
            while (it2.hasNext()) {
                if (!kotlin.jvm.internal.i.a(it2.next(), it.next())) {
                }
            }
            return true;
        }
        return false;
    }

    public abstract E get(int index);

    @Override // kotlin.collections.b
    public abstract int getSize();

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        INSTANCE.getClass();
        Iterator<E> it = iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            E next = it.next();
            iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
        }
        return iHashCode;
    }

    public int indexOf(Object element) {
        Iterator<E> it = iterator();
        int i12 = 0;
        while (it.hasNext()) {
            if (kotlin.jvm.internal.i.a(it.next(), element)) {
                return i12;
            }
            i12++;
        }
        return -1;
    }

    @Override // kotlin.collections.b, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<E> iterator() {
        return new b();
    }

    public int lastIndexOf(Object element) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (kotlin.jvm.internal.i.a(listIterator.previous(), element)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<E> listIterator() {
        return new c(0);
    }

    @Override // java.util.List
    public E remove(int i12) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int i12, E e12) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @NotNull
    public List<E> subList(int fromIndex, int toIndex) {
        return new C0689d(this, fromIndex, toIndex);
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<E> listIterator(int index) {
        return new c(index);
    }
}
