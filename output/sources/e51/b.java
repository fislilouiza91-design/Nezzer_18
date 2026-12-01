package e51;

import aj1.j;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f51929a;

    public static boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-561168245")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-561168245", new Object[]{str})).booleanValue();
        }
        String str2 = f51929a;
        if (str2 != null) {
            return str2.equals(str);
        }
        if (!TextUtils.isEmpty(b("ro.miui.ui.version.name"))) {
            f51929a = "MIUI";
        } else if (!TextUtils.isEmpty(b("ro.mi.os.version.name"))) {
            f51929a = "Hyper";
        } else if (!TextUtils.isEmpty(b("ro.build.version.emui"))) {
            f51929a = "EMUI";
        } else if (!TextUtils.isEmpty(b("ro.build.version.opporom"))) {
            f51929a = "OPPO";
        } else if (!TextUtils.isEmpty(b("ro.vivo.os.version"))) {
            f51929a = "VIVO";
        } else if (!TextUtils.isEmpty(b("ro.smartisan.version"))) {
            f51929a = "SMARTISAN";
        } else if (!TextUtils.isEmpty(b("ro.yunos.version"))) {
            f51929a = "YunOS";
        } else if (Build.DISPLAY.toUpperCase().contains("FLYME")) {
            f51929a = "FLYME";
        } else {
            f51929a = Build.MANUFACTURER.toUpperCase();
        }
        return f51929a.equals(str);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String b(String str) throws Throwable {
        BufferedReader bufferedReader;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651254026")) {
            return (String) iSurgeon.surgeon$dispatch("651254026", new Object[]{str});
        }
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(str)).getInputStream()), 1024);
            try {
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    try {
                        bufferedReader.close();
                        return line;
                    } catch (Exception e12) {
                        e12.printStackTrace();
                        HashMap map = new HashMap();
                        q.d(e12, new StringBuilder(), "", map, "errorMsg");
                        j.g("RomUtil_getProp_Close_Error", map);
                        return line;
                    }
                } catch (Exception e13) {
                    e = e13;
                    HashMap map2 = new HashMap();
                    map2.put("errorMsg", e.getMessage() + "");
                    j.g("RomUtil_getProp_Error", map2);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e14) {
                            e14.printStackTrace();
                            HashMap map3 = new HashMap();
                            q.d(e14, new StringBuilder(), "", map3, "errorMsg");
                            j.g("RomUtil_getProp_Close_Error", map3);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception e15) {
                        e15.printStackTrace();
                        HashMap map4 = new HashMap();
                        q.d(e15, new StringBuilder(), "", map4, "errorMsg");
                        j.g("RomUtil_getProp_Close_Error", map4);
                    }
                }
                throw th;
            }
        } catch (Exception e16) {
            e = e16;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            throw th;
        }
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1051982695") ? ((Boolean) iSurgeon.surgeon$dispatch("1051982695", new Object[0])).booleanValue() : a("Hyper");
    }

    public static boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "180015") ? ((Boolean) iSurgeon.surgeon$dispatch("180015", new Object[0])).booleanValue() : a("MIUI");
    }
}
