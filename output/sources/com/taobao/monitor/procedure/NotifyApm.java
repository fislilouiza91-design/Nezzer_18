package com.taobao.monitor.procedure;

import android.app.Activity;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NotifyApm {
    public static final int ALGORITHM_CANVAS = 0;
    public static final int ALGORITHM_SHADOW = 2;
    public static final int ALGORITHM_SPECIFIC_VIEW_AREA = 1;
    public static final int NOTIFY_LANDING_PAGE_MISS_HIT = 1;
    public static final int NOTIFY_TRIGGER_PAGE_LOAD_CALCULATE = 2;
    private static volatile NotifyApm instance;
    private final Map<Integer, List<OuterEventReceiver>> outerEventReceiverMap = new ConcurrentHashMap();

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AlgorithmType {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface NotifyType {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface OuterEventReceiver {
        void onNotify(Map<String, Object> map);
    }

    private NotifyApm() {
    }

    public static NotifyApm getInstance() {
        if (instance == null) {
            synchronized (NotifyApm.class) {
                try {
                    if (instance == null) {
                        instance = new NotifyApm();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    public void addOuterEventReceiver(int i12, OuterEventReceiver outerEventReceiver) {
        if (outerEventReceiver != null) {
            List<OuterEventReceiver> copyOnWriteArrayList = this.outerEventReceiverMap.get(Integer.valueOf(i12));
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                this.outerEventReceiverMap.put(Integer.valueOf(i12), copyOnWriteArrayList);
            }
            copyOnWriteArrayList.add(outerEventReceiver);
        }
    }

    public void onLandingPageMissHit(Activity activity) {
        HashMap map = new HashMap();
        map.put("activity", activity);
        List<OuterEventReceiver> list = this.outerEventReceiverMap.get(1);
        if (list == null) {
            return;
        }
        Iterator<OuterEventReceiver> it = list.iterator();
        while (it.hasNext()) {
            it.next().onNotify(map);
        }
    }

    public void removeOuterEventReceiver(int i12, OuterEventReceiver outerEventReceiver) {
        List<OuterEventReceiver> list;
        if (outerEventReceiver == null || (list = this.outerEventReceiverMap.get(Integer.valueOf(i12))) == null) {
            return;
        }
        list.remove(outerEventReceiver);
    }

    public void triggerPageLoadCalculate(Activity activity) {
        HashMap map = new HashMap();
        map.put("page", PageManagerProxy.PROXY.getActivityPage(activity));
        List<OuterEventReceiver> list = this.outerEventReceiverMap.get(2);
        if (list == null) {
            return;
        }
        Iterator<OuterEventReceiver> it = list.iterator();
        while (it.hasNext()) {
            it.next().onNotify(map);
        }
    }

    public void triggerPageLoadCalculate(Activity activity, int i12) {
        HashMap map = new HashMap();
        map.put("page", PageManagerProxy.PROXY.getActivityPage(activity));
        map.put("algorithmType", Integer.valueOf(i12));
        List<OuterEventReceiver> list = this.outerEventReceiverMap.get(2);
        if (list == null) {
            return;
        }
        Iterator<OuterEventReceiver> it = list.iterator();
        while (it.hasNext()) {
            it.next().onNotify(map);
        }
    }
}
