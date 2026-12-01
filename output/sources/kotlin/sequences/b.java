package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/DropSequence\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,698:1\n1#2:699\n*E\n"})
public final class b<T> implements i<T>, c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i<T> f59715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f59716b;

    public static final class a implements Iterator<T>, lv1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f59717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f59718b;

        public a(b<T> bVar) {
            this.f59717a = bVar.f59715a.iterator();
            this.f59718b = bVar.f59716b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Iterator<T> it;
            while (true) {
                int i12 = this.f59718b;
                it = this.f59717a;
                if (i12 <= 0 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.f59718b--;
            }
            return it.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            Iterator<T> it;
            while (true) {
                int i12 = this.f59718b;
                it = this.f59717a;
                if (i12 <= 0 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.f59718b--;
            }
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull i<? extends T> iVar, int i12) {
        this.f59715a = iVar;
        this.f59716b = i12;
        if (i12 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i12 + '.').toString());
    }

    @Override // kotlin.sequences.c
    @NotNull
    public final i<T> a(int i12) {
        int i13 = this.f59716b + i12;
        return i13 < 0 ? new b(this, i12) : new b(this.f59715a, i13);
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
