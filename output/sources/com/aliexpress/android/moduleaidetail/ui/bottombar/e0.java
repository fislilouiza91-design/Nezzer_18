package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e0 f21144a = new e0();

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    @NotNull
    public final String a(int i12, @Nullable JSONObject jSONObject) {
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "40304143")) {
            return (String) iSurgeon.surgeon$dispatch("40304143", new Object[]{this, Integer.valueOf(i12), jSONObject});
        }
        String str = null;
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("i18n") : null;
        String str2 = "Added";
        if (jSONObject2 == null || (string2 = jSONObject2.getString("Added")) == null) {
            if (jSONObject2 != null && (string = jSONObject2.getString("Add_to_cart")) != null && string.length() > 0) {
                str = string;
            }
            if (str != null) {
                str2 = str;
            }
        } else {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 == null) {
                if (jSONObject2 != null) {
                    str = string;
                }
                if (str != null) {
                    str2 = str;
                }
            } else {
                str2 = string2;
            }
        }
        return str2 + " (" + i12 + ')';
    }

    @Nullable
    public final String b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-199749819")) {
            return (String) iSurgeon.surgeon$dispatch("-199749819", new Object[]{this, Integer.valueOf(i12)});
        }
        if (i12 <= 0) {
            return null;
        }
        return String.valueOf(i12);
    }
}
