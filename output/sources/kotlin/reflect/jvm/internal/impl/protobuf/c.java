package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c implements Iterable<Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f59034a = new l(new byte[0]);

    public interface a extends Iterator<Byte> {
    }

    public static c a(Iterator<c> it, int i12) {
        if (i12 == 1) {
            return it.next();
        }
        int i13 = i12 >>> 1;
        return a(it, i13).b(a(it, i12 - i13));
    }

    public static b l() {
        return new b();
    }

    public final c b(c cVar) {
        int size = size();
        int size2 = cVar.size();
        if (((long) size) + ((long) size2) >= 2147483647L) {
            StringBuilder sb2 = new StringBuilder(53);
            sb2.append("ByteString would be too long: ");
            sb2.append(size);
            sb2.append("+");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int[] iArr = q.f59071h;
        q qVar = this instanceof q ? (q) this : null;
        if (cVar.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return cVar;
        }
        int size3 = cVar.size() + size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = cVar.size();
            byte[] bArr = new byte[size4 + size5];
            c(bArr, 0, 0, size4);
            cVar.c(bArr, 0, size4, size5);
            return new l(bArr);
        }
        if (qVar != null) {
            c cVar2 = qVar.f59074d;
            if (cVar.size() + cVar2.size() < 128) {
                int size6 = cVar2.size();
                int size7 = cVar.size();
                byte[] bArr2 = new byte[size6 + size7];
                cVar2.c(bArr2, 0, 0, size6);
                cVar.c(bArr2, 0, size6, size7);
                return new q(qVar.f59073c, new l(bArr2));
            }
        }
        if (qVar != null) {
            c cVar3 = qVar.f59073c;
            int iE = cVar3.e();
            c cVar4 = qVar.f59074d;
            if (iE > cVar4.e()) {
                if (qVar.f59076f > cVar.e()) {
                    return new q(cVar3, new q(cVar4, cVar));
                }
            }
        }
        if (size3 >= q.f59071h[Math.max(e(), cVar.e()) + 1]) {
            return new q(this, cVar);
        }
        q.a aVar = new q.a();
        aVar.a(this);
        aVar.a(cVar);
        Stack<c> stack = aVar.f59078a;
        c cVarPop = stack.pop();
        while (!stack.isEmpty()) {
            cVarPop = new q(stack.pop(), cVarPop);
        }
        return cVarPop;
    }

    public final void c(byte[] bArr, int i12, int i13, int i14) {
        if (i12 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i12);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i13 < 0) {
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Target offset < 0: ");
            sb3.append(i13);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        if (i14 < 0) {
            StringBuilder sb4 = new StringBuilder(23);
            sb4.append("Length < 0: ");
            sb4.append(i14);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i15 = i12 + i14;
        if (i15 > size()) {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Source end offset < 0: ");
            sb5.append(i15);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
        int i16 = i13 + i14;
        if (i16 <= bArr.length) {
            if (i14 > 0) {
                d(bArr, i12, i13, i14);
            }
        } else {
            StringBuilder sb6 = new StringBuilder(34);
            sb6.append("Target end offset < 0: ");
            sb6.append(i16);
            throw new IndexOutOfBoundsException(sb6.toString());
        }
    }

    public abstract void d(byte[] bArr, int i12, int i13, int i14);

    public abstract int e();

    public abstract boolean g();

    public abstract boolean h();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public abstract a iterator();

    public abstract int m(int i12, int i13, int i14);

    public abstract int o(int i12, int i13, int i14);

    public abstract int p();

    public abstract String q() throws UnsupportedEncodingException;

    public final String r() {
        try {
            return q();
        } catch (UnsupportedEncodingException e12) {
            throw new RuntimeException("UTF-8 not supported?", e12);
        }
    }

    public abstract void s(OutputStream outputStream, int i12, int i13) throws IOException;

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final byte[] f59035f = new byte[0];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f59038c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f59040e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f59036a = 128;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<c> f59037b = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f59039d = new byte[128];

        public final void f(int i12) {
            this.f59037b.add(new l(this.f59039d));
            int length = this.f59038c + this.f59039d.length;
            this.f59038c = length;
            this.f59039d = new byte[Math.max(this.f59036a, Math.max(i12, length >>> 1))];
            this.f59040e = 0;
        }

        public final void h() {
            int i12 = this.f59040e;
            byte[] bArr = this.f59039d;
            int length = bArr.length;
            ArrayList<c> arrayList = this.f59037b;
            if (i12 >= length) {
                arrayList.add(new l(this.f59039d));
                this.f59039d = f59035f;
            } else if (i12 > 0) {
                byte[] bArr2 = new byte[i12];
                System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i12));
                arrayList.add(new l(bArr2));
            }
            this.f59038c += this.f59040e;
            this.f59040e = 0;
        }

        public final synchronized c i() {
            ArrayList<c> arrayList;
            h();
            arrayList = this.f59037b;
            if (!(arrayList != null)) {
                ArrayList<c> arrayList2 = new ArrayList<>();
                Iterator<c> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next());
                }
                arrayList = arrayList2;
            }
            return arrayList.isEmpty() ? c.f59034a : c.a(arrayList.iterator(), arrayList.size());
        }

        public final String toString() {
            int i12;
            String hexString = Integer.toHexString(System.identityHashCode(this));
            synchronized (this) {
                i12 = this.f59038c + this.f59040e;
            }
            return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i12));
        }

        @Override // java.io.OutputStream
        public final synchronized void write(int i12) {
            try {
                if (this.f59040e == this.f59039d.length) {
                    f(1);
                }
                byte[] bArr = this.f59039d;
                int i13 = this.f59040e;
                this.f59040e = i13 + 1;
                bArr[i13] = (byte) i12;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // java.io.OutputStream
        public final synchronized void write(byte[] bArr, int i12, int i13) {
            try {
                byte[] bArr2 = this.f59039d;
                int length = bArr2.length;
                int i14 = this.f59040e;
                if (i13 <= length - i14) {
                    System.arraycopy(bArr, i12, bArr2, i14, i13);
                    this.f59040e += i13;
                } else {
                    int length2 = bArr2.length - i14;
                    System.arraycopy(bArr, i12, bArr2, i14, length2);
                    int i15 = i13 - length2;
                    f(i15);
                    System.arraycopy(bArr, i12 + length2, this.f59039d, 0, i15);
                    this.f59040e = i15;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
