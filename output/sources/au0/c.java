package au0;

import com.aliexpress.anc.view.ParentRecyclerView;
import com.aliexpress.module.account.MyAccountSettingsFragment;
import com.aliexpress.module.home.v4.viewholder.ANCVenueEntranceViewHolderV2;
import com.aliexpress.module.navigation.newtraffic.TrafficLandingActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5191b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f5190a = i12;
        this.f5191b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5190a) {
            case 0:
                TrafficLandingActivity.o((TrafficLandingActivity) this.f5191b);
                break;
            case 1:
                ANCVenueEntranceViewHolderV2.m0((ANCVenueEntranceViewHolderV2) this.f5191b);
                break;
            case 2:
                ParentRecyclerView.m24setChildPagerContainer$lambda4((ParentRecyclerView) this.f5191b);
                break;
            default:
                ((MyAccountSettingsFragment) this.f5191b).J2(false);
                break;
        }
    }
}
