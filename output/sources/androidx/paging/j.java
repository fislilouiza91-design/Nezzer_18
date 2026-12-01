package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.q;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j<T> extends AbstractList<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ArrayList f3703i = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<List<T>> f3705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3711h;

    public interface a {
        void a(int i12, int i13);
    }

    public j() {
        this.f3704a = 0;
        this.f3705b = new ArrayList<>();
        this.f3706c = 0;
        this.f3707d = 0;
        this.f3708e = 0;
        this.f3709f = 1;
        this.f3710g = 0;
        this.f3711h = 0;
    }

    public final void a(int i12, int i13) {
        int i14;
        int i15 = this.f3704a / this.f3709f;
        ArrayList<List<T>> arrayList = this.f3705b;
        if (i12 < i15) {
            int i16 = 0;
            while (true) {
                i14 = i15 - i12;
                if (i16 >= i14) {
                    break;
                }
                arrayList.add(0, null);
                i16++;
            }
            int i17 = i14 * this.f3709f;
            this.f3708e += i17;
            this.f3704a -= i17;
        } else {
            i12 = i15;
        }
        if (i13 >= arrayList.size() + i12) {
            int iMin = Math.min(this.f3706c, ((i13 + 1) - (arrayList.size() + i12)) * this.f3709f);
            for (int size = arrayList.size(); size <= i13 - i12; size++) {
                arrayList.add(arrayList.size(), null);
            }
            this.f3708e += iMin;
            this.f3706c -= iMin;
        }
    }

    public final int b() {
        int i12 = this.f3704a;
        ArrayList<List<T>> arrayList = this.f3705b;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            List<T> list = arrayList.get(i13);
            if (list != null && list != f3703i) {
                break;
            }
            i12 += this.f3709f;
        }
        return i12;
    }

    public final int c() {
        int i12 = this.f3706c;
        ArrayList<List<T>> arrayList = this.f3705b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            List<T> list = arrayList.get(size);
            if (list != null && list != f3703i) {
                break;
            }
            i12 += this.f3709f;
        }
        return i12;
    }

    public final boolean d(int i12) {
        List<T> list;
        int i13 = this.f3704a / 20;
        if (i12 < i13) {
            return false;
        }
        ArrayList<List<T>> arrayList = this.f3705b;
        return (i12 >= arrayList.size() + i13 || (list = arrayList.get(i12 - i13)) == null || list == f3703i) ? false : true;
    }

    public final void e(int i12, int i13, List list) {
        this.f3704a = 0;
        ArrayList<List<T>> arrayList = this.f3705b;
        arrayList.clear();
        arrayList.add(list);
        this.f3706c = i12;
        this.f3707d = i13;
        this.f3708e = list.size();
        this.f3709f = list.size();
        this.f3710g = 0;
        this.f3711h = 0;
    }

    public final void g(int i12, @NonNull List<T> list, @Nullable a aVar) {
        int size = list.size();
        int i13 = this.f3709f;
        ArrayList<List<T>> arrayList = this.f3705b;
        if (size != i13) {
            int size2 = size();
            int i14 = this.f3709f;
            boolean z12 = false;
            boolean z13 = i12 == size2 - (size2 % i14) && size < i14;
            if (this.f3706c == 0 && arrayList.size() == 1 && size > this.f3709f) {
                z12 = true;
            }
            if (!z12 && !z13) {
                throw new IllegalArgumentException("page introduces incorrect tiling");
            }
            if (z12) {
                this.f3709f = size;
            }
        }
        int i15 = i12 / this.f3709f;
        a(i15, i15);
        int i16 = i15 - (this.f3704a / this.f3709f);
        List<T> list2 = arrayList.get(i16);
        if (list2 != null && list2 != f3703i) {
            throw new IllegalArgumentException(androidx.core.os.l.c(i12, "Invalid position ", ": data already loaded"));
        }
        arrayList.set(i16, list);
        if (aVar != null) {
            aVar.a(i12, list.size());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i12) {
        int i13;
        if (i12 < 0 || i12 >= size()) {
            StringBuilder sbA = q.a(i12, "Index: ", ", Size: ");
            sbA.append(size());
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        int i14 = i12 - this.f3704a;
        if (i14 >= 0 && i14 < this.f3708e) {
            int i15 = this.f3709f;
            ArrayList<List<T>> arrayList = this.f3705b;
            if (i15 > 0) {
                i13 = i14 / i15;
                i14 %= i15;
            } else {
                int size = arrayList.size();
                i13 = 0;
                while (i13 < size) {
                    int size2 = arrayList.get(i13).size();
                    if (size2 > i14) {
                        break;
                    }
                    i14 -= size2;
                    i13++;
                }
            }
            List<T> list = arrayList.get(i13);
            if (list != null && list.size() != 0) {
                return list.get(i14);
            }
        }
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3704a + this.f3708e + this.f3706c;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("leading " + this.f3704a + ", storage " + this.f3708e + ", trailing " + this.f3706c);
        int i12 = 0;
        while (true) {
            ArrayList<List<T>> arrayList = this.f3705b;
            if (i12 >= arrayList.size()) {
                return sb2.toString();
            }
            sb2.append(" ");
            sb2.append(arrayList.get(i12));
            i12++;
        }
    }

    public j(j<T> jVar) {
        this.f3704a = jVar.f3704a;
        this.f3705b = new ArrayList<>(jVar.f3705b);
        this.f3706c = jVar.f3706c;
        this.f3707d = jVar.f3707d;
        this.f3708e = jVar.f3708e;
        this.f3709f = jVar.f3709f;
        this.f3710g = jVar.f3710g;
        this.f3711h = jVar.f3711h;
    }
}
