package rp0;

import com.aliexpress.module.home.ahe.ahenode.HomeAHEAEImageViewWidgetNode;
import com.aliexpress.module.launcher.BaseInitApplication;
import t90.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c implements kv1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f67607b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f67606a = i12;
        this.f67607b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.f67606a) {
            case 0:
                return ((HomeAHEAEImageViewWidgetNode) this.f67607b).lambda$processCacheImageRender$2();
            default:
                return h.g((BaseInitApplication) this.f67607b);
        }
    }
}
