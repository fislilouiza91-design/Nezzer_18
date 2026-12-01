package com.alipay.android.phone.mobilesdk.socketcraft.monitor;

import android.taobao.windvane.webview.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DataflowMonitorModel {
    public static final String METHOD_NAME_CLOSE = "close";
    public static final String METHOD_NAME_CONNECTION = "connect";
    public static final String METHOD_NAME_RECEIVE = "receive";
    public static final String METHOD_NAME_SEND = "send";
    public String methodName;
    public String ownerId;
    public int receiveSize;
    public int sendSize;
    public String url;

    public DataflowMonitorModel(String str, String str2, String str3, int i12, int i13) {
        this.url = str;
        this.ownerId = str2;
        this.methodName = str3;
        this.sendSize = i12;
        this.receiveSize = i13;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DataflowMonitorModel{url='");
        sb2.append(this.url);
        sb2.append("', ownerId=");
        sb2.append(this.ownerId);
        sb2.append(", methodName=");
        sb2.append(this.methodName);
        sb2.append(", sendSize=");
        sb2.append(this.sendSize);
        sb2.append(", receiveSize=");
        return c.a(sb2, this.receiveSize, '}');
    }
}
