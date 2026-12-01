package ok0;

import com.aliexpress.module.cart.anc.biz.widget.AEGCartOrderLocalizeFragment;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class b implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f64393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f64394c;

    public /* synthetic */ b(Object obj, Object obj2, int i12) {
        this.f64392a = i12;
        this.f64393b = obj;
        this.f64394c = obj2;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f64392a) {
            case 0:
                AEGCartOrderLocalizeFragment.d.a((AEGCartOrderLocalizeFragment) this.f64393b, (String) this.f64394c, businessResult);
                break;
            default:
                s50.a.b((s50.a) this.f64393b, (t50.a) this.f64394c, businessResult);
                break;
        }
    }
}
