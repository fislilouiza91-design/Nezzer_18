package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n204#1:208\n204#1:209\n204#1:210\n1#2:207\n*S KotlinDebug\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer\n*L\n106#1:208\n175#1:209\n188#1:210\n*E\n"})
public final class n0<T> extends d<T> implements RandomAccess {

    @NotNull
    public final Object[] a;
    public final int b;
    public int c;
    public int d;

    @SourceDebugExtension({"SMAP\nSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer$iterator$1\n+ 2 SlidingWindow.kt\nkotlin/collections/RingBuffer\n*L\n1#1,206:1\n204#2:207\n*S KotlinDebug\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer$iterator$1\n*L\n121#1:207\n*E\n"})
    public static final class a extends c<T> {
        public int c;
        public int d;
        public final /* synthetic */ n0<T> e;

        public a(n0<T> n0Var) {
            this.e = n0Var;
            this.c = n0Var.size();
            this.d = n0Var.c;
        }

        @Override // kotlin.collections.c
        public final void c() {
            int i = this.c;
            if (i == 0) {
                this.a = 2;
                return;
            }
            n0<T> n0Var = this.e;
            int i2 = this.d;
            this.b = (T) n0Var.a[i2];
            this.a = 1;
            this.d = (i2 + 1) % n0Var.b;
            this.c = i - 1;
        }
    }

    public n0(@NotNull Object[] objArr, int i) {
        this.a = objArr;
        if (i < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i <= objArr.length) {
            this.b = objArr.length;
            this.d = i;
        } else {
            StringBuilder sbA = androidx.core.app.q.a(i, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbA.append(objArr.length);
            throw new IllegalArgumentException(sbA.toString().toString());
        }
    }

    public final void c(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "n shouldn't be negative but it is ").toString());
        }
        if (i > size()) {
            StringBuilder sbA = androidx.core.app.q.a(i, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            sbA.append(size());
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        if (i > 0) {
            int i2 = this.c;
            int i3 = this.b;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.a;
            if (i2 > i4) {
                l.g(objArr, null, i2, i3);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                l.g(objArr, null, i2, i4);
            }
            this.c = i4;
            this.d = size() - i;
        }
    }

    @Override // kotlin.collections.d, java.util.List
    public final T get(int i) {
        d.Companion companion = d.INSTANCE;
        int size = size();
        companion.getClass();
        d.Companion.a(i, size);
        return (T) this.a[(this.c + i) % this.b];
    }

    @Override // kotlin.collections.d, kotlin.collections.b
    public final int getSize() {
        return this.d;
    }

    @Override // kotlin.collections.d, kotlin.collections.b, java.util.Collection, java.lang.Iterable
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this);
    }

    @Override // kotlin.collections.b, java.util.Collection
    @NotNull
    public final <T> T[] toArray(@NotNull T[] array) {
        Object[] objArr;
        kotlin.jvm.internal.i.f(array, "array");
        if (array.length < size()) {
            array = (T[]) Arrays.copyOf(array, size());
            kotlin.jvm.internal.i.e(array, "copyOf(...)");
        }
        int size = size();
        int i = this.c;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            objArr = this.a;
            if (i3 >= size || i >= this.b) {
                break;
            }
            array[i3] = objArr[i];
            i3++;
            i++;
        }
        while (i3 < size) {
            array[i3] = objArr[i2];
            i3++;
            i2++;
        }
        if (size < array.length) {
            array[size] = null;
        }
        return array;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.b, java.util.Collection
    @NotNull
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
