package kh;

import android.content.Context;
import android.telephony.SubscriptionManager;
import ph.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends SubscriptionManager.OnSubscriptionsChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14456a;

    public d(Context context) {
        this.f14456a = context;
    }

    @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
    public final void onSubscriptionsChanged() {
        super.onSubscriptionsChanged();
        ph.e.f("NetworkOperatorUtil", "onSubscriptionsChanged");
        c.b(this.f14456a);
        ph.e.f("NetworkOperatorUtil", "CurrentNetworkOperator", c.f14453a);
        Context context = this.f14456a;
        synchronized (p.class) {
            p.e(context, p.f15337a);
        }
    }
}
