package sc;

import android.content.SharedPreferences;
import android.os.Build;
import androidx.fragment.app.g0;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static float f15796a = -1000.0f;

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        int iIntValue = 0;
        if (InstrumentAPI.support(iSurgeon, "1022451833")) {
            return (String) iSurgeon.surgeon$dispatch("1022451833", new Object[0]);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "42813189")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("42813189", new Object[0])).intValue();
        } else {
            float fB = b();
            if (fB < 80.0f) {
                iIntValue = fB >= 20.0f ? 1 : 2;
            }
        }
        if (iIntValue == 0) {
            return AHEDataParserDeviceLevel.PARAM_LEVEL_HIGH;
        }
        if (iIntValue != 1) {
            return iIntValue != 2 ? "unknow" : AHEDataParserDeviceLevel.PARAM_LEVEL_LOW;
        }
        return "middle";
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    public static float b() {
        float f10;
        SharedPreferences sharedPreferences;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688936756")) {
            return ((Float) iSurgeon.surgeon$dispatch("1688936756", new Object[0])).floatValue();
        }
        if (f15796a == -1000.0f) {
            synchronized (b.class) {
                try {
                    if (f15796a == -1000.0f) {
                        int i10 = Build.VERSION.SDK_INT;
                        float f11 = 19.0f;
                        if (i10 <= 22) {
                            f10 = 4.0f;
                        } else if (i10 <= 23) {
                            f10 = 9.0f;
                        } else if (i10 <= 25) {
                            f10 = 14.0f;
                        } else if (i10 <= 27) {
                            f10 = 19.0f;
                        } else if (i10 <= 28) {
                            f10 = 50.0f;
                        } else if (i10 <= 29) {
                            f10 = 80.0f;
                        } else {
                            f10 = i10 <= 30 ? 95.0f : 99.0f;
                        }
                        AEApp aEApp = com.aidc.immortal.a.f6247a;
                        float f12 = (!g0.b(aEApp) || (sharedPreferences = aEApp.getSharedPreferences("tsconfig", 0)) == null) ? -1.0f : sharedPreferences.getFloat("t_device_score", -1.0f);
                        if (f12 <= 0.0f || f12 >= 100.0f) {
                            f15796a = f10;
                        } else {
                            f15796a = f12;
                        }
                        if (i10 <= 22) {
                            if (f15796a >= 5.0f) {
                                f11 = 4.0f;
                            } else {
                                f11 = -1.0f;
                            }
                        } else if (i10 <= 23) {
                            if (f15796a >= 10.0f) {
                                f11 = 9.0f;
                            } else {
                                f11 = -1.0f;
                            }
                        } else if (i10 <= 25) {
                            if (f15796a >= 15.0f) {
                                f11 = 14.0f;
                            } else {
                                f11 = -1.0f;
                            }
                        } else if (i10 > 27 || f15796a < 20.0f) {
                            f11 = -1.0f;
                        }
                        if (f11 > 0.0f) {
                            f15796a = f11;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f15796a;
    }
}
