package com.ta.utdid2.device;

import android.content.Context;
import android.text.TextUtils;
import com.ta.audid.Variables;
import com.ta.audid.upload.HttpResponse;
import com.ta.audid.upload.UtdidKeyFile;
import com.ta.audid.utils.UtdidLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UtdidResponse {
    public static boolean response(HttpResponse httpResponse) throws Throwable {
        String str;
        JSONObject jSONObject;
        try {
            str = new String(httpResponse.data, "UTF-8");
        } catch (Exception e) {
            UtdidLogger.d("", e);
            str = "";
        }
        if (!HttpResponse.checkSignature(str, httpResponse.signature)) {
            return false;
        }
        int i = -1;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            i = jSONObject2.has("code") ? jSONObject2.getInt("code") : -1;
            if (jSONObject2.has("data") && (jSONObject = jSONObject2.getJSONObject("data")) != null) {
                if (jSONObject.has("audid")) {
                    String string = jSONObject.getString("audid");
                    if (!TextUtils.isEmpty(string)) {
                        UtdidKeyFile.writeAudidFile(string);
                    }
                }
                if (jSONObject.has("utdid")) {
                    String string2 = jSONObject.getString("utdid");
                    if (UTUtdid.isValidUtdid(string2)) {
                        Context context = Variables.getInstance().getContext();
                        UtdidKeyFile.writeAppUtdidFile(string2);
                        UtdidKeyFile.writeUtdidToSettings(context, string2);
                        UtdidKeyFile.writeSdcardUtdidFile(string2);
                    }
                }
            }
            UtdidLogger.d("BizResponse", "content", str);
        } catch (JSONException e2) {
            UtdidLogger.d("", e2.toString());
        }
        return i >= 0 && i != 10012;
    }
}
