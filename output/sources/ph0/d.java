package ph0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.image.Logger;
import com.taobao.tlog.adapter.AdapterForTLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Integer f65731b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f65730a = {Logger.LEVEL_V, Logger.LEVEL_D, Logger.LEVEL_I, Logger.LEVEL_W, Logger.LEVEL_E, Logger.LEVEL_L};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f65732c = AdapterForTLog.isValid();

    public static void a(String str, String str2, Object... objArr) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1525617559")) {
            iSurgeon.surgeon$dispatch("-1525617559", new Object[]{str, str2, objArr});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1935811754")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1935811754", new Object[]{Character.valueOf(Logger.LEVEL_D)})).booleanValue();
        } else {
            if (f65731b == null) {
                if (f65732c) {
                    String logLevel = AdapterForTLog.getLogLevel();
                    f65731b = Integer.valueOf(b(TextUtils.isEmpty(logLevel) ? Logger.LEVEL_L : logLevel.charAt(0)));
                } else {
                    f65731b = Integer.valueOf(b(Logger.LEVEL_V));
                }
            }
            zBooleanValue = b(Logger.LEVEL_D) >= f65731b.intValue();
        }
        if (zBooleanValue) {
            if (f65732c) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                AdapterForTLog.logd(str, InstrumentAPI.support(iSurgeon3, "2131317859") ? (String) iSurgeon3.surgeon$dispatch("2131317859", new Object[]{str2, objArr}) : String.format(null, str2, objArr));
                return;
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "2131317859")) {
            } else {
                String.format(null, str2, objArr);
            }
        }
    }

    public static int b(char c12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "247638882")) {
            return ((Integer) iSurgeon.surgeon$dispatch("247638882", new Object[]{Character.valueOf(c12)})).intValue();
        }
        for (int i12 = 0; i12 < 6; i12++) {
            if (f65730a[i12] == c12) {
                return i12;
            }
        }
        return -1;
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1178200161")) {
            iSurgeon.surgeon$dispatch("1178200161", new Object[]{3});
        } else {
            f65731b = Integer.valueOf(b(Logger.LEVEL_D));
        }
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278664180")) {
            iSurgeon.surgeon$dispatch("-278664180", new Object[]{Boolean.FALSE});
        } else {
            f65732c = false;
        }
    }
}
