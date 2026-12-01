package com.aidc.immortal;

import com.aliexpress.module.launcher.BaseInitApplication;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.zact;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6280b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f6279a = i10;
        this.f6280b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f6280b;
        switch (this.f6279a) {
            case 0:
                String strA = k.a();
                KLog.c("k", android.taobao.windvane.jsbridge.api.d.b(strA, " start"), new Object[0]);
                BaseInitApplication baseInitApplication = (BaseInitApplication) obj;
                if (strA.endsWith(":channel")) {
                    baseInitApplication.getContentResolver().getType(b.f6255e);
                    baseInitApplication.getContentResolver().getType(b.f6256f);
                    h.a(b.f6251a, new String[]{a.a("Y2hhbm5lbF9zZXJ2aWNlX3Rvb2w="), a.a("Y2hhbm5lbF9zZXJ2aWNlX3N1cHBvcnQ="), a.a("Y2hhbm5lbF9uYXRpdmVfdG9vbA=="), a.a("Y2hhbm5lbF9uYXRpdmVfc3VwcG9ydA==")});
                    i.c(new g(b.f6254d, "channel", new String[]{a.a("dG9vbF9uYXRpdmVfY2hhbm5lbA=="), a.a("c3VwcG9ydF9uYXRpdmVfY2hhbm5lbA==")}));
                    i.c(new f(new String[]{a.a("dG9vbF9zZXJ2aWNlX2NoYW5uZWw="), a.a("c3VwcG9ydF9zZXJ2aWNlX2NoYW5uZWw=")}));
                }
                if (strA.endsWith(":tool")) {
                    baseInitApplication.getContentResolver().getType(b.f6255e);
                    k.c(baseInitApplication, DaemonService.class.getName());
                    h.a(b.f6251a, new String[]{a.a("dG9vbF9zZXJ2aWNlX2NoYW5uZWw="), a.a("dG9vbF9zZXJ2aWNlX3N1cHBvcnQ="), a.a("dG9vbF9uYXRpdmVfY2hhbm5lbA=="), a.a("dG9vbF9uYXRpdmVfc3VwcG9ydA==")});
                    i.c(new g(b.f6256f, "tool", new String[]{a.a("Y2hhbm5lbF9uYXRpdmVfdG9vbA=="), a.a("c3VwcG9ydF9uYXRpdmVfdG9vbA==")}));
                    i.c(new f(new String[]{a.a("Y2hhbm5lbF9zZXJ2aWNlX3Rvb2w="), a.a("c3VwcG9ydF9zZXJ2aWNlX3Rvb2w=")}));
                }
                if (strA.endsWith(":support")) {
                    k.c(baseInitApplication, DaemonService.class.getName());
                    baseInitApplication.getContentResolver().getType(b.f6256f);
                    h.a(b.f6251a, new String[]{a.a("c3VwcG9ydF9zZXJ2aWNlX2NoYW5uZWw="), a.a("c3VwcG9ydF9zZXJ2aWNlX3Rvb2w="), a.a("c3VwcG9ydF9uYXRpdmVfY2hhbm5lbA=="), a.a("c3VwcG9ydF9uYXRpdmVfdG9vbA==")});
                    i.c(new g(b.f6255e, "support", new String[]{a.a("Y2hhbm5lbF9uYXRpdmVfc3VwcG9ydA=="), a.a("dG9vbF9uYXRpdmVfc3VwcG9ydA==")}));
                    i.c(new f(new String[]{a.a("Y2hhbm5lbF9zZXJ2aWNlX3N1cHBvcnQ="), a.a("dG9vbF9zZXJ2aWNlX3N1cHBvcnQ=")}));
                }
                break;
            default:
                zact.zac((zact) obj).b(new ConnectionResult(4));
                break;
        }
    }
}
