package com.aidc.netdetect;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f6376a;

    public n(o oVar) {
        this.f6376a = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f6376a;
        if (oVar.f6377a == null) {
            File file = new File(w6.c.b() + "/.policy");
            JSONObject object = null;
            if (file.exists()) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    byte[] bArr = new byte[(int) file.length()];
                    if (fileInputStream.read(bArr) != -1) {
                        object = JSON.parseObject(new String(bArr, StandardCharsets.UTF_8));
                    }
                } catch (JSONException | IOException e10) {
                    e10.getMessage();
                    e10.toString();
                }
            }
            if (object != null) {
                synchronized (oVar) {
                    try {
                        if (oVar.f6377a != null) {
                            oVar.f6377a = object;
                            oVar.f6379c = object.getString("netDetectKey");
                            a.C0061a c0061a = oVar.f6381e;
                            if (c0061a != null) {
                                q.f6387b.submit(new c(a.this, object, 0));
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }
}
