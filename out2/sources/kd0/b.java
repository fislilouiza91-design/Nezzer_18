package kd0;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.product.ProductListFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements SwipeRefreshLayout.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ProductListFragment a;

    public b(ProductListFragment productListFragment) {
        this.a = productListFragment;
    }

    public final void onRefresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1123724040")) {
            iSurgeon.surgeon$dispatch("-1123724040", new Object[]{this});
        } else {
            ProductListFragment.E2(this.a);
        }
    }
}
