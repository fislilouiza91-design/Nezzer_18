package yk;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f17357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xk.a f17358b;

    @Override // java.lang.Runnable
    public final void run() {
        xk.a aVar = this.f17358b;
        try {
            if (aVar.f16930a == null) {
                return;
            }
            wk.b.a().getClass();
            xk.b bVarA = wk.a.a(this.f17357a, aVar);
            if (bVarA != null) {
                Integer num = bVarA.f16945d;
                String str = bVarA.f16946e;
                String str2 = bVarA.f16942a;
                bl.b.f4557m.b(null, System.currentTimeMillis(), bVarA.f16943b, num.intValue(), str, str2, bVarA.f16944c, null);
            }
        } catch (Exception unused) {
        }
    }
}
