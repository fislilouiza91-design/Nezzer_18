package anet.channel.session;

import com.aliexpress.common.config.EnvConfig;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class h {
    public static boolean a(za0.g gVar) {
        return EnvConfig.PREPARE == gVar.h();
    }

    public static String b(int i10, int i11, String str) {
        return str.substring(i11, str.length() - i10);
    }

    public static String c(StringBuilder sb2, Object obj, char c10) {
        sb2.append(obj);
        sb2.append(c10);
        return sb2.toString();
    }

    public static StringBuilder d(String str, String str2, Object[] objArr, String str3, String str4) {
        com.aliexpress.service.utils.l.c(str, str2, objArr);
        StringBuilder sb2 = new StringBuilder(str3);
        sb2.append(str4);
        return sb2;
    }

    public static void e(Throwable th2, StringBuilder sb2, String str, String str2) {
        sb2.append(th2.toString());
        TBSdkLog.d(str, str2, sb2.toString());
    }
}
