package je1;

import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.huawei.hms.support.feature.result.CommonConstant;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lje1/a;", "Lje1/b;", "Lcom/aliexpress/w/library/page/open/bean/OpenWalletData;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a extends b<OpenWalletData> {
    public a() {
        super("mtop.aliexpress.wallet.portal.changeRepaymentCard", "mtop.aliexpress.wallet.portal.changeRepaymentCard", null, 12);
        putRequest(CommonConstant.KEY_COUNTRY_CODE, tg0.e.q().g());
    }
}
