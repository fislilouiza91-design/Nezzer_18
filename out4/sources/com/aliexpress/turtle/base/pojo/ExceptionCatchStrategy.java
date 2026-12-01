package com.aliexpress.turtle.base.pojo;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ExceptionCatchStrategy extends Switch {
    public List<ExceptionItem> fixList = new ArrayList();

    private List<ExceptionItem> getTypeExceptionList(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (int i = 0; i < this.fixList.size(); i++) {
                ExceptionItem exceptionItem = this.fixList.get(i);
                if (exceptionItem != null && str.equals(exceptionItem.type)) {
                    arrayList.add(exceptionItem);
                }
            }
        }
        return arrayList;
    }

    public void add(ExceptionItem exceptionItem) {
        List<ExceptionItem> list = this.fixList;
        if (list == null || exceptionItem == null) {
            return;
        }
        list.add(exceptionItem);
    }

    public boolean exceptionMatch(String str, String str2, Throwable th) {
        List<ExceptionItem> typeExceptionList;
        try {
            if (!TextUtils.isEmpty(str) && (typeExceptionList = getTypeExceptionList(str)) != null && typeExceptionList.size() > 0) {
                for (int i = 0; i < typeExceptionList.size(); i++) {
                    ExceptionItem exceptionItem = typeExceptionList.get(i);
                    if (exceptionItem != null && exceptionItem.match(str2, th)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
