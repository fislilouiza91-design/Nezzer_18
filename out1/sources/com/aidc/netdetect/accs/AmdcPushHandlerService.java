package com.aidc.netdetect.accs;

import android.text.TextUtils;
import android.util.Log;
import anet.channel.strategy.l;
import com.aidc.netdetect.a;
import com.aidc.netdetect.g;
import com.aidc.netdetect.j;
import com.aidc.netdetect.k;
import com.aidc.netdetect.q;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.aranger.exception.IPCException;
import fh.b;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AmdcPushHandlerService extends TaoBaseService {
    public static final String KEY_ALLOW_SAMPLING = "utAllowSampling";
    public static final String KEY_AMDC_DATA = "amdcData";
    public static final String KEY_DETECT_DATA = "detectData";

    public static void a(JSONObject jSONObject) {
        l lVar;
        if (jSONObject.containsKey(KEY_ALLOW_SAMPLING)) {
            String string = jSONObject.getString(KEY_ALLOW_SAMPLING);
            b.c("netd.AmdcPushHandlerService", "amdc push utAllowSampling:" + string);
            try {
                l lVar2 = a.a().f6318c;
                if (lVar2 != null) {
                    lVar2.b(string);
                }
            } catch (Throwable th2) {
                b.b("netd.AmdcPushHandlerService", "processAmdcPush error: " + Log.getStackTraceString(th2));
            }
        }
        if (jSONObject.containsKey(KEY_DETECT_DATA)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(KEY_DETECT_DATA);
            b.b("netd.AmdcPushHandlerService", "amdc push 单用户探测:" + jSONObject2);
            String string2 = jSONObject2.getString("host");
            String string3 = jSONObject2.getString("az");
            String string4 = jSONObject2.getString("detectJobId");
            String string5 = jSONObject2.getString("detectCount");
            g gVar = new g();
            gVar.f6340a = string2;
            gVar.f6343d = string4;
            gVar.f6341b = string3;
            gVar.f6348i = string5;
            gVar.f6344e = jSONObject2;
            ArrayList arrayList = new ArrayList();
            arrayList.add(gVar);
            k kVar = a.a().f6317b;
            if (kVar != null) {
                q.f6386a.schedule(new j(kVar, arrayList, 0), 0L, TimeUnit.SECONDS);
            }
        }
        if (jSONObject.containsKey(KEY_AMDC_DATA)) {
            String string6 = jSONObject.getString(KEY_AMDC_DATA);
            if (TextUtils.isEmpty(string6) || (lVar = a.a().f6318c) == null) {
                return;
            }
            lVar.a(string6);
        }
    }

    public void onBind(String str, int i10, TaoBaseService.ExtraInfo extraInfo) throws IPCException {
        b.b("netd.AmdcPushHandlerService", "onBind:" + i10);
    }

    public void onData(String str, String str2, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) throws IPCException {
        try {
            String str4 = new String(bArr);
            b.c("netd.AmdcPushHandlerService", str + " ,data:" + str4);
            a(JSON.parseObject(str4));
        } catch (Throwable th2) {
            b.b("netd.AmdcPushHandlerService", "onData error: " + Log.getStackTraceString(th2));
        }
    }

    public void onResponse(String str, String str2, int i10, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) throws IPCException {
        StringBuilder sbA = androidx.core.app.q.a(i10, "onResponse:", ",data:");
        sbA.append(new String(bArr));
        b.b("netd.AmdcPushHandlerService", sbA.toString());
    }

    public void onSendData(String str, String str2, int i10, TaoBaseService.ExtraInfo extraInfo) throws IPCException {
        b.b("netd.AmdcPushHandlerService", "onSendData:" + i10);
    }

    public void onUnbind(String str, int i10, TaoBaseService.ExtraInfo extraInfo) throws IPCException {
        b.b("netd.AmdcPushHandlerService", "onUnbind:" + i10);
    }
}
