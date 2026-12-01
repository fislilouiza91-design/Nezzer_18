package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class x0 implements Iterator<View>, lv1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1986b;

    public x0(ViewGroup viewGroup) {
        this.f1986b = viewGroup;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1985a < this.f1986b.getChildCount();
    }

    @Override // java.util.Iterator
    public final View next() {
        int i10 = this.f1985a;
        this.f1985a = i10 + 1;
        View childAt = this.f1986b.getChildAt(i10);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i10 = this.f1985a - 1;
        this.f1985a = i10;
        this.f1986b.removeViewAt(i10);
    }
}
