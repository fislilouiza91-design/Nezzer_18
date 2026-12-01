package com.taobao.monitor.impl.trace;

import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BatteryDispatcher extends AbsDispatcher<BatteryListener> {

    public interface BatteryListener {
        void batteryChanged(float f12, int i12, int i13);

        void screenChanged(@NonNull String str);

        void sensorRegister(String str, int i12, long j12);

        void sensorUnRegister(String str);
    }

    public void batteryChanged(float f12, int i12, int i13) {
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((BatteryListener) it.next()).batteryChanged(f12, i12, i13);
        }
    }

    public void screenChanged(@NonNull String str) {
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((BatteryListener) it.next()).screenChanged(str);
        }
    }

    public void sensorRegister(final String str, final int i12, final long j12) {
        foreach(new AbsDispatcher.ListenerCaller<BatteryListener>() { // from class: com.taobao.monitor.impl.trace.BatteryDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(BatteryListener batteryListener) {
                batteryListener.sensorRegister(str, i12, j12);
            }
        });
    }

    public void sensorUnRegister(final String str) {
        foreach(new AbsDispatcher.ListenerCaller<BatteryListener>() { // from class: com.taobao.monitor.impl.trace.BatteryDispatcher.2
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(BatteryListener batteryListener) {
                batteryListener.sensorUnRegister(str);
            }
        });
    }
}
