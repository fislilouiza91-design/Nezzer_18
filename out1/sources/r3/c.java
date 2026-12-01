package r3;

import android.text.TextUtils;
import androidx.core.os.l;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String[] f15588a = new String[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile String[] f15589b = new String[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile String[][] f15590c = new String[0][];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[][] f15591d = {new String[]{s3.b.f("7f1*-00f-1004-8042"), s3.b.f("77*-01f-1004-8042")}, new String[]{s3.b.f("7f1*-00f-1004-8042"), s3.b.f("77*-01f-1004-8042")}, null};

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053943427")) {
            return (String) iSurgeon.surgeon$dispatch("2053943427", new Object[0]);
        }
        if (anet.channel.g.d() == null) {
            ALog.f("awcn.DispatchConstants", "getAmdcServerDomain context is null", null, new Object[0]);
            return CodeInputView.EMPTY_TEXT;
        }
        if (f15589b == null || f15589b.length == 0) {
            anet.channel.b.T1(anet.channel.g.d());
        }
        return f15589b[anet.channel.g.g().getEnvMode()];
    }

    public static String[] b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1826212516") ? (String[]) iSurgeon.surgeon$dispatch("-1826212516", new Object[0]) : f15590c[anet.channel.g.g().getEnvMode()];
    }

    public static String[] c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "598163676")) {
            return (String[]) iSurgeon.surgeon$dispatch("598163676", new Object[0]);
        }
        return f15591d[anet.channel.g.g().getEnvMode()];
    }

    public static boolean d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1018085609")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1018085609", new Object[]{str})).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equalsIgnoreCase(a());
    }

    public static void e(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1620797362")) {
            iSurgeon.surgeon$dispatch("-1620797362", new Object[]{strArr});
            return;
        }
        if (strArr.length < 2) {
            throw new IllegalArgumentException("domains is null or length < 2");
        }
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (TextUtils.isEmpty(strArr[i10])) {
                throw new IllegalArgumentException(l.c(i10, "domains[", "] is null or empty"));
            }
        }
        f15589b = strArr;
        if ("amdc.lazada.com".equals(strArr[0])) {
            f15590c = new String[][]{new String[]{"47.246.109.96", "47.246.158.28", "47.246.146.229"}, new String[]{"47.246.167.204"}, null};
        } else if ("amdc.aliexpress.com".equals(strArr[0])) {
            f15590c = new String[][]{new String[]{"47.246.174.101", "47.246.173.157", "47.246.131.162", "47.246.131.180"}, new String[]{"47.246.174.61", "47.246.131.111"}, null};
        }
    }
}
