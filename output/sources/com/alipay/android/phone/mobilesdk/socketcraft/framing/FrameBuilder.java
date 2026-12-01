package com.alipay.android.phone.mobilesdk.socketcraft.framing;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface FrameBuilder extends Framedata {
    void setFin(boolean z12);

    void setOptcode(Framedata.Opcode opcode);

    void setPayload(ByteBuffer byteBuffer);

    void setTransferemasked(boolean z12);
}
