package a41;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Integer f84a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f85b = new a();

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572980141")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1572980141", new Object[]{this})).intValue();
        }
        int iB = b();
        if (80 <= iB && 100 >= iB) {
            return 0;
        }
        return (54 <= iB && 80 >= iB) ? 1 : 2;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "73143429")) {
            return ((Integer) iSurgeon.surgeon$dispatch("73143429", new Object[]{this})).intValue();
        }
        Integer num = f84a;
        if (num != null) {
            i.c(num);
            return num.intValue();
        }
        SharedPreferences sharedPreferencesC = c();
        Integer numValueOf = sharedPreferencesC != null ? Integer.valueOf(sharedPreferencesC.getInt("device_score", -1)) : null;
        if (numValueOf == null || numValueOf.intValue() == -1) {
            f84a = 50;
            return 50;
        }
        f84a = numValueOf;
        return numValueOf.intValue();
    }

    public final SharedPreferences c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "405130569")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("405130569", new Object[]{this});
        }
        try {
            return com.aidc.immortal.a.f8351a.getSharedPreferences("ae_device_score_sp", 0);
        } catch (Throwable th2) {
            Throwable thA = s6.a.a(th2);
            if (thA == null) {
                return null;
            }
            thA.printStackTrace();
            return null;
        }
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1329577855")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1329577855", new Object[]{this})).intValue();
        }
        int iB = b();
        if (80 <= iB && 100 >= iB) {
            return 0;
        }
        if (62 <= iB && 80 >= iB) {
            return 1;
        }
        if (54 <= iB && 62 >= iB) {
            return 2;
        }
        return (45 <= iB && 54 >= iB) ? 3 : 4;
    }

    public final void e(@NotNull String deviceScore) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutInt;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1767170781")) {
            iSurgeon.surgeon$dispatch("1767170781", new Object[]{this, deviceScore});
            return;
        }
        i.f(deviceScore, "deviceScore");
        if (TextUtils.isEmpty(deviceScore)) {
            return;
        }
        try {
            int i12 = (int) Float.parseFloat(deviceScore);
            f84a = Integer.valueOf(i12);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1595897535")) {
                iSurgeon2.surgeon$dispatch("-1595897535", new Object[]{this, "device_score", Integer.valueOf(i12)});
                return;
            }
            SharedPreferences sharedPreferencesC = c();
            if (sharedPreferencesC == null || (editorEdit = sharedPreferencesC.edit()) == null || (editorPutInt = editorEdit.putInt("device_score", i12)) == null) {
                return;
            }
            editorPutInt.apply();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
