package com.taobao.android.ultron.datamodel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IDMRequester {
    boolean execute(AbsRequestCallback absRequestCallback);

    @Deprecated
    boolean execute(IRequestCallback iRequestCallback);

    boolean execute(Object obj, AbsRequestCallback absRequestCallback);
}
