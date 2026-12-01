package com.aidc.netdetect;

import android.net.Uri;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.util.Log;
import androidx.p004work.Data;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f6375b;

    public m(o oVar, String str) {
        this.f6375b = oVar;
        this.f6374a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject object;
        o oVar = this.f6375b;
        String str = this.f6374a;
        if (str.equals(oVar.a())) {
            fh.b.b("netd.PolicyMgr", "detectKey相同，不需要更新");
            return;
        }
        if (oVar.f6382f == null) {
            fh.b.b("netd.PolicyMgr", "amdc host为空!");
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse("https://" + oVar.f6382f + "/amdc/netDetect?").buildUpon();
        builderBuildUpon.appendQueryParameter("netDetectKey", str);
        builderBuildUpon.appendQueryParameter("appKey", oVar.f6380d.f6337b).appendQueryParameter("appVersion", oVar.f6380d.f6338c);
        try {
            URL url = new URL(builderBuildUpon.build().toString());
            fh.b.b("netd.PolicyMgr", "updatePolicySync: " + url);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(20000);
            httpURLConnection.setReadTimeout(20000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 200) {
                fh.b.b("netd.PolicyMgr", "amdc/netDetect 请求失败code：" + responseCode + ",msg:" + httpURLConnection.getResponseMessage() + ",请求 url: " + url);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("errCode", (Object) Integer.valueOf(responseCode));
                    jSONObject.put("errMsg", (Object) httpURLConnection.getResponseMessage());
                    jSONObject.put("domain", (Object) oVar.f6382f);
                    jSONObject.put(WVPluginManager.KEY_METHOD, (Object) "amdc/netDetect");
                    w6.a.a(jSONObject, true);
                    return;
                } catch (Throwable th2) {
                    fh.b.b("netd.PolicyMgr", "reportExceptionPoint exception:" + Log.getStackTraceString(th2));
                    return;
                }
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            byte[] bArr = new byte[Data.MAX_DATA_BYTES];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 <= 0) {
                    break;
                } else {
                    byteArrayOutputStream.write(bArr, 0, i10);
                }
            }
            String string = byteArrayOutputStream.toString("utf-8");
            try {
                object = JSON.parseObject(string);
            } catch (Throwable unused) {
                fh.b.b("netd.PolicyMgr", "updatePolicySync JSON parse策略异常: " + string);
                object = null;
            }
            if (object == null) {
                fh.b.b("netd.PolicyMgr", "updatePolicySync 获取的policy解析后为空");
                return;
            }
            synchronized (oVar) {
                oVar.f6377a = object;
                oVar.f6378b = object.getString("netDetectKey");
            }
            fh.b.b("netd.PolicyMgr", "amdc/netDetect 策略获取成功：" + oVar.f6377a);
            a.C0061a c0061a = oVar.f6381e;
            if (c0061a != null) {
                q.f6387b.submit(new c(a.this, object, 0));
            }
            o.b(object);
        } catch (Throwable unused2) {
        }
    }
}
