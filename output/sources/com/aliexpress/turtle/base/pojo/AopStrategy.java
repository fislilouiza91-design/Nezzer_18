package com.aliexpress.turtle.base.pojo;

import com.alibaba.fastjson.JSON;
import ie.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AopStrategy extends Switch {
    public InstrumentationStrategy instrumentationStrategy;
    public SystemHandlerStrategy sysHandlerStrategy;

    public String toString() {
        try {
            int i12 = a.f55925a;
            return JSON.toJSONString(this);
        } catch (Throwable unused) {
            return "";
        }
    }
}
