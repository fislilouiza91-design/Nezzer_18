package com.taobao.accs;

import androidx.annotation.Keep;
import com.taobao.aranger.annotation.type.Callback;
import com.taobao.aranger.exception.IPCException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Callback
public interface IAgooAppReceiver extends IAppReceiverV1 {
    @Keep
    String getAppkey() throws IPCException;

    @Override // com.taobao.accs.IAppReceiverV1
    @Keep
    void onBindApp(int i12, String str) throws IPCException;
}
