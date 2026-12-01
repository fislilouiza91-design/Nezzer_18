package com.uc.webview.internal.setup;

import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.io.PathUtils;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f {
    public final String a;
    public final int b;
    public final File c;
    public final File d;

    public f(File file) {
        this.c = file;
        HashMap map = PathUtils.a;
        String str = ".ncd" + GlobalSettings.getStringValue(237);
        this.a = str;
        int i = 1;
        int i2 = 1;
        while (true) {
            if (i2 > 3) {
                i2 = 4;
                break;
            }
            File file2 = this.c;
            StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(str, "_");
            sbB.append(String.valueOf(i2));
            if (!new File(file2, sbB.toString()).exists()) {
                break;
            } else {
                i2++;
            }
        }
        String str2 = this.a;
        File file3 = this.c;
        StringBuilder sbB2 = android.taobao.windvane.extra.uc.v.b(str2, "_");
        sbB2.append(String.valueOf(i2));
        File file4 = new File(file3, sbB2.toString());
        String str3 = "index:" + String.valueOf(i2);
        if (file4.exists() && file4.lastModified() + 3600000 < System.currentTimeMillis()) {
            Log.d("NCD", "CFlag: expired and reset");
            str3 = str3 + ", expired";
            Log.d("NCD", "CFlag: clear");
            for (int i3 = 1; i3 <= 3; i3++) {
                String str4 = this.a;
                File file5 = this.c;
                StringBuilder sbB3 = android.taobao.windvane.extra.uc.v.b(str4, "_");
                sbB3.append(String.valueOf(i3));
                com.uc.webview.base.io.h.b(new File(file5, sbB3.toString()), "NCD-c");
            }
            String str5 = this.a;
            File file6 = this.c;
            StringBuilder sbB4 = android.taobao.windvane.extra.uc.v.b(str5, "_");
            sbB4.append(String.valueOf(1));
            file4 = new File(file6, sbB4.toString());
        } else {
            i = i2;
        }
        this.b = i;
        this.d = file4;
        Log.d("NCD", "CFlag: " + file4.getAbsolutePath());
        com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("ucbsNCDFlag", str3));
    }
}
