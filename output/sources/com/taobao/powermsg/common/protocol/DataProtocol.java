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

    public static int getBizLengthOffset(int i12, DataProtocol dataProtocol) {
        return getBodyLengthOffset(i12, dataProtocol) + 1 + dataProtocol.bodyLength + 1;
    }

    public static int getBodyLengthOffset(int i12, DataProtocol dataProtocol) {
        return getHeaderLengthOffset(i12) + 1 + dataProtocol.headerLength + 1;
    }

    public static int getHeaderLengthOffset(int i12) {
        return i12 + 5;
    }

    private int getTotalDataLength(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.headerLength = bArr == null ? 0 : bArr.length;
        this.bodyLength = bArr2 == null ? 0 : bArr2.length;
        this.bizLength = bArr3 == null ? 0 : bArr3.length;
        return getBizLengthOffset(0, this) + 1 + this.bizLength + 1;
    }

    public static List<DataProtocol> parse(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        while (i12 < bArr.length) {
            DataProtocol dataProtocol = new DataProtocol();
            byte b12 = bArr[i12];
            dataProtocol.retain = (byte) (b12 & 1);
            dataProtocol.qosLevel = (byte) ((b12 >> 1) & 3);
            dataProtocol.dupFlag = (byte) ((b12 >> 3) & 1);
            dataProtocol.mqttMsgType = (byte) ((b12 >> 4) & 15);
            byte b13 = bArr[i12 + 1];
            dataProtocol.serializeType = (byte) (b13 & 7);
            dataProtocol.version = (byte) ((b13 >> 3) & 31);
            byte b14 = bArr[i12 + 2];
            dataProtocol.type = (byte) (b14 & 31);
            dataProtocol.sysCode = (byte) ((b14 >> 5) & 7);
            byte b15 = bArr[i12 + 3];
            dataProtocol.typeVersion = (byte) ((b15 >> 3) & 31);
            dataProtocol.namespace = dataProtocol.changeByte(bArr[i12 + 4]) + (dataProtocol.changeByte(b15 & 7) * 256);
            dataProtocol.headerLength = (dataProtocol.changeByte(bArr[getHeaderLengthOffset(i12) + 1]) * 256) + dataProtocol.changeByte(bArr[getHeaderLengthOffset(i12)]);
            dataProtocol.bodyLength = (dataProtocol.changeByte(bArr[getBodyLengthOffset(i12, dataProtocol) + 1]) * 256) + dataProtocol.changeByte(bArr[getBodyLengthOffset(i12, dataProtocol)]);
            dataProtocol.bizLength = (dataProtocol.changeByte(bArr[getBizLengthOffset(i12, dataProtocol) + 1]) * 256) + dataProtocol.changeByte(bArr[getBizLengthOffset(i12, dataProtocol)]);
            int bizLengthOffset = getBizLengthOffset(0, dataProtocol) + 1 + dataProtocol.bizLength + 1;
            byte[] bArr2 = new byte[bizLengthOffset];
            dataProtocol.protocolData = bArr2;
            System.arraycopy(bArr, i12, bArr2, 0, bizLengthOffset);
            i12 += bizLengthOffset;
            arrayList.add(dataProtocol);
        }
        return arrayList;
    }

    public int changeByte(int i12) {
        return i12 >= 0 ? i12 : i12 + 256;
    }

    public byte[] write(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[getTotalDataLength(bArr, bArr2, bArr3)];
        byte b12 = (byte) ((this.mqttMsgType << 4) & 240);
        bArr4[0] = b12;
        byte b13 = (byte) (b12 | ((byte) ((this.dupFlag << 3) & 248)));
        bArr4[0] = b13;
        byte b14 = (byte) (b13 | ((byte) ((this.qosLevel << 1) & 254)));
        bArr4[0] = b14;
        bArr4[0] = (byte) (b14 | this.retain);
        byte b15 = (byte) ((this.version << 3) & 248);
        bArr4[1] = b15;
        bArr4[1] = (byte) (b15 | this.serializeType);
        byte b16 = (byte) ((this.sysCode << 5) & 224);
        bArr4[2] = b16;
        bArr4[2] = (byte) (b16 | this.type);
        byte b17 = (byte) ((this.typeVersion << 3) & 248);
        bArr4[3] = b17;
        int i12 = this.namespace;
        bArr4[3] = (byte) (b17 | ((byte) (i12 / 256)));
        bArr4[4] = (byte) (i12 % 256);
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

    public DataProtocol(int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i22, int i23) {
        this.mqttMsgType = (byte) i12;
        this.dupFlag = (byte) i13;
        this.qosLevel = (byte) i14;
        this.retain = (byte) i15;
        this.version = (byte) i16;
        this.serializeType = (byte) i17;
        this.sysCode = (byte) i18;
        this.type = (byte) i19;
        this.typeVersion = (byte) i22;
        this.namespace = i23;
    }
}
