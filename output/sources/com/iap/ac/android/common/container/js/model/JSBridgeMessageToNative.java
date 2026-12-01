package com.iap.ac.android.common.container.js.model;

import aq0.a0;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class JSBridgeMessageToNative {
    public String clientId;
    public String func;
    public String msgType;
    public JSONObject param;

    public String toString() {
        StringBuilder sb2 = new StringBuilder("JSBridgeMessageToNative{func='");
        sb2.append(this.func);
        sb2.append("', param=");
        sb2.append(this.param);
        sb2.append(", msgType='");
        sb2.append(this.msgType);
        sb2.append("', clientId='");
        return a0.b(sb2, this.clientId, "'}");
    }
}
