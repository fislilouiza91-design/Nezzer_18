package com.taobao.analysis.v3;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface FalcoContainerSpan extends FalcoSpan {
    void dataParseStart(Long l);

    void networkRequestStart(Long l);

    void preProcessStart(Long l);

    void viewRenderEnd(Long l);

    void viewRenderStart(Long l);
}
