package com.taobao.android.launcher.statistics;

import android.content.Context;
import com.alibaba.motu.crashreportadapter.AdapterExceptionModule;
import com.alibaba.motu.crashreportadapter.module.AggregationType;
import com.alibaba.motu.crashreportadapter.module.BusinessType;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MotuCrash {
    public static void reportCrash(Context context, String str, Throwable th2) {
        String str2;
        AdapterExceptionModule adapterExceptionModule = new AdapterExceptionModule();
        adapterExceptionModule.businessType = BusinessType.LAUNCHER_ERROR;
        adapterExceptionModule.aggregationType = AggregationType.CONTENT;
        adapterExceptionModule.exceptionId = String.valueOf(str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.valueOf(str));
        sb2.append("：");
        if (th2 != null) {
            str2 = th2.getMessage() + "，" + th2.getCause();
        } else {
            str2 = "nothing";
        }
        sb2.append(str2);
        adapterExceptionModule.exceptionCode = sb2.toString();
        adapterExceptionModule.exceptionDetail = android.taobao.windvane.embed.a.c("https://launcher.taobao.com/exception/", str);
        adapterExceptionModule.throwable = th2;
        adapterExceptionModule.thread = Thread.currentThread();
        adapterExceptionModule.exceptionVersion = "1.0.0.0";
        HashMap map = new HashMap(2);
        map.put("name", str);
        map.put("launch", "next launch");
        adapterExceptionModule.exceptionArgs = map;
        LazyExecutor.Motu.ADAPTER_HANDLER.adapter(context, adapterExceptionModule);
    }
}
