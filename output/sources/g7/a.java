package g7;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f53526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f53527b;

    public a(b bVar, float f12) {
        this.f53527b = bVar;
        this.f53526a = f12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f12 = this.f53526a;
        if (f12 <= 0.0f || f12 > 100.0f) {
            return;
        }
        b bVar = this.f53527b;
        bVar.getClass();
        bVar.f53529b = f12;
        b bVar2 = this.f53527b;
        bVar2.d(bVar2.f53529b);
        l7.c.a().putLong("lasttimestamp", System.currentTimeMillis());
        l7.c.a().putFloat(FirebaseAnalytics.Param.SCORE, this.f53526a);
        l7.c.a().commit();
    }
}
