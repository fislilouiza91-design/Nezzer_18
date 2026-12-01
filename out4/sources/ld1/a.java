package ld1;

import com.aliexpress.app.AEApp;
import com.aliexpress.w.library.page.bonus.bean.BonusHistoryDTO;
import com.huawei.hms.support.feature.result.CommonConstant;
import kotlin.Metadata;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lld1/a;", "Lcom/aliexpress/w/library/page/base/a;", "Lcom/aliexpress/w/library/page/bonus/bean/BonusHistoryDTO;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a extends com.aliexpress.w.library.page.base.a<BonusHistoryDTO> {
    public a() {
        super("mtop.aliexpress.wallet.asset.queryBonusHistory", "mtop.aliexpress.wallet.asset.queryBonusHistory", "1.0");
        AEApp aEApp = com.aidc.immortal.a.a;
        if (aEApp != null) {
            putRequest("timeZone", qj.a.a.a.c(aEApp));
            putRequest(CommonConstant.KEY_COUNTRY_CODE, e.q().g());
        }
    }
}
