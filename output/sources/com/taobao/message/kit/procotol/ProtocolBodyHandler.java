package com.taobao.message.kit.procotol;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface ProtocolBodyHandler<BODY> {
    BODY process(@NonNull String str);
}
