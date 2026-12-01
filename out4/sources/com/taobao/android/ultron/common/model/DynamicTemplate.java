package com.taobao.android.ultron.common.model;

import aq0.a0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.facebook.AuthenticationTokenClaims;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DynamicTemplate {
    public String containerType;
    public String md5;
    public String name;
    public JSONArray type;
    public String url;
    public String version;

    public DynamicTemplate() {
    }

    public String toString() {
        if (("DynamicTemplate [type=" + this.type) != null) {
            return this.type.toJSONString();
        }
        StringBuilder sb = new StringBuilder("null, containerType=");
        sb.append(this.containerType);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", version=");
        return a0.b(sb, this.version, "]");
    }

    public DynamicTemplate(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.type = jSONObject.getJSONArray("type");
            this.containerType = jSONObject.getString(ProtocolConst.KEY_CONTAINER_TYPE);
            this.name = jSONObject.getString(AuthenticationTokenClaims.JSON_KEY_NAME);
            this.url = jSONObject.getString("url");
            this.version = jSONObject.getString("version");
            this.md5 = jSONObject.getString("md5");
        }
    }
}
