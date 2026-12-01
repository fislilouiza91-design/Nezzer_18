package com.alibaba.android.bindingx.core.internal;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class TimingFunctions {
    private static final h0<g0> cache = new h0<>();

    public static class a implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = (Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4) - 1.0d;
            return Double.valueOf((((((dMin * dMin) * dMin) * dMin) - 1.0d) * (-dDoubleValue3)) + dDoubleValue2);
        }
    }

    public static class a0 implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4;
            return Double.valueOf(((dMin - 2.0d) * (-dDoubleValue3) * dMin) + dDoubleValue2);
        }
    }

    public static class b implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4) / (dDoubleValue4 / 2.0d);
            if (dMin < 1.0d) {
                return Double.valueOf(((dDoubleValue3 / 2.0d) * dMin * dMin * dMin * dMin) + dDoubleValue2);
            }
            double d12 = dMin - 2.0d;
            return Double.valueOf((((((d12 * d12) * d12) * d12) - 2.0d) * ((-dDoubleValue3) / 2.0d)) + dDoubleValue2);
        }
    }

    public static class b0 implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4) / (dDoubleValue4 / 2.0d);
            if (dMin < 1.0d) {
                return Double.valueOf(((dDoubleValue3 / 2.0d) * dMin * dMin) + dDoubleValue2);
            }
            double d12 = dMin - 1.0d;
            return Double.valueOf(((((d12 - 2.0d) * d12) - 1.0d) * ((-dDoubleValue3) / 2.0d)) + dDoubleValue2);
        }
    }

    public static class c implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4;
            return Double.valueOf((dDoubleValue3 * dMin * dMin * dMin * dMin * dMin) + dDoubleValue2);
        }
    }

    public static class c0 implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4;
            return Double.valueOf((dDoubleValue3 * dMin * dMin * dMin) + dDoubleValue2);
        }
    }

    public static class d implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = (Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4) - 1.0d;
            return Double.valueOf((((dMin * dMin * dMin * dMin * dMin) + 1.0d) * dDoubleValue3) + dDoubleValue2);
        }
    }

    public static class d0 implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = (Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4) - 1.0d;
            return Double.valueOf((((dMin * dMin * dMin) + 1.0d) * dDoubleValue3) + dDoubleValue2);
        }
    }

    public static class e implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4) / (dDoubleValue4 / 2.0d);
            if (dMin < 1.0d) {
                return Double.valueOf(((dDoubleValue3 / 2.0d) * dMin * dMin * dMin * dMin * dMin) + dDoubleValue2);
            }
            double d12 = dMin - 2.0d;
            return Double.valueOf((((d12 * d12 * d12 * d12 * d12) + 2.0d) * (dDoubleValue3 / 2.0d)) + dDoubleValue2);
        }
    }

    public static class e0 implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4) / (dDoubleValue4 / 2.0d);
            if (dMin < 1.0d) {
                return Double.valueOf(((dDoubleValue3 / 2.0d) * dMin * dMin * dMin) + dDoubleValue2);
            }
            double d12 = dMin - 2.0d;
            return Double.valueOf((((d12 * d12 * d12) + 2.0d) * (dDoubleValue3 / 2.0d)) + dDoubleValue2);
        }
    }

    public static class f implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            return Double.valueOf((Math.cos((Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4) * 1.5707963267948966d) * (-dDoubleValue3)) + dDoubleValue3 + dDoubleValue2);
        }
    }

    public static class f0 implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4;
            return Double.valueOf((dDoubleValue3 * dMin * dMin * dMin * dMin) + dDoubleValue2);
        }
    }

    public static class g implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            return Double.valueOf((Math.sin((Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4) * 1.5707963267948966d) * dDoubleValue3) + dDoubleValue2);
        }
    }

    public static class g0 implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f11141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f11142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f11143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f11144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public PathInterpolator f11145e;

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f12) {
            return this.f11145e.getInterpolation(f12);
        }
    }

    public static class h implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            return Double.valueOf(((Math.cos((Math.min(dDoubleValue, dDoubleValue4) * 3.141592653589793d) / dDoubleValue4) - 1.0d) * ((-dDoubleValue3) / 2.0d)) + dDoubleValue2);
        }
    }

    public static class h0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayDeque<T> f11146a = new ArrayDeque<>(4);
    }

    public static class i implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4);
            if (dMin != 0.0d) {
                dDoubleValue2 += Math.pow(2.0d, ((dMin / dDoubleValue4) - 1.0d) * 10.0d) * dDoubleValue3;
            }
            return Double.valueOf(dDoubleValue2);
        }
    }

    public static class j implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4);
            return Double.valueOf(dMin == dDoubleValue4 ? dDoubleValue2 + dDoubleValue3 : dDoubleValue2 + (((-Math.pow(2.0d, (dMin * (-10.0d)) / dDoubleValue4)) + 1.0d) * dDoubleValue3));
        }
    }

    public static class k implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            return Double.valueOf(((Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4) * dDoubleValue3) + dDoubleValue2);
        }
    }

    public static class l implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            Double d12 = (Double) arrayList.get(1);
            double dDoubleValue2 = d12.doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4);
            if (dMin == 0.0d) {
                return d12;
            }
            if (dMin == dDoubleValue4) {
                return Double.valueOf(dDoubleValue2 + dDoubleValue3);
            }
            double d13 = dMin / (dDoubleValue4 / 2.0d);
            if (d13 < 1.0d) {
                return Double.valueOf((Math.pow(2.0d, (d13 - 1.0d) * 10.0d) * (dDoubleValue3 / 2.0d)) + dDoubleValue2);
            }
            return Double.valueOf((((-Math.pow(2.0d, (d13 - 1.0d) * (-10.0d))) + 2.0d) * (dDoubleValue3 / 2.0d)) + dDoubleValue2);
        }
    }

    public static class m implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4;
            return Double.valueOf(((Math.sqrt(1.0d - (dMin * dMin)) - 1.0d) * (-dDoubleValue3)) + dDoubleValue2);
        }
    }

    public static class n implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = (Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4) - 1.0d;
            return Double.valueOf((Math.sqrt(1.0d - (dMin * dMin)) * dDoubleValue3) + dDoubleValue2);
        }
    }

    public static class o implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4) / (dDoubleValue4 / 2.0d);
            if (dMin < 1.0d) {
                return Double.valueOf(((Math.sqrt(1.0d - (dMin * dMin)) - 1.0d) * ((-dDoubleValue3) / 2.0d)) + dDoubleValue2);
            }
            double d12 = dMin - 2.0d;
            return Double.valueOf(((Math.sqrt(1.0d - (d12 * d12)) + 1.0d) * (dDoubleValue3 / 2.0d)) + dDoubleValue2);
        }
    }

    public static class p implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            Double d12 = (Double) arrayList.get(1);
            double dDoubleValue2 = d12.doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4);
            if (dMin == 0.0d) {
                return d12;
            }
            double d13 = dMin / dDoubleValue4;
            if (d13 == 1.0d) {
                return Double.valueOf(dDoubleValue2 + dDoubleValue3);
            }
            double d14 = 0.3d * dDoubleValue4;
            double d15 = d13 - 1.0d;
            return Double.valueOf((-(Math.sin((((d15 * dDoubleValue4) - (dDoubleValue3 < Math.abs(dDoubleValue3) ? d14 / 4.0d : (d14 / 6.283185307179586d) * Math.asin(dDoubleValue3 / dDoubleValue3))) * 6.283185307179586d) / d14) * Math.pow(2.0d, 10.0d * d15) * dDoubleValue3)) + dDoubleValue2);
        }
    }

    public static class q implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            Double d12 = (Double) arrayList.get(1);
            double dDoubleValue2 = d12.doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4);
            if (dMin == 0.0d) {
                return d12;
            }
            double d13 = dMin / dDoubleValue4;
            if (d13 == 1.0d) {
                return Double.valueOf(dDoubleValue2 + dDoubleValue3);
            }
            double d14 = 0.3d * dDoubleValue4;
            return Double.valueOf((Math.sin((((d13 * dDoubleValue4) - (dDoubleValue3 < Math.abs(dDoubleValue3) ? d14 / 4.0d : (d14 / 6.283185307179586d) * Math.asin(dDoubleValue3 / dDoubleValue3))) * 6.283185307179586d) / d14) * Math.pow(2.0d, (-10.0d) * d13) * dDoubleValue3) + dDoubleValue3 + dDoubleValue2);
        }
    }

    public static class r implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            Double d12 = (Double) arrayList.get(1);
            double dDoubleValue2 = d12.doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4);
            if (dMin == 0.0d) {
                return d12;
            }
            double d13 = dMin / (dDoubleValue4 / 2.0d);
            if (d13 == 2.0d) {
                return Double.valueOf(dDoubleValue2 + dDoubleValue3);
            }
            double d14 = 0.44999999999999996d * dDoubleValue4;
            double dAsin = dDoubleValue3 < Math.abs(dDoubleValue3) ? d14 / 4.0d : (d14 / 6.283185307179586d) * Math.asin(dDoubleValue3 / dDoubleValue3);
            if (d13 < 1.0d) {
                double d15 = d13 - 1.0d;
                return Double.valueOf((Math.sin((((d15 * dDoubleValue4) - dAsin) * 6.283185307179586d) / d14) * Math.pow(2.0d, d15 * 10.0d) * dDoubleValue3 * (-0.5d)) + dDoubleValue2);
            }
            double d16 = d13 - 1.0d;
            return Double.valueOf((Math.sin((((d16 * dDoubleValue4) - dAsin) * 6.283185307179586d) / d14) * Math.pow(2.0d, (-10.0d) * d16) * dDoubleValue3 * 0.5d) + dDoubleValue3 + dDoubleValue2);
        }
    }

    public static class s implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4;
            return Double.valueOf((((2.70158d * dMin) - 1.70158d) * dDoubleValue3 * dMin * dMin) + dDoubleValue2);
        }
    }

    public static class t implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = (Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4) - 1.0d;
            return Double.valueOf((((((2.70158d * dMin) + 1.70158d) * dMin * dMin) + 1.0d) * dDoubleValue3) + dDoubleValue2);
        }
    }

    public static class u implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4) / (dDoubleValue4 / 2.0d);
            if (dMin < 1.0d) {
                return Double.valueOf((((3.5949095d * dMin) - 2.5949095d) * dMin * dMin * (dDoubleValue3 / 2.0d)) + dDoubleValue2);
            }
            double d12 = dMin - 2.0d;
            return Double.valueOf((((((3.5949095d * d12) + 2.5949095d) * d12 * d12) + 2.0d) * (dDoubleValue3 / 2.0d)) + dDoubleValue2);
        }
    }

    public static class v implements com.alibaba.android.bindingx.core.internal.n {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            g0 g0Var;
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dDoubleValue5 = ((Double) arrayList.get(4)).doubleValue();
            double dDoubleValue6 = ((Double) arrayList.get(5)).doubleValue();
            double dDoubleValue7 = ((Double) arrayList.get(6)).doubleValue();
            double dDoubleValue8 = ((Double) arrayList.get(7)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4);
            if (dMin == dDoubleValue4) {
                return Double.valueOf(dDoubleValue2 + dDoubleValue3);
            }
            float f12 = (float) dDoubleValue5;
            float f13 = (float) dDoubleValue6;
            float f14 = (float) dDoubleValue7;
            float f15 = (float) dDoubleValue8;
            g0 g0VarIsCacheHit = TimingFunctions.isCacheHit(f12, f13, f14, f15);
            if (g0VarIsCacheHit == null) {
                g0 g0Var2 = new g0();
                g0Var2.f11141a = f12;
                g0Var2.f11142b = f13;
                g0Var2.f11143c = f14;
                g0Var2.f11144d = f15;
                g0Var2.f11145e = w1.a.b(f12, f13, f14, f15);
                ArrayDeque<T> arrayDeque = TimingFunctions.cache.f11146a;
                if (arrayDeque.size() >= 4) {
                    g0Var = g0VarIsCacheHit;
                    arrayDeque.removeFirst();
                    arrayDeque.addLast((T) g0Var2);
                    g0Var = g0Var2;
                } else {
                    g0Var = g0VarIsCacheHit;
                    arrayDeque.addLast((T) g0Var2);
                    g0Var = g0Var2;
                }
            }
            g0Var = g0VarIsCacheHit;
            return Double.valueOf((dDoubleValue3 * ((double) g0Var.f11145e.getInterpolation((float) (dMin / dDoubleValue4)))) + dDoubleValue2);
        }
    }

    public static class w implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            return Double.valueOf(TimingFunctions.easeInBounce(Math.min(dDoubleValue, dDoubleValue4), dDoubleValue2, dDoubleValue3, dDoubleValue4));
        }
    }

    public static class x implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            return Double.valueOf(TimingFunctions.easeOutBounce(Math.min(dDoubleValue, dDoubleValue4), dDoubleValue2, dDoubleValue3, dDoubleValue4));
        }
    }

    public static class y implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4);
            if (dMin < dDoubleValue4 / 2.0d) {
                return Double.valueOf((TimingFunctions.easeInBounce(dMin * 2.0d, 0.0d, dDoubleValue3, dDoubleValue4) * 0.5d) + dDoubleValue2);
            }
            return Double.valueOf((dDoubleValue3 * 0.5d) + (TimingFunctions.easeOutBounce((dMin * 2.0d) - dDoubleValue4, 0.0d, dDoubleValue3, dDoubleValue4) * 0.5d) + dDoubleValue2);
        }
    }

    public static class z implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
            double dDoubleValue3 = ((Double) arrayList.get(2)).doubleValue();
            double dDoubleValue4 = ((Double) arrayList.get(3)).doubleValue();
            double dMin = Math.min(dDoubleValue, dDoubleValue4) / dDoubleValue4;
            return Double.valueOf((dDoubleValue3 * dMin * dMin) + dDoubleValue2);
        }
    }

    private TimingFunctions() {
    }

    public static Object cubicBezier() {
        return new v();
    }

    public static Object easeInBack() {
        return new s();
    }

    public static Object easeInBounce() {
        return new w();
    }

    public static Object easeInCirc() {
        return new m();
    }

    public static Object easeInCubic() {
        return new c0();
    }

    public static Object easeInElastic() {
        return new p();
    }

    public static Object easeInExpo() {
        return new i();
    }

    public static Object easeInOutBack() {
        return new u();
    }

    public static Object easeInOutBounce() {
        return new y();
    }

    public static Object easeInOutCirc() {
        return new o();
    }

    public static Object easeInOutCubic() {
        return new e0();
    }

    public static Object easeInOutElastic() {
        return new r();
    }

    public static Object easeInOutExpo() {
        return new l();
    }

    public static Object easeInOutQuad() {
        return new b0();
    }

    public static Object easeInOutQuart() {
        return new b();
    }

    public static Object easeInOutQuint() {
        return new e();
    }

    public static Object easeInOutSine() {
        return new h();
    }

    public static Object easeInQuad() {
        return new z();
    }

    public static Object easeInQuart() {
        return new f0();
    }

    public static Object easeInQuint() {
        return new c();
    }

    public static Object easeInSine() {
        return new f();
    }

    public static Object easeOutBack() {
        return new t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double easeOutBounce(double d12, double d13, double d14, double d15) {
        double d16;
        double d17;
        double d18;
        double d19 = d12 / d15;
        if (d19 < 0.36363636363636365d) {
            d18 = 7.5625d * d19 * d19;
        } else {
            if (d19 < 0.7272727272727273d) {
                double d22 = d19 - 0.5454545454545454d;
                d16 = 7.5625d * d22 * d22;
                d17 = 0.75d;
            } else if (d19 < 0.9090909090909091d) {
                double d23 = d19 - 0.8181818181818182d;
                d16 = 7.5625d * d23 * d23;
                d17 = 0.9375d;
            } else {
                double d24 = d19 - 0.9545454545454546d;
                d16 = 7.5625d * d24 * d24;
                d17 = 0.984375d;
            }
            d18 = d16 + d17;
        }
        return (d18 * d14) + d13;
    }

    public static Object easeOutCirc() {
        return new n();
    }

    public static Object easeOutCubic() {
        return new d0();
    }

    public static Object easeOutElastic() {
        return new q();
    }

    public static Object easeOutExpo() {
        return new j();
    }

    public static Object easeOutQuad() {
        return new a0();
    }

    public static Object easeOutQuart() {
        return new a();
    }

    public static Object easeOutQuint() {
        return new d();
    }

    public static Object easeOutSine() {
        return new g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static g0 isCacheHit(float f12, float f13, float f14, float f15) {
        for (g0 g0Var : cache.f11146a) {
            if (Float.compare(g0Var.f11141a, f12) == 0 && Float.compare(g0Var.f11143c, f14) == 0 && Float.compare(g0Var.f11142b, f13) == 0 && Float.compare(g0Var.f11144d, f15) == 0) {
                return g0Var;
            }
        }
        return null;
    }

    public static Object linear() {
        return new k();
    }

    public static Object easeOutBounce() {
        return new x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double easeInBounce(double d12, double d13, double d14, double d15) {
        return (d14 - easeOutBounce(d15 - d12, 0.0d, d14, d15)) + d13;
    }
}
