package com.taobao.powermsg.common.protocol;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DataProtocol {
    public int bizLength;
    public int bodyLength;
    public byte dupFlag;
    public int headerLength;
    public byte mqttMsgType;
    public int namespace;
    public byte[] protocolData;
    public byte qosLevel;
    public byte retain;
    public byte serializeType;
    public byte sysCode;
    public byte type;
    public byte typeVersion;
    public byte version;

    public DataProtocol() {
    }

    public static int getBizLengthOffset(int i, DataProtocol dataProtocol) {
        return getBodyLengthOffset(i, dataProtocol) + 1 + dataProtocol.bodyLength + 1;
    }

    public static int getBodyLengthOffset(int i, DataProtocol dataProtocol) {
        return getHeaderLengthOffset(i) + 1 + dataProtocol.headerLength + 1;
    }

    public static int getHeaderLengthOffset(int i) {
        return i + 5;
    }

    private int getTotalDataLength(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.headerLength = bArr == null ? 0 : bArr.length;
        this.bodyLength = bArr2 == null ? 0 : bArr2.length;
        this.bizLength = bArr3 == null ? 0 : bArr3.length;
        return getBizLengthOffset(0, this) + 1 + this.bizLength + 1;
    }

    public static List<DataProtocol> parse(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < bArr.length) {
            DataProtocol dataProtocol = new DataProtocol();
            byte b = bArr[i];
            dataProtocol.retain = (byte) (b & 1);
            dataProtocol.qosLevel = (byte) ((b >> 1) & 3);
            dataProtocol.dupFlag = (byte) ((b >> 3) & 1);
            dataProtocol.mqttMsgType = (byte) ((b >> 4) & 15);
            byte b2 = bArr[i + 1];
            dataProtocol.serializeType = (byte) (b2 & 7);
            dataProtocol.version = (byte) ((b2 >> 3) & 31);
            byte b3 = bArr[i + 2];
            dataProtocol.type = (byte) (b3 & 31);
            dataProtocol.sysCode = (byte) ((b3 >> 5) & 7);
            byte b4 = bArr[i + 3];
            dataProtocol.typeVersion = (byte) ((b4 >> 3) & 31);
            dataProtocol.namespace = dataProtocol.changeByte(bArr[i + 4]) + (dataProtocol.changeByte(b4 & 7) * 256);
            dataProtocol.headerLength = (dataProtocol.changeByte(bArr[getHeaderLengthOffset(i) + 1]) * 256) + dataProtocol.changeByte(bArr[getHeaderLengthOffset(i)]);
            dataProtocol.bodyLength = (dataProtocol.changeByte(bArr[getBodyLengthOffset(i, dataProtocol) + 1]) * 256) + dataProtocol.changeByte(bArr[getBodyLengthOffset(i, dataProtocol)]);
            dataProtocol.bizLength = (dataProtocol.changeByte(bArr[getBizLengthOffset(i, dataProtocol) + 1]) * 256) + dataProtocol.changeByte(bArr[getBizLengthOffset(i, dataProtocol)]);
            int bizLengthOffset = getBizLengthOffset(0, dataProtocol) + 1 + dataProtocol.bizLength + 1;
            byte[] bArr2 = new byte[bizLengthOffset];
            dataProtocol.protocolData = bArr2;
            System.arraycopy(bArr, i, bArr2, 0, bizLengthOffset);
            i += bizLengthOffset;
            arrayList.add(dataProtocol);
        }
        return arrayList;
    }

    public int changeByte(int i) {
        return i >= 0 ? i : i + 256;
    }

    public byte[] write(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[getTotalDataLength(bArr, bArr2, bArr3)];
        byte b = (byte) ((this.mqttMsgType << 4) & 240);
        bArr4[0] = b;
        byte b2 = (byte) (b | ((byte) ((this.dupFlag << 3) & 248)));
        bArr4[0] = b2;
        byte b3 = (byte) (b2 | ((byte) ((this.qosLevel << 1) & 254)));
        bArr4[0] = b3;
        bArr4[0] = (byte) (b3 | this.retain);
        byte b4 = (byte) ((this.version << 3) & 248);
        bArr4[1] = b4;
        bArr4[1] = (byte) (b4 | this.serializeType);
        byte b5 = (byte) ((this.sysCode << 5) & 224);
        bArr4[2] = b5;
        bArr4[2] = (byte) (b5 | this.type);
        byte b6 = (byte) ((this.typeVersion << 3) & 248);
        bArr4[3] = b6;
        int i = this.namespace;
        bArr4[3] = (byte) (b6 | ((byte) (i / 256)));
        bArr4[4] = (byte) (i % 256);
        bArr4[getHeaderLengthOffset(0) + 1] = (byte) (this.headerLength / 256);
        bArr4[getHeaderLengthOffset(0)] = (byte) (this.headerLength % 256);
        bArr4[getBodyLengthOffset(0, this) + 1] = (byte) (this.bodyLength / 256);
        bArr4[getBodyLengthOffset(0, this)] = (byte) (this.bodyLength % 256);
        bArr4[getBizLengthOffset(0, this) + 1] = (byte) (this.bizLength / 256);
        bArr4[getBizLengthOffset(0, this)] = (byte) (this.bizLength % 256);
        if (this.headerLength != 0) {
            System.arraycopy(bArr, 0, bArr4, getHeaderLengthOffset(0) + 2, this.headerLength);
        }
        if (this.bodyLength != 0) {
            System.arraycopy(bArr2, 0, bArr4, getBodyLengthOffset(0, this) + 2, this.bodyLength);
        }
        if (this.bizLength != 0) {
            System.arraycopy(bArr3, 0, bArr4, getBizLengthOffset(0, this) + 2, this.bizLength);
        }
        return bArr4;
    }

    public DataProtocol(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.mqttMsgType = (byte) i;
        this.dupFlag = (byte) i2;
        this.qosLevel = (byte) i3;
        this.retain = (byte) i4;
        this.version = (byte) i5;
        this.serializeType = (byte) i6;
        this.sysCode = (byte) i7;
        this.type = (byte) i8;
        this.typeVersion = (byte) i9;
        this.namespace = i10;
    }
}
