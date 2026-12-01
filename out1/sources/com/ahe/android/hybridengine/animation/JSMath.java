package com.ahe.android.hybridengine.animation;

import android.animation.ArgbEvaluator;
import android.graphics.Color;
import android.text.TextUtils;
import androidx.room.RoomDatabase;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.ahe.jscore.sdk.util.TypeUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@AHEModule(moduleType = ModuleType.NORMAL, name = "Math", priority = RoomDatabase.MAX_BIND_PARAMETER_CNT)
public class JSMath extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static ArgbEvaluator sArgbEvaluator = new ArgbEvaluator();

    private static int parseColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2069678978")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2069678978", new Object[]{str})).intValue();
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Unknown color");
        }
        if (str.startsWith("'") || str.startsWith("\"")) {
            str = anet.channel.session.h.b(1, 1, str);
        }
        int color = Color.parseColor(str);
        return Color.argb(255, Color.red(color), Color.green(color), Color.blue(color));
    }

    @JSExport
    public Object abs(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-389778332") ? iSurgeon.surgeon$dispatch("-389778332", new Object[]{this, objArr}) : Double.valueOf(Math.abs(TypeUtil.getDouble(objArr[0], 0.0d)));
    }

    @JSExport
    public Object acos(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1452385488") ? iSurgeon.surgeon$dispatch("1452385488", new Object[]{this, objArr}) : Double.valueOf(Math.asin(TypeUtil.getDouble(objArr[0], 0.0d)));
    }

    @JSExport
    public Object argb(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1753126198")) {
            return iSurgeon.surgeon$dispatch("-1753126198", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        return Integer.valueOf(Color.argb((int) (TypeUtil.getDouble(objArr[3], 0.0d) * 255.0d), (int) TypeUtil.getDouble(objArr[0], 0.0d), (int) TypeUtil.getDouble(objArr[1], 0.0d), (int) TypeUtil.getDouble(objArr[2], 0.0d)));
    }

    @JSExport
    public Object asArray(Object... objArr) throws NumberFormatException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1633250833") ? iSurgeon.surgeon$dispatch("-1633250833", new Object[]{this, objArr}) : objArr;
    }

    @JSExport
    public Object asin(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-846315425") ? iSurgeon.surgeon$dispatch("-846315425", new Object[]{this, objArr}) : Double.valueOf(Math.asin(TypeUtil.getDouble(objArr[0], 0.0d)));
    }

    @JSExport
    public Object atan(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1878138230") ? iSurgeon.surgeon$dispatch("1878138230", new Object[]{this, objArr}) : Double.valueOf(Math.atan(TypeUtil.getDouble(objArr[0], 0.0d)));
    }

    @JSExport
    public Object atan2(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1046844348") ? iSurgeon.surgeon$dispatch("-1046844348", new Object[]{this, objArr}) : Double.valueOf(Math.atan2(TypeUtil.getDouble(objArr[0], 0.0d), TypeUtil.getDouble(objArr[1], 0.0d)));
    }

    @JSExport
    public Object bezier(Object... objArr) {
        char c10;
        char c11;
        char c12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-577692329")) {
            return iSurgeon.surgeon$dispatch("-577692329", new Object[]{this, objArr});
        }
        double d10 = 1.0d;
        double d11 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d12 = 0.0d;
        double d13 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d14 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d15 = TypeUtil.getDouble(objArr[3], 0.0d);
        double d16 = TypeUtil.getDouble(objArr[4], 0.0d);
        double d17 = TypeUtil.getDouble(objArr[5], 0.0d);
        double d18 = 0.0d;
        double d19 = d17;
        while (true) {
            if (d18 >= 8.0d) {
                c10 = 1;
                c11 = 0;
                break;
            }
            Double dValueOf = Double.valueOf(d19);
            Double dValueOf2 = Double.valueOf(d11);
            Double dValueOf3 = Double.valueOf(d14);
            c10 = 1;
            Object[] objArr2 = new Object[3];
            objArr2[c12] = dValueOf;
            objArr2[1] = dValueOf2;
            objArr2[2] = dValueOf3;
            double dDoubleValue = ((Double) curveX(objArr2)).doubleValue() - d17;
            if (Math.abs(dDoubleValue) < d16) {
                Double dValueOf4 = Double.valueOf(d19);
                Double dValueOf5 = Double.valueOf(d13);
                Double dValueOf6 = Double.valueOf(d15);
                Object[] objArr3 = new Object[3];
                objArr3[c12] = dValueOf4;
                objArr3[1] = dValueOf5;
                objArr3[2] = dValueOf6;
                return curveY(objArr3);
            }
            c11 = 0;
            double dDoubleValue2 = ((Double) derivativeCurveX(Double.valueOf(d19), Double.valueOf(d11), Double.valueOf(d14))).doubleValue();
            if (Math.abs(dDoubleValue2) < 1.0E-6d) {
                break;
            }
            d19 -= dDoubleValue / dDoubleValue2;
            d18 += 1.0d;
            c12 = 0;
        }
        if (d17 < 0.0d) {
            Double dValueOf7 = Double.valueOf(0.0d);
            Double dValueOf8 = Double.valueOf(d13);
            Double dValueOf9 = Double.valueOf(d15);
            Object[] objArr4 = new Object[3];
            objArr4[c11] = dValueOf7;
            objArr4[c10] = dValueOf8;
            objArr4[2] = dValueOf9;
            return curveY(objArr4);
        }
        if (d17 > 1.0d) {
            Double dValueOf10 = Double.valueOf(1.0d);
            Double dValueOf11 = Double.valueOf(d13);
            Double dValueOf12 = Double.valueOf(d15);
            Object[] objArr5 = new Object[3];
            objArr5[c11] = dValueOf10;
            objArr5[c10] = dValueOf11;
            objArr5[2] = dValueOf12;
            return curveY(objArr5);
        }
        double d20 = d17;
        while (d12 < d10) {
            Double dValueOf13 = Double.valueOf(d20);
            Double dValueOf14 = Double.valueOf(d11);
            Double dValueOf15 = Double.valueOf(d14);
            Object[] objArr6 = new Object[3];
            objArr6[c11] = dValueOf13;
            objArr6[c10] = dValueOf14;
            objArr6[2] = dValueOf15;
            double dDoubleValue3 = ((Double) curveX(objArr6)).doubleValue();
            if (Math.abs(dDoubleValue3 - d17) < d16) {
                Double dValueOf16 = Double.valueOf(d20);
                Double dValueOf17 = Double.valueOf(d13);
                Double dValueOf18 = Double.valueOf(d15);
                Object[] objArr7 = new Object[3];
                objArr7[c11] = dValueOf16;
                objArr7[c10] = dValueOf17;
                objArr7[2] = dValueOf18;
                return curveY(objArr7);
            }
            if (d17 > dDoubleValue3) {
                d12 = d20;
            } else {
                d10 = d20;
            }
            d20 = ((d10 - d12) * 0.5d) + d12;
        }
        Double dValueOf19 = Double.valueOf(d20);
        Double dValueOf20 = Double.valueOf(d13);
        Double dValueOf21 = Double.valueOf(d15);
        Object[] objArr8 = new Object[3];
        objArr8[c11] = dValueOf19;
        objArr8[c10] = dValueOf20;
        objArr8[2] = dValueOf21;
        return curveY(objArr8);
    }

    @JSExport
    public Object cbrt(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "380485397") ? iSurgeon.surgeon$dispatch("380485397", new Object[]{this, objArr}) : Double.valueOf(Math.cbrt(TypeUtil.getDouble(objArr[0], 0.0d)));
    }

    @JSExport
    public Object ceil(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2108926863") ? iSurgeon.surgeon$dispatch("-2108926863", new Object[]{this, objArr}) : Double.valueOf(Math.ceil(TypeUtil.getDouble(objArr[0], 0.0d)));
    }

    @JSExport
    public Object cos(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "464588207") ? iSurgeon.surgeon$dispatch("464588207", new Object[]{this, objArr}) : Double.valueOf(Math.cos(TypeUtil.getDouble(objArr[0], 0.0d)));
    }

    @JSExport
    public Object curveX(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "67517357")) {
            return iSurgeon.surgeon$dispatch("67517357", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 3) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = 1.0d - d10;
        double d12 = 3.0d * d11;
        return Double.valueOf((d10 * d10 * d10) + (d12 * d10 * d10 * TypeUtil.getDouble(objArr[2], 0.0d)) + (d11 * d12 * d10 * TypeUtil.getDouble(objArr[1], 0.0d)));
    }

    @JSExport
    public Object curveY(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1529097356")) {
            return iSurgeon.surgeon$dispatch("1529097356", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 3) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = 1.0d - d10;
        double d12 = 3.0d * d11;
        return Double.valueOf((d10 * d10 * d10) + (d12 * d10 * d10 * TypeUtil.getDouble(objArr[2], 0.0d)) + (d11 * d12 * d10 * TypeUtil.getDouble(objArr[1], 0.0d)));
    }

    @JSExport
    public Object derivativeCurveX(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1845813606")) {
            return iSurgeon.surgeon$dispatch("1845813606", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 3) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = 1.0d - d10;
        return Double.valueOf((((d11 * 2.0d * d10) + ((-d10) * d10 * d10)) * 3.0d * TypeUtil.getDouble(objArr[2], 0.0d)) + (((d11 * d11) + ((d10 - 1.0d) * 2.0d * d10)) * 3.0d * TypeUtil.getDouble(objArr[1], 0.0d)));
    }

    @JSExport
    public Object easeInBack(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1230318236")) {
            return iSurgeon.surgeon$dispatch("1230318236", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13) / d13;
        return Double.valueOf((((2.70158d * dMin) - 1.70158d) * d12 * dMin * dMin) + d11);
    }

    @JSExport
    public Object easeInBounce(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-718883173")) {
            return iSurgeon.surgeon$dispatch("-718883173", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        return Double.valueOf((d12 - ((Double) easeOutBounce(Double.valueOf(d13 - Math.min(d10, d13)), 0, Double.valueOf(d12), Double.valueOf(d13))).doubleValue()) + d11);
    }

    @JSExport
    public Object easeInCirc(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298631060")) {
            return iSurgeon.surgeon$dispatch("-298631060", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13) / d13;
        return Double.valueOf(((Math.sqrt(1.0d - (dMin * dMin)) - 1.0d) * (-d12)) + d11);
    }

    @JSExport
    public Object easeInCubic(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1287103455")) {
            return iSurgeon.surgeon$dispatch("1287103455", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13) / d13;
        return Double.valueOf((d12 * dMin * dMin * dMin) + d11);
    }

    @JSExport
    public Object easeInElastic(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-62876364")) {
            return iSurgeon.surgeon$dispatch("-62876364", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13);
        if (dMin == 0.0d) {
            return Double.valueOf(d11);
        }
        double d14 = dMin / d13;
        if (d14 == 1.0d) {
            return Double.valueOf(d11 + d12);
        }
        double d15 = d14 - 1.0d;
        return Double.valueOf((-(Math.sin((((d15 * d13) - (d12 < Math.abs(d12) ? 0.0d : Math.asin(d12 / d12) * 0.0d)) * 6.283185307179586d) / 0.0d) * Math.pow(2.0d, 10.0d * d15) * d12)) + d11);
    }

    @JSExport
    public Object easeInExpo(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "600518449")) {
            return iSurgeon.surgeon$dispatch("600518449", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double dPow = TypeUtil.getDouble(objArr[1], 0.0d);
        double d11 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d12);
        if (dMin != 0.0d) {
            dPow += Math.pow(2.0d, ((dMin / d12) - 1.0d) * 10.0d) * d11;
        }
        return Double.valueOf(dPow);
    }

    @JSExport
    public Object easeInOutBack(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "558114484")) {
            return iSurgeon.surgeon$dispatch("558114484", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13) / (d13 / 2.0d);
        if (dMin < 1.0d) {
            return Double.valueOf((((3.5949095d * dMin) - 2.5949095d) * dMin * dMin * (d12 / 2.0d)) + d11);
        }
        double d14 = dMin - 2.0d;
        return Double.valueOf((((((3.5949095d * d14) + 2.5949095d) * d14 * d14) + 2.0d) * (d12 / 2.0d)) + d11);
    }

    @JSExport
    public Object easeInOutBounce(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833372851")) {
            return iSurgeon.surgeon$dispatch("1833372851", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13);
        if (dMin < d13 / 2.0d) {
            return Double.valueOf((((Double) easeInBounce(Double.valueOf(dMin * 2.0d), 0, Double.valueOf(d12), Double.valueOf(d13))).doubleValue() * 0.5d) + d11);
        }
        return Double.valueOf((d12 * 0.5d) + (((Double) easeOutBounce(Double.valueOf((dMin * 2.0d) - d13), 0, Double.valueOf(d12), Double.valueOf(d13))).doubleValue() * 0.5d) + d11);
    }

    @JSExport
    public Object easeInOutCirc(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-970834812")) {
            return iSurgeon.surgeon$dispatch("-970834812", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13) / (d13 / 2.0d);
        if (dMin < 1.0d) {
            return Double.valueOf(((Math.sqrt(1.0d - (dMin * dMin)) - 1.0d) * ((-d12) / 2.0d)) + d11);
        }
        double d14 = dMin - 2.0d;
        return Double.valueOf(((Math.sqrt(1.0d - (d14 * d14)) + 1.0d) * (d12 / 2.0d)) + d11);
    }

    @JSExport
    public Object easeInOutCubic(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1923623623")) {
            return iSurgeon.surgeon$dispatch("1923623623", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13) / (d13 / 2.0d);
        if (dMin < 1.0d) {
            return Double.valueOf(((d12 / 2.0d) * dMin * dMin * dMin) + d11);
        }
        double d14 = dMin - 2.0d;
        return Double.valueOf((((d14 * d14 * d14) + 2.0d) * (d12 / 2.0d)) + d11);
    }

    @JSExport
    public Object easeInOutElastic(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747649052")) {
            return iSurgeon.surgeon$dispatch("1747649052", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13);
        if (dMin == 0.0d) {
            return Double.valueOf(d11);
        }
        double d14 = dMin / (d13 / 2.0d);
        if (d14 == 2.0d) {
            return Double.valueOf(d11 + d12);
        }
        double dAsin = d12 < Math.abs(d12) ? 0.0d : Math.asin(d12 / d12) * 0.0d;
        if (d14 < 1.0d) {
            double d15 = d14 - 1.0d;
            return Double.valueOf((Math.sin((((d15 * d13) - dAsin) * 6.283185307179586d) / 0.0d) * Math.pow(2.0d, 10.0d * d15) * d12 * (-0.5d)) + d11);
        }
        double d16 = d14 - 1.0d;
        return Double.valueOf((Math.sin((((d16 * d13) - dAsin) * 6.283185307179586d) / 0.0d) * Math.pow(2.0d, (-10.0d) * d16) * d12 * 0.5d) + d12 + d11);
    }

    @JSExport
    public Object easeInOutExpo(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-71685303")) {
            return iSurgeon.surgeon$dispatch("-71685303", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13);
        if (dMin == 0.0d) {
            return Double.valueOf(d11);
        }
        if (dMin == d13) {
            return Double.valueOf(d11 + d12);
        }
        double d14 = dMin / (d13 / 2.0d);
        return d14 < 1.0d ? Double.valueOf((Math.pow(2.0d, (d14 - 1.0d) * 10.0d) * (d12 / 2.0d)) + d11) : Double.valueOf((((-Math.pow(2.0d, (d14 - 1.0d) * (-10.0d))) + 2.0d) * (d12 / 2.0d)) + d11);
    }

    @JSExport
    public Object easeInOutQuad(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460674988")) {
            return iSurgeon.surgeon$dispatch("-1460674988", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13) / (d13 / 2.0d);
        if (dMin < 1.0d) {
            return Double.valueOf(((d12 / 2.0d) * dMin * dMin) + d11);
        }
        double d14 = dMin - 1.0d;
        return Double.valueOf(((((d14 - 2.0d) * d14) - 1.0d) * ((-d12) / 2.0d)) + d11);
    }

    @JSExport
    public Object easeInOutQuart(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-825279822")) {
            return iSurgeon.surgeon$dispatch("-825279822", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13) / (d13 / 2.0d);
        if (dMin < 1.0d) {
            return Double.valueOf(((d12 / 2.0d) * dMin * dMin * dMin * dMin) + d11);
        }
        double d14 = dMin - 2.0d;
        return Double.valueOf((((((d14 * d14) * d14) * d14) - 2.0d) * ((-d12) / 2.0d)) + d11);
    }

    @JSExport
    public Object easeInOutQuint(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-679987290")) {
            return iSurgeon.surgeon$dispatch("-679987290", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13) / (d13 / 2.0d);
        if (dMin < 1.0d) {
            return Double.valueOf(((d12 / 2.0d) * dMin * dMin * dMin * dMin * dMin) + d11);
        }
        double d14 = dMin - 2.0d;
        return Double.valueOf((((d14 * d14 * d14 * d14 * d14) + 2.0d) * (d12 / 2.0d)) + d11);
    }

    @JSExport
    public Object easeInOutSine(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1779147186")) {
            return iSurgeon.surgeon$dispatch("-1779147186", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        return Double.valueOf(((Math.cos((Math.min(d10, d13) * 3.141592653589793d) / d13) - 1.0d) * ((-d12) / 2.0d)) + d11);
    }

    @JSExport
    public Object easeInQuad(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-788471236")) {
            return iSurgeon.surgeon$dispatch("-788471236", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 0.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 1.0d);
        double dMin = Math.min(d10, d13) / d13;
        return Double.valueOf((d12 * dMin * dMin) + d11);
    }

    @JSExport
    public Object easeInQuart(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461799990")) {
            return iSurgeon.surgeon$dispatch("-1461799990", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13) / d13;
        return Double.valueOf((d12 * dMin * dMin * dMin * dMin) + d11);
    }

    @JSExport
    public Object easeInQuint(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316507458")) {
            return iSurgeon.surgeon$dispatch("-1316507458", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13) / (d13 / 2.0d);
        if (dMin < 1.0d) {
            return Double.valueOf(((d12 / 2.0d) * dMin * dMin * dMin * dMin) + d11);
        }
        double d14 = dMin / d13;
        return Double.valueOf((d12 * d14 * d14 * d14 * d14 * d14) + d11);
    }

    @JSExport
    public Object easeInSine(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1106943434")) {
            return iSurgeon.surgeon$dispatch("-1106943434", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        return Double.valueOf((Math.cos((Math.min(d10, d13) / d13) * 1.5707963267948966d) * (-d12)) + d12 + d11);
    }

    @JSExport
    public Object easeOutBack(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-387272273")) {
            return iSurgeon.surgeon$dispatch("-387272273", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = (Math.min(d10, d13) / d13) - 1.0d;
        return Double.valueOf((((((2.70158d * dMin) + 1.70158d) * dMin * dMin) + 1.0d) * d12) + d11);
    }

    @JSExport
    public Object easeOutBounce(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-445201170")) {
            return iSurgeon.surgeon$dispatch("-445201170", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13) / d13;
        if (dMin < 0.36363636363636365d) {
            return Double.valueOf((7.5625d * dMin * dMin * d12) + d11);
        }
        if (dMin < 0.7272727272727273d) {
            double d14 = dMin - 0.5454545454545454d;
            return Double.valueOf((((7.5625d * d14 * d14) + 0.75d) * d12) + d11);
        }
        if (dMin < 0.9090909090909091d) {
            double d15 = dMin - 0.8181818181818182d;
            return Double.valueOf((((7.5625d * d15 * d15) + 0.9375d) * d12) + d11);
        }
        double d16 = dMin - 0.9545454545454546d;
        return Double.valueOf((((7.5625d * d16 * d16) + 0.984375d) * d12) + d11);
    }

    @JSExport
    public Object easeOutCirc(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1916221569")) {
            return iSurgeon.surgeon$dispatch("-1916221569", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = (Math.min(d10, d13) / d13) - 1.0d;
        return Double.valueOf((Math.sqrt(1.0d - (dMin * dMin)) * d12) + d11);
    }

    @JSExport
    public Object easeOutCubic(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1613562068")) {
            return iSurgeon.surgeon$dispatch("-1613562068", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = (Math.min(d10, d13) / d13) - 1.0d;
        return Double.valueOf((((dMin * dMin * dMin) + 1.0d) * d12) + d11);
    }

    @JSExport
    public Object easeOutElastic(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-168668863")) {
            return iSurgeon.surgeon$dispatch("-168668863", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13);
        if (dMin == 0.0d) {
            return Double.valueOf(d11);
        }
        double d14 = dMin / d13;
        if (d14 == 1.0d) {
            return Double.valueOf(d11 + d12);
        }
        return Double.valueOf((Math.sin((((d14 * d13) - (d12 < Math.abs(d12) ? 0.0d : Math.asin(d12 / d12) * 0.0d)) * 6.283185307179586d) / 0.0d) * Math.pow(2.0d, (-10.0d) * d14) * d12) + d12 + d11);
    }

    @JSExport
    public Object easeOutExpo(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017072060")) {
            return iSurgeon.surgeon$dispatch("-1017072060", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13);
        return Double.valueOf(dMin == d13 ? d11 + d12 : d11 + (((-Math.pow(2.0d, (dMin * (-10.0d)) / d13)) + 1.0d) * d12));
    }

    @JSExport
    public Object easeOutQuad(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888905551")) {
            return iSurgeon.surgeon$dispatch("1888905551", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 0.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 1.0d);
        double dMin = Math.min(d10, d13) / d13;
        return Double.valueOf(((dMin - 2.0d) * (-d12) * dMin) + d11);
    }

    @JSExport
    public Object easeOutQuart(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-67498217")) {
            return iSurgeon.surgeon$dispatch("-67498217", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = (Math.min(d10, d13) / d13) - 1.0d;
        return Double.valueOf((((((dMin * dMin) * dMin) * dMin) - 1.0d) * (-d12)) + d11);
    }

    @JSExport
    public Object easeOutQuint(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "77794315")) {
            return iSurgeon.surgeon$dispatch("77794315", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = (Math.min(d10, d13) / d13) - 1.0d;
        return Double.valueOf((((dMin * dMin * dMin * dMin * dMin) + 1.0d) * d12) + d11);
    }

    @JSExport
    public Object evaluateColor(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "239828876")) {
            return iSurgeon.surgeon$dispatch("239828876", new Object[]{this, objArr});
        }
        return sArgbEvaluator.evaluate((float) Math.min(1.0d, Math.max(0.0d, ((Double) objArr[2]).doubleValue())), Integer.valueOf(parseColor((String) objArr[0])), Integer.valueOf(parseColor((String) objArr[1])));
    }

    @JSExport
    public Object exp(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "381888601") ? iSurgeon.surgeon$dispatch("381888601", new Object[]{this, objArr}) : Double.valueOf(Math.exp(TypeUtil.getDouble(objArr[0], 0.0d)));
    }

    @JSExport
    public Object floor(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "567431050") ? iSurgeon.surgeon$dispatch("567431050", new Object[]{this, objArr}) : Double.valueOf(Math.floor(TypeUtil.getDouble(objArr[0], 0.0d)));
    }

    @JSExport
    public Object linear(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-463230383")) {
            return iSurgeon.surgeon$dispatch("-463230383", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 4) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 1.0d);
        double d11 = TypeUtil.getDouble(objArr[1], 0.0d);
        double d12 = TypeUtil.getDouble(objArr[2], 0.0d);
        double d13 = TypeUtil.getDouble(objArr[3], 0.0d);
        double dMin = Math.min(d10, d13);
        return dMin < d13 / 2.0d ? Double.valueOf((((Double) easeInBounce(Double.valueOf(dMin * 2.0d), 0, Double.valueOf(d12), Double.valueOf(d13))).doubleValue() * 0.5d) + d11) : Double.valueOf(((d12 * dMin) / d13) + d11);
    }

    @JSExport
    public Object log(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1222156626") ? iSurgeon.surgeon$dispatch("1222156626", new Object[]{this, objArr}) : Double.valueOf(Math.log(TypeUtil.getDouble(objArr[0], 0.0d)));
    }

    @JSExport
    public Object max(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752726322")) {
            return iSurgeon.surgeon$dispatch("1752726322", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 1) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 0.0d);
        int length = objArr.length;
        for (int i10 = 1; i10 < length; i10++) {
            double d11 = TypeUtil.getDouble(objArr[i10], 0.0d);
            if (d11 > d10) {
                d10 = d11;
            }
        }
        return Double.valueOf(d10);
    }

    @JSExport
    public Object min(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716415108")) {
            return iSurgeon.surgeon$dispatch("1716415108", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 1) {
            return null;
        }
        double d10 = TypeUtil.getDouble(objArr[0], 0.0d);
        int length = objArr.length;
        for (int i10 = 1; i10 < length; i10++) {
            double d11 = TypeUtil.getDouble(objArr[i10], 0.0d);
            if (d11 < d10) {
                d10 = d11;
            }
        }
        return Double.valueOf(d10);
    }

    @JSExport
    public Object pow(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-666074178") ? iSurgeon.surgeon$dispatch("-666074178", new Object[]{this, objArr}) : Double.valueOf(Math.pow(TypeUtil.getDouble(objArr[0], 0.0d), TypeUtil.getDouble(objArr[1], 0.0d)));
    }

    @JSExport
    public Object rgb(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1554043817")) {
            return iSurgeon.surgeon$dispatch("1554043817", new Object[]{this, objArr});
        }
        if (objArr == null || objArr.length < 3) {
            return null;
        }
        return Integer.valueOf(Color.rgb((int) TypeUtil.getDouble(objArr[0], 0.0d), (int) TypeUtil.getDouble(objArr[1], 0.0d), (int) TypeUtil.getDouble(objArr[2], 0.0d)));
    }

    @JSExport
    public Object round(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-792235064") ? iSurgeon.surgeon$dispatch("-792235064", new Object[]{this, objArr}) : Long.valueOf(Math.round(TypeUtil.getDouble(objArr[0], 0.0d)));
    }

    @JSExport
    public Object sign(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1997299527")) {
            return iSurgeon.surgeon$dispatch("-1997299527", new Object[]{this, objArr});
        }
        double d10 = TypeUtil.getDouble(objArr[0], 0.0d);
        if (d10 > 0.0d) {
            return 1;
        }
        if (d10 == 0.0d) {
            return 0;
        }
        if (d10 < 0.0d) {
            return -1;
        }
        return Double.valueOf(Double.NaN);
    }

    @JSExport
    public Object sin(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1834112706") ? iSurgeon.surgeon$dispatch("-1834112706", new Object[]{this, objArr}) : Double.valueOf(Math.sin(TypeUtil.getDouble(objArr[0], 0.0d)));
    }

    @JSExport
    public Object sqrt(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-642594826") ? iSurgeon.surgeon$dispatch("-642594826", new Object[]{this, objArr}) : Double.valueOf(Math.sqrt(TypeUtil.getDouble(objArr[0], 0.0d)));
    }

    @JSExport
    public Object tan(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "890340949") ? iSurgeon.surgeon$dispatch("890340949", new Object[]{this, objArr}) : Double.valueOf(Math.tan(TypeUtil.getDouble(objArr[0], 0.0d)));
    }
}
