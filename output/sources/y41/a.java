package y41;

import android.app.Activity;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.base.BaseAdcActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Class<?> f73752a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f73753b = false;

    public static String a(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1738766376")) {
            return (String) iSurgeon.surgeon$dispatch("-1738766376", new Object[]{activity});
        }
        try {
            if (b(activity)) {
                Uri data = activity.getIntent() != null ? activity.getIntent().getData() : null;
                if (data != null) {
                    return data.toString();
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static boolean b(Activity activity) {
        Class<?> cls;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1233297996")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1233297996", new Object[]{activity})).booleanValue();
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "432152393")) {
                cls = (Class) iSurgeon2.surgeon$dispatch("432152393", new Object[0]);
            } else {
                if (!f73753b) {
                    f73753b = true;
                    try {
                        BaseAdcActivity.Companion companion = BaseAdcActivity.INSTANCE;
                        f73752a = BaseAdcActivity.class;
                    } catch (Throwable unused) {
                    }
                }
                cls = f73752a;
            }
            return cls != null && cls.isInstance(activity);
        } catch (Throwable unused2) {
            return false;
        }
    }
}
