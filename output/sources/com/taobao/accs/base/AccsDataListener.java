package com.taobao.accs.base;

import androidx.annotation.Keep;
import com.taobao.aranger.annotation.type.Callback;
import com.taobao.aranger.exception.IPCException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Callback
public interface AccsDataListener {
    @Keep
    void onAntiBrush(boolean z12, TaoBaseService.ExtraInfo extraInfo) throws IPCException;

    @Keep
    void onBind(String str, int i12, TaoBaseService.ExtraInfo extraInfo) throws IPCException;

    @Keep
    void onConnected(TaoBaseService.ConnectInfo connectInfo) throws IPCException;

    @Keep
    void onData(String str, String str2, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) throws IPCException;

    @Keep
    void onDisconnected(TaoBaseService.ConnectInfo connectInfo) throws IPCException;

    @Keep
    void onResponse(String str, String str2, int i12, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) throws IPCException;

    @Keep
    void onSendData(String str, String str2, int i12, TaoBaseService.ExtraInfo extraInfo) throws IPCException;

    @Keep
    void onUnbind(String str, int i12, TaoBaseService.ExtraInfo extraInfo) throws IPCException;
}
