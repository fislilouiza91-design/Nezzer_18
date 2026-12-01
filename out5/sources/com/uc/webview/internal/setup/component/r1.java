package com.uc.webview.internal.setup.component;

import android.content.Context;
import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.KeyIdMap;
import com.uc.webview.base.io.PathUtils;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r1 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final int f;
    public final File g;

    public r1(String str, int i, int i2, String str2, String str3) {
        this.a = str;
        this.b = i;
        this.c = i2;
        Context context = EnvInfo.getContext();
        this.f = KeyIdMap.getId(str + "Dir");
        HashMap map = PathUtils.a;
        this.g = new File(com.uc.webview.base.io.h.a(new File(PathUtils.getDirRoot(context), "cpn")), str);
        if (i2 != 1) {
            this.d = "";
            this.e = "";
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            str = str2.replace("${NAME}", str).replace("${ARCH}", EnvInfo.is64Bit() ? "Arm64" : "Arm32");
        }
        this.d = str;
        this.e = (str3 + "/" + str).toLowerCase();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("/");
        sb.append(this.b);
        if (this.c == 1) {
            str = "/" + this.d;
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }
}
