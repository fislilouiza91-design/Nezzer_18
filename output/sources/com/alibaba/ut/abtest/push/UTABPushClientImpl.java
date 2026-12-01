package com.alibaba.ut.abtest.push;

import androidx.annotation.Keep;
import com.alibaba.ut.abtest.internal.util.FileUtils;
import dp.a;
import dp.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Keep
public class UTABPushClientImpl implements UTABPushClient {
    public void cancelSyncCrowd() {
        a.b().getClass();
        a.a();
    }

    public void destory() {
        c.h().d();
    }

    public void initialize(UTABPushConfiguration uTABPushConfiguration) {
        try {
            FileUtils.deleteFile(ep.a.c().b());
        } catch (Exception unused) {
        }
        a.b().getClass();
        a.c();
        c.h().i();
    }

    public boolean isCrowd(String str) {
        a.b().getClass();
        return a.d(str);
    }

    public void syncExperiments(boolean z12) {
        c.h().a(z12, true, z12);
    }

    public void syncWhitelist(boolean z12) {
        c.h().c(z12);
    }
}
