package com.alibaba.aliexpresshd.push.pojo;

import com.aliexpress.common.apibase.util.LanguageUtil;
import va0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NSGetSubscribeDelivery extends a<SubscribeDeliveryInfo> {
    /* JADX WARN: Multi-variable type inference failed */
    public NSGetSubscribeDelivery(String str) {
        super(yg.a.f17328j);
        putRequest("_lang", LanguageUtil.getAppLanguage());
        putRequest("deliveryScene", str);
        putRequest("deviceId", ne.a.c(com.aidc.immortal.a.f6247a));
    }
}
