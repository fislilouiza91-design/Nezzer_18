package yk;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f74291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xk.a f74292b;

    @Override // java.lang.Runnable
    public final void run() {
        xk.a aVar = this.f74292b;
        try {
            if (aVar.f73178a == null) {
                return;
            }
            wk.b.a().getClass();
            xk.b bVarA = wk.a.a(this.f74291a, aVar);
            if (bVarA != null) {
                Integer num = bVarA.f73193d;
                String str = bVarA.f73194e;
                String str2 = bVarA.f73190a;
                bl.b.f5961m.b(null, System.currentTimeMillis(), bVarA.f73191b, num.intValue(), str, str2, bVarA.f73192c, null);
            }
        } catch (Exception unused) {
        }
    }
}
