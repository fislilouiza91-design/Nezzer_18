package l51;

import com.aliexpress.module.windvane.plugin.AEWVPhoto;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class f implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f60540b;

    public /* synthetic */ f(Object obj, int i12) {
        this.f60539a = i12;
        this.f60540b = obj;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f60539a) {
            case 0:
                AEWVPhoto.m140uploadPhotoToFB$lambda0((AEWVPhoto) this.f60540b, businessResult);
                break;
            default:
                qi0.c.a((com.aliexpress.w.library.page.home.source.b) this.f60540b, businessResult);
                break;
        }
    }
}
