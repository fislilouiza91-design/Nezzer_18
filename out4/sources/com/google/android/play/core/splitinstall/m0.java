package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m0 implements Runnable {
    public final /* synthetic */ c a;
    public final /* synthetic */ g b;

    public m0(g gVar, c cVar) {
        this.b = gVar;
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l0 l0Var = this.b.b;
        c cVar = this.a;
        ArrayList arrayList = cVar.a;
        ArrayList arrayListH = g.h(cVar.b);
        Bundle bundle = new Bundle();
        bundle.putInt("session_id", 0);
        bundle.putInt(CommonConstant.KEY_STATUS, 5);
        bundle.putInt("error_code", 0);
        if (!arrayList.isEmpty()) {
            bundle.putStringArrayList("module_names", new ArrayList<>(arrayList));
        }
        if (!arrayListH.isEmpty()) {
            bundle.putStringArrayList("languages", new ArrayList<>(arrayListH));
        }
        bundle.putLong("total_bytes_to_download", 0L);
        bundle.putLong("bytes_downloaded", 0L);
        l0Var.e(d.m(bundle));
    }
}
