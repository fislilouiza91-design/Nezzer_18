package com.aliexpress.app.init.tasks;

import android.os.Build;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f25171a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f25172b = new ArrayList();

    static {
        a("SM-N9000Q,SM-P601,SM-A300F,SM-J330F,SM-J400M,SM-A750FN,SM-A730F,BBF100-6,GT-P7500".toLowerCase());
        a("BBF100-6,BBB100-2,BBE100-4,BBF100-1,BBB100-1,BBF100-2".toLowerCase());
        a("BBD100-1,BBE100-5,BBE100-1,BBB100-7,Philips S386".toLowerCase());
        a("SM-A530F,BLL-L21,BBE100-1,BBE100-2,SM-J510MN,EVA-L09,LG-X230,Azumi_IRO_A5_Q".toLowerCase());
        String lowerCase = "blackberry".toLowerCase();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877758952")) {
            iSurgeon.surgeon$dispatch("-1877758952", new Object[]{lowerCase});
            return;
        }
        if (lowerCase != null) {
            for (String str : lowerCase.split(",")) {
                if (str != null) {
                    f25172b.add(str.toLowerCase());
                }
            }
        }
    }

    public static void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1127036218")) {
            iSurgeon.surgeon$dispatch("1127036218", new Object[]{str});
            return;
        }
        if (str != null) {
            for (String str2 : str.split(",")) {
                if (str2 != null) {
                    f25171a.add(str2.toLowerCase());
                }
            }
        }
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1773976208")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1773976208", new Object[0])).booleanValue();
        }
        String str = Build.MODEL;
        String str2 = Build.BRAND;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return true;
        }
        return (f25172b.contains(str2.toLowerCase()) || f25171a.contains(str.toLowerCase())) ? false : true;
    }
}
