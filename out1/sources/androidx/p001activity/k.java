package androidx.p001activity;

import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.aliexpresshd.home.ui.MainActivity$registerHomeTabCmd$1;
import com.aliexpress.module.qrcode.view.ScanAnimLayout;
import com.aliexpress.sky.user.ui.passkey.b;
import kotlin.jvm.internal.i;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f661b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f660a = i10;
        this.f661b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f660a) {
            case 0:
                l lVar = (l) this.f661b;
                i.f(lVar, "this$0");
                synchronized (lVar.f664c) {
                    try {
                        lVar.f666e = false;
                        if (lVar.f665d == 0 && !lVar.f667f) {
                            lVar.f663b.invoke();
                            lVar.a();
                        }
                        l lVar2 = l.a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 1:
                MainActivity$registerHomeTabCmd$1.d((MainActivity) this.f661b);
                return;
            case 2:
                int i10 = ScanAnimLayout.e;
                ((ScanAnimLayout) this.f661b).c();
                return;
            default:
                b.b((String) this.f661b);
                return;
        }
    }
}
