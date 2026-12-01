package bn0;

import android.view.View;
import com.alibaba.aliexpress.android.search.activate.nav.activate.ActivateNativeViewHolder;
import com.aliexpress.module.account.AccountInfoFragment;
import com.aliexpress.module.cointask.internal.DailyBreakDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class r implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6038b;

    public /* synthetic */ r(Object obj, int i12) {
        this.f6037a = i12;
        this.f6038b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f6037a) {
            case 0:
                ((DailyBreakDialog) this.f6038b).dismissAllowingStateLoss();
                break;
            case 1:
                ActivateNativeViewHolder.S((ActivateNativeViewHolder) this.f6038b, view);
                break;
            default:
                ((AccountInfoFragment) this.f6038b).L2();
                break;
        }
    }
}
