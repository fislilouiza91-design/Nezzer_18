package com.iap.ac.android.common.container.js.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class JSBridgeMessageToWeb {
    private static final String TYPE_CALL = "call";
    private static final String TYPE_CALL_BACK = "callback";
    public String clientId;
    public String func;
    public String msgType = TYPE_CALL_BACK;
    public JSONObject param;

    public JSBridgeMessageToWeb(JSBridgeMessageToNative jSBridgeMessageToNative) {
        this.clientId = jSBridgeMessageToNative.clientId;
        this.func = jSBridgeMessageToNative.func;
    }
}
