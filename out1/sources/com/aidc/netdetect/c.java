package com.aidc.netdetect;

import android.os.RemoteException;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.android.gms.measurement.internal.f7;
import com.google.android.gms.measurement.internal.g8;
import com.google.android.gms.measurement.internal.p3;
import com.google.android.gms.measurement.internal.p5;
import com.google.android.gms.measurement.internal.x4;
import com.google.android.gms.measurement.internal.zzej;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6328c;

    public /* synthetic */ c(Object obj, Object obj2, int i10) {
        this.f6326a = i10;
        this.f6328c = obj;
        this.f6327b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6326a) {
            case 0:
                if (!"on".equals(((JSONObject) this.f6327b).getString("openSwitch"))) {
                    fh.b.b("netd.NetDetectMrg", "openSwitch is not on");
                    ((a) this.f6328c).f6317b.getClass();
                    k.e();
                    return;
                }
                String string = ((JSONObject) this.f6327b).getString("netDetectKey");
                Long l10 = ((JSONObject) this.f6327b).getLong("expiration");
                if (l10 != null && System.currentTimeMillis() / 1000 > l10.longValue()) {
                    fh.b.b("netd.NetDetectMrg", "policy is expire, " + string);
                    return;
                }
                JSONArray jSONArray = ((JSONObject) this.f6327b).getJSONArray("destination");
                JSONObject jSONObject = ((JSONObject) this.f6327b).getJSONObject("amdcIPSort");
                fh.b.c("netd.NetDetectMrg", "startPolicySchedule 执行");
                k kVar = ((a) this.f6328c).f6317b;
                synchronized (kVar) {
                    if (jSONArray == null) {
                        return;
                    }
                    String str = kVar.f6360b;
                    if (str != null) {
                        if (str.equals(string)) {
                            fh.b.b("netd.NetDetectScheduleMgr", "当前 key 已在探测中：" + kVar.f6360b);
                            return;
                        } else {
                            kVar.f6360b = string;
                            fh.b.b("netd.NetDetectScheduleMgr", "清理历史探测任务，探测 key 更新：" + kVar.f6360b);
                            k.e();
                        }
                    }
                    kVar.f6360b = string;
                    HashMap map = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < jSONArray.size(); i10++) {
                        Object obj = jSONArray.get(i10);
                        if (obj instanceof JSONObject) {
                            JSONObject jSONObject2 = (JSONObject) obj;
                            boolean booleanValue = jSONObject2.getBooleanValue("periodicity");
                            int intValue = jSONObject2.getIntValue("interval");
                            String string2 = jSONObject2.getString("host");
                            String string3 = jSONObject2.getString("az");
                            String string4 = UUID.randomUUID().toString();
                            String string5 = jSONObject2.getString("detectCount");
                            Long l11 = jSONObject2.getLong("expiration");
                            g gVar = new g();
                            gVar.f6340a = string2;
                            gVar.f6341b = string3;
                            gVar.f6345f = jSONObject;
                            gVar.f6342c = intValue;
                            gVar.f6343d = string4;
                            gVar.f6348i = string5;
                            gVar.f6349j = l11;
                            gVar.f6344e = jSONObject2;
                            if (!booleanValue || intValue <= 0) {
                                arrayList.add(gVar);
                            } else {
                                List arrayList2 = (List) map.get(Integer.valueOf(intValue));
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    map.put(Integer.valueOf(intValue), arrayList2);
                                }
                                arrayList2.add(gVar);
                            }
                        }
                    }
                    int iNextInt = new Random().nextInt(45) + 15;
                    fh.b.b("netd.NetDetectScheduleMgr", "探测任务在" + iNextInt + "秒后开始执行");
                    q.f6386a.schedule(new h(kVar, map, arrayList), (long) iNextInt, TimeUnit.SECONDS);
                    return;
                }
            default:
                g8 g8Var = (g8) this.f6328c;
                zzej zzejVar = g8Var.d;
                x4 x4Var = ((p5) g8Var).a;
                if (zzejVar == null) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.f.a("Failed to send current screen to service");
                    return;
                }
                try {
                    f7 f7Var = (f7) this.f6327b;
                    if (f7Var == null) {
                        zzejVar.zzq(0L, (String) null, (String) null, x4Var.a.getPackageName());
                    } else {
                        zzejVar.zzq(f7Var.c, f7Var.a, f7Var.b, x4Var.a.getPackageName());
                    }
                    g8Var.r();
                    return;
                } catch (RemoteException e10) {
                    p3 p3Var2 = ((p5) g8Var).a.i;
                    x4.k(p3Var2);
                    p3Var2.f.b(e10, "Failed to send current screen to the service");
                    return;
                }
        }
    }
}
