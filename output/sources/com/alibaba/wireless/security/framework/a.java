package com.alibaba.wireless.security.framework;

import android.content.pm.PackageInfo;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PackageInfo f15041c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f15039a = null;

    public a(String str) {
        this.f15040b = str;
    }

    public String a(String str) throws Throwable {
        try {
            JSONObject jSONObjectA = a();
            if (jSONObjectA != null) {
                return jSONObjectA.getString(str);
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public boolean b() {
        try {
            return new File(this.f15040b).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    public JSONObject a() throws Throwable {
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.f15039a;
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        try {
            String strA = com.alibaba.wireless.security.framework.utils.a.a(new File(this.f15040b));
            jSONObject = (strA == null || strA.length() <= 0) ? null : new JSONObject(strA);
        } catch (Exception unused) {
        }
        this.f15039a = jSONObject;
        return jSONObject;
    }

    public boolean a(PackageInfo packageInfo, String str) {
        File file;
        if (packageInfo == null || str == null) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", packageInfo.versionName);
            jSONObject.put("hasso", packageInfo.applicationInfo.metaData.getBoolean("hasso", false));
            jSONObject.put("pluginname", packageInfo.applicationInfo.metaData.getString("pluginname"));
            jSONObject.put("pluginclass", packageInfo.applicationInfo.metaData.getString("pluginclass"));
            jSONObject.put("dependencies", packageInfo.applicationInfo.metaData.getString("dependencies"));
            jSONObject.put("weakdependencies", packageInfo.applicationInfo.metaData.getString("weakdependencies"));
            jSONObject.put("weakdependenciesNotDelay", packageInfo.applicationInfo.metaData.getString("weakdependenciesNotDelay"));
            jSONObject.put("reversedependencies", packageInfo.applicationInfo.metaData.getString("reversedependencies"));
            jSONObject.put("thirdpartyso", packageInfo.applicationInfo.metaData.getBoolean("thirdpartyso"));
            jSONObject.put("keepaliveprocs", packageInfo.applicationInfo.metaData.getString("keepaliveprocs"));
            try {
                file = new File(this.f15040b);
                try {
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                } catch (Exception unused) {
                    if (!file.exists()) {
                        try {
                            file.createNewFile();
                        } catch (Exception unused2) {
                        }
                    }
                }
            } catch (Exception unused3) {
                file = null;
            }
            return com.alibaba.wireless.security.framework.utils.a.a(file, jSONObject.toString());
        } catch (Exception unused4) {
        }
    }
}
