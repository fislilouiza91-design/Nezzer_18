package uc0;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.component.marketing.pojo.MobileExchangeShoppingCoupon;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements View.OnClickListener {
    public final /* synthetic */ MobileExchangeShoppingCoupon a;
    public final /* synthetic */ i b;

    public h(i iVar, MobileExchangeShoppingCoupon mobileExchangeShoppingCoupon) {
        this.b = iVar;
        this.a = mobileExchangeShoppingCoupon;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Nav.d(((RecyclerView.ViewHolder) this.b).itemView.getContext()).z(this.a.shoppingCouponCopy.myCouponURL);
    }
}
