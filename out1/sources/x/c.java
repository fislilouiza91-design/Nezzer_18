package x;

import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.config.WVConfigUpdateCallback;
import android.text.TextUtils;
import y.h;
import y.i;
import y.l;
import y.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends h {
    @Override // y.h
    public final void update(String str, WVConfigUpdateCallback wVConfigUpdateCallback) {
        l lVarA = l.a();
        String snapshotN = getSnapshotN();
        lVarA.getClass();
        if (TextUtils.isEmpty(str)) {
            str = WVConfigManager.c().b("2", q.f17038i, i.b(), snapshotN);
        }
        android.taobao.windvane.connect.b bVarC = android.taobao.windvane.connect.b.c();
        android.taobao.windvane.config.d dVar = new android.taobao.windvane.config.d(lVarA, wVConfigUpdateCallback, str);
        bVarC.getClass();
        android.taobao.windvane.connect.b.a(str, dVar);
    }
}
