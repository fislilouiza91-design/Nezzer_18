package com.aliexpress.android.aeflash.reach;

import androidx.room.TypeConverter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.utils.e;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class Converters {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @TypeConverter
    public static JSONObject fromDataString(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959097191")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-959097191", new Object[]{str});
        }
        if (str != null) {
            try {
                return new JSONObject(str);
            } catch (Exception e12) {
                e.f17641a.a("Converters", "on Convert: ".concat(str), e12);
            }
        }
        return null;
    }

    @TypeConverter
    public static String toDataString(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494852946")) {
            return (String) iSurgeon.surgeon$dispatch("1494852946", new Object[]{jSONObject});
        }
        if (jSONObject != null) {
            try {
                return jSONObject.toString();
            } catch (Exception e12) {
                e.f17641a.a("Converters", "on Convert: " + jSONObject, e12);
            }
        }
        return null;
    }
}
