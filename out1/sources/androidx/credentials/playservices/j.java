package androidx.credentials.playservices;

import com.alibaba.global.payment.ui.viewmodel.PaymentAddCardViewModel;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements xi1.e, ym.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2158b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f2157a = i10;
        this.f2158b = obj;
    }

    public EventStatus U(xm.a aVar) {
        switch (this.f2157a) {
            case 1:
                return PaymentAddCardViewModel.X0((PaymentAddCardViewModel) this.f2158b, aVar);
            default:
                return OpenBindCardFragment.n3((OpenBindCardFragment) this.f2158b, aVar);
        }
    }

    public void onSuccess(Object obj) {
        HiddenActivity.handleBeginSignIn$lambda$10$lambda$8((l) this.f2158b, obj);
    }
}
