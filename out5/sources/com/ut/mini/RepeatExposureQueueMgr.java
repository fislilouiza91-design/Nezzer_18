package com.ut.mini;

import android.text.TextUtils;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import ph.e;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class RepeatExposureQueueMgr implements Runnable {
    private static final String TAG = "RepeatExposureQueueMgr";
    private static final Map<String, String> EMPTY_MAP = new HashMap();
    private static RepeatExposureQueueMgr mRepeatExposureQueueMgr = new RepeatExposureQueueMgr();
    private boolean isRunning = false;
    private BlockingQueue<Map<String, String>> mQueueCache = new LinkedBlockingQueue();
    private HashSet<Integer> mExposureSet = new HashSet<>();
    private boolean isOpenLog = false;
    private Map<String, String> mSortMap = new TreeMap(new Comparator<String>() { // from class: com.ut.mini.RepeatExposureQueueMgr.1
        @Override // java.util.Comparator
        public int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    });

    public static class RepeatExposurePageChangerMonitor implements UTPageHitHelper.PageChangeListener {
        @Override // com.ut.mini.UTPageHitHelper.PageChangeListener
        public void onPageAppear(Object obj) {
            RepeatExposureQueueMgr.getInstance().putClearEvent();
        }

        @Override // com.ut.mini.UTPageHitHelper.PageChangeListener
        public void onPageDisAppear(Object obj) {
            RepeatExposureQueueMgr.getInstance().putClearEvent();
        }
    }

    public static RepeatExposureQueueMgr getInstance() {
        return mRepeatExposureQueueMgr;
    }

    private synchronized int getMapHashCode(Map<String, String> map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    this.mSortMap.putAll(map);
                    StringBuilder sb = new StringBuilder();
                    for (Map.Entry<String, String> entry : this.mSortMap.entrySet()) {
                        String key = entry.getKey();
                        if (!TextUtils.isEmpty(key)) {
                            sb.append(key);
                        }
                        String value = entry.getValue();
                        if (!TextUtils.isEmpty(value)) {
                            sb.append(value);
                        }
                    }
                    this.mSortMap.clear();
                    return sb.toString().hashCode();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putClearEvent() {
        if (this.isRunning) {
            this.mQueueCache.add(EMPTY_MAP);
        }
    }

    public void putExposureEvent(Map<String, String> map) {
        if (!this.isRunning || map == null || map.isEmpty()) {
            return;
        }
        this.mQueueCache.add(map);
    }

    @Override // java.lang.Runnable
    public void run() {
        int mapHashCode;
        int size = 0;
        while (true) {
            if (!this.isRunning && size <= 0) {
                return;
            }
            try {
                if (this.isOpenLog) {
                    e.f(TAG, new Object[]{"------"});
                    e.f(TAG, new Object[]{"take mQueueCache size", Integer.valueOf(this.mQueueCache.size())});
                    e.f(TAG, new Object[]{"mExposureSet size", Integer.valueOf(this.mExposureSet.size())});
                }
                Map<String, String> mapTake = this.mQueueCache.take();
                if (this.isOpenLog) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    mapHashCode = getMapHashCode(mapTake);
                    e.f(TAG, new Object[]{"getMapHashCode cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)});
                } else {
                    mapHashCode = getMapHashCode(mapTake);
                }
                if (mapHashCode == 0) {
                    e.f(TAG, new Object[]{"clear ExposureSet"});
                    this.mExposureSet.clear();
                } else if (this.mExposureSet.contains(Integer.valueOf(mapHashCode))) {
                    e.f(TAG, new Object[]{"repeat Exposure"});
                } else {
                    this.mExposureSet.add(Integer.valueOf(mapHashCode));
                    e.f(TAG, new Object[]{"send Exposure"});
                    UTAnalytics.getInstance().transferLog(mapTake);
                }
                size = this.mQueueCache.size();
                if (this.isOpenLog) {
                    e.f(TAG, new Object[]{"isRunning", Boolean.valueOf(this.isRunning), "mQueueCache size", Integer.valueOf(size)});
                }
            } catch (Throwable th) {
                e.f("", new Object[]{th});
            }
        }
    }

    public synchronized void start() {
        if (!this.isRunning) {
            this.isRunning = true;
            o oVarB = o.b();
            RepeatExposureQueueMgr repeatExposureQueueMgr = getInstance();
            oVarB.getClass();
            o.d(repeatExposureQueueMgr);
            UTPageHitHelper.addPageChangerListener(new RepeatExposurePageChangerMonitor());
        }
    }

    public synchronized void stop() {
        if (this.isRunning) {
            this.isRunning = false;
            try {
                this.mQueueCache.clear();
                this.mExposureSet.clear();
            } catch (Exception unused) {
            }
        }
    }
}
