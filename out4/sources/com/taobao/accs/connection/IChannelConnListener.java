package com.taobao.accs.connection;

import androidx.annotation.Keep;
import com.taobao.aranger.annotation.type.Callback;
import com.taobao.aranger.exception.IPCException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Callback
@Keep
public interface IChannelConnListener {
    @Keep
    void onStart() throws IPCException;
}
