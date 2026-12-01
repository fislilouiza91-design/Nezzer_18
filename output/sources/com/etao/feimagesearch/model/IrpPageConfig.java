package com.etao.feimagesearch.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xf1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IrpPageConfig implements Serializable {
    private static final String LOG_TAG = "IrpPageConfig";
    public HashMap<String, String> args;
    public boolean degrade;
    public String h5Url;
    public String weexUrl;

    @Nullable
    public static IrpPageConfig createFromJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            IrpPageConfig irpPageConfig = new IrpPageConfig();
            irpPageConfig.weexUrl = jSONObject.optString("weexUrl");
            irpPageConfig.h5Url = jSONObject.optString("h5Url");
            irpPageConfig.degrade = jSONObject.optBoolean("degrade", false);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(UTDataCollectorNodeColumn.ARGS);
            if (jSONObjectOptJSONObject != null) {
                irpPageConfig.args = new HashMap<>();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    irpPageConfig.args.put(next, jSONObjectOptJSONObject.getString(next));
                }
            }
            return irpPageConfig;
        } catch (Exception unused) {
            e.b(LOG_TAG, "Error Json for IrpPageConfig");
            return null;
        }
    }

    @NonNull
    public String toJsonString() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(this.weexUrl)) {
                jSONObject.put("weexUrl", this.weexUrl);
            }
            if (!TextUtils.isEmpty(this.h5Url)) {
                jSONObject.put("h5Url", this.h5Url);
            }
            jSONObject.put("degrade", this.degrade);
            if (this.args != null) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, String> entry : this.args.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put(UTDataCollectorNodeColumn.ARGS, jSONObject2);
            }
            return jSONObject.toString();
        } catch (JSONException e12) {
            e12.printStackTrace();
            return "";
        }
    }
}
