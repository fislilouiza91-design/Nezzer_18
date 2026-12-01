package androidx.profileinstaller;

import android.content.Context;
import com.aliexpress.module.home.ahe.aheevent.AHEAeSearchShadingExposeEventHandler;
import com.aliexpress.sky.user.util.AEWVPasskey;
import o61.f0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3779b;

    public /* synthetic */ i(Object obj, int i12) {
        this.f3778a = i12;
        this.f3779b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3778a) {
            case 0:
                ProfileInstallerInitializer.lambda$writeInBackground$2((Context) this.f3779b);
                break;
            case 1:
                b30.c.a((b30.c) this.f3779b);
                break;
            case 2:
                com.alibaba.aliexpress.android.search.core.refine.f.b((com.alibaba.aliexpress.android.search.core.refine.f) this.f3779b);
                break;
            case 3:
                f0.a((AEWVPasskey.b) this.f3779b);
                break;
            default:
                AHEAeSearchShadingExposeEventHandler.lambda$track$8((Object[]) this.f3779b);
                break;
        }
    }
}
