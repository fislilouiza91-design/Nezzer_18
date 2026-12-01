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
    public static final ArrayList f3175i = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<List<T>> f3177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3183h;

    public interface a {
        void a(int i10, int i11);
    }

    public j() {
        this.f3176a = 0;
        this.f3177b = new ArrayList<>();
        this.f3178c = 0;
        this.f3179d = 0;
        this.f3180e = 0;
        this.f3181f = 1;
        this.f3182g = 0;
        this.f3183h = 0;
    }

    public final void a(int i10, int i11) {
        int i12;
        int i13 = this.f3176a / this.f3181f;
        ArrayList<List<T>> arrayList = this.f3177b;
        if (i10 < i13) {
            int i14 = 0;
            while (true) {
                i12 = i13 - i10;
                if (i14 >= i12) {
                    break;
                }
                arrayList.add(0, null);
                i14++;
            }
            int i15 = i12 * this.f3181f;
            this.f3180e += i15;
            this.f3176a -= i15;
        } else {
            i10 = i13;
        }
        if (i11 >= arrayList.size() + i10) {
            int iMin = Math.min(this.f3178c, ((i11 + 1) - (arrayList.size() + i10)) * this.f3181f);
            for (int size = arrayList.size(); size <= i11 - i10; size++) {
                arrayList.add(arrayList.size(), null);
            }
            this.f3180e += iMin;
            this.f3178c -= iMin;
        }
    }

    public final int b() {
        int i10 = this.f3176a;
        ArrayList<List<T>> arrayList = this.f3177b;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            List<T> list = arrayList.get(i11);
            if (list != null && list != f3175i) {
                break;
            }
            i10 += this.f3181f;
        }
        return i10;
    }

    public final int c() {
        int i10 = this.f3178c;
        ArrayList<List<T>> arrayList = this.f3177b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            List<T> list = arrayList.get(size);
            if (list != null && list != f3175i) {
                break;
            }
            i10 += this.f3181f;
        }
        return i10;
    }

    public final boolean d(int i10) {
        List<T> list;
        int i11 = this.f3176a / 20;
        if (i10 < i11) {
            return false;
        }
        ArrayList<List<T>> arrayList = this.f3177b;
        return (i10 >= arrayList.size() + i11 || (list = arrayList.get(i10 - i11)) == null || list == f3175i) ? false : true;
    }

    public final void e(int i10, int i11, List list) {
        this.f3176a = 0;
        ArrayList<List<T>> arrayList = this.f3177b;
        arrayList.clear();
        arrayList.add(list);
        this.f3178c = i10;
        this.f3179d = i11;
        this.f3180e = list.size();
        this.f3181f = list.size();
        this.f3182g = 0;
        this.f3183h = 0;
    }

    public final void g(int i10, @NonNull List<T> list, @Nullable a aVar) {
        int size = list.size();
        int i11 = this.f3181f;
        ArrayList<List<T>> arrayList = this.f3177b;
        if (size != i11) {
            int size2 = size();
            int i12 = this.f3181f;
            boolean z10 = false;
            boolean z11 = i10 == size2 - (size2 % i12) && size < i12;
            if (this.f3178c == 0 && arrayList.size() == 1 && size > this.f3181f) {
                z10 = true;
            }
            if (!z10 && !z11) {
                throw new IllegalArgumentException("page introduces incorrect tiling");
            }
            if (z10) {
                this.f3181f = size;
            }
        }
        int i13 = i10 / this.f3181f;
        a(i13, i13);
        int i14 = i13 - (this.f3176a / this.f3181f);
        List<T> list2 = arrayList.get(i14);
        if (list2 != null && list2 != f3175i) {
            throw new IllegalArgumentException(androidx.core.os.l.c(i10, "Invalid position ", ": data already loaded"));
        }
        arrayList.set(i14, list);
        if (aVar != null) {
            aVar.a(i10, list.size());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i10) {
        int i11;
        if (i10 < 0 || i10 >= size()) {
            StringBuilder sbA = q.a(i10, "Index: ", ", Size: ");
            sbA.append(size());
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        int i12 = i10 - this.f3176a;
        if (i12 >= 0 && i12 < this.f3180e) {
            int i13 = this.f3181f;
            ArrayList<List<T>> arrayList = this.f3177b;
            if (i13 > 0) {
                i11 = i12 / i13;
                i12 %= i13;
            } else {
                int size = arrayList.size();
                i11 = 0;
                while (i11 < size) {
                    int size2 = arrayList.get(i11).size();
                    if (size2 > i12) {
                        break;
                    }
                    i12 -= size2;
                    i11++;
                }
            }
            List<T> list = arrayList.get(i11);
            if (list != null && list.size() != 0) {
                return list.get(i12);
            }
        }
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3176a + this.f3180e + this.f3178c;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("leading " + this.f3176a + ", storage " + this.f3180e + ", trailing " + this.f3178c);
        int i10 = 0;
        while (true) {
            ArrayList<List<T>> arrayList = this.f3177b;
            if (i10 >= arrayList.size()) {
                return sb2.toString();
            }
            sb2.append(" ");
            sb2.append(arrayList.get(i10));
            i10++;
        }
    }

    public j(j<T> jVar) {
        this.f3176a = jVar.f3176a;
        this.f3177b = new ArrayList<>(jVar.f3177b);
        this.f3178c = jVar.f3178c;
        this.f3179d = jVar.f3179d;
        this.f3180e = jVar.f3180e;
        this.f3181f = jVar.f3181f;
        this.f3182g = jVar.f3182g;
        this.f3183h = jVar.f3183h;
    }
}
