package com.aliexpress.android.aehome.modules.searchBar;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.searchBar.ui.SearchBarSnapshotController$scheduleSave$1;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f17830a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Handler f17831b = new Handler(Looper.getMainLooper());

    public static void a(SearchBarSnapshotController$scheduleSave$1 searchBarSnapshotController$scheduleSave$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744954962")) {
            iSurgeon.surgeon$dispatch("-1744954962", new Object[]{searchBarSnapshotController$scheduleSave$1});
        } else {
            searchBarSnapshotController$scheduleSave$1.invoke();
        }
    }

    public final void b(@NotNull Object obj, @NotNull SearchBarSnapshotController$scheduleSave$1 searchBarSnapshotController$scheduleSave$1) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-687410790")) {
            iSurgeon.surgeon$dispatch("-687410790", new Object[]{this, obj, Long.valueOf(OrderTotalData.PriceReminder.DEFAULT_DURATION_MS), searchBarSnapshotController$scheduleSave$1});
        } else {
            f17831b.postAtTime(new a(searchBarSnapshotController$scheduleSave$1, i12), obj, SystemClock.uptimeMillis() + OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
        }
    }

    public final void c(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-159349591")) {
            iSurgeon.surgeon$dispatch("-159349591", new Object[]{this, obj});
        } else {
            f17831b.removeCallbacksAndMessages(obj);
        }
    }
}
