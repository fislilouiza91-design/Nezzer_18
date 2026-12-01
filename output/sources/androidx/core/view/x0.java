package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class x0 implements Iterator<View>, lv1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2514b;

    public x0(ViewGroup viewGroup) {
        this.f2514b = viewGroup;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2513a < this.f2514b.getChildCount();
    }

    @Override // java.util.Iterator
    public final View next() {
        int i12 = this.f2513a;
        this.f2513a = i12 + 1;
        View childAt = this.f2514b.getChildAt(i12);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i12 = this.f2513a - 1;
        this.f2513a = i12;
        this.f2514b.removeViewAt(i12);
    }
}
