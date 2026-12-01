package c40;

import com.aliexpress.module.cart.anc.engine.ANCCartMainViewModel;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements d61.f.a, yu1.g {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ i(Serializable serializable, int i) {
        this.a = i;
        this.b = serializable;
    }

    public void accept(Object obj) {
        switch (this.a) {
            case 1:
                ANCCartMainViewModel.K1(this.b, obj);
                break;
            default:
                GalaxyPlaceOrderMainViewModel.fillCardCheckout.1.d(this.b, obj);
                break;
        }
    }

    public Object run(d61.f.b bVar) {
        return j.b((String) this.b, (d61.f.e) bVar);
    }
}
