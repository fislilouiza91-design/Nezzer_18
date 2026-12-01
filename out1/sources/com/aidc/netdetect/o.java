package com.aidc.netdetect;

import com.alibaba.fastjson.JSONObject;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f6377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f6380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a.C0061a f6381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f6382f;

    public static void b(JSONObject jSONObject) {
        String str = w6.c.b() + "/.policy";
        try {
            String string = jSONObject.toString();
            File file = new File(str);
            if (!file.exists()) {
                new File(file.getParent()).mkdirs();
                file.createNewFile();
            }
            file.setWritable(true);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(string.getBytes(Charset.forName("UTF-8")));
            fileOutputStream.close();
        } catch (IOException e10) {
            e10.getMessage();
            e10.toString();
        }
    }

    public final String a() {
        if (this.f6378b != null) {
            fh.b.b("netd.PolicyMgr", "getNetDetectKey mNetDetectKey:" + this.f6378b);
            return this.f6378b;
        }
        if (this.f6379c == null) {
            return null;
        }
        fh.b.b("netd.PolicyMgr", "getNetDetectKey mLocalNetDetectKey:" + this.f6379c);
        return this.f6379c;
    }
}
