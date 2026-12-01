package rp0;

import com.aliexpress.module.home.ahe.ahenode.HomeAHEAEImageViewWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class f implements kv1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f67612b;

    public /* synthetic */ f(Object obj, int i12) {
        this.f67611a = i12;
        this.f67612b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.f67611a) {
            case 0:
                return HomeAHEAEImageViewWidgetNode.lambda$recordImage$7((Exception) this.f67612b);
            default:
                return ((com.aliexpress.android.aehome.ahe.ahenode.HomeAHEAEImageViewWidgetNode) this.f67612b).lambda$processCacheImageRender$0();
        }
    }
}
