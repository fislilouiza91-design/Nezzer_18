package com.facebook.appevents.integrity;

import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.o;
import com.facebook.internal.p0;
import com.facebook.p;
import java.util.HashMap;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    public static boolean b;

    @NotNull
    public static final e a = new e();

    @NotNull
    public static HashSet<String> c = new HashSet<>();

    @NotNull
    public static HashMap d = new HashMap();

    public final void a() {
        int length;
        HashSet<String> hashSetF;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
            int i = 0;
            o oVarH = FetchedAppSettingsManager.h(p.b(), false);
            if (oVarH == null) {
                return;
            }
            try {
                c = new HashSet<>();
                d = new HashMap();
                JSONArray jSONArray = oVarH.t;
                if (jSONArray == null || jSONArray.length() == 0 || (length = jSONArray.length()) <= 0) {
                    return;
                }
                while (true) {
                    int i2 = i + 1;
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    boolean zHas = jSONObject.has("key");
                    boolean zHas2 = jSONObject.has("value");
                    if (zHas && zHas2) {
                        String string = jSONObject.getString("key");
                        JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                        if (string != null && jSONArray2 != null && (hashSetF = p0.f(jSONArray2)) != null) {
                            if (string.equals("_MTSDK_Default_")) {
                                c = hashSetF;
                            } else {
                                d.put(string, hashSetF);
                            }
                        }
                    }
                    if (i2 >= length) {
                        return;
                    } else {
                        i = i2;
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
