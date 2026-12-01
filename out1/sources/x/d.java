package x;

import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.config.WVConfigUpdateCallback;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.model.Log;
import y.h;
import y.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends h {
    @Override // y.h
    public final void update(String str, WVConfigUpdateCallback wVConfigUpdateCallback) {
        y.f fVarA = y.f.a();
        String snapshotN = getSnapshotN();
        fVarA.getClass();
        if (TextUtils.isEmpty(str)) {
            str = WVConfigManager.c().b("1", y.f.f16985a.f16987a, i.b(), snapshotN);
            if (Log.DEFAULT_PRIORITY.equals(y.a.f16948m)) {
                str = WVConfigManager.c().b("1", SplashScreen.track.spmD, i.b(), snapshotN);
            }
        }
        android.taobao.windvane.connect.b bVarC = android.taobao.windvane.connect.b.c();
        android.taobao.windvane.config.a aVar = new android.taobao.windvane.config.a(fVarA, wVConfigUpdateCallback, str);
        bVarC.getClass();
        android.taobao.windvane.connect.b.a(str, aVar);
    }
}
