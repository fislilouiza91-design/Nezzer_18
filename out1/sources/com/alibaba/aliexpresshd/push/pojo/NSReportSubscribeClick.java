package com.alibaba.aliexpresshd.push.pojo;

import com.aliexpress.common.apibase.pojo.EmptyBody;
import com.aliexpress.common.apibase.util.LanguageUtil;
import va0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NSReportSubscribeClick extends a<EmptyBody> {
    /* JADX WARN: Multi-variable type inference failed */
    public NSReportSubscribeClick(String str, String str2, String str3) {
        super(yg.a.f17329k);
        putRequest("_lang", LanguageUtil.getAppLanguage());
        putRequest("deliveryScene", str);
        putRequest("nextActionType", str2);
        putRequest("deliveryChannel", str3);
    }
}
