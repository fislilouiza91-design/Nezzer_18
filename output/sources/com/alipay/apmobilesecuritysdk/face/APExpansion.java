package com.alipay.apmobilesecuritysdk.face;

import java.util.Map;
import o.a;
import o.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class APExpansion {
    private static ExpansionForEvent mExpansionForEvent;
    private static ExpansionForLog mExpansionForLog;

    public interface ExpansionForEvent {
        void on(String str, String str2, String str3, Map<String, String> map);
    }

    public interface ExpansionForLog {
        void print(String str, String str2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.alipay.apmobilesecuritysdk.face.APExpansion$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.alipay.apmobilesecuritysdk.face.APExpansion$2] */
    public static void registerLog(ExpansionForLog expansionForLog, ExpansionForEvent expansionForEvent) {
        mExpansionForLog = expansionForLog;
        b.f63584a = new b.a() { // from class: com.alipay.apmobilesecuritysdk.face.APExpansion.1
            @Override // o.b.a
            public void print(String str, String str2) {
                try {
                    APExpansion.mExpansionForLog.print(str, str2);
                } catch (Throwable th2) {
                    b.e("SEC_SDK-apdid", th2);
                }
            }
        };
        mExpansionForEvent = expansionForEvent;
        a.f63583a = new a.InterfaceC0805a() { // from class: com.alipay.apmobilesecuritysdk.face.APExpansion.2
            @Override // o.a.InterfaceC0805a
            public void on(String str, String str2, String str3, Map<String, String> map) {
                try {
                    APExpansion.mExpansionForEvent.on(str, str2, str3, map);
                } catch (Throwable th2) {
                    b.e("SEC_SDK-apdid", th2);
                }
            }
        };
    }
}
