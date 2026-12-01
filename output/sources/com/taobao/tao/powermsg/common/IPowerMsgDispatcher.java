package com.taobao.tao.powermsg.common;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IPowerMsgDispatcher {
    void onDispatch(PowerMessage powerMessage);

    void onError(int i12, Object obj);
}
