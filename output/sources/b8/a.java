package b8;

import android.app.Application;
import com.alibaba.aliexpress.android.search.activate.nav.SearchAncFragment;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.android.placeorder.ui.header.PlaceOrderHeaderView;
import com.aliexpress.app.init.tasks.InitEmojiCompat;
import com.google.firebase.messaging.FirebaseMessaging;
import com.taobao.android.job.core.DAGTaskChain;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5672b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f5671a = i12;
        this.f5672b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5671a) {
            case 0:
                SearchAncFragment.H2((SearchAncFragment) this.f5672b);
                break;
            case 1:
                AIProductDetailFragment.E2((AIProductDetailFragment) this.f5672b);
                break;
            case 2:
                InitEmojiCompat.onExcute$lambda$1$lambda$0((Application) this.f5672b);
                break;
            case 3:
                ((FirebaseMessaging) this.f5672b).lambda$new$3();
                break;
            case 4:
                pr0.a.a((DAGTaskChain) this.f5672b);
                break;
            default:
                PlaceOrderHeaderView.m60setupFlipper$lambda4((PlaceOrderHeaderView) this.f5672b);
                break;
        }
    }
}
