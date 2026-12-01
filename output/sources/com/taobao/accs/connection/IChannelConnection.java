package com.taobao.accs.connection;

import androidx.annotation.Keep;
import com.taobao.aranger.annotation.method.oneway;
import com.taobao.aranger.annotation.type.ServiceName;
import com.taobao.aranger.exception.IPCException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@ServiceName("com.taobao.accs.connection.ChannelConnectionImpl")
public interface IChannelConnection {
    @oneway
    @Keep
    void start(String str, int i12, IChannelConnListener iChannelConnListener) throws IPCException;
}
