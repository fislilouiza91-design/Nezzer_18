package pi0;

import com.aliexpress.module.account.AccountInfoFragment;
import com.aliexpress.module.addon.anc.biz.components.tbc.ANCTbcVH;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f65752b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f65751a = i12;
        this.f65752b = obj;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f65751a) {
            case 0:
                ANCTbcVH.VH.V((ANCTbcVH) this.f65752b, businessResult);
                break;
            case 1:
                xs0.a.a((xs0.a) this.f65752b, businessResult);
                break;
            default:
                AccountInfoFragment.E2((AccountInfoFragment) this.f65752b, businessResult);
                break;
        }
    }
}
