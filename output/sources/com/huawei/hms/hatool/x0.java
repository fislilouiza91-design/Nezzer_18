package com.huawei.hms.hatool;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static x0 f47356c = new x0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f47357a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f47358b = b.i();

    public static x0 b() {
        return f47356c;
    }

    @TargetApi(24)
    public boolean a() {
        boolean zIsUserUnlocked;
        if (!this.f47357a) {
            Context context = this.f47358b;
            if (context == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                UserManager userManager = (UserManager) context.getSystemService(DictionaryKeys.V2_USER);
                if (userManager != null) {
                    zIsUserUnlocked = userManager.isUserUnlocked();
                } else {
                    this.f47357a = false;
                }
            } else {
                zIsUserUnlocked = true;
            }
            this.f47357a = zIsUserUnlocked;
        }
        return this.f47357a;
    }
}
