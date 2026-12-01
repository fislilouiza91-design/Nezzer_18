package com.taobao.accs;

import androidx.annotation.Keep;
import com.taobao.aranger.annotation.type.Callback;
import com.taobao.aranger.exception.IPCException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Callback
public interface IAppReceiverV1 extends IAppReceiver {
    @Keep
    void onBindApp(int i12, String str) throws IPCException;
}
