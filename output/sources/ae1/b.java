package ae1;

import android.view.View;
import com.aliexpress.module.cart.widget.AddonUniProgressBar;
import com.aliexpress.w.library.page.bean.BonusBalanceResp;
import com.aliexpress.w.library.page.home.component.bonus2.BonusNoneViewHolder;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f497c;

    public /* synthetic */ b(int i12, Serializable serializable, Object obj) {
        this.f495a = i12;
        this.f496b = obj;
        this.f497c = serializable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f495a) {
            case 0:
                BonusNoneViewHolder.V((BonusNoneViewHolder) this.f496b, (BonusBalanceResp) this.f497c, view);
                break;
            default:
                AddonUniProgressBar.a(view, (AddonUniProgressBar) this.f496b, (String) this.f497c);
                break;
        }
    }
}
