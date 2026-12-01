package com.alibaba.analytics.core.config;

import com.alibaba.analytics.core.model.LogField;
import com.ta.audid.Constants;
import com.ut.device.UTDevice;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p extends m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p f11044d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Random f11046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f11047c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11048a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public HashMap f11049b = new HashMap();
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f11050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f11051b;
    }

    public p() {
        this.f11045a = 0;
        this.f11046b = null;
        this.f11047c = null;
        String utdid = UTDevice.getUtdid(fh.c.E.f52811b);
        if (utdid == null || utdid.equals(Constants.UTDID_INVALID)) {
            this.f11045a = 0;
        } else {
            this.f11045a = Math.abs(ph.m.c(utdid)) % 10000;
        }
        ph.e.f("UTSampleConfBiz", "deviceSample", Integer.valueOf(this.f11045a));
        this.f11046b = new Random();
        this.f11047c = new HashMap();
    }

    public static p c() {
        if (f11044d == null) {
            f11044d = new p();
        }
        return f11044d;
    }

    public static a g(String str) {
        try {
            a aVar = new a();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("cp")) {
                aVar.f11048a = jSONObject.optInt("cp");
            }
            if (jSONObject.has(UTDataCollectorNodeColumn.ARG1)) {
                HashMap map = new HashMap();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(UTDataCollectorNodeColumn.ARG1);
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, Integer.valueOf(Integer.parseInt(jSONObjectOptJSONObject.optString(next))));
                    }
                }
                aVar.f11049b = map;
            }
            return aVar;
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    @Override // com.alibaba.analytics.core.config.m
    public final String[] a() {
        return new String[]{"ut_sample"};
    }

    @Override // com.alibaba.analytics.core.config.m
    public final synchronized void b(String str, HashMap map) {
        a aVarG;
        this.f11047c.clear();
        for (String str2 : map.keySet()) {
            String str3 = (String) map.get(str2);
            if (str3 != null && (aVarG = g(str3)) != null) {
                this.f11047c.put(str2, aVarG);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006f A[ADDED_TO_REGION] */
    public final b d(int i12, int i13, String str) {
        int i14;
        String strValueOf = String.valueOf(i12);
        b bVar = new b();
        boolean z12 = false;
        bVar.f11050a = false;
        bVar.f11051b = false;
        HashMap map = this.f11047c;
        if (!map.containsKey(strValueOf)) {
            bVar.f11050a = false;
            return bVar;
        }
        a aVar = (a) map.get(strValueOf);
        bVar.f11051b = true;
        aVar.getClass();
        if (str != null) {
            try {
                Iterator it = aVar.f11049b.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        String strSubstring = (String) it.next();
                        if (strSubstring.startsWith("%") && strSubstring.endsWith("%")) {
                            strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                        }
                        if (str.equals(strSubstring)) {
                            int iIntValue = ((Integer) aVar.f11049b.get(strSubstring)).intValue();
                            if (iIntValue != 0 && i13 < iIntValue) {
                                z12 = true;
                            }
                        }
                        i14 = aVar.f11048a;
                        if (i14 != 0 && i13 < i14) {
                            z12 = true;
                        }
                    } else {
                        i14 = aVar.f11048a;
                        if (i14 != 0) {
                            z12 = true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        } else {
            i14 = aVar.f11048a;
            if (i14 != 0) {
                z12 = true;
            }
        }
        bVar.f11050a = z12;
        return bVar;
    }

    public final synchronized boolean e(int i12, String str) {
        try {
            if (fh.c.E.d()) {
                return true;
            }
            if (this.f11047c.size() == 0) {
                return true;
            }
            int iNextInt = (i12 == 19998 || i12 == 19997) ? this.f11045a : this.f11046b.nextInt(10000);
            b bVarD = d(i12, iNextInt, str);
            if (bVarD.f11050a) {
                return true;
            }
            if (bVarD.f11051b) {
                return false;
            }
            b bVarD2 = d(i12 - (i12 % 10), iNextInt, str);
            if (bVarD2.f11050a) {
                return true;
            }
            if (bVarD2.f11051b) {
                return false;
            }
            b bVarD3 = d(i12 - (i12 % 100), iNextInt, str);
            if (bVarD3.f11050a) {
                return true;
            }
            if (bVarD3.f11051b) {
                return false;
            }
            b bVarD4 = d(i12 - (i12 % 1000), iNextInt, str);
            if (bVarD4.f11050a) {
                return true;
            }
            if (bVarD4.f11051b) {
                return false;
            }
            b bVarD5 = d(-1, iNextInt, str);
            if (bVarD5.f11050a) {
                return true;
            }
            return bVarD5.f11051b ? false : false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized boolean f(Map<String, String> map) {
        try {
        } catch (Exception e12) {
            ph.e.h("UTSampleConfBiz", e12, new Object[0]);
            return false;
        }
        return e(Integer.parseInt(map.get(LogField.EVENTID.toString())), map.get(LogField.ARG1.toString()));
    }
}
