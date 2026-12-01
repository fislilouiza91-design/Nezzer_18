package com.taobao.message.uicommon.model;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class NoticeTask {
    public int priority = 5;

    public abstract void onExecute();

    public abstract void onKill();
}
