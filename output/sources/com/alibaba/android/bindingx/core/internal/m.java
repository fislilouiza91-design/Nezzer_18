package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f11202c;

    public m(String str, String str2, JSONObject jSONObject) {
        this.f11200a = str;
        this.f11201b = str2;
        this.f11202c = jSONObject;
    }

    public static boolean a(@Nullable m mVar) {
        if (mVar == null) {
            return false;
        }
        String str = mVar.f11201b;
        return ((TextUtils.isEmpty(str) || "{}".equals(str)) && mVar.f11202c == null) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            String str = mVar.f11200a;
            String str2 = this.f11200a;
            if (str2 == null ? str != null : !str2.equals(str)) {
                return false;
            }
            String str3 = mVar.f11201b;
            String str4 = this.f11201b;
            if (str4 != null) {
                return str4.equals(str3);
            }
            if (str3 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f11200a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f11201b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
