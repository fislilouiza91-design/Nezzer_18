package com.alibaba.aliexpresshd.home.ui;

import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.huawei.hms.support.log.HMSLog;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class r0 implements zg0.c, com.google.firebase.components.d {
    public static void a(int i10, String str, String str2) {
        HMSLog.i(str2, str + i10);
    }

    public Object create(com.google.firebase.components.b bVar) {
        return FirebaseInstallationsRegistrar.a((com.google.firebase.components.q) bVar);
    }

    public void onConfigUpdate(String str, Map map) {
        t0.c(str, map);
    }
}
