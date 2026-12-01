package bn0;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import com.alibaba.global.payment.ui.viewholder2.PaymentVerifyCardViewHolder;
import com.alibaba.sky.auth.user.pojo.SkyBindPhoneSendCodeResult;
import com.aliexpress.module.cointask.internal.DailyBreakDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6044c;

    public /* synthetic */ t(Object obj, Object obj2, int i12) {
        this.f6042a = i12;
        this.f6043b = obj;
        this.f6044c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6042a) {
            case 0:
                DailyBreakDialog.a aVar = (DailyBreakDialog.a) this.f6043b;
                ImageView imageView = (ImageView) this.f6044c;
                u uVar = new u(imageView.getWidth() / 2, imageView.getHeight() / 2);
                uVar.setDuration(800L);
                uVar.setInterpolator(new AccelerateDecelerateInterpolator());
                uVar.setRepeatCount(3);
                imageView.startAnimation(uVar);
                uVar.setAnimationListener(new com.aliexpress.module.cointask.internal.a(aVar));
                break;
            case 1:
                PaymentVerifyCardViewHolder.Y((PaymentVerifyCardViewHolder) this.f6044c, (String) this.f6043b);
                break;
            default:
                com.aliexpress.sky.user.manager.r.d((m61.i) this.f6043b, (SkyBindPhoneSendCodeResult) this.f6044c);
                break;
        }
    }
}
