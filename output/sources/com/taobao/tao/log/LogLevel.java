package com.taobao.tao.log;

import com.aliexpress.module.wish.service.pojo.WishListGroupView;
import com.taobao.accs.flowcontrol.FlowControl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum LogLevel {
    ALL(FlowControl.SERVICE_ALL, 0),
    V("V", 0),
    D("D", 1),
    I("I", 2),
    W("W", 3),
    E("E", 4),
    F("F", 5),
    N(WishListGroupView.TYPE_PRIVATE, 6),
    L("L", 6);

    private int index;
    private String name;

    LogLevel(String str, int i12) {
        this.name = str;
        this.index = i12;
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }

    public static String getName(int i12) {
        for (LogLevel logLevel : values()) {
            if (logLevel.getIndex() == i12) {
                return logLevel.name;
            }
        }
        return null;
    }
}
