package com.ta.audid.store;

import android.content.Context;
import android.taobao.windvane.jsbridge.c;
import com.ta.audid.Variables;
import com.ta.audid.collect.DeviceFPCollect;
import com.ta.audid.upload.UtdidKeyFile;
import com.ta.utdid2.android.utils.StringUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UtdidContentBuilder {
    private static final String BODY = "{\"type\":\"%s\",\"timestamp\":%s,\"data\":%s}";
    public static final String TYPE_AUDID = "audid";
    public static final String TYPE_FP = "fp";

    private static String buildAudidDataJsonString(String str, String str2, String str3, String str4) {
        HashMap mapA = c.a("audid", str2, "utdid", str);
        mapA.put("appkey", str3);
        mapA.put(Module.MODULE_APPNAME, str4);
        return new JSONObject(StringUtils.sortMapByKey(mapA)).toString();
    }

    private static String buildFPDataJsonString(String str, String str2, String str3) {
        HashMap mapA = c.a("utdid", str, "appkey", str2);
        mapA.put(Module.MODULE_APPNAME, str3);
        mapA.put(Module.MODULE_FP_INFO, DeviceFPCollect.getFPInfo(Variables.getInstance().getContext()));
        return new JSONObject(mapA).toString();
    }

    public static String buildUDID(String str) {
        Context context = Variables.getInstance().getContext();
        if (context == null) {
            return "";
        }
        return StringUtils.getStringWithoutBlank("{\"type\":\"audid\",\"timestamp\":" + Variables.getInstance().getCurrentTimeMillisString() + ",\"data\":" + buildAudidDataJsonString(str, UtdidKeyFile.readAudidFile(), "", context.getPackageName()) + "}");
    }

    public static String buildUtdidFp(String str) {
        Context context = Variables.getInstance().getContext();
        if (context == null) {
            return "";
        }
        return StringUtils.getStringWithoutBlank("{\"type\":\"fp\",\"timestamp\":" + Variables.getInstance().getCurrentTimeMillisString() + ",\"data\":" + buildFPDataJsonString(str, "", context.getPackageName()) + "}");
    }
}
