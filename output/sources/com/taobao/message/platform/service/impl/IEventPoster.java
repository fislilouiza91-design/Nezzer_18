package com.taobao.message.platform.service.impl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IEventPoster {
    <T> void postMessageUpdateEvent(String str, boolean z12, T t7);

    <T> void postNodeUpdateNonReadEvent(String str, T t7);
}
