package com.aliexpress.component.monitor.fps;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PerformanceMonitorManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f26391a = 0;

    /* JADX INFO: renamed from: com.aliexpress.component.monitor.fps.PerformanceMonitorManager$3, reason: invalid class name */
    public class AnonymousClass3 extends BroadcastReceiver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AnonymousClass3() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "364317738")) {
                iSurgeon.surgeon$dispatch("364317738", new Object[]{this, context, intent});
            } else {
                if (intent.getExtras() == null) {
                    return;
                }
                PerformanceMonitorManager performanceMonitorManager = PerformanceMonitorManager.this;
                int i12 = PerformanceMonitorManager.f26391a;
                performanceMonitorManager.getClass();
            }
        }
    }

    public static final class OrangePageObj implements Serializable {
        public String[] cls;
        public String name;
    }

    public static PerformanceMonitorManager b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1469808569")) {
            return (PerformanceMonitorManager) iSurgeon.surgeon$dispatch("1469808569", new Object[0]);
        }
        return null;
    }

    public final HashMap<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-973959187")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-973959187", new Object[]{this});
        }
        return null;
    }
}
