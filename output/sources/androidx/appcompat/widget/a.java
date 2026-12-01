package androidx.appcompat.widget;

import com.aliexpress.module.windvane.plugin.AEWVNavigator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements zg0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1264a;

    public /* synthetic */ a(int i12) {
        this.f1264a = i12;
    }

    public static int a(int i12, int i13, int i14, int i15) {
        return ((i12 - i13) / i14) + i15;
    }

    @Override // zg0.d
    public void onConfigUpdate(String str) {
        switch (this.f1264a) {
            case 1:
                com.aliexpress.module.home.v4.source.e.a(str);
                break;
            default:
                AEWVNavigator.lambda$initConfig$0(str);
                break;
        }
    }
}
