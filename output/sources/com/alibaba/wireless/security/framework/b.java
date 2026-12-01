package com.alibaba.wireless.security.framework;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f15042h = "version";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f15043i = "lib_dep_version";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f15044j = "lib_dep_arch";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f15045k = "target_plugin";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f15046l = "sg_version";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile JSONObject f15047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15048b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15049c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15050d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f15051e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15052f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f15053g = "";

    public b(JSONObject jSONObject) {
        this.f15047a = jSONObject;
    }

    public static b a(File file) throws Throwable {
        if (file != null && file.exists()) {
            try {
                String strA = com.alibaba.wireless.security.framework.utils.a.a(file);
                if (strA != null && strA.length() > 0) {
                    JSONObject jSONObject = new JSONObject(strA);
                    if ("1.0".equals(jSONObject.getString(f15042h))) {
                        return new b(jSONObject);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public int b() {
        int i12;
        if (this.f15048b) {
            try {
                i12 = Integer.parseInt(a().getString(f15043i));
            } catch (Exception unused) {
                i12 = 0;
            }
            this.f15049c = i12;
            this.f15048b = false;
        }
        return this.f15049c;
    }

    public String c() {
        String string;
        if (this.f15050d) {
            try {
                string = a().getString(f15044j);
            } catch (Exception unused) {
                string = "";
            }
            this.f15051e = string;
            this.f15050d = false;
        }
        return this.f15051e;
    }

    public HashMap<String, String> d() {
        HashMap<String, String> map = new HashMap<>();
        try {
            JSONObject jSONObject = a().getJSONObject(f15046l);
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            }
        } catch (Exception unused) {
        }
        return map;
    }

    public String e() {
        String string;
        if (this.f15052f) {
            try {
                string = a().getString(f15045k);
            } catch (Exception unused) {
                string = "";
            }
            this.f15053g = string;
            this.f15052f = false;
        }
        return this.f15053g;
    }

    public String a(String str) {
        try {
            return a().getString(str);
        } catch (Exception unused) {
            return "";
        }
    }

    public JSONObject a() {
        return this.f15047a;
    }
}
