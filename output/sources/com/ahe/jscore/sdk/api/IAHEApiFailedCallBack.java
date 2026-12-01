package com.ahe.jscore.sdk.api;

import com.alibaba.fastjson.JSONObject;
import com.taobao.process.interaction.utils.MonitorContants;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ahe/jscore/sdk/api/IAHEApiFailedCallBack;", "", "Lcom/alibaba/fastjson/JSONObject;", "result", "Lkotlin/l;", MonitorContants.IpcPhaseFail, "(Lcom/alibaba/fastjson/JSONObject;)V", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface IAHEApiFailedCallBack {
    void fail(@Nullable JSONObject result);
}
