package androidx.p002lifecycle;

import android.app.Application;
import androidx.paging.h;
import com.alibaba.aliexpresshd.home.splash.a0;
import com.aliexpress.android.placeorder.ui.popup.code_popup.CouponCodeDialogV3Fragment;
import com.aliexpress.module.launcher.biz.task.InitDownloadFontTask;
import com.aliexpress.module.payment.PayWebViewActivity;
import com.facebook.appevents.FlushReason;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.o;
import dh1.a;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import o61.g0;
import o61.t;
import zl0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2892b;

    public /* synthetic */ d(FetchedAppSettingsManager.a aVar, o oVar) {
        this.f2891a = 4;
        this.f2892b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicBoolean atomicBoolean;
        Object obj = this.f2892b;
        switch (this.f2891a) {
            case 0:
                f fVar = (f) obj;
                i.f(fVar, "this$0");
                do {
                    AtomicBoolean atomicBoolean2 = fVar.f2903d;
                    boolean z10 = false;
                    boolean zCompareAndSet = atomicBoolean2.compareAndSet(false, true);
                    atomicBoolean = fVar.f2902c;
                    if (zCompareAndSet) {
                        h hVarA = null;
                        boolean z11 = false;
                        while (atomicBoolean.compareAndSet(true, false)) {
                            try {
                                hVarA = fVar.a();
                                z11 = true;
                            } catch (Throwable th2) {
                                atomicBoolean2.set(false);
                                throw th2;
                            }
                            break;
                        }
                        if (z11) {
                            fVar.f2901b.j(hVarA);
                        }
                        atomicBoolean2.set(false);
                        z10 = z11;
                    }
                    if (!z10) {
                        return;
                    }
                } while (atomicBoolean.get());
                return;
            case 1:
                a0.d((a0) obj);
                return;
            case 2:
                InitDownloadFontTask.b.a((Application) obj);
                return;
            case 3:
                int i10 = PayWebViewActivity.d;
                ((PayWebViewActivity) obj).n(true);
                return;
            case 4:
                ((FetchedAppSettingsManager.a) obj).onSuccess();
                return;
            case 5:
                FlushReason flushReason = (FlushReason) obj;
                if (a.b(ng1.i.class)) {
                    return;
                }
                try {
                    i.f(flushReason, "$reason");
                    ng1.i.d(flushReason);
                    return;
                } catch (Throwable th3) {
                    a.a(ng1.i.class, th3);
                    return;
                }
            case 6:
                g0.u((t) obj);
                return;
            case 7:
                CouponCodeDialogV3Fragment.S2((CouponCodeDialogV3Fragment) obj);
                return;
            default:
                zl0.d.a((e) obj);
                return;
        }
    }

    public /* synthetic */ d(Object obj, int i10) {
        this.f2891a = i10;
        this.f2892b = obj;
    }
}
