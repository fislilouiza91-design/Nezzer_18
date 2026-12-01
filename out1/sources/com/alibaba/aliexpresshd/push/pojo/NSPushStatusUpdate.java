package com.alibaba.aliexpresshd.push.pojo;

import com.aliexpress.common.apibase.pojo.EmptyBody;
import com.aliexpress.common.apibase.util.LanguageUtil;
import va0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NSPushStatusUpdate extends a<EmptyBody> {
    /* JADX WARN: Multi-variable type inference failed */
    public NSPushStatusUpdate(boolean z10) {
        super(yg.a.f17330l);
        putRequest("_lang", LanguageUtil.getAppLanguage());
        if (z10) {
            putRequest("targetStatus", "2");
        } else {
            putRequest("targetStatus", "1");
        }
    }
}
