package com.alibaba.analytics.core.config;

import com.alibaba.analytics.core.model.LogField;
import com.ut.device.UTDevice;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p extends m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p f8937d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Random f8939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f8940c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8941a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public HashMap f8942b = new HashMap();
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f8943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f8944b;
    }

    public p() {
        this.f8938a = 0;
        this.f8939b = null;
        this.f8940c = null;
        String utdid = UTDevice.getUtdid(fh.c.E.f13359b);
        if (utdid == null || utdid.equals("ffffffffffffffffffffffff")) {
            this.f8938a = 0;
        } else {
            this.f8938a = Math.abs(ph.m.c(utdid)) % 10000;
        }
        ph.e.f("UTSampleConfBiz", "deviceSample", Integer.valueOf(this.f8938a));
        this.f8939b = new Random();
        this.f8940c = new HashMap();
    }

    public static p c() {
        if (f8937d == null) {
            f8937d = new p();
        }
        return f8937d;
    }

    public static a g(String str) {
        try {
            a aVar = new a();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("cp")) {
                aVar.f8941a = jSONObject.optInt("cp");
            }
            if (jSONObject.has("arg1")) {
                HashMap map = new HashMap();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg1");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, Integer.valueOf(Integer.parseInt(jSONObjectOptJSONObject.optString(next))));
                    }
                }
                aVar.f8942b = map;
            }
            return aVar;
        } catch (Exception e10) {
            e10.printStackTrace();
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
        this.f8940c.clear();
        for (String str2 : map.keySet()) {
            String str3 = (String) map.get(str2);
            if (str3 != null && (aVarG = g(str3)) != null) {
                this.f8940c.put(str2, aVarG);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006f A[ADDED_TO_REGION] */
    public final b d(int i10, int i11, String str) {
        int i12;
        String strValueOf = String.valueOf(i10);
        b bVar = new b();
        boolean z10 = false;
        bVar.f8943a = false;
        bVar.f8944b = false;
        HashMap map = this.f8940c;
        if (!map.containsKey(strValueOf)) {
            bVar.f8943a = false;
            return bVar;
        }
        a aVar = (a) map.get(strValueOf);
        bVar.f8944b = true;
        aVar.getClass();
        if (str != null) {
            try {
                Iterator it = aVar.f8942b.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        String strSubstring = (String) it.next();
                        if (strSubstring.startsWith("%") && strSubstring.endsWith("%")) {
                            strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                        }
                        if (str.equals(strSubstring)) {
                            int iIntValue = ((Integer) aVar.f8942b.get(strSubstring)).intValue();
                            if (iIntValue != 0 && i11 < iIntValue) {
                                z10 = true;
                            }
                        }
                        i12 = aVar.f8941a;
                        if (i12 != 0 && i11 < i12) {
                            z10 = true;
                        }
                    } else {
                        i12 = aVar.f8941a;
                        if (i12 != 0) {
                            z10 = true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        } else {
            i12 = aVar.f8941a;
            if (i12 != 0) {
                z10 = true;
            }
        }
        bVar.f8943a = z10;
        return bVar;
    }

    public final synchronized boolean e(int i10, String str) {
        try {
            if (fh.c.E.d()) {
                return true;
            }
            if (this.f8940c.size() == 0) {
                return true;
            }
            int iNextInt = (i10 == 19998 || i10 == 19997) ? this.f8938a : this.f8939b.nextInt(10000);
            b bVarD = d(i10, iNextInt, str);
            if (bVarD.f8943a) {
                return true;
            }
            if (bVarD.f8944b) {
                return false;
            }
            b bVarD2 = d(i10 - (i10 % 10), iNextInt, str);
            if (bVarD2.f8943a) {
                return true;
            }
            if (bVarD2.f8944b) {
                return false;
            }
            b bVarD3 = d(i10 - (i10 % 100), iNextInt, str);
            if (bVarD3.f8943a) {
                return true;
            }
            if (bVarD3.f8944b) {
                return false;
            }
            b bVarD4 = d(i10 - (i10 % 1000), iNextInt, str);
            if (bVarD4.f8943a) {
                return true;
            }
            if (bVarD4.f8944b) {
                return false;
            }
            b bVarD5 = d(-1, iNextInt, str);
            if (bVarD5.f8943a) {
                return true;
            }
            return bVarD5.f8944b ? false : false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized boolean f(Map<String, String> map) {
        try {
        } catch (Exception e10) {
            ph.e.h("UTSampleConfBiz", e10, new Object[0]);
            return false;
        }
        return e(Integer.parseInt(map.get(LogField.EVENTID.toString())), map.get(LogField.ARG1.toString()));
    }
}
