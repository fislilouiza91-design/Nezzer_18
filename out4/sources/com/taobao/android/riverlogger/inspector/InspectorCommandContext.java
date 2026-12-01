package com.taobao.android.riverlogger.inspector;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class InspectorCommandContext {
    private int _msgId;
    private final String _name;
    private final JSONObject _params;
    private final String _sessionId;

    public InspectorCommandContext(@NonNull String str, int i, @Nullable String str2, @NonNull JSONObject jSONObject) {
        this._name = str;
        this._msgId = i;
        this._sessionId = str2;
        this._params = jSONObject;
    }

    public void callbackFailed(int i, @NonNull String str) {
        callbackFailed(i, str, MessagePriority.Normal);
    }

    public void callbackSuccess() {
        callbackSuccess(null, MessagePriority.Normal);
    }

    public void finalize() throws Throwable {
        Channel channelCurrent;
        if (this._msgId >= 0 && (channelCurrent = ChannelManager.current()) != null) {
            channelCurrent.callbackMethod(this._msgId, this._sessionId, null, MessagePriority.Normal);
        }
        super.finalize();
    }

    @NonNull
    public String getName() {
        return this._name;
    }

    @NonNull
    public JSONObject getParams() {
        return this._params;
    }

    public String getSessionId() {
        return this._sessionId;
    }

    public void callbackFailed(int i, @NonNull String str, MessagePriority messagePriority) {
        if (this._msgId < 0) {
            return;
        }
        Channel channelCurrent = ChannelManager.current();
        if (channelCurrent != null) {
            channelCurrent.callbackMethod(this._msgId, this._sessionId, ChannelProtocol.getError(i, str), messagePriority);
        }
        this._msgId = -1;
    }

    public void callbackSuccess(@Nullable JSONObject jSONObject) {
        callbackSuccess(jSONObject, MessagePriority.Normal);
    }

    public void callbackSuccess(@Nullable JSONObject jSONObject, MessagePriority messagePriority) {
        if (this._msgId < 0) {
            return;
        }
        Channel channelCurrent = ChannelManager.current();
        if (channelCurrent != null) {
            if (jSONObject == null) {
                channelCurrent.callbackMethod(this._msgId, this._sessionId, null, messagePriority);
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", jSONObject);
                    channelCurrent.callbackMethod(this._msgId, this._sessionId, jSONObject2, messagePriority);
                } catch (JSONException unused) {
                }
            }
        }
        this._msgId = -1;
    }
}
