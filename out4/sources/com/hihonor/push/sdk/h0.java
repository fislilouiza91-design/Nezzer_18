package com.hihonor.push.sdk;

import android.os.Bundle;
import android.os.Handler;
import com.hihonor.push.framework.aidl.DataBuffer;
import com.hihonor.push.framework.aidl.IMessageEntity;
import com.hihonor.push.framework.aidl.IPushCallback;
import com.hihonor.push.framework.aidl.MessageCodec;
import com.hihonor.push.framework.aidl.entity.ResponseHeader;
import com.hihonor.push.sdk.common.data.ApiException;
import pl1.r;
import pl1.r0;
import pl1.v;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class h0 extends IPushCallback.Stub {
    public final Object a;
    public final v b;

    public h0(Object obj, v vVar) {
        this.a = obj;
        this.b = vVar;
    }

    @Override // com.hihonor.push.framework.aidl.IPushCallback
    public void onResult(DataBuffer dataBuffer) {
        Bundle header = dataBuffer.getHeader();
        Bundle body = dataBuffer.getBody();
        ResponseHeader responseHeader = new ResponseHeader();
        MessageCodec.parseMessageEntity(header, responseHeader);
        Object obj = this.a;
        if (obj instanceof IMessageEntity) {
            MessageCodec.parseMessageEntity(body, (IMessageEntity) obj);
        }
        v vVar = this.b;
        ApiException apiException = new ApiException(responseHeader.getStatusCode(), responseHeader.getStatusMessage());
        Object obj2 = this.a;
        r0.b bVar = (r0.b) vVar;
        bVar.getClass();
        r0 r0Var = r0.c;
        r0Var.getClass();
        Handler handler = r0Var.a;
        r<?> rVar = bVar.a;
        handler.sendMessage(handler.obtainMessage(2, rVar));
        if (rVar.a != null) {
            rVar.a(apiException, obj2);
        }
    }
}
