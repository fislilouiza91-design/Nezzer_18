package ah;

import android.app.Application;
import androidx.credentials.playservices.HiddenActivity;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.aliexpress.module.shopcart.provider.ShoppingCartDIServiceImpl;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class w implements d61.f.a, xi1.e, zg0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f120b;

    public /* synthetic */ w(Object obj, int i10) {
        this.f119a = i10;
        this.f120b = obj;
    }

    public void onConfigUpdate(String str, Map map) {
        ShoppingCartDIServiceImpl.a((ShoppingCartDIServiceImpl) this.f120b, str, map);
    }

    public void onSuccess(Object obj) {
        HiddenActivity.handleGetSignInIntent$lambda$6$lambda$4((kv1.l) this.f120b, obj);
    }

    public Object run(d61.f.b bVar) {
        switch (this.f119a) {
            case 0:
                return y.a((Application) this.f120b, (d61.f.e) bVar);
            default:
                com.aliexpress.module.navigation.l lVar = (com.aliexpress.module.navigation.l) this.f120b;
                if (lVar.k) {
                    return null;
                }
                lVar.k = true;
                long jCurrentTimeMillis = System.currentTimeMillis();
                ib0.b bVar2 = lVar.a;
                if (jCurrentTimeMillis - bVar2.e("request_short_link_config_time", 0L) < 86400000) {
                    return null;
                }
                bVar2.m("request_short_link_config_time", jCurrentTimeMillis);
                GdmOceanNetScene cVar = new zt0.c();
                hc.f.d().k(cVar).h(new com.aliexpress.module.navigation.m(lVar), true).j(false).f().u();
                return null;
        }
    }
}
