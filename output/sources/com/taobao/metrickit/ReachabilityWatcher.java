package com.taobao.metrickit;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ReachabilityWatcher implements IReachabilityWatcher {
    private volatile IReachabilityWatcher real;

    public static final class HOLDER {
        private static final ReachabilityWatcher INSTANCE = new ReachabilityWatcher();

        private HOLDER() {
        }
    }

    public static ReachabilityWatcher getInstance() {
        return HOLDER.INSTANCE;
    }

    public void setReal(IReachabilityWatcher iReachabilityWatcher) {
        this.real = iReachabilityWatcher;
    }

    @Override // com.taobao.metrickit.IReachabilityWatcher
    public void watch(@NonNull String str, @NonNull Object obj) {
        IReachabilityWatcher iReachabilityWatcher = this.real;
        if (iReachabilityWatcher != null) {
            iReachabilityWatcher.watch(str, obj);
        }
    }

    private ReachabilityWatcher() {
        this.real = null;
    }
}
