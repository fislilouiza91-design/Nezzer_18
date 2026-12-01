package ld1;

import com.aliexpress.app.AEApp;
import com.aliexpress.w.library.page.bonus.bean.BonusListDTO;
import com.huawei.hms.support.feature.result.CommonConstant;
import kotlin.Metadata;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lld1/b;", "Lcom/aliexpress/w/library/page/base/a;", "Lcom/aliexpress/w/library/page/bonus/bean/BonusListDTO;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b extends com.aliexpress.w.library.page.base.a<BonusListDTO> {
    public b() {
        super("mtop.aliexpress.wallet.asset.queryBonus", "mtop.aliexpress.wallet.asset.queryBonus", "1.0");
        AEApp aEApp = com.aidc.immortal.a.a;
        if (aEApp != null) {
            putRequest("timeZone", qj.a.a.a.c(aEApp));
            putRequest(CommonConstant.KEY_COUNTRY_CODE, e.q().g());
        }
    }
}
