package xw1;

import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.h;
import kotlin.collections.o;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSmartSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartSet.kt\norg/jetbrains/kotlin/utils/SmartSet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
public final class g<T> extends h<T> {
    public static final /* synthetic */ int c = 0;

    @Nullable
    public Object a;
    public int b;

    public static final class a<T> implements Iterator<T>, lv1.a {

        @NotNull
        public final kotlin.jvm.internal.a a;

        public a(@NotNull T[] array) {
            i.f(array, "array");
            this.a = kotlin.jvm.internal.b.a(array);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            return (T) this.a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public static final class b<T> implements Iterator<T>, lv1.a {
        public final T a;
        public boolean b = true;

        public b(T t) {
            this.a = t;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.b;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.b) {
                throw new NoSuchElementException();
            }
            this.b = false;
            return this.a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0084, code lost:
    
        if (kotlin.jvm.internal.p.d(r1).add(r5) == false) goto L23;
     */
    @Override // kotlin.collections.h, java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean add(T r5) {
        /*
            r4 = this;
            r0 = 0
            int r1 = r4.size()
            r2 = 1
            if (r1 != 0) goto Lc
            r4.a = r5
            goto L87
        Lc:
            int r1 = r4.size()
            if (r1 != r2) goto L27
            java.lang.Object r1 = r4.a
            boolean r1 = kotlin.jvm.internal.i.a(r1, r5)
            if (r1 == 0) goto L1b
            goto L86
        L1b:
            java.lang.Object r1 = r4.a
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r0] = r1
            r3[r2] = r5
            r4.a = r3
            goto L87
        L27:
            int r1 = r4.size()
            r3 = 5
            if (r1 >= r3) goto L75
            java.lang.Object r1 = r4.a
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>"
            kotlin.jvm.internal.i.d(r1, r3)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            boolean r3 = kotlin.collections.o.k(r5, r1)
            if (r3 == 0) goto L3e
            goto L86
        L3e:
            int r0 = r4.size()
            r3 = 4
            if (r0 != r3) goto L60
            int r0 = r1.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r1 = "elements"
            kotlin.jvm.internal.i.f(r0, r1)
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            int r3 = r0.length
            int r3 = kotlin.collections.h0.a(r3)
            r1.<init>(r3)
            kotlin.collections.o.y(r0, r1)
            r1.add(r5)
            goto L72
        L60:
            int r0 = r4.size()
            int r0 = r0 + r2
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.i.e(r1, r0)
            int r0 = r1.length
            int r0 = r0 - r2
            r1[r0] = r5
        L72:
            r4.a = r1
            goto L87
        L75:
            java.lang.Object r1 = r4.a
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>"
            kotlin.jvm.internal.i.d(r1, r3)
            java.util.Set r1 = kotlin.jvm.internal.p.d(r1)
            boolean r5 = r1.add(r5)
            if (r5 != 0) goto L87
        L86:
            return r0
        L87:
            int r5 = r4.size()
            int r5 = r5 + r2
            r4.b = r5
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xw1.g.add(java.lang.Object):boolean");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a = null;
        this.b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return i.a(this.a, obj);
        }
        if (size() < 5) {
            Object obj2 = this.a;
            i.d(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return o.k(obj, (Object[]) obj2);
        }
        Object obj3 = this.a;
        i.d(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // kotlin.collections.h
    public final int getSize() {
        return this.b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public final Iterator<T> iterator() {
        if (size() == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (size() == 1) {
            return new b(this.a);
        }
        if (size() < 5) {
            Object obj = this.a;
            i.d(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new a((Object[]) obj);
        }
        Object obj2 = this.a;
        i.d(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return p.d(obj2).iterator();
    }
}
