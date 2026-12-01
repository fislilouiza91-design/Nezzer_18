package com.taobao.android.riverlogger;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.message.orm_common.constant.tree.NodeModelKey;
import org.json.JSONException;
import org.json.JSONStringer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RVLInfo {
    private String _message;

    @Nullable
    public String errorCode;

    @Nullable
    public String errorMsg;

    @Nullable
    public String event;

    @Nullable
    public String ext;
    public boolean isStructured = false;

    @NonNull
    public RVLLevel level;

    @NonNull
    public String module;

    @Nullable
    public String parentId;
    public long timestamp;

    @Nullable
    public String traceId;

    public RVLInfo(@NonNull RVLLevel rVLLevel, @NonNull String str, long j12) {
        this.level = rVLLevel;
        this.module = str;
        this.timestamp = j12;
    }

    public String getMessage() {
        if (this._message == null) {
            if (this.isStructured) {
                try {
                    JSONStringer jSONStringerObject = new JSONStringer().object();
                    if (this.event != null) {
                        jSONStringerObject.key("event").value(this.event);
                    }
                    if (this.traceId != null) {
                        jSONStringerObject.key("id").value(this.traceId);
                    }
                    if (this.parentId != null) {
                        jSONStringerObject.key(NodeModelKey.PARENT_ID).value(this.parentId);
                    }
                    jSONStringerObject.key("time").value(this.timestamp);
                    if (this.errorCode != null) {
                        jSONStringerObject.key("errorCode").value(this.errorCode);
                    }
                    if (this.errorMsg != null) {
                        jSONStringerObject.key("errorMsg").value(this.errorMsg);
                    }
                    if (this.ext == null) {
                        jSONStringerObject.endObject();
                        this._message = jSONStringerObject.toString();
                    } else {
                        this._message = jSONStringerObject + ",\"ext\":" + this.ext + "}";
                    }
                } catch (JSONException unused) {
                }
            } else {
                this._message = this.ext;
            }
        }
        return this._message;
    }

    public boolean setEvent(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        this.event = str;
        return true;
    }

    public void setParentId(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.parentId = str;
    }

    public void setTraceId(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.traceId = str;
    }

    public boolean updateErrorCode(@Nullable Object obj) {
        String string;
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Number) {
                string = obj.toString();
            }
            return false;
        }
        string = (String) obj;
        if (!TextUtils.isEmpty(string) && !"0".contentEquals(string)) {
            this.errorCode = string;
            if (this.level.value <= RVLLevel.Warn.value) {
                return true;
            }
            this.level = RVLLevel.Error;
            return true;
        }
        return false;
    }
}
