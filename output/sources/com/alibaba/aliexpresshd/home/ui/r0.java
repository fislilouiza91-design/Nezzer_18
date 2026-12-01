package com.alibaba.aliexpresshd.home.ui;

import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.huawei.hms.support.log.HMSLog;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class r0 implements zg0.c, com.google.firebase.components.d {
    public static void a(int i12, String str, String str2) {
        HMSLog.i(str2, str + i12);
    }

    @Override // com.google.firebase.components.d
    public Object create(com.google.firebase.components.b bVar) {
        return FirebaseInstallationsRegistrar.lambda$getComponents$0((com.google.firebase.components.q) bVar);
    }

    @Override // zg0.c
    public void onConfigUpdate(String str, Map map) {
        t0.c(str, map);
    }
}
