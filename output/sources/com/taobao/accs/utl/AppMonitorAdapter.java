package com.taobao.accs.utl;

import p3.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AppMonitorAdapter {
    public static void commitAlarmFail(String str, String str2, String str3, String str4, String str5) {
        p3.a aVar = new p3.a();
        aVar.f65441e = str;
        aVar.f65442f = str2;
        aVar.f65438b = str3;
        aVar.f65439c = str4;
        aVar.f65440d = str5;
        aVar.f65437a = false;
        y2.a.f73674a.a(aVar);
    }

    public static void commitAlarmSuccess(String str, String str2, String str3) {
        p3.a aVar = new p3.a();
        aVar.f65441e = str;
        aVar.f65442f = str2;
        aVar.f65438b = str3;
        aVar.f65437a = true;
        y2.a.f73674a.a(aVar);
    }

    public static void commitCount(String str, String str2, String str3, double d12) {
        b bVar = new b();
        bVar.f65445c = str;
        bVar.f65446d = str2;
        bVar.f65443a = str3;
        bVar.f65444b = d12;
        y2.a.f73674a.b(bVar);
    }
}
