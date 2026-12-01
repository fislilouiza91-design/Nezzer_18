package com.taobao.tao.messagekit.base.monitor;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONObject;
import com.taobao.tao.messagekit.base.model.INeedSysCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IMonitorInfo extends INeedSysCode {
    String ID();

    long key();

    @NonNull
    JSONObject toJson();

    int typeID();
}
