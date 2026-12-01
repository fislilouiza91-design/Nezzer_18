package androidx.paging;

import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.ListUpdateCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements ListUpdateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AdapterListUpdateCallback f3191b;

    public l(int i10, AdapterListUpdateCallback adapterListUpdateCallback) {
        this.f3190a = i10;
        this.f3191b = adapterListUpdateCallback;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onChanged(int i10, int i11, Object obj) {
        this.f3191b.onChanged(i10 + this.f3190a, i11, obj);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onInserted(int i10, int i11) {
        this.f3191b.onInserted(i10 + this.f3190a, i11);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onMoved(int i10, int i11) {
        int i12 = this.f3190a;
        this.f3191b.onMoved(i10 + i12, i11 + i12);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onRemoved(int i10, int i11) {
        this.f3191b.onRemoved(i10 + this.f3190a, i11);
    }
}
