package com.taobao.tao.messagekit.core.utils;

import com.taobao.powermsg.common.protocol.DataProtocol;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProtocolKIt {
    private static final String TAG = "Protocol";

    public static byte[] getBizBytes(DataProtocol dataProtocol) {
        byte[] bArr = new byte[dataProtocol.bizLength];
        System.arraycopy(dataProtocol.protocolData, DataProtocol.getBizLengthOffset(0, dataProtocol) + 2, bArr, 0, dataProtocol.bizLength);
        return bArr;
    }

    public static byte[] getBodyBytes(DataProtocol dataProtocol) {
        byte[] bArr = new byte[dataProtocol.bodyLength];
        System.arraycopy(dataProtocol.protocolData, DataProtocol.getBodyLengthOffset(0, dataProtocol) + 2, bArr, 0, dataProtocol.bodyLength);
        return bArr;
    }

    public static byte[] getHeadBytes(DataProtocol dataProtocol) {
        byte[] bArr = new byte[dataProtocol.headerLength];
        System.arraycopy(dataProtocol.protocolData, DataProtocol.getHeaderLengthOffset(0) + 2, bArr, 0, dataProtocol.headerLength);
        return bArr;
    }
}
