package androidx.paging;

import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.ListUpdateCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements ListUpdateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AdapterListUpdateCallback f3719b;

    public l(int i12, AdapterListUpdateCallback adapterListUpdateCallback) {
        this.f3718a = i12;
        this.f3719b = adapterListUpdateCallback;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onChanged(int i12, int i13, Object obj) {
        this.f3719b.onChanged(i12 + this.f3718a, i13, obj);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onInserted(int i12, int i13) {
        this.f3719b.onInserted(i12 + this.f3718a, i13);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onMoved(int i12, int i13) {
        int i14 = this.f3718a;
        this.f3719b.onMoved(i12 + i14, i13 + i14);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onRemoved(int i12, int i13) {
        this.f3719b.onRemoved(i12 + this.f3718a, i13);
    }
}
