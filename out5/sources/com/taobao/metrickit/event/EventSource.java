package com.taobao.metrickit.event;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.utils.CollectionUtils;
import com.taobao.tao.log.TLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class EventSource {
    private static final String TAG = "MetricKit.EventSource";
    private boolean async;
    private final Handler handler;
    private final Map<Integer, List<IEventListener>> listenerMap;
    private volatile boolean logEvent;
    private boolean started;
    private final int[] targetTypes;

    public EventSource(@NonNull Handler handler) {
        this.listenerMap = new HashMap();
        this.async = true;
        this.logEvent = true;
        this.handler = handler;
        this.targetTypes = dispatchTypes();
    }

    private void doDispatch(int i, @NonNull Map<String, ?> map) {
        List<IEventListener> list = this.listenerMap.get(Integer.valueOf(i));
        if (list == null || list.size() == 0) {
            return;
        }
        if (this.logEvent) {
            TLog.loge(TAG, "Event: " + EventCenter.event2Str(i) + " Data: " + new JSONObject(map).toString());
        }
        Iterator<IEventListener> it = list.iterator();
        while (it.hasNext()) {
            it.next().onEvent(i, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addListener$2(int i, IEventListener iEventListener) {
        List<IEventListener> arrayList = this.listenerMap.get(Integer.valueOf(i));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.listenerMap.put(Integer.valueOf(i), arrayList);
        }
        if (arrayList.contains(iEventListener)) {
            return;
        }
        arrayList.add(iEventListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchEvent$4(int i, Map map) {
        doDispatch(i, unmodifiableMap(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeListener$3(int i, IEventListener iEventListener) {
        List<IEventListener> list = this.listenerMap.get(Integer.valueOf(i));
        if (list != null) {
            list.remove(iEventListener);
        }
    }

    private Map<String, ?> unmodifiableMap(@NonNull Map<String, ?> map) {
        return Collections.EMPTY_MAP.equals(map) ? map : Collections.unmodifiableMap(map);
    }

    public void addListener(final int i, @NonNull final IEventListener iEventListener) {
        if (CollectionUtils.contains(this.targetTypes, i)) {
            this.handler.post(new Runnable() { // from class: com.taobao.metrickit.event.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$addListener$2(i, iEventListener);
                }
            });
        }
    }

    public void closeAsyncDispatch() {
        this.async = false;
    }

    public void closeLogEvent() {
        this.logEvent = false;
    }

    public Handler defaultInnerHandler() {
        return this.handler;
    }

    public void dispatchEvent(final int i, @NonNull final Map<String, ?> map) {
        if (CollectionUtils.contains(this.targetTypes, i)) {
            if (this.async) {
                this.handler.post(new Runnable() { // from class: com.taobao.metrickit.event.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$dispatchEvent$4(i, map);
                    }
                });
            } else {
                doDispatch(i, unmodifiableMap(map));
            }
        }
    }

    @NonNull
    public abstract int[] dispatchTypes();

    @NonNull
    public abstract String geTag();

    @VisibleForTesting
    public boolean isAddedListener(int i, @NonNull IEventListener iEventListener) {
        List<IEventListener> list = this.listenerMap.get(Integer.valueOf(i));
        return list != null && list.contains(iEventListener);
    }

    public abstract void onStart(MetricContext metricContext);

    public abstract void onStop();

    public void removeListener(final int i, @NonNull final IEventListener iEventListener) {
        this.handler.post(new Runnable() { // from class: com.taobao.metrickit.event.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$removeListener$3(i, iEventListener);
            }
        });
    }

    public void start(MetricContext metricContext) {
        if (this.started) {
            return;
        }
        onStart(metricContext);
        this.started = true;
    }

    public void stop() {
        if (this.started) {
            onStop();
            this.started = false;
        }
    }

    public EventSource(@NonNull int[] iArr, @NonNull Handler handler) {
        this.listenerMap = new HashMap();
        this.async = true;
        this.logEvent = true;
        this.targetTypes = iArr;
        this.handler = handler;
    }
}
