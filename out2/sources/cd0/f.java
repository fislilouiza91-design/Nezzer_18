package cd0;

import com.aliexpress.component.countrypickerv3.weight.HeaderTreeView;
import com.aliexpress.component.monitor.PLogger;
import com.aliexpress.module.cart.biz.data.CartRepositoryImpl;
import java.util.List;
import uu1.m;
import uu1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements d61.f.a, yu1.g, n, HeaderTreeView.b {
    public final /* synthetic */ Object a;

    public void accept(Object obj) {
        CartRepositoryImpl.N((CartRepositoryImpl.getCartRecommend.2) this.a, obj);
    }

    public Object run(d61.f.b bVar) {
        return PLogger.h((List) this.a, (d61.f.e) bVar);
    }

    public void subscribe(m mVar) {
        com.aliexpress.module.global.payment.test.b.H2((com.aliexpress.module.global.payment.test.b.b) this.a, mVar);
    }
}
