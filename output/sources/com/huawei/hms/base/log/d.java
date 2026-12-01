package com.huawei.hms.base.log;

import android.content.Context;
import com.huawei.hms.support.log.HMSExtLogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HMSExtLogger f46904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f46905b;

    public d(HMSExtLogger hMSExtLogger) {
        this.f46904a = hMSExtLogger;
    }

    @Override // com.huawei.hms.base.log.b
    public void a(Context context, String str) {
        b bVar = this.f46905b;
        if (bVar != null) {
            bVar.a(context, str);
        }
    }

    @Override // com.huawei.hms.base.log.b
    public void a(b bVar) {
        this.f46905b = bVar;
    }

    @Override // com.huawei.hms.base.log.b
    public void a(String str, int i12, String str2, String str3) {
        HMSExtLogger hMSExtLogger = this.f46904a;
        if (hMSExtLogger != null) {
            if (i12 == 3) {
                hMSExtLogger.d(str2, str3);
            } else if (i12 == 4) {
                hMSExtLogger.i(str2, str3);
            } else if (i12 != 5) {
                hMSExtLogger.e(str2, str3);
            } else {
                hMSExtLogger.w(str2, str3);
            }
        }
        b bVar = this.f46905b;
        if (bVar != null) {
            bVar.a(str, i12, str2, str3);
        }
    }
}
