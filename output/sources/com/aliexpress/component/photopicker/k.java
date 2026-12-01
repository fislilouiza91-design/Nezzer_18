package com.aliexpress.component.photopicker;

import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Uri a(Context context) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-755999343")) {
            return (Uri) iSurgeon.surgeon$dispatch("-755999343", new Object[]{context});
        }
        if (context.getExternalCacheDir() == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getExternalCacheDir().getPath());
        sb2.append("/temp/");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1621900717")) {
            string = (String) iSurgeon2.surgeon$dispatch("-1621900717", new Object[]{context});
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
            int length = 29 - string2.length();
            String strValueOf = String.valueOf(System.currentTimeMillis());
            if (length > 0 && strValueOf.length() > length) {
                strValueOf = strValueOf.substring(strValueOf.length() - length);
            }
            stringBuffer.append(string2);
            stringBuffer.append(strValueOf);
            stringBuffer.append(".jpg");
            string = stringBuffer.toString();
        }
        sb2.append(string);
        File file = new File(sb2.toString());
        File file2 = new File(file.getParent());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return Uri.fromFile(file);
    }
}
