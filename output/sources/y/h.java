package y;

import android.taobao.windvane.config.WVConfigUpdateCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f73617a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f73618b = "0";

    public String getSnapshotN() {
        return this.f73618b;
    }

    public boolean getUpdateStatus() {
        return this.f73617a;
    }

    public void setSnapshotN(String str) {
        this.f73618b = str;
    }

    public void setUpdateStatus(boolean z12) {
        this.f73617a = z12;
    }

    public abstract void update(String str, WVConfigUpdateCallback wVConfigUpdateCallback);
}
