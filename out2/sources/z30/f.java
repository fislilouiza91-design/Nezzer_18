package z30;

import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class f extends va0.a<String> {
    public f() {
        super("mtop.aliexpress.play.render", "mtop.aliexpress.play.render", "1.0", NetType.POST);
        putRequest("positionSign", "graphSearch");
        putRequest("playActivityType", "rebateCoupon");
        putRequest("processUID", "REBATE_COUPON_AUTO_SEND_AWARD_QUERY");
        putRequest("sceneCode", "graphSearchResultPage");
    }
}
