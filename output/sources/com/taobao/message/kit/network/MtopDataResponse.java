package com.taobao.message.kit.network;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Keep
public class MtopDataResponse<T> {
    public String code;
    public T data;
    public String message;
    public boolean success = true;
}
