package td0;

import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941685305")) {
            iSurgeon.surgeon$dispatch("1941685305", new Object[]{fragmentActivity});
        } else {
            fragmentActivity.getWindow().setFlags(1024, 1024);
        }
    }

    public static void b(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2134901312")) {
            iSurgeon.surgeon$dispatch("-2134901312", new Object[]{activity, Integer.valueOf(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR)});
        } else if (c(activity)) {
            e(activity, AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR, true);
        } else {
            activity.getWindow().setFlags(1024, 1024);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d7 A[RETURN] */
    public static boolean c(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2064274231")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2064274231", new Object[]{activity})).booleanValue();
        }
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                if (activity.getWindow().getDecorView().getRootWindowInsets().getDisplayCutout() != null) {
                    return true;
                }
                return false;
            }
            String str = Build.MANUFACTURER;
            if (str != null && str.length() != 0) {
                if (str.equalsIgnoreCase("HUAWEI")) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1146592939")) {
                        return ((Boolean) iSurgeon2.surgeon$dispatch("1146592939", new Object[]{activity})).booleanValue();
                    }
                    Class<?> clsLoadClass = activity.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
                    return ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(clsLoadClass, new Object[0])).booleanValue();
                }
                boolean zEqualsIgnoreCase = str.equalsIgnoreCase("xiaomi");
                Class<?> cls = Integer.TYPE;
                if (zEqualsIgnoreCase) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1830430497")) {
                        return ((Boolean) iSurgeon3.surgeon$dispatch("-1830430497", new Object[]{activity})).booleanValue();
                    }
                    try {
                        Class<?> cls2 = Class.forName("android.os.SystemProperties");
                        if (((Integer) cls2.getMethod("getInt", String.class, cls).invoke(cls2, "ro.miui.notch", 1)).intValue() == 1) {
                            return true;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if (str.equalsIgnoreCase("oppo")) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-743786086")) {
                        return ((Boolean) iSurgeon4.surgeon$dispatch("-743786086", new Object[]{activity})).booleanValue();
                    }
                    try {
                        return activity.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else if (str.equalsIgnoreCase("vivo")) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-1224136178")) {
                        return ((Boolean) iSurgeon5.surgeon$dispatch("-1224136178", new Object[]{activity})).booleanValue();
                    }
                    try {
                        Class<?> cls3 = Class.forName("android.util.FtFeature");
                        return ((Boolean) cls3.getMethod("isFeatureSupport", cls).invoke(cls3, 32)).booleanValue();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            }
            return false;
        } catch (Exception unused) {
        }
    }

    public static boolean d(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1763294366")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1763294366", new Object[]{Integer.valueOf(i)})).booleanValue();
        }
        return ((int) ((((double) Color.blue(i)) * 0.114d) + ((((double) Color.green(i)) * 0.587d) + (((double) Color.red(i)) * 0.299d)))) >= 192;
    }

    public static void e(Activity activity, int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1506279374")) {
            iSurgeon.surgeon$dispatch("1506279374", new Object[]{activity, Integer.valueOf(i), Boolean.FALSE, Boolean.valueOf(z)});
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        activity.getWindow().clearFlags(67108864);
        int i3 = 256;
        if (i2 >= 23) {
            activity.getWindow().setStatusBarColor(i);
            if (z) {
                i3 = 8448;
            }
        } else {
            activity.getWindow().setStatusBarColor(i);
        }
        activity.getWindow().getDecorView().setSystemUiVisibility(i3);
    }
}
