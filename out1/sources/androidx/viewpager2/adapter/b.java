package androidx.viewpager2.adapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentStateAdapter f3627a;

    public b(FragmentStateAdapter fragmentStateAdapter) {
        this.f3627a = fragmentStateAdapter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentStateAdapter fragmentStateAdapter = this.f3627a;
        fragmentStateAdapter.f3609h = false;
        fragmentStateAdapter.t();
    }
}
