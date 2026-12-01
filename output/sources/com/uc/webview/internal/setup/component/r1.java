package com.uc.webview.internal.setup.component;

import android.content.Context;
import android.text.TextUtils;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.KeyIdMap;
import com.uc.webview.base.io.PathUtils;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f49593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f49595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f49596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f49597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final File f49598g;

    public r1(String str, int i12, int i13, String str2, String str3) {
        this.f49592a = str;
        this.f49593b = i12;
        this.f49594c = i13;
        Context context = EnvInfo.getContext();
        this.f49597f = KeyIdMap.getId(str + "Dir");
        HashMap map = PathUtils.f49174a;
        this.f49598g = new File(com.uc.webview.base.io.h.a(new File(PathUtils.getDirRoot(context), "cpn")), str);
        if (i13 != 1) {
            this.f49595d = "";
            this.f49596e = "";
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            str = str2.replace("${NAME}", str).replace("${ARCH}", EnvInfo.is64Bit() ? "Arm64" : "Arm32");
        }
        this.f49595d = str;
        this.f49596e = (str3 + MMYYInputEditText.Separator + str).toLowerCase();
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f49592a);
        sb2.append(MMYYInputEditText.Separator);
        sb2.append(this.f49593b);
        if (this.f49594c == 1) {
            str = MMYYInputEditText.Separator + this.f49595d;
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }
}
