package com.aliexpress.module.choice.service;

import com.alibaba.fastjson.JSONObject;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/module/choice/service/IAddItemDataCallback;", "", "Lcom/alibaba/fastjson/JSONObject;", "data", "Lkotlin/l;", "onLoadData", "(Lcom/alibaba/fastjson/JSONObject;)V", "biz-choice-service_release"}, k = 1, mv = {1, 4, 2})
public interface IAddItemDataCallback {
    void onLoadData(@Nullable JSONObject data);
}
