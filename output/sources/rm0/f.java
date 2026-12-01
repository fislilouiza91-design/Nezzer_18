package rm0;

import com.aliexpress.module.coinsdk.service.account.CoinEntryViewType;
import com.taobao.ju.track.constants.Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f {
    public static HashMap a(String str, CoinEntryViewType coinEntryViewType) {
        HashMap map = new HashMap();
        map.put("bizCode", str == null ? "" : str);
        map.put("iconType", coinEntryViewType != null ? coinEntryViewType.name() : "");
        StringBuilder sb2 = new StringBuilder("a1z65.");
        String str2 = "globalcoin";
        if (str != null) {
            switch (str) {
                case "PaymentResult":
                    str2 = "paySuccess";
                    break;
                case "AEHomePage":
                    str2 = "home";
                    break;
                case "PDP":
                    str2 = "detail";
                    break;
                case "SRP":
                    str2 = "productlist";
                    break;
                case "Cart":
                    str2 = "cart";
                    break;
            }
        }
        sb2.append(str2);
        sb2.append(".global_coin_entry.0");
        map.put(Constants.PARAM_OUTER_SPM_CNT, sb2.toString());
        return map;
    }
}
