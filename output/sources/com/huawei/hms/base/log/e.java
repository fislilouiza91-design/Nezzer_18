package com.huawei.hms.base.log;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f46906a;

    @Override // com.huawei.hms.base.log.b
    public void a(Context context, String str) {
        b bVar = this.f46906a;
        if (bVar != null) {
            bVar.a(context, str);
        }
    }

    @Override // com.huawei.hms.base.log.b
    public void a(b bVar) {
        this.f46906a = bVar;
    }

    @Override // com.huawei.hms.base.log.b
    public void a(String str, int i12, String str2, String str3) {
        b bVar = this.f46906a;
        if (bVar != null) {
            bVar.a(str, i12, str2, str3);
        }
    }
}
