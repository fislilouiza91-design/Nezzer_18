package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzoj;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class t0 implements d3 {
    public static final /* synthetic */ t0 a = new t0();

    public static String a(String str, String[] strArr, String[] strArr2) {
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i = 0; i < iMin; i++) {
            String str2 = strArr[i];
            if ((str == null && str2 == null) || (str != null && str.equals(str2))) {
                return strArr2[i];
            }
        }
        return null;
    }

    public static String b(Context context, String str) {
        com.google.android.gms.common.internal.g.i(context);
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(str)) {
            str = r4.a(context);
        }
        int identifier = resources.getIdentifier("google_app_id", "string", str);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.d3
    public Object zza() {
        List list = g3.a;
        return Integer.valueOf((int) zzoj.zzi());
    }
}
