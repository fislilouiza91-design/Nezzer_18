package androidx.p003activity;

import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.aliexpresshd.home.ui.MainActivity$registerHomeTabCmd$1;
import com.aliexpress.module.qrcode.view.ScanAnimLayout;
import com.aliexpress.sky.user.ui.passkey.b;
import kotlin.jvm.internal.i;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1189b;

    public /* synthetic */ k(Object obj, int i12) {
        this.f1188a = i12;
        this.f1189b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1188a) {
            case 0:
                l this$0 = (l) this.f1189b;
                i.f(this$0, "this$0");
                synchronized (this$0.f1192c) {
                    try {
                        this$0.f1194e = false;
                        if (this$0.f1193d == 0 && !this$0.f1195f) {
                            this$0.f1191b.invoke();
                            this$0.a();
                        }
                        l lVar = l.f58020a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 1:
                MainActivity$registerHomeTabCmd$1.d((MainActivity) this.f1189b);
                return;
            case 2:
                int i12 = ScanAnimLayout.f34890e;
                ((ScanAnimLayout) this.f1189b).c();
                return;
            default:
                b.b((String) this.f1189b);
                return;
        }
    }
}
