package com.aliexpress.w.library.page.base;

import com.alibaba.aliexpress.gundam.ocean.h;
import com.aliexpress.app.AEApp;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/w/library/page/base/a;", "T", "Lva0/a;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class a<T> extends va0.a<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull String apiTag, @NotNull String apiName, @NotNull String apiVersion) {
        super(apiTag, apiName, apiVersion, "POST");
        i.f(apiTag, "apiTag");
        i.f(apiName, "apiName");
        i.f(apiVersion, "apiVersion");
        putRequest(Constants.KEY_OS_TYPE, "android");
        putRequest("aeAppVersion", String.valueOf(wa0.b.b()));
        putRequest("merchantKey", "AE");
        AEApp aEApp = com.aidc.immortal.a.f8351a;
        if (aEApp != null) {
            putRequest(DictionaryKeys.V2_UMID, h.f(aEApp));
        }
    }
}
