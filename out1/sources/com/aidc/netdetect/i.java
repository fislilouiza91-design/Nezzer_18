package com.aidc.netdetect;

import com.alibaba.fastjson.JSONArray;
import com.aliexpress.module.launcher.biz.task.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f6353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f6355c;

    public i(k kVar, List list, int i10) {
        this.f6355c = kVar;
        this.f6353a = list;
        this.f6354b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strD;
        k kVar = this.f6355c;
        List<g> list = this.f6353a;
        int i10 = this.f6354b;
        kVar.getClass();
        ArrayList<g> arrayList = new ArrayList();
        if (list.isEmpty()) {
            return;
        }
        synchronized (k.class) {
            Collections.shuffle(list);
            HashMap map = new HashMap();
            for (g gVar : list) {
                String str = gVar.f6343d;
                Long l10 = (Long) kVar.f6359a.get(str);
                if (l10 == null || l10.longValue() + ((long) i10) <= System.currentTimeMillis() / 1000) {
                    try {
                        JSONArray jSONArray = gVar.f6344e.getJSONArray("methods");
                        if (jSONArray.contains("tcpping")) {
                            Map map2 = (Map) kVar.f6361c.get(Integer.valueOf(i10));
                            if (map2 == null) {
                                map2 = new HashMap();
                                kVar.f6361c.put(Integer.valueOf(i10), map2);
                            }
                            map2.put(str, null);
                            String str2 = gVar.f6340a;
                            if (((String) map.get(str2)) == null && (strD = kVar.d(str2)) != null) {
                                g gVarClone = gVar.clone();
                                JSONArray jSONArray2 = new JSONArray();
                                jSONArray2.add("tcpping");
                                gVarClone.f6344e.put("methods", (Object) jSONArray2);
                                gVarClone.f6343d = UUID.randomUUID().toString();
                                JSONArray jSONArray3 = gVarClone.f6344e.getJSONArray("ips");
                                if (jSONArray3 != null && !jSONArray3.contains(strD)) {
                                    jSONArray3.clear();
                                    jSONArray3.add(strD);
                                    fh.b.c("netd.NetDetectScheduleMgr", "添加amdc策略的 ip:" + strD);
                                    map2.put(gVarClone.f6343d, null);
                                    map.put(str2, strD);
                                    arrayList.add(gVarClone);
                                } else if (jSONArray3 != null && jSONArray3.contains(strD)) {
                                    gVar.c(jSONArray3, strD);
                                    jSONArray3.clear();
                                    jSONArray3.add(strD);
                                    fh.b.c("netd.NetDetectScheduleMgr", "标记原列表并添加amdc策略的ip:" + strD);
                                    map2.put(gVarClone.f6343d, null);
                                    map.put(str2, strD);
                                    gVarClone.f6344e.put("methods", (Object) jSONArray);
                                    arrayList.add(gVarClone);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        fh.b.b("netd.NetDetectScheduleMgr", "processPeriodicDetect 异常:" + th2.getMessage());
                    }
                    arrayList.add(gVar);
                } else {
                    fh.b.c("netd.NetDetectScheduleMgr", "周期任务未到执行时间, interval: " + i10 + ", task:" + str);
                }
            }
            Map map3 = (Map) kVar.f6361c.get(Integer.valueOf(i10));
            if (map3 != null) {
                fh.b.b("netd.NetDetectScheduleMgr", "interval:" + i10 + ", schedulingTaskMap size：" + map3.size());
            }
        }
        for (g gVar2 : arrayList) {
            String str3 = gVar2.f6343d;
            StringBuilder sbB = s.b(i10, "周期任务开始调度, interval: ", ", task:", str3, ", content:");
            sbB.append(gVar2.f6340a);
            sbB.append(" ");
            sbB.append(gVar2.f6341b);
            fh.b.b("netd.NetDetectScheduleMgr", sbB.toString());
            kVar.f6359a.put(str3, Long.valueOf(System.currentTimeMillis() / 1000));
            kVar.b(gVar2, str3);
            fh.b.b("netd.NetDetectScheduleMgr", "周期任务执行完成, task:" + str3);
            try {
                Thread.sleep(2000L);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
    }
}
