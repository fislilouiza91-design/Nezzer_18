package com.aliexpress.adc.prefetch.html;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Pattern a = Pattern.compile("\\$\\{(env|cookie)(\\.(\\w|-)+)?\\}");
    public final Map<String, String> b = ir.c.a().h();

    public final String a(String str) {
        String str2;
        Map<String, String> map = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480273034")) {
            return (String) iSurgeon.surgeon$dispatch("480273034", new Object[]{this, str});
        }
        if (str == null || str.length() <= 3) {
            com.aliexpress.adc.utils.d.l("DataPrefetch datasource error");
            return InitSecurityBridge.BLANK_STRING;
        }
        String string = null;
        try {
            String[] strArrSplit = str.substring(2, str.length() - 1).split("\\.");
            if (strArrSplit.length == 2) {
                String str3 = strArrSplit[0];
                String str4 = strArrSplit[1];
                if (str3 != null && str4 != null && map.containsKey(str4) && (str2 = map.get(str4)) != null) {
                    string = str2.toString();
                }
            }
            return string == null ? InitSecurityBridge.BLANK_STRING : string;
        } catch (Throwable th) {
            com.aliexpress.adc.utils.d.k(th);
            return null;
        }
    }

    public final JSONObject b(JSONObject jSONObject) {
        Object value;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "111370081")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("111370081", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            for (Map.Entry entry : jSONObject.entrySet()) {
                String str = (String) entry.getKey();
                if (!TextUtils.isEmpty(str) && (value = entry.getValue()) != null) {
                    if (value instanceof String) {
                        jSONObject2.put(str, c(value.toString()));
                    } else if (value instanceof JSONObject) {
                        jSONObject2.put(str, b((JSONObject) value));
                    } else {
                        com.aliexpress.adc.utils.d.i("EnvTemplateParser", "unsupported type");
                    }
                }
            }
        } catch (Throwable th) {
            com.aliexpress.adc.utils.d.k(th);
        }
        return jSONObject2;
    }

    public final String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304506353")) {
            return (String) iSurgeon.surgeon$dispatch("1304506353", new Object[]{this, str});
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            Matcher matcher = this.a.matcher(str);
            while (matcher.find()) {
                String strA = a(matcher.group());
                if (strA == null) {
                    strA = InitSecurityBridge.BLANK_STRING;
                }
                matcher.appendReplacement(stringBuffer, strA);
            }
            matcher.appendTail(stringBuffer);
        } catch (Throwable th) {
            com.aliexpress.adc.utils.d.k(th);
        }
        return stringBuffer.toString();
    }
}
