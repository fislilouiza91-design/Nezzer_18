package xs1;

import android.os.Build;
import android.os.Process;
import android.util.SparseArray;
import com.lazada.msg.ui.component.translationpanel.i;
import com.taobao.message.platform.service.impl.action.messagesetting.MessageSettingAction;
import com.taobao.powermsg.common.protocol.MsgSubType;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import com.uc.crashsdk.JNIBridge;
import com.uc.crashsdk.export.CustomInfo;
import com.uc.webview.export.extension.UCCore;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g {
    public static final Object a = new Object();
    public static final HashMap b = new HashMap();
    public static int c = 0;
    public static final HashMap d = new HashMap();
    public static final Object e = new Object();
    public static final Object f = new Object();
    public static final SparseArray<String> g = new SparseArray<>();
    public static boolean h = false;
    public static boolean i = false;
    public static final Object j = new Object();
    public static String k = null;

    public static class a {
        public String a;
        public final boolean d;
        public final boolean e;
        public long b = 0;
        public int c = 0;
        public HashMap f = new HashMap();

        public a(String str, boolean z, boolean z2) {
            this.d = false;
            this.e = false;
            this.a = str;
            this.d = z;
            this.e = z2;
        }

        public final String a(boolean z, boolean z2, boolean z3) {
            long j;
            String str;
            if (this.a == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            if (z) {
                g.n(sb, "lt", "uc");
                g.n(sb, "pre", ws1.g.a.mAppId);
                g.n(sb, "pkg", ws1.a.a);
                g.n(sb, "rom", Build.VERSION.RELEASE);
                g.n(sb, "brd", Build.BRAND);
                g.n(sb, "model", Build.MODEL);
                g.n(sb, "sdk", String.valueOf(Build.VERSION.SDK_INT));
                g.n(sb, "cpu", ws1.e.a0());
                if (f.l(ws1.e.k)) {
                    ws1.e.f();
                }
                g.n(sb, "hdw", ws1.e.k);
                Iterator<String> it = f.d(new File("/proc/meminfo"), 2).iterator();
                while (true) {
                    if (it.hasNext()) {
                        String next = it.next();
                        if (next.contains("MemTotal:")) {
                            try {
                                j = Long.parseLong(next.replaceAll("\\D+", ""));
                                break;
                            } catch (NumberFormatException e) {
                                f.h(false, e);
                                j = 0;
                                break;
                            }
                        }
                    }
                    j = 0;
                    break;
                }
                g.n(sb, "ram", String.valueOf(j));
                if (j < 524288) {
                    str = "512M";
                } else {
                    Locale locale = Locale.US;
                    str = (((j / 1024) + 512) / 1024) + "G";
                }
                g.n(sb, "aram", str);
                g.n(sb, "cver", "3.6.5.3");
                g.n(sb, "cseq", "260121105210");
                g.n(sb, "ctag", "release");
                g.n(sb, "aver", ws1.a.e());
                g.n(sb, "ver", ws1.g.b());
                g.n(sb, "sver", ws1.g.c());
                g.n(sb, "seq", ws1.g.d());
                g.n(sb, "grd", (ws1.b.Z || !ws1.b.s()) ? "fg" : "bg");
                g.n(sb, "os", "android");
                sb.append("\n");
            }
            g.n(sb, "lt", this.a);
            HashMap map = this.f;
            for (String str2 : map.keySet()) {
                g.n(sb, str2, (String) map.get(str2));
            }
            if (this.d && !z2) {
                long j2 = this.b;
                if (j2 != 0) {
                    g.n(sb, "up", String.valueOf(j2));
                }
                if (z3) {
                    Locale locale2 = Locale.US;
                    int iMyPid = Process.myPid();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iMyPid);
                    g.n(sb, IpcMessageConstants.EXTRA_PID, sb2.toString());
                } else {
                    int i = this.c;
                    if (i != 0) {
                        Locale locale3 = Locale.US;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i);
                        g.n(sb, IpcMessageConstants.EXTRA_PID, sb3.toString());
                    }
                }
            }
            sb.append("\n");
            return sb.toString();
        }

        public final void b(long j, String str) {
            long jN = f.n((String) this.f.get(str)) + j;
            if (jN <= 100) {
                j = 0;
                if (jN >= 0) {
                    j = jN;
                }
            }
            c(str, String.valueOf(j));
        }

        public final void c(String str, String str2) {
            this.f.put(str, str2);
        }

        public final boolean d(String str) {
            if (!f.l(str)) {
                HashMap map = new HashMap();
                Object obj = g.a;
                HashMap map2 = new HashMap();
                for (String str2 : str.split("`")) {
                    if (str2.length() > 1) {
                        String[] strArrSplit = str2.split("=", 3);
                        if (strArrSplit.length == 2) {
                            map2.put(strArrSplit[0], strArrSplit[1]);
                        }
                    }
                }
                String str3 = null;
                long jN = 0;
                int iN = 0;
                for (String str4 : map2.keySet()) {
                    String str5 = (String) map2.get(str4);
                    if (str4.equals("lt")) {
                        str3 = str5;
                    } else {
                        boolean z = this.d;
                        if (z && str4.equals("up")) {
                            jN = f.n(str5);
                        } else if (z && str4.equals(IpcMessageConstants.EXTRA_PID)) {
                            iN = (int) f.n(str5);
                        } else {
                            map.put(str4, str5);
                        }
                    }
                }
                String str6 = this.a;
                if (str6 == null || str6.equals(str3)) {
                    this.b = jN;
                    this.c = iN;
                    this.a = str3;
                    this.f = map;
                    return true;
                }
            }
            return false;
        }
    }

    public static StringBuilder a(Collection collection, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        Iterator it = collection.iterator();
        boolean z3 = true;
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (z3) {
                sb.append(aVar.a(z, z, z2));
                z3 = false;
            } else {
                sb.append(aVar.a(false, z, z2));
            }
        }
        return sb;
    }

    public static ArrayList<a> b(File file, String str, int i2) {
        ArrayList<String> arrayListD = f.d(file, i2);
        ArrayList<a> arrayList = new ArrayList<>();
        for (String str2 : arrayListD) {
            a aVar = new a(str, false, false);
            if (aVar.d(str2)) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public static void c(int i2, int i3, String str) {
        if (ws1.g.a.mEnableStatReport) {
            synchronized (e) {
                try {
                    HashMap map = d;
                    a aVar = (a) map.get(str);
                    if (aVar == null) {
                        aVar = new a("cst", false, true);
                        map.put(str, aVar);
                        j(aVar);
                    }
                    SparseArray<String> sparseArray = g;
                    synchronized (sparseArray) {
                        try {
                            if (sparseArray.size() == 0) {
                                e(100, "pv");
                                e(102, "hpv");
                                e(1, MessageSettingAction.ALL_SWITCH_TYPE);
                                e(2, "afg");
                                e(101, "abg");
                                e(3, "jfg");
                                e(4, "jbg");
                                e(7, "nfg");
                                e(8, "nbg");
                                e(27, "nafg");
                                e(28, "nabg");
                                e(9, "nho");
                                e(10, "uar");
                                e(29, "ulm");
                                e(30, "ukt");
                                e(31, "uet");
                                e(32, "urs");
                                e(11, "ufg");
                                e(12, "ubg");
                                e(46, "ucj");
                                e(47, "ucn");
                                e(48, "udd");
                                e(54, "upu");
                                e(56, "uur");
                                e(57, "uss");
                                e(50, "ufz");
                                e(52, "uokbs");
                                e(55, "upc");
                                e(49, "ueru");
                                e(51, "uif");
                                e(53, "upsc");
                                e(40, "anf");
                                e(41, "anb");
                                e(42, "ancf");
                                e(43, "ancb");
                                e(44, "anff");
                                e(45, "anfb");
                                e(13, "lup");
                                e(14, "luf");
                                e(15, "lef");
                                e(200, "ltf");
                                e(16, "laf");
                                e(22, "lac");
                                e(23, "lau");
                                e(17, "llf");
                                e(18, "lul");
                                e(19, "lub");
                                e(20, "luc");
                                e(21, "luu");
                                e(24, "lzc");
                                e(201, "lec");
                                e(25, "lrc");
                                e(26, "lss");
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    String str2 = sparseArray.get(i2);
                    if (str2 == null) {
                        l7.a.c("map key is not set with: " + i2, (Exception) null);
                    }
                    aVar.c("prc", str);
                    if (str2 != null) {
                        aVar.c(str2, String.valueOf(i3));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static void d(int i2, long j2) {
        if (ws1.b.b()) {
            e.f(0, new d(MsgSubType.removeBlackList, new Object[]{Integer.valueOf(i2)}), j2);
        }
    }

    public static void e(int i2, String str) {
        g.put(i2, str);
    }

    public static void f(int i2, boolean z) {
        if (k("crash rate", z)) {
            return;
        }
        String str = ws1.g.e() + "cr.wa";
        ws1.b.o(a, str, new d(351, new Object[]{str, Integer.valueOf(i2)}));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002b A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:9:0x000c, B:11:0x0017, B:13:0x001b, B:48:0x00cb, B:16:0x0021, B:18:0x002b, B:23:0x0037, B:25:0x0062, B:27:0x0067, B:32:0x0074, B:33:0x007b, B:39:0x008f, B:41:0x0099, B:46:0x00b1, B:47:0x00c4, B:44:0x00a7, B:38:0x0087), top: B:54:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x0037 A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:9:0x000c, B:11:0x0017, B:13:0x001b, B:48:0x00cb, B:16:0x0021, B:18:0x002b, B:23:0x0037, B:25:0x0062, B:27:0x0067, B:32:0x0074, B:33:0x007b, B:39:0x008f, B:41:0x0099, B:46:0x00b1, B:47:0x00c4, B:44:0x00a7, B:38:0x0087), top: B:54:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:9:0x000c, B:11:0x0017, B:13:0x001b, B:48:0x00cb, B:16:0x0021, B:18:0x002b, B:23:0x0037, B:25:0x0062, B:27:0x0067, B:32:0x0074, B:33:0x007b, B:39:0x008f, B:41:0x0099, B:46:0x00b1, B:47:0x00c4, B:44:0x00a7, B:38:0x0087), top: B:54:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:9:0x000c, B:11:0x0017, B:13:0x001b, B:48:0x00cb, B:16:0x0021, B:18:0x002b, B:23:0x0037, B:25:0x0062, B:27:0x0067, B:32:0x0074, B:33:0x007b, B:39:0x008f, B:41:0x0099, B:46:0x00b1, B:47:0x00c4, B:44:0x00a7, B:38:0x0087), top: B:54:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x0074 A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:9:0x000c, B:11:0x0017, B:13:0x001b, B:48:0x00cb, B:16:0x0021, B:18:0x002b, B:23:0x0037, B:25:0x0062, B:27:0x0067, B:32:0x0074, B:33:0x007b, B:39:0x008f, B:41:0x0099, B:46:0x00b1, B:47:0x00c4, B:44:0x00a7, B:38:0x0087), top: B:54:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:38:0x0087 A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:9:0x000c, B:11:0x0017, B:13:0x001b, B:48:0x00cb, B:16:0x0021, B:18:0x002b, B:23:0x0037, B:25:0x0062, B:27:0x0067, B:32:0x0074, B:33:0x007b, B:39:0x008f, B:41:0x0099, B:46:0x00b1, B:47:0x00c4, B:44:0x00a7, B:38:0x0087), top: B:54:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0099 A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:9:0x000c, B:11:0x0017, B:13:0x001b, B:48:0x00cb, B:16:0x0021, B:18:0x002b, B:23:0x0037, B:25:0x0062, B:27:0x0067, B:32:0x0074, B:33:0x007b, B:39:0x008f, B:41:0x0099, B:46:0x00b1, B:47:0x00c4, B:44:0x00a7, B:38:0x0087), top: B:54:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a7 A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:9:0x000c, B:11:0x0017, B:13:0x001b, B:48:0x00cb, B:16:0x0021, B:18:0x002b, B:23:0x0037, B:25:0x0062, B:27:0x0067, B:32:0x0074, B:33:0x007b, B:39:0x008f, B:41:0x0099, B:46:0x00b1, B:47:0x00c4, B:44:0x00a7, B:38:0x0087), top: B:54:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1 A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:9:0x000c, B:11:0x0017, B:13:0x001b, B:48:0x00cb, B:16:0x0021, B:18:0x002b, B:23:0x0037, B:25:0x0062, B:27:0x0067, B:32:0x0074, B:33:0x007b, B:39:0x008f, B:41:0x0099, B:46:0x00b1, B:47:0x00c4, B:44:0x00a7, B:38:0x0087), top: B:54:0x000c }] */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x0037, please report this as an issue */
    public static void g(int i2, Object[] objArr) {
        File file;
        String strO;
        a aVar;
        String str;
        String str2;
        long j2;
        boolean zP;
        boolean z;
        switch (i2) {
            case MsgSubType.addBlackList /* 301 */:
                f(((Integer) objArr[0]).intValue(), false);
                return;
            case MsgSubType.removeBlackList /* 302 */:
                synchronized (a) {
                    try {
                        int iIntValue = ((Integer) objArr[0]).intValue();
                        if (iIntValue != 0) {
                            if (ws1.a.b.equals("2.0")) {
                                if ((ws1.b.I & UCCore.VERIFY_POLICY_SO_QUICK) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    file = new File(ws1.g.e() + "pv.wa");
                                    strO = f.o(file);
                                    aVar = new a("pv", true, true);
                                    if (!f.l(strO)) {
                                        aVar.d(strO);
                                    }
                                    if (iIntValue == 0) {
                                        if (iIntValue == 0) {
                                            aVar.b(1L, "pv");
                                            str = "fjv";
                                        } else if (iIntValue == 1) {
                                            str = "hpv";
                                        } else {
                                            if (iIntValue == 2) {
                                                aVar.b(1L, "pv");
                                                str = "npv";
                                            }
                                            str2 = ws1.e.B;
                                            j2 = aVar.b;
                                            if (j2 != 0) {
                                                zP = p(str2, aVar.a(true, true, false));
                                            } else {
                                                zP = p(str2, aVar.a(true, true, false));
                                            }
                                            if (zP) {
                                                aVar.f = new HashMap();
                                                aVar.b = System.currentTimeMillis();
                                                aVar.c = Process.myPid();
                                            }
                                            f.j(file, aVar.a(false, false, true));
                                        }
                                        aVar.b(1L, str);
                                        str2 = ws1.e.B;
                                        j2 = aVar.b;
                                        if (j2 != 0) {
                                            zP = p(str2, aVar.a(true, true, false));
                                        } else {
                                            zP = p(str2, aVar.a(true, true, false));
                                        }
                                        if (zP) {
                                            aVar.f = new HashMap();
                                            aVar.b = System.currentTimeMillis();
                                            aVar.c = Process.myPid();
                                        }
                                        f.j(file, aVar.a(false, false, true));
                                    } else {
                                        if (iIntValue == 0) {
                                            aVar.b(1L, "pv");
                                            str = "fjv";
                                        } else if (iIntValue == 1) {
                                            str = "hpv";
                                        } else {
                                            if (iIntValue == 2) {
                                                aVar.b(1L, "pv");
                                                str = "npv";
                                            }
                                            str2 = ws1.e.B;
                                            j2 = aVar.b;
                                            if (j2 != 0) {
                                                zP = p(str2, aVar.a(true, true, false));
                                            } else {
                                                zP = p(str2, aVar.a(true, true, false));
                                            }
                                            if (zP) {
                                                aVar.f = new HashMap();
                                                aVar.b = System.currentTimeMillis();
                                                aVar.c = Process.myPid();
                                            }
                                            f.j(file, aVar.a(false, false, true));
                                        }
                                        aVar.b(1L, str);
                                        str2 = ws1.e.B;
                                        j2 = aVar.b;
                                        if (j2 != 0) {
                                            zP = p(str2, aVar.a(true, true, false));
                                        } else {
                                            zP = p(str2, aVar.a(true, true, false));
                                        }
                                        if (zP) {
                                            aVar.f = new HashMap();
                                            aVar.b = System.currentTimeMillis();
                                            aVar.c = Process.myPid();
                                        }
                                        f.j(file, aVar.a(false, false, true));
                                    }
                                }
                            } else {
                                file = new File(ws1.g.e() + "pv.wa");
                                strO = f.o(file);
                                aVar = new a("pv", true, true);
                                if (!f.l(strO)) {
                                    aVar.d(strO);
                                }
                                if (iIntValue == 0 || aVar.c != Process.myPid()) {
                                    if (iIntValue == 0) {
                                        aVar.b(1L, "pv");
                                        str = "fjv";
                                    } else if (iIntValue == 1) {
                                        str = "hpv";
                                    } else {
                                        if (iIntValue == 2) {
                                            aVar.b(1L, "pv");
                                            str = "npv";
                                        }
                                        str2 = ws1.e.B;
                                        j2 = aVar.b;
                                        if (j2 != 0 || System.currentTimeMillis() - j2 >= 28800000) {
                                            zP = p(str2, aVar.a(true, true, false));
                                        } else {
                                            zP = false;
                                        }
                                        if (zP) {
                                            aVar.f = new HashMap();
                                            aVar.b = System.currentTimeMillis();
                                            aVar.c = Process.myPid();
                                        }
                                        f.j(file, aVar.a(false, false, true));
                                    }
                                    aVar.b(1L, str);
                                    str2 = ws1.e.B;
                                    j2 = aVar.b;
                                    if (j2 != 0) {
                                        zP = p(str2, aVar.a(true, true, false));
                                    } else {
                                        zP = p(str2, aVar.a(true, true, false));
                                    }
                                    if (zP) {
                                        aVar.f = new HashMap();
                                        aVar.b = System.currentTimeMillis();
                                        aVar.c = Process.myPid();
                                    }
                                    f.j(file, aVar.a(false, false, true));
                                }
                            }
                        } else if (!h) {
                            h = true;
                            if (ws1.a.b.equals("2.0")) {
                                file = new File(ws1.g.e() + "pv.wa");
                                strO = f.o(file);
                                aVar = new a("pv", true, true);
                                if (!f.l(strO)) {
                                    aVar.d(strO);
                                }
                                if (iIntValue == 0) {
                                    if (iIntValue == 0) {
                                        aVar.b(1L, "pv");
                                        str = "fjv";
                                    } else if (iIntValue == 1) {
                                        str = "hpv";
                                    } else {
                                        if (iIntValue == 2) {
                                            aVar.b(1L, "pv");
                                            str = "npv";
                                        }
                                        str2 = ws1.e.B;
                                        j2 = aVar.b;
                                        if (j2 != 0) {
                                            zP = p(str2, aVar.a(true, true, false));
                                        } else {
                                            zP = p(str2, aVar.a(true, true, false));
                                        }
                                        if (zP) {
                                            aVar.f = new HashMap();
                                            aVar.b = System.currentTimeMillis();
                                            aVar.c = Process.myPid();
                                        }
                                        f.j(file, aVar.a(false, false, true));
                                    }
                                    aVar.b(1L, str);
                                    str2 = ws1.e.B;
                                    j2 = aVar.b;
                                    if (j2 != 0) {
                                        zP = p(str2, aVar.a(true, true, false));
                                    } else {
                                        zP = p(str2, aVar.a(true, true, false));
                                    }
                                    if (zP) {
                                        aVar.f = new HashMap();
                                        aVar.b = System.currentTimeMillis();
                                        aVar.c = Process.myPid();
                                    }
                                    f.j(file, aVar.a(false, false, true));
                                } else {
                                    if (iIntValue == 0) {
                                        aVar.b(1L, "pv");
                                        str = "fjv";
                                    } else if (iIntValue == 1) {
                                        str = "hpv";
                                    } else {
                                        if (iIntValue == 2) {
                                            aVar.b(1L, "pv");
                                            str = "npv";
                                        }
                                        str2 = ws1.e.B;
                                        j2 = aVar.b;
                                        if (j2 != 0) {
                                            zP = p(str2, aVar.a(true, true, false));
                                        } else {
                                            zP = p(str2, aVar.a(true, true, false));
                                        }
                                        if (zP) {
                                            aVar.f = new HashMap();
                                            aVar.b = System.currentTimeMillis();
                                            aVar.c = Process.myPid();
                                        }
                                        f.j(file, aVar.a(false, false, true));
                                    }
                                    aVar.b(1L, str);
                                    str2 = ws1.e.B;
                                    j2 = aVar.b;
                                    if (j2 != 0) {
                                        zP = p(str2, aVar.a(true, true, false));
                                    } else {
                                        zP = p(str2, aVar.a(true, true, false));
                                    }
                                    if (zP) {
                                        aVar.f = new HashMap();
                                        aVar.b = System.currentTimeMillis();
                                        aVar.c = Process.myPid();
                                    }
                                    f.j(file, aVar.a(false, false, true));
                                }
                            } else {
                                if ((ws1.b.I & UCCore.VERIFY_POLICY_SO_QUICK) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    file = new File(ws1.g.e() + "pv.wa");
                                    strO = f.o(file);
                                    aVar = new a("pv", true, true);
                                    if (!f.l(strO)) {
                                        aVar.d(strO);
                                    }
                                    if (iIntValue == 0) {
                                        if (iIntValue == 0) {
                                            aVar.b(1L, "pv");
                                            str = "fjv";
                                        } else if (iIntValue == 1) {
                                            str = "hpv";
                                        } else {
                                            if (iIntValue == 2) {
                                                aVar.b(1L, "pv");
                                                str = "npv";
                                            }
                                            str2 = ws1.e.B;
                                            j2 = aVar.b;
                                            if (j2 != 0) {
                                                zP = p(str2, aVar.a(true, true, false));
                                            } else {
                                                zP = p(str2, aVar.a(true, true, false));
                                            }
                                            if (zP) {
                                                aVar.f = new HashMap();
                                                aVar.b = System.currentTimeMillis();
                                                aVar.c = Process.myPid();
                                            }
                                            f.j(file, aVar.a(false, false, true));
                                        }
                                        aVar.b(1L, str);
                                        str2 = ws1.e.B;
                                        j2 = aVar.b;
                                        if (j2 != 0) {
                                            zP = p(str2, aVar.a(true, true, false));
                                        } else {
                                            zP = p(str2, aVar.a(true, true, false));
                                        }
                                        if (zP) {
                                            aVar.f = new HashMap();
                                            aVar.b = System.currentTimeMillis();
                                            aVar.c = Process.myPid();
                                        }
                                        f.j(file, aVar.a(false, false, true));
                                    } else {
                                        if (iIntValue == 0) {
                                            aVar.b(1L, "pv");
                                            str = "fjv";
                                        } else if (iIntValue == 1) {
                                            str = "hpv";
                                        } else {
                                            if (iIntValue == 2) {
                                                aVar.b(1L, "pv");
                                                str = "npv";
                                            }
                                            str2 = ws1.e.B;
                                            j2 = aVar.b;
                                            if (j2 != 0) {
                                                zP = p(str2, aVar.a(true, true, false));
                                            } else {
                                                zP = p(str2, aVar.a(true, true, false));
                                            }
                                            if (zP) {
                                                aVar.f = new HashMap();
                                                aVar.b = System.currentTimeMillis();
                                                aVar.c = Process.myPid();
                                            }
                                            f.j(file, aVar.a(false, false, true));
                                        }
                                        aVar.b(1L, str);
                                        str2 = ws1.e.B;
                                        j2 = aVar.b;
                                        if (j2 != 0) {
                                            zP = p(str2, aVar.a(true, true, false));
                                        } else {
                                            zP = p(str2, aVar.a(true, true, false));
                                        }
                                        if (zP) {
                                            aVar.f = new HashMap();
                                            aVar.b = System.currentTimeMillis();
                                            aVar.c = Process.myPid();
                                        }
                                        f.j(file, aVar.a(false, false, true));
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case MsgSubType.flowLimit /* 303 */:
                o(false);
                return;
            default:
                return;
        }
    }

    public static void h(String str) {
        synchronized (a) {
            try {
                File file = new File(ws1.g.e() + "pv.wa");
                a aVar = new a("pv", true, true);
                String strO = f.o(file);
                if (!f.l(strO)) {
                    aVar.d(strO);
                }
                aVar.b(1L, str);
                aVar.b(1L, "aujv");
                f.j(file, aVar.a(false, false, false));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void i(String str, String str2, boolean z, boolean z2) {
        if (ws1.g.a.mEnableStatReport) {
            ws1.b.o(f, s(), new d(353, new Object[]{str, str2, Boolean.valueOf(z), Boolean.valueOf(z2)}));
        }
    }

    public static void j(a aVar) {
        HashMap map = b;
        synchronized (map) {
            try {
                for (String str : map.keySet()) {
                    aVar.c(str, (String) b.get(str));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean k(String str, boolean z) {
        if (!ws1.b.s || z || !JNIBridge.nativeIsCrashing()) {
            return false;
        }
        l7.a.f("Native is crashing, skip stat for ".concat(str));
        return true;
    }

    public static void l(int i2, long j2) {
        if (ws1.g.a.mEnableStatReport) {
            e.f(1, new d(MsgSubType.addBlackList, new Object[]{Integer.valueOf(i2)}), j2);
        }
    }

    public static void m(String str) {
        synchronized (j) {
            k = str;
            if (ws1.b.k == null) {
                ws1.b.k = ws1.g.e() + "statu";
            }
            xs1.a.b(ws1.b.k, str + "\n");
        }
    }

    public static void n(StringBuilder sb, String str, String str2) {
        i.b(sb, str, "=", str2, "`");
    }

    public static void o(boolean z) {
        if (k("crash detail upload", z)) {
            return;
        }
        String str = ws1.g.e() + "dt.wa";
        ws1.b.o(e, str, new d(352, new Object[]{str}));
        String strS = s();
        ws1.b.o(f, strS, new d(354, new Object[]{strS}));
    }

    public static boolean p(String str, String str2) {
        boolean z;
        String string;
        byte[] bArrD;
        if (!f.l(str2)) {
            byte[] bytes = str2.getBytes();
            try {
                byte[] bArr = new byte[16];
                b.a(0, bArr, new byte[]{48, 25, 6, 55});
                b.a(4, bArr, new byte[]{127, 100, 110, 31});
                String str3 = ws1.a.a;
                b.a(8, bArr, new byte[]{24, 99, 121, 60});
                b.a(12, bArr, new byte[]{6, 0, 23, 8});
                byte[] bArrE = b.e(bytes, bArr, true, false);
                if (bArrE != null) {
                    bytes = bArrE;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                f.h(false, th);
            }
            if (str == null) {
                str = "unknown";
            }
            String str4 = ws1.g.a.mIsInternational ? "4ea4e41a3993" : "28ef1713347d";
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String strP = f.p(str4 + str + strValueOf + "AppChk#2014");
            if (strP == null) {
                string = null;
            } else {
                StringBuilder sb = new StringBuilder();
                String strB = k;
                if (f.l(strB)) {
                    synchronized (j) {
                        try {
                            String str5 = "https://applog.uc.cn/collect";
                            CustomInfo customInfo = ws1.g.a;
                            if (customInfo.mProductHardcode == 1) {
                                str5 = "https://applog.lc.quark.cn/collect";
                            } else if (customInfo.mIsInternational) {
                                str5 = "https://gjapplog.ucweb.com/collect";
                            }
                            if (ws1.b.k == null) {
                                ws1.b.k = ws1.g.e() + "statu";
                            }
                            strB = f.b(ws1.b.k, str5, true);
                            k = strB;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                sb.append(strB);
                sb.append("?chk=");
                sb.append(strP.substring(strP.length() - 8, strP.length()));
                sb.append("&vno=");
                sb.append(strValueOf);
                i.b(sb, "&uuid=", str, "&app=", str4);
                if (z) {
                    sb.append("&enc=aes");
                }
                string = sb.toString();
            }
            if (string == null || (bArrD = b.d(string, bytes)) == null || !new String(bArrD).contains("retcode=0")) {
                return false;
            }
        }
        return true;
    }

    public static void q() {
        if (ws1.g.a.mEnableStatReport) {
            e.c(1, new d(MsgSubType.flowLimit));
        }
    }

    public static void r() {
        synchronized (j) {
            k = null;
        }
    }

    public static String s() {
        return ws1.g.e() + "cdt.wa";
    }
}
