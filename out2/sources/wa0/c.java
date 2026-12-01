package wa0;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static int a;
    public static int b;
    public static int c;

    static {
        String string;
        DisplayMetrics displayMetrics = com.aidc.immortal.a.a.getResources().getDisplayMetrics();
        b = com.aliexpress.service.utils.a.i(com.aidc.immortal.a.a);
        c = displayMetrics.heightPixels;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1698586127")) {
            iSurgeon.surgeon$dispatch("-1698586127", new Object[0]);
            return;
        }
        try {
            string = com.aidc.immortal.a.a.getResources().getString(2131890607);
        } catch (Resources.NotFoundException unused) {
            string = "phone";
        }
        n(string);
    }

    public static int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1254385837") ? ((Integer) iSurgeon.surgeon$dispatch("1254385837", new Object[0])).intValue() : c;
    }

    public static int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2101555014") ? ((Integer) iSurgeon.surgeon$dispatch("-2101555014", new Object[0])).intValue() : a;
    }

    public static String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "697937636")) {
            return (String) iSurgeon.surgeon$dispatch("697937636", new Object[0]);
        }
        int i = a;
        if (i == 1) {
            return "PAD_LAND";
        }
        if (i == 2) {
            return "PAD_PORT";
        }
        if (i != 3) {
            return i != 4 ? "PHONE" : "PHONE_PORT";
        }
        return "PHONE_LAND";
    }

    public static int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1433181546") ? ((Integer) iSurgeon.surgeon$dispatch("-1433181546", new Object[0])).intValue() : b;
    }

    public static boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1244584874")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1244584874", new Object[0])).booleanValue();
        }
        int i = a;
        return i == 3 || i == 1;
    }

    public static boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2004196770")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2004196770", new Object[0])).booleanValue();
        }
        int i = a;
        return i == 1 || i == 2;
    }

    public static boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1861067251")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1861067251", new Object[0])).booleanValue();
        }
        return a == 1;
    }

    public static boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "411119011")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("411119011", new Object[0])).booleanValue();
        }
        int i = a;
        return (i == 2 || i == 1) ? false : true;
    }

    public static boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146307256")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1146307256", new Object[0])).booleanValue();
        }
        return a == 3;
    }

    public static boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1584558592")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1584558592", new Object[0])).booleanValue();
        }
        int i = a;
        return i == 4 || i == 2;
    }

    public static void k(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038327315")) {
            iSurgeon.surgeon$dispatch("-2038327315", new Object[]{fragmentActivity});
        } else {
            l(fragmentActivity, -1);
        }
    }

    public static void l(FragmentActivity fragmentActivity, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1236392118")) {
            iSurgeon.surgeon$dispatch("1236392118", new Object[]{fragmentActivity, Integer.valueOf(i)});
            return;
        }
        DisplayMetrics displayMetrics = fragmentActivity.getResources().getDisplayMetrics();
        if (!k.a()) {
            b = displayMetrics.widthPixels;
            c = displayMetrics.heightPixels;
            return;
        }
        if (i != -1) {
            b = i;
        } else {
            b = displayMetrics.widthPixels;
        }
        c = displayMetrics.heightPixels;
        k.c = b;
    }

    public static void m(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1663818968")) {
            iSurgeon.surgeon$dispatch("-1663818968", new Object[]{Integer.valueOf(i)});
        } else {
            a = i;
        }
    }

    public static void n(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2065361279")) {
            iSurgeon.surgeon$dispatch("2065361279", new Object[]{str});
            return;
        }
        if ("tablet_land".equals(str)) {
            m(1);
            return;
        }
        if ("tablet_port".equals(str)) {
            m(2);
        } else if ("phone_land".equals(str)) {
            m(3);
        } else if ("phone_port".equals(str)) {
            m(4);
        }
    }
}
