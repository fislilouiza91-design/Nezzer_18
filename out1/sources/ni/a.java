package ni;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f14902a;

    public a(View view) {
        this.f14902a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f14902a.setVisibility(0);
    }
}
