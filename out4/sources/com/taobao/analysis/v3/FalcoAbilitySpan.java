package com.taobao.analysis.v3;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface FalcoAbilitySpan extends FalcoSpan {
    void invokeStart(Long l);

    void postProcessEnd(Long l);

    void postProcessStart(Long l);

    void preProcessStart(Long l);
}
