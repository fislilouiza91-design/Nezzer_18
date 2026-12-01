package tr0;

import android.os.Build;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f69667a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f69668b = new ArrayList();

    static {
        a("SM-N9000Q,SM-P601,SM-A300F,SM-J330F,SM-J400M,SM-A750FN,SM-A730F,BBF100-6,GT-P7500".toLowerCase());
        a("BBF100-6,BBB100-2,BBE100-4,BBF100-1,BBB100-1,BBF100-2".toLowerCase());
        a("BBD100-1,BBE100-5,BBE100-1,BBB100-7,Philips S386".toLowerCase());
        a("SM-A530F,BLL-L21,BBE100-1,BBE100-2,SM-J510MN,EVA-L09,LG-X230,Azumi_IRO_A5_Q".toLowerCase());
        String lowerCase = "blackberry".toLowerCase();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "893973188")) {
            iSurgeon.surgeon$dispatch("893973188", new Object[]{lowerCase});
            return;
        }
        if (lowerCase != null) {
            for (String str : lowerCase.split(",")) {
                if (str != null) {
                    f69668b.add(str.toLowerCase());
                }
            }
        }
    }

    public static void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-396198938")) {
            iSurgeon.surgeon$dispatch("-396198938", new Object[]{str});
            return;
        }
        if (str != null) {
            for (String str2 : str.split(",")) {
                if (str2 != null) {
                    f69667a.add(str2.toLowerCase());
                }
            }
        }
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1720810140")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1720810140", new Object[0])).booleanValue();
        }
        String str = Build.MODEL;
        String str2 = Build.BRAND;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return true;
        }
        return (f69668b.contains(str2.toLowerCase()) || f69667a.contains(str.toLowerCase())) ? false : true;
    }
}
