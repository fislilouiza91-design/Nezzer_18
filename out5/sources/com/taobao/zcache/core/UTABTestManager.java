package com.taobao.zcache.core;

import android.text.TextUtils;
import com.alibaba.ut.abtest.UTABTest;
import com.alibaba.ut.abtest.Variation;
import com.alibaba.ut.abtest.VariationSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class UTABTestManager {
    static boolean supportUTABTest = true;

    public static JSONObject getVariants(String str) {
        VariationSet<Variation> variationSetActivate;
        if (TextUtils.isEmpty(str) || (variationSetActivate = UTABTest.activate("AB_", str)) == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Variation variation : variationSetActivate) {
            try {
                String valueAsString = variation.getValueAsString("");
                if (!TextUtils.isEmpty(valueAsString)) {
                    jSONObject.put(variation.getName(), valueAsString);
                }
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }
}
