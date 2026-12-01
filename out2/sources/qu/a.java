package qu;

import com.aliexpress.android.aeaicart.ui.recommend.AddOnRecommendListPage;
import com.aliexpress.android.aeaicart.ui.recommend.repo.AddOnPageSource;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements b61.b {
    public final /* synthetic */ AddOnPageSource a;
    public final /* synthetic */ AddOnRecommendListPage.a b;

    public /* synthetic */ a(AddOnPageSource addOnPageSource, AddOnRecommendListPage.a aVar) {
        this.a = addOnPageSource;
        this.b = aVar;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        AddOnPageSource.a(this.a, this.b, businessResult);
    }
}
