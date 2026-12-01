package com.taobao.agoo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class ICallback {
    public String extra;

    public abstract void onFailure(String str, String str2);

    public abstract void onSuccess();
}
