package com.huawei.hms.framework.network.grs;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IQueryUrlsCallBack {
    void onCallBackFail(int i12);

    void onCallBackSuccess(Map<String, String> map);
}
