package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements kotlin.sequences.i<IntRange> {

    @NotNull
    public final CharSequence a;
    public final int b;

    @NotNull
    public final kv1.p<CharSequence, Integer, Pair<Integer, Integer>> c;

    public static final class a implements Iterator<IntRange>, lv1.a {
        public int a = -1;
        public int b;
        public int c;
        public IntRange d;
        public int e;

        public a() {
            e.this.getClass();
            int iB = kotlin.ranges.h.b(0, 0, e.this.a.length());
            this.b = iB;
            this.c = iB;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:18:0x0079  */
        public final void c() {
            Pair<Integer, Integer> pairInvoke;
            int i = this.c;
            if (i < 0) {
                this.a = 0;
                this.d = null;
                return;
            }
            e eVar = e.this;
            int i2 = eVar.b;
            if (i2 > 0) {
                int i3 = this.e + 1;
                this.e = i3;
                if (i3 >= i2) {
                    this.d = new IntRange(this.b, w.y(eVar.a));
                    this.c = -1;
                } else if (i > eVar.a.length() && (pairInvoke = eVar.c.invoke(eVar.a, Integer.valueOf(this.c))) != null) {
                    int iIntValue = pairInvoke.component1().intValue();
                    int iIntValue2 = pairInvoke.component2().intValue();
                    this.d = kotlin.ranges.h.e(this.b, iIntValue);
                    int i4 = iIntValue + iIntValue2;
                    this.b = i4;
                    this.c = i4 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.d = new IntRange(this.b, w.y(eVar.a));
                    this.c = -1;
                }
            } else if (i > eVar.a.length()) {
                this.d = new IntRange(this.b, w.y(eVar.a));
                this.c = -1;
            } else {
                int iIntValue3 = pairInvoke.component1().intValue();
                int iIntValue4 = pairInvoke.component2().intValue();
                this.d = kotlin.ranges.h.e(this.b, iIntValue3);
                int i5 = iIntValue3 + iIntValue4;
                this.b = i5;
                this.c = i5 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.a = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.a == -1) {
                c();
            }
            return this.a == 1;
        }

        @Override // java.util.Iterator
        public final IntRange next() {
            if (this.a == -1) {
                c();
            }
            if (this.a == 0) {
                throw new NoSuchElementException();
            }
            IntRange intRange = this.d;
            kotlin.jvm.internal.i.d(intRange, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.d = null;
            this.a = -1;
            return intRange;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(@NotNull CharSequence input, int i, @NotNull kv1.p pVar) {
        kotlin.jvm.internal.i.f(input, "input");
        this.a = input;
        this.b = i;
        this.c = pVar;
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<IntRange> iterator() {
        return new a();
    }
}
