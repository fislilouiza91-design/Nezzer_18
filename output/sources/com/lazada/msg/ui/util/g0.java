package com.lazada.msg.ui.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public final class g0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "35105451")) {
            return (String) iSurgeon.surgeon$dispatch("35105451", new Object[0]);
        }
        try {
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs("message_emojis_rain_config");
            String str = configs != null ? configs.get("data") : null;
            return TextUtils.isEmpty(str) ? "{\"config\":[{\"key\":[\"Selamat Hari Raya\",\"Aidilfitri\",\"ready\",\"tersedia\",\"Mubarak\",\"Ramadan\",\"Puasa\"],\"url\":[\"https://sg-live.slatic.net/other/im/b9237d667fcf6201ddea929a789ec7cb.png\"]}]}" : str;
        } catch (Exception unused) {
            return "{\"config\":[{\"key\":[\"Selamat Hari Raya\",\"Aidilfitri\",\"ready\",\"tersedia\",\"Mubarak\",\"Ramadan\",\"Puasa\"],\"url\":[\"https://sg-live.slatic.net/other/im/b9237d667fcf6201ddea929a789ec7cb.png\"]}]}";
        }
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "388302230")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("388302230", new Object[0])).booleanValue();
        }
        try {
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs("message_emojis_rain_config");
            String strB = e.b();
            if (!TextUtils.isEmpty(strB)) {
                String str = configs != null ? configs.get("open") : null;
                if (TextUtils.isEmpty(str)) {
                    str = "[\"id\",\"my\"]";
                }
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() > 0) {
                    for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                        if (TextUtils.equals(strB.toLowerCase(), jSONArray.optString(i12).toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
