package com.taobao.message.msgboxtree.engine;

import com.taobao.message.common.code.Code;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ExecuteStore {
    <S> S get(Code code, String str);

    <S> S get(String str);

    <S> void put(Code code, String str, S s12);

    <S> void put(String str, S s12);
}
