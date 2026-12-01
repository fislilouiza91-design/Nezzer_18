package com.taobao.tao.messagekit.base;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.a;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.model.Ack;
import com.taobao.tao.messagekit.core.model.IResultCallback;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CallbackManager implements g<Package> {
    private static final String TAG = "CallbackManager";
    private ConcurrentHashMap<String, IResultCallback> callbacks = new ConcurrentHashMap<>();

    public boolean invokeCallback(String str, int i, Map<String, Object> map) {
        MsgLog.d(TAG, "callback:", Integer.valueOf(i), str);
        if (str == null) {
            return false;
        }
        if (i == 1000) {
            MsgMonitor.commitSuccess(Constant.Monitor.MODULE, Constant.Monitor.MSG_RATE);
        } else {
            MsgMonitor.commitFail(Constant.Monitor.MODULE, Constant.Monitor.MSG_RATE, "" + i, null);
        }
        IResultCallback iResultCallback = this.callbacks.get(str);
        if (iResultCallback != null) {
            iResultCallback.onResult(i, map);
            this.callbacks.remove(str);
        }
        return true;
    }

    public boolean register(@NonNull String str, @Nullable IResultCallback iResultCallback) {
        if (iResultCallback == null) {
            return false;
        }
        this.callbacks.put(str, iResultCallback);
        MsgLog.d(TAG, "register:", str, "subType:");
        return true;
    }

    public boolean unRegister(@NonNull String str) {
        return this.callbacks.remove(str) != null;
    }

    @Override // yu1.g
    public void accept(Package r6) throws Exception {
        a aVar = new a();
        aVar.put(Constant.KEY_MQTT_TYPE, Integer.valueOf(((Ack) r6.msg).msgType));
        aVar.put(Constant.KEY_MSG_TYPE, Integer.valueOf(((Ack) r6.msg).type()));
        aVar.put(Constant.KEY_SUBTYPE, Integer.valueOf(((Ack) r6.msg).header.subType));
        aVar.put("type", Integer.valueOf(((Ack) r6.msg).header.subType));
        aVar.put("body", ((Ack) r6.msg).body);
        aVar.put("data", ((Ack) r6.msg).data);
        aVar.put("context", r6.context);
        M m = r6.msg;
        invokeCallback(((Ack) m).header.messageId, ((Ack) m).statusCode(), aVar);
        Integer numValueOf = Integer.valueOf(((Ack) r6.msg).statusCode());
        M m2 = r6.msg;
        MsgLog.d(TAG, "callback:", numValueOf, ((Ack) m2).header.messageId, "subType:", Integer.valueOf(((Ack) m2).header.subType));
    }
}
