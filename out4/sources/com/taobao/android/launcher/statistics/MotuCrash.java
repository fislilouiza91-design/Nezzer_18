package com.taobao.android.launcher.statistics;

import android.content.Context;
import com.alibaba.motu.crashreportadapter.AdapterExceptionModule;
import com.alibaba.motu.crashreportadapter.module.AggregationType;
import com.alibaba.motu.crashreportadapter.module.BusinessType;
import com.facebook.AuthenticationTokenClaims;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MotuCrash {
    public static void reportCrash(Context context, String str, Throwable th) {
        String str2;
        AdapterExceptionModule adapterExceptionModule = new AdapterExceptionModule();
        adapterExceptionModule.businessType = BusinessType.LAUNCHER_ERROR;
        adapterExceptionModule.aggregationType = AggregationType.CONTENT;
        adapterExceptionModule.exceptionId = String.valueOf(str);
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(str));
        sb.append("：");
        if (th != null) {
            str2 = th.getMessage() + "，" + th.getCause();
        } else {
            str2 = "nothing";
        }
        sb.append(str2);
        adapterExceptionModule.exceptionCode = sb.toString();
        adapterExceptionModule.exceptionDetail = android.taobao.windvane.embed.a.c("https://launcher.taobao.com/exception/", str);
        adapterExceptionModule.throwable = th;
        adapterExceptionModule.thread = Thread.currentThread();
        adapterExceptionModule.exceptionVersion = "1.0.0.0";
        HashMap map = new HashMap(2);
        map.put(AuthenticationTokenClaims.JSON_KEY_NAME, str);
        map.put("launch", "next launch");
        adapterExceptionModule.exceptionArgs = map;
        LazyExecutor.Motu.ADAPTER_HANDLER.adapter(context, adapterExceptionModule);
    }
}
