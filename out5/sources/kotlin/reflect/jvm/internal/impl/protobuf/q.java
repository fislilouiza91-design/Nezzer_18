package kotlin.reflect.jvm.internal.impl.protobuf;

import aq0.a0;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;
import kotlin.reflect.jvm.internal.impl.protobuf.l.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q extends kotlin.reflect.jvm.internal.impl.protobuf.c {
    public static final int[] h;
    public final int b;
    public final kotlin.reflect.jvm.internal.impl.protobuf.c c;
    public final kotlin.reflect.jvm.internal.impl.protobuf.c d;
    public final int e;
    public final int f;
    public int g = 0;

    public static class a {
        public final Stack<kotlin.reflect.jvm.internal.impl.protobuf.c> a = new Stack<>();

        public final void a(kotlin.reflect.jvm.internal.impl.protobuf.c cVar) {
            if (!cVar.g()) {
                if (!(cVar instanceof q)) {
                    String strValueOf = String.valueOf(cVar.getClass());
                    throw new IllegalArgumentException(a0.b(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
                }
                q qVar = (q) cVar;
                a(qVar.c);
                a(qVar.d);
                return;
            }
            int size = cVar.size();
            int[] iArr = q.h;
            int iBinarySearch = Arrays.binarySearch(iArr, size);
            if (iBinarySearch < 0) {
                iBinarySearch = (-(iBinarySearch + 1)) - 1;
            }
            int i = iArr[iBinarySearch + 1];
            Stack<kotlin.reflect.jvm.internal.impl.protobuf.c> stack = this.a;
            if (stack.isEmpty() || stack.peek().size() >= i) {
                stack.push(cVar);
                return;
            }
            int i2 = iArr[iBinarySearch];
            kotlin.reflect.jvm.internal.impl.protobuf.c cVarPop = stack.pop();
            while (!stack.isEmpty() && stack.peek().size() < i2) {
                cVarPop = new q(stack.pop(), cVarPop);
            }
            q qVar2 = new q(cVarPop, cVar);
            while (!stack.isEmpty()) {
                int[] iArr2 = q.h;
                int iBinarySearch2 = Arrays.binarySearch(iArr2, qVar2.b);
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
                }
                if (stack.peek().size() >= iArr2[iBinarySearch2 + 1]) {
                    break;
                } else {
                    qVar2 = new q(stack.pop(), qVar2);
                }
            }
            stack.push(qVar2);
        }
    }

    public static class b implements Iterator<l> {
        public final Stack<q> a = new Stack<>();
        public l b;

        public b(kotlin.reflect.jvm.internal.impl.protobuf.c cVar) {
            while (cVar instanceof q) {
                q qVar = (q) cVar;
                this.a.push(qVar);
                cVar = qVar.c;
            }
            this.b = (l) cVar;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final l next() {
            l lVar;
            l lVar2 = this.b;
            if (lVar2 == null) {
                throw new NoSuchElementException();
            }
            do {
                Stack<q> stack = this.a;
                if (stack.isEmpty()) {
                    lVar = null;
                    break;
                }
                kotlin.reflect.jvm.internal.impl.protobuf.c cVar = stack.pop().d;
                while (cVar instanceof q) {
                    q qVar = (q) cVar;
                    stack.push(qVar);
                    cVar = qVar.c;
                }
                lVar = (l) cVar;
            } while (lVar.b.length == 0);
            this.b = lVar;
            return lVar2;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.b != null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public class c implements kotlin.reflect.jvm.internal.impl.protobuf.c.a {
        public final b a;
        public l.a b;
        public int c;

        public c(q qVar) {
            b bVar = new b(qVar);
            this.a = bVar;
            this.b = bVar.next().new a();
            this.c = qVar.b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.c > 0;
        }

        @Override // java.util.Iterator
        public final Byte next() {
            if (!this.b.hasNext()) {
                this.b = this.a.next().new a();
            }
            this.c--;
            return Byte.valueOf(this.b.a());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int i2 = 1;
        while (i > 0) {
            arrayList.add(Integer.valueOf(i));
            int i3 = i2 + i;
            i2 = i;
            i = i3;
        }
        arrayList.add(Integer.MAX_VALUE);
        h = new int[arrayList.size()];
        int i4 = 0;
        while (true) {
            int[] iArr = h;
            if (i4 >= iArr.length) {
                return;
            }
            iArr[i4] = ((Integer) arrayList.get(i4)).intValue();
            i4++;
        }
    }

    public q(kotlin.reflect.jvm.internal.impl.protobuf.c cVar, kotlin.reflect.jvm.internal.impl.protobuf.c cVar2) {
        this.c = cVar;
        this.d = cVar2;
        int size = cVar.size();
        this.e = size;
        this.b = cVar2.size() + size;
        this.f = Math.max(cVar.e(), cVar2.e()) + 1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final void d(byte[] bArr, int i, int i2, int i3) {
        int i4 = i + i3;
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.c;
        int i5 = this.e;
        if (i4 <= i5) {
            cVar.d(bArr, i, i2, i3);
            return;
        }
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar2 = this.d;
        if (i >= i5) {
            cVar2.d(bArr, i - i5, i2, i3);
            return;
        }
        int i6 = i5 - i;
        cVar.d(bArr, i, i2, i6);
        cVar2.d(bArr, 0, i2 + i6, i3 - i6);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        int iP;
        if (obj == this) {
            return true;
        }
        if (obj instanceof kotlin.reflect.jvm.internal.impl.protobuf.c) {
            kotlin.reflect.jvm.internal.impl.protobuf.c cVar = (kotlin.reflect.jvm.internal.impl.protobuf.c) obj;
            int size = cVar.size();
            int i = this.b;
            if (i == size) {
                if (i == 0) {
                    return true;
                }
                if (this.g == 0 || (iP = cVar.p()) == 0 || this.g == iP) {
                    b bVar = new b(this);
                    l next = bVar.next();
                    b bVar2 = new b(cVar);
                    l next2 = bVar2.next();
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        int length = next.b.length - i2;
                        int length2 = next2.b.length - i3;
                        int iMin = Math.min(length, length2);
                        if (!(i2 == 0 ? next.t(next2, i3, iMin) : next2.t(next, i2, iMin))) {
                            break;
                        }
                        i4 += iMin;
                        if (i4 >= i) {
                            if (i4 == i) {
                                return true;
                            }
                            throw new IllegalStateException();
                        }
                        if (iMin == length) {
                            next = bVar.next();
                            i2 = 0;
                        } else {
                            i2 += iMin;
                        }
                        if (iMin == length2) {
                            next2 = bVar2.next();
                            i3 = 0;
                        } else {
                            i3 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final boolean g() {
        return this.b >= h[this.f];
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final boolean h() {
        int iO = this.c.o(0, 0, this.e);
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.d;
        return cVar.o(iO, 0, cVar.size()) == 0;
    }

    public final int hashCode() {
        int iM = this.g;
        if (iM == 0) {
            int i = this.b;
            iM = m(i, 0, i);
            if (iM == 0) {
                iM = 1;
            }
            this.g = iM;
        }
        return iM;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c, java.lang.Iterable
    public final Iterator<Byte> iterator() {
        return new c(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    /* JADX INFO: renamed from: j */
    public final kotlin.reflect.jvm.internal.impl.protobuf.c.a iterator() {
        return new c(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int m(int i, int i2, int i3) {
        int i4 = i2 + i3;
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.c;
        int i5 = this.e;
        if (i4 <= i5) {
            return cVar.m(i, i2, i3);
        }
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar2 = this.d;
        if (i2 >= i5) {
            return cVar2.m(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return cVar2.m(cVar.m(i, i2, i6), 0, i3 - i6);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int o(int i, int i2, int i3) {
        int i4 = i2 + i3;
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.c;
        int i5 = this.e;
        if (i4 <= i5) {
            return cVar.o(i, i2, i3);
        }
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar2 = this.d;
        if (i2 >= i5) {
            return cVar2.o(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return cVar2.o(cVar.o(i, i2, i6), 0, i3 - i6);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int p() {
        return this.g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final String q() throws UnsupportedEncodingException {
        byte[] bArr;
        int i = this.b;
        if (i == 0) {
            bArr = g.a;
        } else {
            byte[] bArr2 = new byte[i];
            d(bArr2, 0, 0, i);
            bArr = bArr2;
        }
        return new String(bArr, "UTF-8");
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final void s(OutputStream outputStream, int i, int i2) throws IOException {
        int i3 = i + i2;
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.c;
        int i4 = this.e;
        if (i3 <= i4) {
            cVar.s(outputStream, i, i2);
            return;
        }
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar2 = this.d;
        if (i >= i4) {
            cVar2.s(outputStream, i - i4, i2);
            return;
        }
        int i5 = i4 - i;
        cVar.s(outputStream, i, i5);
        cVar2.s(outputStream, 0, i2 - i5);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int size() {
        return this.b;
    }
}
