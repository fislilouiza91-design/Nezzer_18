package com.taobao.message.ripple.listener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface SendMessageHookListener<PARAM> {
    boolean hookBeforeSaveToLocalDB(PARAM param);

    boolean hookBeforeSendRemote(PARAM param);

    boolean hookBeforeUpdateRemoteData(PARAM param);
}
