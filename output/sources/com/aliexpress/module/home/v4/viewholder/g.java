package com.aliexpress.module.home.v4.viewholder;

import com.aliexpress.module.memory.monitor.MemOrangeCenter;
import com.aliexpress.module.navigation.DispatcherActivity;
import com.aliexpress.sky.user.manager.r;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31975b;

    public /* synthetic */ g(Object obj, int i12) {
        this.f31974a = i12;
        this.f31975b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f31975b;
        switch (this.f31974a) {
            case 0:
                ANCVenueEntranceViewHolder.l0((ANCVenueEntranceViewHolder) obj);
                break;
            case 1:
                String str = DispatcherActivity.GOTO_PROTOCOL;
                DispatcherActivity dispatcherActivity = (DispatcherActivity) obj;
                dispatcherActivity.finish();
                dispatcherActivity.overridePendingTransition(0, 0);
                break;
            case 2:
                r.p((m61.i) obj);
                break;
            case 3:
                gr.a.e((dr.g) obj);
                break;
            case 4:
                MemOrangeCenter.a((Map) obj);
                break;
            default:
                yl0.l.a((yl0.l) obj);
                break;
        }
    }
}
