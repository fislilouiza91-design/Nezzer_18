package be1;

import android.view.View;
import com.alibaba.aliexpress.android.search.image.view.SearchProductSimilarFragment;
import com.alibaba.aliexpresshd.home.ui.MiddlePageActivity;
import com.aliexpress.android.aeaicart.usecase.CartChoiceBarManager;
import com.aliexpress.sky.user.widgets.SkyEditText;
import com.aliexpress.w.library.page.home.bean.CreditAssetItem;
import com.aliexpress.w.library.page.home.component.pad2.PADBillViewHolder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class g implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                PADBillViewHolder.X((CreditAssetItem) this.b, view);
                break;
            case 1:
                MiddlePageActivity.o((MiddlePageActivity) this.b, view);
                break;
            case 2:
                CartChoiceBarManager.b((CartChoiceBarManager) this.b, view);
                break;
            case 3:
                SkyEditText.f((SkyEditText) this.b, view);
                break;
            default:
                SearchProductSimilarFragment.F2((SearchProductSimilarFragment) this.b, view);
                break;
        }
    }
}
