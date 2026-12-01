package com.taobao.android.abilitykit.ability.pop.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.utils.JsonUtil;
import com.taobao.android.abilitykit.utils.Utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AKPopParams {
    public static final String KEY_POP_ID = "popId";
    public String bizId;
    public JSONObject content;
    public JSONObject extConfig;
    public String gravity;
    private JSONObject params;

    @NonNull
    public AKPopConfig popConfig;
    public String popId;

    @NonNull
    public String url;

    public AKPopParams(@Nullable JSONObject jSONObject) {
        this.params = jSONObject;
        this.popConfig = AKPopConfig.initWithJson(JsonUtil.getJSONObject(jSONObject, "popConfig", null));
        String string = JsonUtil.getString(jSONObject, KEY_POP_ID, null);
        this.popId = string;
        if (TextUtils.isEmpty(string)) {
            this.popId = String.valueOf(System.currentTimeMillis());
        }
        this.gravity = JsonUtil.getString(jSONObject, "gravity", null);
        String string2 = JsonUtil.getString(jSONObject, "url", "");
        this.url = string2;
        this.url = Utils.assembleUrlParams(string2, JsonUtil.getJSONObject(jSONObject, "queryParams", null));
        this.bizId = JsonUtil.getString(jSONObject, "bizId", "");
        this.content = JsonUtil.getJSONObject(jSONObject, "content", null);
        this.extConfig = JsonUtil.getJSONObject(jSONObject, "extConfig", null);
    }

    public JSONObject getParams() {
        return this.params;
    }
}
