package androidx.fragment.app;

import com.alibaba.aliexpress.android.search.core.ahe.srp.SrpAHEViewHolder;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.home.base.lawfulpermission.ru.RuLawfulBanner;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.home.v4.viewholder.ANCVenueWarmUpEntranceViewHolderSimple;
import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2649b;

    public /* synthetic */ o(Object obj, int i10) {
        this.f2648a = i10;
        this.f2649b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2648a) {
            case 0:
                ((Fragment) this.f2649b).lambda$performCreateView$0();
                break;
            case 1:
                RuLawfulBanner.c((RuLawfulBanner) this.f2649b);
                break;
            case 2:
                ANCVenueWarmUpEntranceViewHolderSimple.l0((ANCVenueWarmUpEntranceViewHolderSimple) this.f2649b);
                break;
            case 3:
                com.aliexpress.module.navigation.l lVar = (com.aliexpress.module.navigation.l) this.f2649b;
                OrangeConfig.getInstance().registerListener(new String[]{"nav_dispatch"}, new com.aliexpress.module.navigation.k(lVar), true);
                lVar.w(OrangeConfig.getInstance().getConfigs("nav_dispatch"));
                break;
            case 4:
                n70.e.E2((n70.e) this.f2649b);
                break;
            case 5:
                SrpAHEViewHolder.M0((JSONObject) this.f2649b);
                break;
            case 6:
                tu.n.k((tu.n) this.f2649b);
                break;
            default:
                yn0.h hVar = (yn0.h) this.f2649b;
                hVar.notifyDataSetChanged();
                ToastUtil.f(hVar.d, 2131886578, ToastUtil.ToastType.INFO);
                break;
        }
    }
}
