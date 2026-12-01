package com.aliexpress.turtle.base.pojo;

import com.alibaba.fastjson.JSON;
import ie.a;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ThreadExceptionStrategy extends Switch {
    public boolean ignoreAll;
    public List<String> ignoreNameList;
    public List<String> ignoreRegexList;

    public String toString() {
        try {
            int i = a.a;
            return JSON.toJSONString(this);
        } catch (Throwable unused) {
            return "";
        }
    }
}
