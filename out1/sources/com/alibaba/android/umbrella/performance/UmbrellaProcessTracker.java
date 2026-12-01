package com.alibaba.android.umbrella.performance;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Keep;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class UmbrellaProcessTracker {
    private static Handler trackHandler;
    private static HandlerThread trackHandlerThread = new HandlerThread("Umbrella-Performance-Trace-thread");
    private static final ConcurrentHashMap<String, Long> sPageList = new ConcurrentHashMap<>();

    public static class a extends Handler {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ProcessEntity processEntityC;
            ProcessEntity processEntityC2;
            ProcessEntity processEntityC3;
            ProcessEntity processEntityC4;
            ProcessEntity processEntityC5;
            ProcessEntity processEntityC6;
            super.handleMessage(message);
            com.alibaba.android.umbrella.performance.a aVar = (com.alibaba.android.umbrella.performance.a) message.obj;
            int i10 = aVar.f9277a;
            d dVar = aVar.f9283g;
            long j10 = aVar.f9285i;
            Map<String, String> map = aVar.f9286j;
            String str = aVar.f9278b;
            if (i10 == 3) {
                if (b.c(aVar) || (processEntityC6 = c.b().c(str)) == null) {
                    return;
                }
                if (map != null && map.size() > 0) {
                    processEntityC6.addArgs(map);
                }
                if (d.f9295f.equals(dVar)) {
                    processEntityC6.addPageLoad(j10);
                    return;
                } else {
                    processEntityC6.addProcess(dVar.f9298a, j10);
                    return;
                }
            }
            String str2 = aVar.f9282f;
            if (i10 == 4) {
                if (b.c(aVar) || TextUtils.isEmpty(str2) || (processEntityC5 = c.b().c(str)) == null) {
                    return;
                }
                if (map != null && map.size() > 0) {
                    processEntityC5.addArgs(map);
                }
                if (dVar == d.f9291b) {
                    processEntityC5.addInit(str2, j10);
                    return;
                }
                if (dVar == d.f9292c) {
                    processEntityC5.addLifeCycle(str2, j10);
                    return;
                }
                if (dVar == d.f9293d) {
                    processEntityC5.addNetwork(str2, j10);
                    return;
                }
                if (dVar == d.f9294e) {
                    processEntityC5.addDataParse(str2, j10);
                    return;
                } else if (dVar == d.f9296g) {
                    processEntityC5.addCreateView(str2, j10);
                    return;
                } else {
                    if (dVar == d.f9297h) {
                        processEntityC5.addBindView(str2, j10);
                        return;
                    }
                    return;
                }
            }
            if (i10 == 1) {
                HashMap map2 = (HashMap) c.b().f9290a;
                if (map2 != null || map2.size() <= 0) {
                    for (String str3 : map2.keySet()) {
                        ProcessEntity processEntity = (ProcessEntity) map2.get(str3);
                        if (processEntity == null) {
                            map2.remove(str3);
                        } else {
                            map2.remove(str3);
                            PerformanceEngine.commitPerformancePage(processEntity);
                        }
                    }
                }
                ProcessEntity processEntity2 = new ProcessEntity(str, aVar.f9284h);
                c cVarB = c.b();
                cVarB.getClass();
                if (TextUtils.isEmpty(processEntity2.bizName)) {
                    return;
                }
                HashMap map3 = (HashMap) cVarB.f9290a;
                if (map3.containsKey(processEntity2.bizName)) {
                    map3.remove(processEntity2);
                }
                map3.put(processEntity2.bizName, processEntity2);
                return;
            }
            if (i10 == 2) {
                if (b.d(aVar) || (processEntityC4 = c.b().c(str)) == null || map == null || map.size() <= 0) {
                    return;
                }
                processEntityC4.addArgs(map);
                return;
            }
            if (i10 == 5) {
                ProcessEntity processEntityC7 = c.b().c(str);
                if (processEntityC7 == null) {
                    return;
                }
                c cVarB2 = c.b();
                cVarB2.getClass();
                if (!TextUtils.isEmpty(processEntityC7.bizName)) {
                    HashMap map4 = (HashMap) cVarB2.f9290a;
                    if (map4.containsKey(processEntityC7.bizName)) {
                        map4.remove(processEntityC7.bizName);
                    }
                }
                if (processEntityC7.pageLoad > 0) {
                    PerformanceEngine.commitPerformancePage(processEntityC7);
                    return;
                }
                return;
            }
            if (i10 == 7) {
                if (b.d(aVar) || (processEntityC3 = c.b().c(str)) == null) {
                    return;
                }
                processEntityC3.setChildBizName(aVar.f9279c);
                return;
            }
            if (i10 == 6) {
                if (b.d(aVar) || (processEntityC2 = c.b().c(str)) == null) {
                    return;
                }
                processEntityC2.addAbTest(aVar.f9280d, aVar.f9281e);
                return;
            }
            if (i10 != 8 || b.d(aVar) || TextUtils.isEmpty(str2) || (processEntityC = c.b().c(str)) == null) {
                return;
            }
            processEntityC.addOtherProcess(str2, j10);
        }
    }

    public static void addAbTestInfo(String str, String str2, String str3) {
        if (di.d.a(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || !isContainBiz(str)) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        com.alibaba.android.umbrella.performance.a aVar = new com.alibaba.android.umbrella.performance.a();
        aVar.f9277a = 6;
        aVar.f9278b = str;
        aVar.f9279c = null;
        aVar.f9280d = str2;
        aVar.f9281e = str3;
        aVar.f9284h = jUptimeMillis;
        aVar.f9283g = null;
        aVar.f9282f = null;
        aVar.f9286j = null;
        aVar.f9285i = 0L;
        sendProcessEvent(aVar);
    }

    public static void addArgs(String str, Map<String, String> map) {
        if (di.d.a(str) || map == null || map.size() < 1 || !isContainBiz(str)) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        com.alibaba.android.umbrella.performance.a aVar = new com.alibaba.android.umbrella.performance.a();
        aVar.f9277a = 2;
        aVar.f9278b = str;
        aVar.f9279c = null;
        aVar.f9280d = null;
        aVar.f9281e = null;
        aVar.f9284h = jUptimeMillis;
        aVar.f9283g = null;
        aVar.f9282f = null;
        aVar.f9286j = map;
        aVar.f9285i = 0L;
        sendProcessEvent(aVar);
    }

    public static void addOtherProcess(String str, String str2, long j10) {
        if (di.d.a(str) || TextUtils.isEmpty(str2) || !isContainBiz(str)) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        com.alibaba.android.umbrella.performance.a aVar = new com.alibaba.android.umbrella.performance.a();
        aVar.f9277a = 8;
        aVar.f9278b = str;
        aVar.f9279c = null;
        aVar.f9280d = null;
        aVar.f9281e = null;
        aVar.f9284h = jUptimeMillis;
        aVar.f9283g = null;
        aVar.f9282f = str2;
        aVar.f9286j = null;
        aVar.f9285i = j10;
        sendProcessEvent(aVar);
    }

    public static void addPageLoad(String str, long j10) {
        if (di.d.a(str) || !isContainBiz(str)) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        d dVar = d.f9295f;
        com.alibaba.android.umbrella.performance.a aVar = new com.alibaba.android.umbrella.performance.a();
        aVar.f9277a = 3;
        aVar.f9278b = str;
        aVar.f9279c = null;
        aVar.f9280d = null;
        aVar.f9281e = null;
        aVar.f9284h = jUptimeMillis;
        aVar.f9283g = dVar;
        aVar.f9282f = null;
        aVar.f9286j = null;
        aVar.f9285i = j10;
        sendProcessEvent(aVar);
    }

    public static void addProcess(String str, d dVar, long j10) {
        if (di.d.a(str) || dVar == null || !isContainBiz(str)) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        com.alibaba.android.umbrella.performance.a aVar = new com.alibaba.android.umbrella.performance.a();
        aVar.f9277a = 3;
        aVar.f9278b = str;
        aVar.f9279c = null;
        aVar.f9280d = null;
        aVar.f9281e = null;
        aVar.f9284h = jUptimeMillis;
        aVar.f9283g = dVar;
        aVar.f9282f = null;
        aVar.f9286j = null;
        aVar.f9285i = j10;
        sendProcessEvent(aVar);
    }

    public static void addSubProcess(String str, d dVar, String str2, long j10) {
        if (di.d.a(str) || dVar == null || TextUtils.isEmpty(str2) || !isContainBiz(str)) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        com.alibaba.android.umbrella.performance.a aVar = new com.alibaba.android.umbrella.performance.a();
        aVar.f9277a = 4;
        aVar.f9278b = str;
        aVar.f9279c = null;
        aVar.f9280d = null;
        aVar.f9281e = null;
        aVar.f9284h = jUptimeMillis;
        aVar.f9283g = dVar;
        aVar.f9282f = str2;
        aVar.f9286j = null;
        aVar.f9285i = j10;
        sendProcessEvent(aVar);
    }

    public static void commit(String str) {
        if (di.d.a(str) || !isContainBiz(str)) {
            return;
        }
        removeBiz(str);
        long jUptimeMillis = SystemClock.uptimeMillis();
        com.alibaba.android.umbrella.performance.a aVar = new com.alibaba.android.umbrella.performance.a();
        aVar.f9277a = 5;
        aVar.f9278b = str;
        aVar.f9279c = null;
        aVar.f9280d = null;
        aVar.f9281e = null;
        aVar.f9284h = jUptimeMillis;
        aVar.f9283g = null;
        aVar.f9282f = null;
        aVar.f9286j = null;
        aVar.f9285i = 0L;
        sendProcessEvent(aVar);
    }

    private static synchronized void init() {
        if (trackHandlerThread.getState() == Thread.State.NEW) {
            trackHandlerThread.start();
            trackHandler = new a(trackHandlerThread.getLooper());
        }
    }

    private static boolean isContainBiz(String str) {
        Long l10;
        ConcurrentHashMap<String, Long> concurrentHashMap = sPageList;
        if (!concurrentHashMap.containsKey(str) || (l10 = concurrentHashMap.get(str)) == null) {
            return false;
        }
        if (System.currentTimeMillis() - l10.longValue() < 20000) {
            return true;
        }
        removeBiz(str);
        return false;
    }

    private static void recordBiz(String str) {
        sPageList.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public static void register(String str) {
        if (di.d.a(str)) {
            return;
        }
        HashMap<String, Double> map = di.c.f12953a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (di.c.b("Performance_Page_Load_" + str) > Math.random()) {
            if (trackHandlerThread.getState() == Thread.State.NEW) {
                init();
            }
            recordBiz(str);
            long jUptimeMillis = SystemClock.uptimeMillis();
            com.alibaba.android.umbrella.performance.a aVar = new com.alibaba.android.umbrella.performance.a();
            aVar.f9277a = 1;
            aVar.f9278b = str;
            aVar.f9279c = null;
            aVar.f9280d = null;
            aVar.f9281e = null;
            aVar.f9284h = jUptimeMillis;
            aVar.f9283g = null;
            aVar.f9282f = null;
            aVar.f9286j = null;
            aVar.f9285i = 0L;
            sendProcessEvent(aVar);
        }
    }

    private static void removeBiz(String str) {
        sPageList.remove(str);
    }

    private static void sendProcessEvent(com.alibaba.android.umbrella.performance.a aVar) {
        Handler handler = trackHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.obj = aVar;
            trackHandler.sendMessage(messageObtainMessage);
        }
    }

    public static void setChildBizName(String str, String str2) {
        if (di.d.a(str) || TextUtils.isEmpty(str2) || !isContainBiz(str)) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        com.alibaba.android.umbrella.performance.a aVar = new com.alibaba.android.umbrella.performance.a();
        aVar.f9277a = 7;
        aVar.f9278b = str;
        aVar.f9279c = str2;
        aVar.f9280d = null;
        aVar.f9281e = null;
        aVar.f9284h = jUptimeMillis;
        aVar.f9283g = null;
        aVar.f9282f = null;
        aVar.f9286j = null;
        aVar.f9285i = 0L;
        sendProcessEvent(aVar);
    }

    public static void addArgs(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        HashMap map = new HashMap();
        map.put(str2, str3);
        addArgs(str, map);
    }
}
