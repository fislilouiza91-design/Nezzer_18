package com.aliexpress.android.aehome.modules.topBar.ui;

import androidx.core.util.Pair;
import com.aliexpress.android.tracking.ui.ahe.event.AHEAETKPackageSelect;
import com.aliexpress.module.coinsdk.service.account.CoinAccountDataListener;
import com.aliexpress.module.launcher.biz.task.InitSecurityBridge;
import com.aliexpress.module.placeorder.biz.components_us.collect_order.galaxy.USCollectOrderVH;
import com.aliexpress.module.share.ui.ShareDialogFragmentV3;
import com.aliexpress.sky.user.ui.fragments.cpf.SkyCpfVerifyFragment;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements CoinAccountDataListener, AHEAETKPackageSelect.a, zg0.c, yu1.g, d61.f.a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public void accept(Object obj) {
        switch (this.a) {
            case 3:
                USCollectOrderVH.AddOnViewHolder.X((USCollectOrderVH.AddOnViewHolder.onBind.1.1) this.b, obj);
                break;
            default:
                ShareDialogFragmentV3.J2((ShareDialogFragmentV3) this.b, (Pair) obj);
                break;
        }
    }

    public void onCoinAmountChanged(String str) {
        TopBarModule.r((TopBarModule) this.b, str);
    }

    public void onConfigUpdate(String str, Map map) {
        InitSecurityBridge.c((InitSecurityBridge) this.b, str, map);
    }

    public Object run(d61.f.b bVar) {
        return SkyCpfVerifyFragment.R2((SkyCpfVerifyFragment) this.b, (d61.f.e) bVar);
    }
}
