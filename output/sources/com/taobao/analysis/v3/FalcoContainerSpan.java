package com.taobao.analysis.v3;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface FalcoContainerSpan extends FalcoSpan {
    void dataParseStart(Long l12);

    void networkRequestStart(Long l12);

    void preProcessStart(Long l12);

    void viewRenderEnd(Long l12);

    void viewRenderStart(Long l12);
}
