package com.etao.feimagesearch.history;

import android.net.Uri;
import com.alibaba.fastjson.annotation.JSONField;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AuctionItemVO implements Serializable {
    public String auctionURL;

    @JSONField(name = FirebaseAnalytics.Param.ITEM_ID)
    public String itemId;
    public Map<String, String> mExtraJSKV;
    public String photofrom;

    @JSONField(name = "pic_path")
    public Uri picPath;
    public String price;
    public String priceWithRate;
    public String spuId;
    public String srpTarget;
    public Long timeStr;
    public String uniqpid;
}
