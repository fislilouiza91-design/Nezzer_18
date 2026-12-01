package com.taobao.message.platform.manager;

import com.taobao.message.common.code.Code;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ChatManager {
    void add(Code code);

    boolean isChatting(Code code);

    void remove(Code code);
}
