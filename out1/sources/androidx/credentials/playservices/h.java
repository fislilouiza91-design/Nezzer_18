package androidx.credentials.playservices;

import com.alibaba.aliexpress.android.search.activate.net.ActivateRepository;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;
import uu1.m;
import uu1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class h implements xi1.d, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2155b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f2154a = i10;
        this.f2155b = obj;
    }

    public void onFailure(Exception exc) {
        HiddenActivity.handleCreatePassword$lambda$14$lambda$13((HiddenActivity) this.f2155b, exc);
    }

    public void subscribe(m mVar) {
        switch (this.f2154a) {
            case 1:
                ActivateRepository.a((ActivateRepository) this.f2155b, mVar);
                break;
            default:
                GalaxyPlaceOrderMainViewModel.f1(mVar, (bx0.c) this.f2155b);
                break;
        }
    }
}
