package com.aliexpress.module.addon.anc.engine.data;

import androidx.annotation.Nullable;
import com.aliexpress.module.shopcart.service.constants.CartConst;
import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class RenderRequestParam implements Serializable {
    public static Set<String> needRequestFromUrl = new HashSet<String>() { // from class: com.aliexpress.module.addon.anc.engine.data.RenderRequestParam.1
        {
            add("activityId");
            add("campId");
            add("combineBizType");
            add("osf");
            add(CartConst.COMBINE_ORDER_SEARCH_PRICE_BREAK_SCENE);
            add(kg0.a.PARA_FROM_PROMOTION_ID);
            add("scene_id");
            add("realTimePrismTags");
            add("umpSearchTags");
            add("promotionIds");
            add("shipToCountry");
            add("collectParams");
            add("option");
            add("pageNo");
            add(PowerMsg4WW.KEY_SIZE);
            add("keywords");
            add("locale");
            add("_currency");
            add("shipToProvince");
            add("shipToCity");
            add("params");
            add("renderCollectParams");
        }
    };
    public String collectParams;
    public String keywords;
    public String option;

    @Nullable
    public RecommendRequestParams recommendRequestParams;
    public HashMap<String, String> paramsFromUrl = new HashMap<>();
    public String pageNo = "1";
    public String pageSize = "18";
}
