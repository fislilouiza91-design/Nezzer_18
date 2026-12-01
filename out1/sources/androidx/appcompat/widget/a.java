package androidx.appcompat.widget;

import com.aliexpress.module.windvane.plugin.AEWVNavigator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements zg0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f736a;

    public static int a(int i10, int i11, int i12, int i13) {
        return ((i10 - i11) / i12) + i13;
    }

    public void onConfigUpdate(String str) {
        switch (this.f736a) {
            case 1:
                com.aliexpress.module.home.v4.source.e.a(str);
                break;
            default:
                AEWVNavigator.a(str);
                break;
        }
    }
}
