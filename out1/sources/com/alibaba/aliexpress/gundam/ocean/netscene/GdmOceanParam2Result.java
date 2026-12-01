package com.alibaba.aliexpress.gundam.ocean.netscene;

import android.os.SystemClock;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GdmOceanParam2Result<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static boolean DEBUG = dn.a.a;
    private static final String TAG = "GdmOceanParam2Result";
    public JSONObject body;
    public Head head;

    public static class Head {

        /* JADX INFO: renamed from: ab, reason: collision with root package name */
        public String f7835ab;
        public String code;
        public String message;
        public String op;
        public String serverErrorCode;
        public long serverTime;
        public String traceId;
    }

    public T getBody(Class<T> cls) throws GdmRequestException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1743141471")) {
            return (T) iSurgeon.surgeon$dispatch("-1743141471", new Object[]{this, cls});
        }
        JSONObject jSONObject = this.body;
        if (jSONObject == null || jSONObject.size() <= 0) {
            return null;
        }
        try {
            long jUptimeMillis = DEBUG ? SystemClock.uptimeMillis() : 0L;
            long j10 = jUptimeMillis;
            T t7 = (T) JSON.parseObject(JSON.toJSONString(this.body), cls);
            if (DEBUG) {
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                l.e(TAG, "JSON.toJavaObject cost " + (jUptimeMillis2 - jUptimeMillis) + "ms entityClass:" + cls, new Object[0]);
                StringBuilder sb2 = new StringBuilder("getBody cost ");
                sb2.append(jUptimeMillis2 - j10);
                sb2.append("ms");
                l.e(TAG, sb2.toString(), new Object[0]);
            }
            return t7;
        } catch (JSONException e10) {
            l.b(TAG, e10.toString(), e10, new Object[0]);
            throw new GdmRequestException(GdmRequestException.CODE_JSONPROCESS_EXCEPTION, e10.getMessage(), e10, this.body.toString());
        }
    }
}
