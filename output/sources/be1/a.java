package be1;

import android.view.View;
import com.alibaba.aliexpress.android.search.activate.nav.view.search.AESearchView;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.AISkuSKUPropertyValuesView;
import com.aliexpress.w.library.page.home.bean.AutoPaymentCardBean;
import com.aliexpress.w.library.page.home.component.pad2.PADAutoPaymentCardViewHolder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5860c;

    public /* synthetic */ a(Object obj, Object obj2, int i12) {
        this.f5858a = i12;
        this.f5859b = obj;
        this.f5860c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5858a) {
            case 0:
                PADAutoPaymentCardViewHolder.V((AutoPaymentCardBean.ChangeLink) this.f5859b, (PADAutoPaymentCardViewHolder) this.f5860c, view);
                break;
            case 1:
                AISkuSKUPropertyValuesView.b((AISkuSKUPropertyValuesView) this.f5859b, (GalaxySKUProperty) this.f5860c, view);
                break;
            default:
                AESearchView.a((AESearchView) this.f5859b, (Class) this.f5860c, view);
                break;
        }
    }
}
