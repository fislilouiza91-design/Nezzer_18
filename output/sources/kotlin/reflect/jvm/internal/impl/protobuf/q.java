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

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f59071h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f59072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.protobuf.c f59073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.protobuf.c f59074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f59076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f59077g = 0;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Stack<kotlin.reflect.jvm.internal.impl.protobuf.c> f59078a = new Stack<>();

        public final void a(kotlin.reflect.jvm.internal.impl.protobuf.c cVar) {
            if (!cVar.g()) {
                if (!(cVar instanceof q)) {
                    String strValueOf = String.valueOf(cVar.getClass());
                    throw new IllegalArgumentException(a0.b(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
                }
                q qVar = (q) cVar;
                a(qVar.f59073c);
                a(qVar.f59074d);
                return;
            }
            int size = cVar.size();
            int[] iArr = q.f59071h;
            int iBinarySearch = Arrays.binarySearch(iArr, size);
            if (iBinarySearch < 0) {
                iBinarySearch = (-(iBinarySearch + 1)) - 1;
            }
            int i12 = iArr[iBinarySearch + 1];
            Stack<kotlin.reflect.jvm.internal.impl.protobuf.c> stack = this.f59078a;
            if (stack.isEmpty() || stack.peek().size() >= i12) {
                stack.push(cVar);
                return;
            }
            int i13 = iArr[iBinarySearch];
            kotlin.reflect.jvm.internal.impl.protobuf.c cVarPop = stack.pop();
            while (!stack.isEmpty() && stack.peek().size() < i13) {
                cVarPop = new q(stack.pop(), cVarPop);
            }
            q qVar2 = new q(cVarPop, cVar);
            while (!stack.isEmpty()) {
                int[] iArr2 = q.f59071h;
                int iBinarySearch2 = Arrays.binarySearch(iArr2, qVar2.f59072b);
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Stack<q> f59079a = new Stack<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public l f59080b;

        public b(kotlin.reflect.jvm.internal.impl.protobuf.c cVar) {
            while (cVar instanceof q) {
                q qVar = (q) cVar;
                this.f59079a.push(qVar);
                cVar = qVar.f59073c;
            }
            this.f59080b = (l) cVar;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final l next() {
            l lVar;
            l lVar2 = this.f59080b;
            if (lVar2 == null) {
                throw new NoSuchElementException();
            }
            do {
                Stack<q> stack = this.f59079a;
                if (stack.isEmpty()) {
                    lVar = null;
                    break;
                }
                kotlin.reflect.jvm.internal.impl.protobuf.c cVar = stack.pop().f59074d;
                while (cVar instanceof q) {
                    q qVar = (q) cVar;
                    stack.push(qVar);
                    cVar = qVar.f59073c;
                }
                lVar = (l) cVar;
            } while (lVar.f59066b.length == 0);
            this.f59080b = lVar;
            return lVar2;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f59080b != null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public class c implements kotlin.reflect.jvm.internal.impl.protobuf.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f59081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public l.a f59082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f59083c;

        public c(q qVar) {
            b bVar = new b(qVar);
            this.f59081a = bVar;
            this.f59082b = bVar.next().new a();
            this.f59083c = qVar.f59072b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f59083c > 0;
        }

        @Override // java.util.Iterator
        public final Byte next() {
            if (!this.f59082b.hasNext()) {
                this.f59082b = this.f59081a.next().new a();
            }
            this.f59083c--;
            return Byte.valueOf(this.f59082b.a());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i12 = 1;
        int i13 = 1;
        while (i12 > 0) {
            arrayList.add(Integer.valueOf(i12));
            int i14 = i13 + i12;
            i13 = i12;
            i12 = i14;
        }
        arrayList.add(Integer.MAX_VALUE);
        f59071h = new int[arrayList.size()];
        int i15 = 0;
        while (true) {
            int[] iArr = f59071h;
            if (i15 >= iArr.length) {
                return;
            }
            iArr[i15] = ((Integer) arrayList.get(i15)).intValue();
            i15++;
        }
    }

    public q(kotlin.reflect.jvm.internal.impl.protobuf.c cVar, kotlin.reflect.jvm.internal.impl.protobuf.c cVar2) {
        this.f59073c = cVar;
        this.f59074d = cVar2;
        int size = cVar.size();
        this.f59075e = size;
        this.f59072b = cVar2.size() + size;
        this.f59076f = Math.max(cVar.e(), cVar2.e()) + 1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final void d(byte[] bArr, int i12, int i13, int i14) {
        int i15 = i12 + i14;
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.f59073c;
        int i16 = this.f59075e;
        if (i15 <= i16) {
            cVar.d(bArr, i12, i13, i14);
            return;
        }
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar2 = this.f59074d;
        if (i12 >= i16) {
            cVar2.d(bArr, i12 - i16, i13, i14);
            return;
        }
        int i17 = i16 - i12;
        cVar.d(bArr, i12, i13, i17);
        cVar2.d(bArr, 0, i13 + i17, i14 - i17);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int e() {
        return this.f59076f;
    }

    public final boolean equals(Object obj) {
        int iP;
        if (obj == this) {
            return true;
        }
        if (obj instanceof kotlin.reflect.jvm.internal.impl.protobuf.c) {
            kotlin.reflect.jvm.internal.impl.protobuf.c cVar = (kotlin.reflect.jvm.internal.impl.protobuf.c) obj;
            int size = cVar.size();
            int i12 = this.f59072b;
            if (i12 == size) {
                if (i12 == 0) {
                    return true;
                }
                if (this.f59077g == 0 || (iP = cVar.p()) == 0 || this.f59077g == iP) {
                    b bVar = new b(this);
                    l next = bVar.next();
                    b bVar2 = new b(cVar);
                    l next2 = bVar2.next();
                    int i13 = 0;
                    int i14 = 0;
                    int i15 = 0;
                    while (true) {
                        int length = next.f59066b.length - i13;
                        int length2 = next2.f59066b.length - i14;
                        int iMin = Math.min(length, length2);
                        if (!(i13 == 0 ? next.t(next2, i14, iMin) : next2.t(next, i13, iMin))) {
                            break;
                        }
                        i15 += iMin;
                        if (i15 >= i12) {
                            if (i15 == i12) {
                                return true;
                            }
                            throw new IllegalStateException();
                        }
                        if (iMin == length) {
                            next = bVar.next();
                            i13 = 0;
                        } else {
                            i13 += iMin;
                        }
                        if (iMin == length2) {
                            next2 = bVar2.next();
                            i14 = 0;
                        } else {
                            i14 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final boolean g() {
        return this.f59072b >= f59071h[this.f59076f];
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final boolean h() {
        int iO = this.f59073c.o(0, 0, this.f59075e);
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.f59074d;
        return cVar.o(iO, 0, cVar.size()) == 0;
    }

    public final int hashCode() {
        int iM = this.f59077g;
        if (iM == 0) {
            int i12 = this.f59072b;
            iM = m(i12, 0, i12);
            if (iM == 0) {
                iM = 1;
            }
            this.f59077g = iM;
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
    public final int m(int i12, int i13, int i14) {
        int i15 = i13 + i14;
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.f59073c;
        int i16 = this.f59075e;
        if (i15 <= i16) {
            return cVar.m(i12, i13, i14);
        }
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar2 = this.f59074d;
        if (i13 >= i16) {
            return cVar2.m(i12, i13 - i16, i14);
        }
        int i17 = i16 - i13;
        return cVar2.m(cVar.m(i12, i13, i17), 0, i14 - i17);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int o(int i12, int i13, int i14) {
        int i15 = i13 + i14;
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.f59073c;
        int i16 = this.f59075e;
        if (i15 <= i16) {
            return cVar.o(i12, i13, i14);
        }
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar2 = this.f59074d;
        if (i13 >= i16) {
            return cVar2.o(i12, i13 - i16, i14);
        }
        int i17 = i16 - i13;
        return cVar2.o(cVar.o(i12, i13, i17), 0, i14 - i17);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int p() {
        return this.f59077g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final String q() throws UnsupportedEncodingException {
        byte[] bArr;
        int i12 = this.f59072b;
        if (i12 == 0) {
            bArr = g.f59060a;
        } else {
            byte[] bArr2 = new byte[i12];
            d(bArr2, 0, 0, i12);
            bArr = bArr2;
        }
        return new String(bArr, "UTF-8");
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final void s(OutputStream outputStream, int i12, int i13) throws IOException {
        int i14 = i12 + i13;
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.f59073c;
        int i15 = this.f59075e;
        if (i14 <= i15) {
            cVar.s(outputStream, i12, i13);
            return;
        }
        kotlin.reflect.jvm.internal.impl.protobuf.c cVar2 = this.f59074d;
        if (i12 >= i15) {
            cVar2.s(outputStream, i12 - i15, i13);
            return;
        }
        int i16 = i15 - i12;
        cVar.s(outputStream, i12, i16);
        cVar2.s(outputStream, 0, i13 - i16);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int size() {
        return this.f59072b;
    }
}
