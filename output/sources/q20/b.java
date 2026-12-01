package q20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.AliLogInterface;
import com.taobao.android.AliLogServiceFetcher;
import com.taobao.ju.track.impl.TrackImpl;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AliLogInterface f66155a = AliLogServiceFetcher.getLogService();

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "187682020")) {
                iSurgeon.surgeon$dispatch("187682020", new Object[]{this, str});
            } else {
                b.f66155a.loge("[Galaxy]", str);
            }
        }
    }

    public static void a(String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-935832670")) {
            iSurgeon.surgeon$dispatch("-935832670", new Object[]{"[Galaxy]", strArr});
            return;
        }
        AliLogInterface aliLogInterface = f66155a;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logd("[Galaxy]", d("[Galaxy]", strArr));
    }

    public static void b(String str, String str2, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "984415215")) {
            iSurgeon.surgeon$dispatch("984415215", new Object[]{str, str2, th2});
            return;
        }
        try {
            String[] strArr = {str2, ""};
            strArr[1] = th2.getMessage();
            c(str, strArr);
        } catch (Throwable unused) {
        }
    }

    public static void c(String str, String... strArr) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1423474339")) {
            iSurgeon.surgeon$dispatch("1423474339", new Object[]{str, strArr});
            return;
        }
        try {
            e.i(str, strArr);
        } catch (Throwable unused) {
        }
        if (f66155a == null) {
            return;
        }
        String strD = d(str, strArr);
        a aVar = new a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1274606836")) {
            iSurgeon2.surgeon$dispatch("-1274606836", new Object[]{strD, aVar});
            return;
        }
        if (strD == null) {
            return;
        }
        while (i12 < strD.length()) {
            int i13 = i12 + 4000;
            String strSubstring = strD.length() <= i13 ? strD.substring(i12) : strD.substring(i12, i13);
            if (i12 != 0) {
                strSubstring = android.taobao.windvane.embed.a.c("----- log split -----\n", strSubstring);
            }
            aVar.a(strSubstring);
            i12 = i13;
        }
    }

    public static String d(String str, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1045629040")) {
            return (String) iSurgeon.surgeon$dispatch("-1045629040", new Object[]{str, strArr});
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < strArr.length; i12++) {
            if (i12 == 0) {
                sb2.append(str);
                sb2.append(TrackImpl.PARAM_INTERNAL_SPM_SPLIT);
                sb2.append(strArr[i12]);
                if (strArr.length > 1) {
                    sb2.append(" |");
                }
            } else {
                sb2.append(" ");
                sb2.append(strArr[i12]);
            }
        }
        return sb2.toString();
    }

    public static void e(String str, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2024199513")) {
            iSurgeon.surgeon$dispatch("-2024199513", new Object[]{str, strArr});
            return;
        }
        AliLogInterface aliLogInterface = f66155a;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logi("[Galaxy]", d(str, strArr));
    }

    public static void f(String str, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "941327541")) {
            iSurgeon.surgeon$dispatch("941327541", new Object[]{str, strArr});
            return;
        }
        AliLogInterface aliLogInterface = f66155a;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logw("[Galaxy]", d(str, strArr));
    }
}
