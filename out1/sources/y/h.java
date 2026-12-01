package y;

import android.taobao.windvane.config.WVConfigUpdateCallback;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17013a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17014b = SplashScreen.track.spmD;

    public String getSnapshotN() {
        return this.f17014b;
    }

    public boolean getUpdateStatus() {
        return this.f17013a;
    }

    public void setSnapshotN(String str) {
        this.f17014b = str;
    }

    public void setUpdateStatus(boolean z10) {
        this.f17013a = z10;
    }

    public abstract void update(String str, WVConfigUpdateCallback wVConfigUpdateCallback);
}
