package androidx.viewpager2.adapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends FragmentStateAdapter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentStateAdapter.c f3629a;

    public d(FragmentStateAdapter.c cVar) {
        this.f3629a = cVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter.a, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onChanged() {
        this.f3629a.b(true);
    }
}
