package com.taobao.metrickit.collector.time;

import android.app.ActivityManager;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.taobao.android.tcrash.monitor.b;
import com.taobao.metrickit.collector.Collector;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@RequiresApi(api = 30)
public class ApplicationExitCollector extends Collector<ApplicationExitCollectResult> {
    private final Context context;
    private final int lastPid;

    public ApplicationExitCollector(Context context, int i) {
        this.context = context;
        this.lastPid = i;
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    @NonNull
    public /* bridge */ /* synthetic */ Object doCollect(int i, @NonNull Map map) {
        return doCollect(i, (Map<String, ?>) map);
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    public void onForceClosed() {
    }

    @Override // com.taobao.metrickit.collector.Collector, com.taobao.metrickit.collector.ICollector
    @NonNull
    public ApplicationExitCollectResult doCollect(int i, @NonNull Map<String, ?> map) {
        ActivityManager activityManager = (ActivityManager) this.context.getSystemService("activity");
        if (activityManager == null || this.lastPid == 0) {
            return ApplicationExitCollectResult.DEFAULT;
        }
        try {
            Iterator it = b.a(activityManager, this.context.getPackageName(), this.lastPid).iterator();
            return it.hasNext() ? new ApplicationExitCollectResult(androidx.work.impl.utils.b.a(it.next())) : ApplicationExitCollectResult.DEFAULT;
        } catch (RuntimeException unused) {
            return ApplicationExitCollectResult.DEFAULT;
        }
    }
}
