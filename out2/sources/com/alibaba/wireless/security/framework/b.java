package com.alibaba.wireless.security.framework;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b {
    private static String h = "version";
    private static String i = "lib_dep_version";
    private static String j = "lib_dep_arch";
    private static String k = "target_plugin";
    private static String l = "sg_version";
    private volatile JSONObject a;
    private boolean b = true;
    private int c = 0;
    private boolean d = true;
    private String e = InitSecurityBridge.BLANK_STRING;
    private boolean f = true;
    private String g = InitSecurityBridge.BLANK_STRING;

    public b(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public static b a(File file) throws Throwable {
        if (file != null && file.exists()) {
            try {
                String strA = com.alibaba.wireless.security.framework.utils.a.a(file);
                if (strA != null && strA.length() > 0) {
                    JSONObject jSONObject = new JSONObject(strA);
                    if ("1.0".equals(jSONObject.getString(h))) {
                        return new b(jSONObject);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public int b() {
        int i2;
        if (this.b) {
            try {
                i2 = Integer.parseInt(a().getString(i));
            } catch (Exception unused) {
                i2 = 0;
            }
            this.c = i2;
            this.b = false;
        }
        return this.c;
    }

    public String c() {
        String string;
        if (this.d) {
            try {
                string = a().getString(j);
            } catch (Exception unused) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            this.e = string;
            this.d = false;
        }
        return this.e;
    }

    public HashMap<String, String> d() {
        HashMap<String, String> map = new HashMap<>();
        try {
            JSONObject jSONObject = a().getJSONObject(l);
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
        if (this.f) {
            try {
                string = a().getString(k);
            } catch (Exception unused) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            this.g = string;
            this.f = false;
        }
        return this.g;
    }

    public String a(String str) {
        try {
            return a().getString(str);
        } catch (Exception unused) {
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public JSONObject a() {
        return this.a;
    }
}
