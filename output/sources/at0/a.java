package at0;

import com.aliexpress.module.home.v4.viewholder.ANCVenueEntranceViewHolder;
import com.aliexpress.module.memory.monitor.MemoryMonitorInit$initMemTrack$4;
import com.aliexpress.module.navigation.DispatcherActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5169b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f5168a = i12;
        this.f5169b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5168a) {
            case 0:
                d.a((d) this.f5169b);
                break;
            case 1:
                ANCVenueEntranceViewHolder.o0((ANCVenueEntranceViewHolder) this.f5169b);
                break;
            case 2:
                ((DispatcherActivity) this.f5169b).finish();
                break;
            default:
                is0.d.a((MemoryMonitorInit$initMemTrack$4) this.f5169b);
                break;
        }
    }
}
