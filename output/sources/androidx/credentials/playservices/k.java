package androidx.credentials.playservices;

import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class k implements xi1.d, yu1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f2687a;

    public /* synthetic */ k(Object obj) {
        this.f2687a = obj;
    }

    @Override // xi1.d
    public void onFailure(Exception exc) {
        HiddenActivity.handleBeginSignIn$lambda$10$lambda$9((HiddenActivity) this.f2687a, exc);
    }

    @Override // yu1.i
    public boolean test(Object obj) {
        return GalaxyPlaceOrderMainViewModel.V0((GalaxyPlaceOrderMainViewModel) this.f2687a, obj);
    }
}
