package androidx.profileinstaller;

import android.content.Context;
import com.aliexpress.module.home.ahe.aheevent.AHEAeSearchShadingExposeEventHandler;
import com.aliexpress.sky.user.util.AEWVPasskey;
import o61.f0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3251b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f3250a = i10;
        this.f3251b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3250a) {
            case 0:
                ProfileInstallerInitializer.lambda$writeInBackground$2((Context) this.f3251b);
                break;
            case 1:
                b30.c.a((b30.c) this.f3251b);
                break;
            case 2:
                com.alibaba.aliexpress.android.search.core.refine.f.b((com.alibaba.aliexpress.android.search.core.refine.f) this.f3251b);
                break;
            case 3:
                f0.a((AEWVPasskey.b) this.f3251b);
                break;
            default:
                AHEAeSearchShadingExposeEventHandler.a((Object[]) this.f3251b);
                break;
        }
    }
}
