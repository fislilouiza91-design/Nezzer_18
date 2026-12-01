package com.taobao.metrickit.event;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OpenEventSource extends EventSource {
    private boolean canDispatch;

    @Nullable
    private Class<?> legitimateFrom;
    private final int[] targetTypes;

    public OpenEventSource(@NonNull int[] iArr, Class<?> cls, @NonNull Handler handler) {
        super(iArr, handler);
        this.canDispatch = false;
        this.targetTypes = iArr;
        this.legitimateFrom = cls;
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void dispatchEvent(int i, @NonNull Map<String, ?> map) {
        if (this.canDispatch) {
            super.dispatchEvent(i, map);
        }
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public int[] dispatchTypes() {
        return this.targetTypes;
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public String geTag() {
        return Switcher.SWITCH_PROCESSOR_EVENT;
    }

    @Nullable
    public Class<?> getLegitimateFrom() {
        return this.legitimateFrom;
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStart(MetricContext metricContext) {
        this.canDispatch = true;
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStop() {
        this.canDispatch = false;
    }

    public OpenEventSource(@NonNull int[] iArr, @NonNull String str, @NonNull Handler handler) {
        super(iArr, handler);
        this.canDispatch = false;
        this.targetTypes = iArr;
        try {
            this.legitimateFrom = Class.forName(str);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
