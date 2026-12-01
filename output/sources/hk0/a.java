package hk0;

import com.aliexpress.module.cart.anc.biz.components.anc_recomend.addon.AddOnRecommendListPage;
import com.aliexpress.module.cart.anc.biz.components.anc_recomend.addon.repo.AddOnPageSource;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AddOnPageSource f55050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AddOnRecommendListPage.a f55051b;

    public /* synthetic */ a(AddOnPageSource addOnPageSource, AddOnRecommendListPage.a aVar) {
        this.f55050a = addOnPageSource;
        this.f55051b = aVar;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        AddOnPageSource.a(this.f55050a, this.f55051b, businessResult);
    }
}
