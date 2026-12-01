package com.alibaba.analytics.core.config;

import android.text.TextUtils;
import androidx.p004work.WorkRequest;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vector<m> f8903a = new Vector<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f8904b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<UTDBConfigEntity> f8905c = new LinkedList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8906d = "{\"B02N_utap_system\":{\"content\":{\"fu\":30,\"sw_plugin\":0,\"bu\":300}},\"B02N_ut_sample\":{\"content\":{\"1\":{\"cp\":10000},\"1000\":{\"cp\":10000},\"2000\":{\"cp\":10000},\"2100\":{\"cp\":10000},\"3002\":{\"cp\":10000},\"3003\":{\"cp\":10000},\"3004\":{\"cp\":10000},\"4007\":{\"cp\":10000},\"5002\":{\"cp\":10000},\"5004\":{\"cp\":10000},\"5005\":{\"cp\":10000},\"6004\":{\"cp\":10000},\"9001\":{\"cp\":10000},\"9002\":{\"cp\":10000},\"9003\":{\"cp\":10000},\"9101\":{\"cp\":10000},\"9199\":{\"cp\":10000},\"12000\":{\"cp\":10000},\"15301\":{\"cp\":10000},\"15302\":{\"cp\":1},\"15303\":{\"cp\":10000},\"15304\":{\"cp\":10000},\"15305\":{\"cp\":10000},\"15306\":{\"cp\":100},\"15307\":{\"cp\":10000},\"15391\":{\"cp\":100},\"15392\":{\"cp\":10000},\"15393\":{\"cp\":1200},\"15394\":{\"cp\":10000},\"19990\":{\"cp\":10000},\"19997\":{\"cp\":10000},\"19998\":{\"cp\":10000},\"19999\":{\"cp\":10000},\"21032\":{\"cp\":10000},\"21034\":{\"cp\":1},\"21064\":{\"cp\":10000},\"22064\":{\"cp\":1},\"61001\":{\"cp\":10000},\"61006\":{\"cp\":10000},\"61007\":{\"cp\":10000},\"65001\":{\"cp\":1},\"65100\":{\"cp\":1},\"65101\":{\"cp\":4},\"65104\":{\"cp\":10000},\"65105\":{\"cp\":10000},\"65111\":{\"cp\":100},\"65113\":{\"cp\":10000},\"65114\":{\"cp\":10000},\"65125\":{\"cp\":10000},\"65132\":{\"cp\":10000},\"65171\":{\"cp\":100},\"65172\":{\"cp\":100},\"65173\":{\"cp\":100},\"65174\":{\"cp\":100},\"65175\":{\"cp\":100},\"65176\":{\"cp\":100},\"65177\":{\"cp\":100},\"65178\":{\"cp\":100},\"65180\":{\"cp\":900},\"65183\":{\"cp\":10000},\"65200\":{\"cp\":10000},\"65501\":{\"cp\":10000},\"65502\":{\"cp\":10000},\"65503\":{\"cp\":10000},\"66001\":{\"cp\":100},\"66003\":{\"cp\":10000},\"66101\":{\"cp\":10000},\"66404\":{\"cp\":10000},\"66602\":{\"cp\":10000}}},\"B02N_ut_stream\":{\"content\":{\"1\":{\"stm\":\"stm_x\"},\"1000\":{\"stm\":\"stm_p\"},\"2000\":{\"stm\":\"stm_p\"},\"2100\":{\"stm\":\"stm_c\"},\"4007\":{\"stm\":\"stm_d\"},\"5002\":{\"stm\":\"stm_d\"},\"5004\":{\"stm\":\"stm_d\"},\"5005\":{\"stm\":\"stm_d\"},\"6004\":{\"stm\":\"stm_d\"},\"9001\":{\"stm\":\"stm_d\"},\"9002\":{\"stm\":\"stm_d\"},\"9003\":{\"stm\":\"stm_d\"},\"9101\":{\"stm\":\"stm_d\"},\"9199\":{\"stm\":\"stm_d\"},\"15301\":{\"stm\":\"stm_x\"},\"15302\":{\"stm\":\"stm_x\"},\"15303\":{\"stm\":\"stm_x\"},\"15304\":{\"stm\":\"stm_x\"},\"15305\":{\"stm\":\"stm_x\"},\"15306\":{\"stm\":\"stm_x\"},\"15307\":{\"stm\":\"stm_x\"},\"15391\":{\"stm\":\"stm_x\"},\"15392\":{\"stm\":\"stm_x\"},\"15393\":{\"stm\":\"stm_x\"},\"15394\":{\"stm\":\"stm_x\"},\"19999\":{\"stm\":\"stm_d\"},\"21032\":{\"stm\":\"stm_x\"},\"21034\":{\"stm\":\"stm_x\"},\"21064\":{\"stm\":\"stm_x\"},\"22064\":{\"stm\":\"stm_x\"},\"61001\":{\"stm\":\"stm_x\"},\"61006\":{\"stm\":\"stm_x\"},\"61007\":{\"stm\":\"stm_x\"},\"65001\":{\"stm\":\"stm_x\"},\"65100\":{\"stm\":\"stm_x\"},\"65101\":{\"stm\":\"stm_x\"},\"65104\":{\"stm\":\"stm_x\"},\"65105\":{\"stm\":\"stm_x\"},\"65111\":{\"stm\":\"stm_x\"},\"65113\":{\"stm\":\"stm_x\"},\"65114\":{\"stm\":\"stm_x\"},\"65125\":{\"stm\":\"stm_x\"},\"65132\":{\"stm\":\"stm_x\"},\"65171\":{\"stm\":\"stm_x\"},\"65172\":{\"stm\":\"stm_x\"},\"65173\":{\"stm\":\"stm_x\"},\"65174\":{\"stm\":\"stm_x\"},\"65175\":{\"stm\":\"stm_x\"},\"65176\":{\"stm\":\"stm_x\"},\"65177\":{\"stm\":\"stm_x\"},\"65178\":{\"stm\":\"stm_x\"},\"65180\":{\"stm\":\"stm_x\"},\"65183\":{\"stm\":\"stm_x\"},\"65200\":{\"stm\":\"stm_d\"},\"65501\":{\"stm\":\"stm_d\"},\"65502\":{\"stm\":\"stm_d\"},\"65503\":{\"stm\":\"stm_d\"},\"66001\":{\"stm\":\"stm_d\"},\"66003\":{\"stm\":\"stm_d\"},\"66101\":{\"stm\":\"stm_d\"},\"66404\":{\"stm\":\"stm_d\"}}},\"B02N_ut_bussiness\":{\"content\":{\"tpk\":[{\"kn\":\"adid\",\"ty\":\"nearby\"},{\"kn\":\"ucm\",\"ty\":\"nearby\"},{\"kn\":\"bdid\",\"ty\":\"far\"},{\"kn\":\"ref_pid\",\"ty\":\"far\"},{\"kn\":\"pid\",\"ty\":\"far\"},{\"kn\":\"tpa\",\"ty\":\"far\"},{\"kn\":\"point\",\"ty\":\"far\"},{\"kn\":\"ali_trackid\",\"ty\":\"far\"},{\"kn\":\"xncode\",\"ty\":\"nearby\"}]}}}";

    public final synchronized void a(List<UTDBConfigEntity> list) {
        if (list != null) {
            try {
                HashMap map = new HashMap();
                for (UTDBConfigEntity uTDBConfigEntity : list) {
                    if (uTDBConfigEntity.getGroupname() != null) {
                        map.put(uTDBConfigEntity.getGroupname(), uTDBConfigEntity);
                    }
                }
                for (m mVar : this.f8903a) {
                    for (String str : mVar.a()) {
                        if (map.containsKey(str)) {
                            UTDBConfigEntity uTDBConfigEntity2 = (UTDBConfigEntity) map.get(str);
                            if (ph.e.f15322a) {
                                ph.e.f(CodeInputView.EMPTY_TEXT, "Groupname", str, "DBConfEntity", ph.m.f(uTDBConfigEntity2.getConfContent()));
                            }
                            mVar.b(str, ph.m.f(uTDBConfigEntity2.getConfContent()));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized List<UTDBConfigEntity> b() {
        return fh.c.E.f13375r.g(UTDBConfigEntity.class, null, null, -1);
    }

    public final synchronized LinkedList c(LinkedList linkedList) {
        LinkedList linkedList2;
        try {
            HashMap map = new HashMap();
            for (UTDBConfigEntity uTDBConfigEntity : this.f8905c) {
                if (uTDBConfigEntity.getGroupname() != null) {
                    map.put(uTDBConfigEntity.getGroupname(), uTDBConfigEntity);
                }
            }
            linkedList2 = new LinkedList();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                UTDBConfigEntity uTDBConfigEntity2 = (UTDBConfigEntity) it.next();
                String groupname = uTDBConfigEntity2.getGroupname();
                if (groupname != null) {
                    UTDBConfigEntity uTDBConfigEntity3 = (UTDBConfigEntity) map.get(groupname);
                    if (uTDBConfigEntity3 != null) {
                        if (!uTDBConfigEntity2.is304()) {
                            uTDBConfigEntity3.setConfContent(uTDBConfigEntity2.getConfContent());
                            uTDBConfigEntity3.setConfTimestamp(uTDBConfigEntity2.getConfTimestamp());
                        }
                        uTDBConfigEntity3.store();
                        linkedList2.add(uTDBConfigEntity3);
                    } else {
                        e(groupname);
                        uTDBConfigEntity2.store();
                        linkedList2.add(uTDBConfigEntity2);
                        this.f8905c.add(uTDBConfigEntity2);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return linkedList2;
    }

    public final synchronized void d(m mVar) {
        if (mVar != null) {
            this.f8903a.add(mVar);
            for (String str : mVar.a()) {
                this.f8904b.put(str, mVar);
            }
        }
    }

    public final synchronized void e(String str) {
        if (str != null) {
            try {
                if (this.f8905c != null) {
                    LinkedList linkedList = new LinkedList();
                    for (UTDBConfigEntity uTDBConfigEntity : this.f8905c) {
                        if (str.equals(uTDBConfigEntity.getGroupname())) {
                            uTDBConfigEntity.delete();
                            linkedList.add(uTDBConfigEntity);
                        }
                    }
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        this.f8905c.remove((UTDBConfigEntity) it.next());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized void f() {
        try {
            List<UTDBConfigEntity> listB = b();
            this.f8905c = listB;
            if (listB == null || listB.size() == 0) {
                if (this.f8906d != null) {
                    try {
                        this.f8905c = kotlin.jvm.internal.o.c(new JSONObject(this.f8906d));
                    } catch (JSONException e10) {
                        ph.e.h(null, e10, new Object[0]);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public abstract void g();

    public final synchronized void h(UTDBConfigEntity uTDBConfigEntity) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(uTDBConfigEntity);
        j(linkedList);
    }

    public final synchronized void i(String str, Map<String, String> map) {
        long jLongValue;
        if (map != null) {
            String strRemove = map.remove("timestamp");
            if (!TextUtils.isEmpty(strRemove)) {
                gh.a aVarB = gh.a.b();
                aVarB.getClass();
                gh.a.f13608d.put(str, strRemove);
                ph.o oVarB = ph.o.b();
                ScheduledFuture scheduledFuture = aVarB.f13609a;
                gh.a.RunnableC0127a runnableC0127a = aVarB.f13610b;
                oVarB.getClass();
                aVarB.f13609a = ph.o.c(scheduledFuture, runnableC0127a, WorkRequest.MIN_BACKOFF_MILLIS);
            }
            if (strRemove != null) {
                try {
                    jLongValue = Long.valueOf(strRemove).longValue();
                } catch (Throwable unused) {
                    ph.e.i("parse Timestamp error", "timestamp", strRemove);
                    jLongValue = 0;
                }
                h(kotlin.jvm.internal.o.b(str, jLongValue, map));
            }
            jLongValue = 0;
            h(kotlin.jvm.internal.o.b(str, jLongValue, map));
        }
    }

    public final synchronized void j(LinkedList linkedList) {
        LinkedList linkedListC = c(linkedList);
        if (linkedListC.size() > 0) {
            a(linkedListC);
        }
    }
}
