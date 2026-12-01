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
        StringBuilder sb = new StringBuilder("JSBridgeMessageToNative{func='");
        sb.append(this.func);
        sb.append("', param=");
        sb.append(this.param);
        sb.append(", msgType='");
        sb.append(this.msgType);
        sb.append("', clientId='");
        return a0.b(sb, this.clientId, "'}");
    }
}
