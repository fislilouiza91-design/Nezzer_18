package d;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f12686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12688c;

    public b(Context context, String str, String str2) {
        this.f12686a = context;
        this.f12687b = str;
        this.f12688c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i10 = 3000; i10 > 0; i10 -= 50) {
            try {
                Thread.sleep(50L);
            } catch (Throwable th2) {
                o.b.e("SEC_SDK-apdid", th2);
                return;
            }
        }
        d.l(this.f12686a, this.f12687b, this.f12688c);
    }
}
