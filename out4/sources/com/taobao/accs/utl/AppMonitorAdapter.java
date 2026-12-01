package com.taobao.accs.utl;

import p3.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AppMonitorAdapter {
    public static void commitAlarmFail(String str, String str2, String str3, String str4, String str5) {
        p3.a aVar = new p3.a();
        aVar.e = str;
        aVar.f = str2;
        aVar.b = str3;
        aVar.c = str4;
        aVar.d = str5;
        aVar.a = false;
        y2.a.a.a(aVar);
    }

    public static void commitAlarmSuccess(String str, String str2, String str3) {
        p3.a aVar = new p3.a();
        aVar.e = str;
        aVar.f = str2;
        aVar.b = str3;
        aVar.a = true;
        y2.a.a.a(aVar);
    }

    public static void commitCount(String str, String str2, String str3, double d) {
        b bVar = new b();
        bVar.c = str;
        bVar.d = str2;
        bVar.a = str3;
        bVar.b = d;
        y2.a.a.b(bVar);
    }
}
