package sf;

import aj1.j;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.l;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<String> f15811a = Arrays.asList("com.shopee.br", "com.shopee.ph", "com.shopee.vn", "com.shopee.th", "com.shopee.my", "com.shopee.sg", "com.shopee.cl", "com.shopee.co", "com.shopee.id", "com.shopee.mx");

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1903449682")) {
            iSurgeon.surgeon$dispatch("-1903449682", new Object[0]);
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        HashMap map = new HashMap();
        if (com.aliexpress.service.utils.a.o(aEApp, "com.einnovation.temu")) {
            map.put("TEMU", "1");
        } else {
            map.put("TEMU", SplashScreen.track.spmD);
        }
        if (com.aliexpress.service.utils.a.o(aEApp, "com.zzkko")) {
            map.put("Shein", "1");
        } else {
            map.put("Shein", SplashScreen.track.spmD);
        }
        if (com.aliexpress.service.utils.a.o(aEApp, "com.amazon.mShop.android.shopping")) {
            map.put("Amazon", "1");
        } else {
            map.put("Amazon", SplashScreen.track.spmD);
        }
        if (com.aliexpress.service.utils.a.o(aEApp, "com.ebay.mobile")) {
            map.put("eBay", "1");
        } else {
            map.put("eBay", SplashScreen.track.spmD);
        }
        map.put("Shopee", SplashScreen.track.spmD);
        Iterator<String> it = f15811a.iterator();
        while (it.hasNext()) {
            if (com.aliexpress.service.utils.a.o(aEApp, it.next())) {
                map.put("Shopee", "1");
                break;
            }
        }
        if (com.aliexpress.service.utils.a.o(aEApp, "com.mercadolibre")) {
            map.put("Mercado", "1");
        } else {
            map.put("Mercado", SplashScreen.track.spmD);
        }
        if (com.aliexpress.service.utils.a.o(aEApp, "com.taobao.taobao")) {
            map.put("taobao", "1");
        } else {
            map.put("taobao", SplashScreen.track.spmD);
        }
        if (com.aliexpress.service.utils.a.o(aEApp, "com.lazada.android")) {
            map.put("lazada", "1");
        } else {
            map.put("lazada", SplashScreen.track.spmD);
        }
        if (com.aliexpress.service.utils.a.o(aEApp, "com.alibaba.intl.android.apps.poseidon")) {
            map.put("alibaba", "1");
        } else {
            map.put("alibaba", SplashScreen.track.spmD);
        }
        j.e("Installed_Competitor_List", map);
        l.a("InstalledCompetitorTracker", "track", new Object[]{map});
    }
}
