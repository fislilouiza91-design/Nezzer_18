package t1;

import android.graphics.Typeface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1.e.a f15934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Typeface f15935b;

    public a(o1.e.a aVar, Typeface typeface) {
        this.f15934a = aVar;
        this.f15935b = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.core.content.res.a.e eVar = this.f15934a.f14924a;
        if (eVar != null) {
            eVar.lambda$callbackSuccessAsync$0(this.f15935b);
        }
    }
}
