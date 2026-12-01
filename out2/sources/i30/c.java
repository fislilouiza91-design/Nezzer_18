package i30;

import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ArrayList<PopRequest> a;
    public HashMap b;
    public HashMap c;

    public final void a(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2049266500")) {
            ((Boolean) iSurgeon.surgeon$dispatch("2049266500", new Object[]{this, popRequest})).getClass();
            return;
        }
        ArrayList<PopRequest> arrayList = this.a;
        if (arrayList.contains(popRequest)) {
            return;
        }
        arrayList.add(popRequest);
        this.b.put(k.B(popRequest), Long.valueOf(SystemClock.elapsedRealtime()));
    }

    public final void b(long j, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849216725")) {
            iSurgeon.surgeon$dispatch("1849216725", new Object[]{this, str, str2, Long.valueOf(j)});
            return;
        }
        try {
            Long l = (Long) this.b.get(str);
            if (l != null) {
                HashMap map = this.c;
                Map linkedHashMap = (Map) map.get(str);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(str2, Long.valueOf(j - l.longValue()));
                map.put(str, linkedHashMap);
            }
        } catch (Throwable th) {
            f.h("WaitingList.dealWaitEachTime.error.", th);
        }
    }

    public final String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1230428266")) {
            return (String) iSurgeon.surgeon$dispatch("-1230428266", new Object[]{this, str});
        }
        Map map = (Map) this.c.get(str);
        StringBuilder sb = new StringBuilder();
        if (map != null && !map.isEmpty()) {
            for (String str2 : map.keySet()) {
                Long l = (Long) map.get(str2);
                if (l != null) {
                    sb.append(str2);
                    sb.append("=");
                    sb.append(l.toString());
                    sb.append(",");
                }
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        return sb.toString();
    }

    public final PopRequest d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1760809342")) {
            return (PopRequest) iSurgeon.surgeon$dispatch("-1760809342", new Object[]{this, str});
        }
        ArrayList<PopRequest> arrayList = this.a;
        if (arrayList.isEmpty()) {
            return null;
        }
        PopRequest popRequestH = com.aliexpress.android.globalhouyi.layermanager.c.h(arrayList);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1454227499")) {
            ((Boolean) iSurgeon2.surgeon$dispatch("-1454227499", new Object[]{this, popRequestH, str})).getClass();
            return popRequestH;
        }
        if (popRequestH != null) {
            try {
                f(str);
                String strB = k.B(popRequestH);
                popRequestH.i().m = c(strB);
                popRequestH.i().l = (SystemClock.elapsedRealtime() - popRequestH.i().H) + InitSecurityBridge.BLANK_STRING;
                this.b.remove(strB);
                this.c.remove(strB);
            } catch (Throwable th) {
                f.h("WaitingList.remove.error.", th);
            }
        }
        arrayList.remove(popRequestH);
        return popRequestH;
    }

    public final void e(String str, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "138097317")) {
            ((Boolean) iSurgeon.surgeon$dispatch("138097317", new Object[]{this, arrayList, str})).getClass();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ArrayList<PopRequest> arrayList2 = this.a;
            if (!zHasNext) {
                arrayList2.removeAll(arrayList);
                return;
            }
            PopRequest popRequest = (PopRequest) it.next();
            if (popRequest != null && arrayList2.contains(popRequest)) {
                String strB = k.B(popRequest);
                b(jElapsedRealtime, strB, str);
                popRequest.i().m = c(strB);
                popRequest.i().l = a50.a.d(new StringBuilder(), SystemClock.elapsedRealtime() - popRequest.i().H, InitSecurityBridge.BLANK_STRING);
                this.b.remove(strB);
                this.c.remove(strB);
            }
        }
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-28421681")) {
            iSurgeon.surgeon$dispatch("-28421681", new Object[]{this, str});
            return;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Iterator it = this.b.keySet().iterator();
            while (it.hasNext()) {
                b(jElapsedRealtime, (String) it.next(), str);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "782646357")) {
                iSurgeon2.surgeon$dispatch("782646357", new Object[]{this, Long.valueOf(jElapsedRealtime)});
                return;
            }
            HashMap map = this.b;
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                map.put((String) it2.next(), Long.valueOf(jElapsedRealtime));
            }
        } catch (Throwable th) {
            f.h("WaitingList.resetShowingPop.error.", th);
        }
    }
}
