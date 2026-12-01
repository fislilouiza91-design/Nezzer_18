package com.uc.webview.internal.setup.component;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c0 extends w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49465c;

    public c0(ArrayList arrayList, int i12) {
        super(arrayList);
        this.f49465c = i12;
        this.f49630a[4] = Long.toString(i12);
        this.f49630a[5] = Long.toString(1L);
    }

    @Override // com.uc.webview.internal.setup.component.w
    public final String a() {
        StringBuilder sb2 = new StringBuilder("res: ");
        int i12 = this.f49465c;
        return aq0.a0.b(sb2, i12 == 0 ? "0" : f0.a(i12), AVFSCacheConstants.COMMA_SEP);
    }
}
