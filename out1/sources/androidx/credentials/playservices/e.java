package androidx.credentials.playservices;

import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class e implements xi1.e, yu1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f2151a;

    public /* synthetic */ e(l lVar) {
        this.f2151a = lVar;
    }

    public void accept(Object obj) {
        GalaxyPlaceOrderMainViewModel.i1(this.f2151a, obj);
    }

    public void onSuccess(Object obj) {
        HiddenActivity.handleCreatePublicKeyCredential$lambda$2$lambda$0(this.f2151a, obj);
    }
}
