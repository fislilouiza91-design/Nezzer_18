package com.alibaba.android.bindingx.core.internal;

import android.animation.ArgbEvaluator;
import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.taobao.android.tcrash.report.TCrashReport;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class JSMath {
    private static ArgbEvaluator sArgbEvaluator = new ArgbEvaluator();

    public static class a implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.sqrt(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    public static class b implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.cbrt(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    public static class c implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.log(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    public static class d implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.abs(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    public static class e implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            if (dDoubleValue > 0.0d) {
                return 1;
            }
            if (dDoubleValue == 0.0d) {
                return 0;
            }
            if (dDoubleValue < 0.0d) {
                return -1;
            }
            return Double.valueOf(Double.NaN);
        }
    }

    public static class f implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.ceil(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    public static class g implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.floor(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    public static class h implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Long.valueOf(Math.round(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    public static class i implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            if (arrayList.size() < 1) {
                return null;
            }
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            int size = arrayList.size();
            for (int i12 = 1; i12 < size; i12++) {
                double dDoubleValue2 = ((Double) arrayList.get(i12)).doubleValue();
                if (dDoubleValue2 > dDoubleValue) {
                    dDoubleValue = dDoubleValue2;
                }
            }
            return Double.valueOf(dDoubleValue);
        }
    }

    public static class j implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            if (arrayList.size() < 1) {
                return null;
            }
            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
            int size = arrayList.size();
            for (int i12 = 1; i12 < size; i12++) {
                double dDoubleValue2 = ((Double) arrayList.get(i12)).doubleValue();
                if (dDoubleValue2 < dDoubleValue) {
                    dDoubleValue = dDoubleValue2;
                }
            }
            return Double.valueOf(dDoubleValue);
        }
    }

    public static class k implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.sin(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    public static class l implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            if (arrayList.size() < 3) {
                return null;
            }
            return Integer.valueOf(Color.rgb((int) ((Double) arrayList.get(0)).doubleValue(), (int) ((Double) arrayList.get(1)).doubleValue(), (int) ((Double) arrayList.get(2)).doubleValue()));
        }
    }

    public static class m implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            if (arrayList.size() < 4) {
                return null;
            }
            return Integer.valueOf(Color.argb((int) (((Double) arrayList.get(3)).doubleValue() * 255.0d), (int) ((Double) arrayList.get(0)).doubleValue(), (int) ((Double) arrayList.get(1)).doubleValue(), (int) ((Double) arrayList.get(2)).doubleValue()));
        }
    }

    public static class n implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            int color = JSMath.parseColor((String) arrayList.get(0));
            int color2 = JSMath.parseColor((String) arrayList.get(1));
            return JSMath.sArgbEvaluator.evaluate((float) Math.min(1.0d, Math.max(0.0d, ((Double) arrayList.get(2)).doubleValue())), Integer.valueOf(color), Integer.valueOf(color2));
        }
    }

    public static class o implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
            return arrayList;
        }
    }

    public static class p implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.cos(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    public static class q implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.tan(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    public static class r implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.asin(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    public static class s implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.acos(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    public static class t implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.atan(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    public static class u implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.atan2(((Double) arrayList.get(0)).doubleValue(), ((Double) arrayList.get(1)).doubleValue()));
        }
    }

    public static class v implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.pow(((Double) arrayList.get(0)).doubleValue(), ((Double) arrayList.get(1)).doubleValue()));
        }
    }

    public static class w implements com.alibaba.android.bindingx.core.internal.n {
        @Override // com.alibaba.android.bindingx.core.internal.n
        public final Object a(ArrayList<Object> arrayList) {
            return Double.valueOf(Math.exp(((Double) arrayList.get(0)).doubleValue()));
        }
    }

    private JSMath() {
    }

    public static Object E() {
        return Double.valueOf(2.718281828459045d);
    }

    public static Object PI() {
        return Double.valueOf(3.141592653589793d);
    }

    public static Object abs() {
        return new d();
    }

    public static Object acos() {
        return new s();
    }

    public static void applyOrientationValuesToScope(Map<String, Object> map, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19, double d22) {
        map.put("alpha", Double.valueOf(d12));
        map.put(TCrashReport.Helper._TARGET, Double.valueOf(d13));
        map.put("gamma", Double.valueOf(d14));
        map.put("dalpha", Double.valueOf(d12 - d15));
        map.put("dbeta", Double.valueOf(d13 - d16));
        map.put("dgamma", Double.valueOf(d14 - d17));
        map.put("x", Double.valueOf(d18));
        map.put("y", Double.valueOf(d19));
        map.put("z", Double.valueOf(d22));
    }

    public static void applyRotationInDegreesToScope(Map<String, Object> map, double d12) {
        map.put("r", Double.valueOf(d12));
    }

    public static void applyScaleFactorToScope(Map<String, Object> map, double d12) {
        map.put("s", Double.valueOf(d12));
    }

    public static void applyScrollValuesToScope(Map<String, Object> map, double d12, double d13, double d14, double d15, double d16, double d17, rh.h.a aVar) {
        ((sh.c) aVar).getClass();
        map.put("x", Double.valueOf(d12));
        map.put("y", Double.valueOf(d13));
        map.put("dx", Double.valueOf(d14));
        map.put("dy", Double.valueOf(d15));
        map.put("tdx", Double.valueOf(d16));
        map.put("tdy", Double.valueOf(d17));
        map.put("internal_x", Double.valueOf(d12));
        map.put("internal_y", Double.valueOf(d13));
    }

    public static void applySpringValueToScope(Map<String, Object> map, double d12, double d13) {
        map.put("p", Double.valueOf(d12));
        map.put(MtopJSBridge.MtopJSParam.V, Double.valueOf(d13));
    }

    public static void applyTimingValuesToScope(Map<String, Object> map, double d12) {
        map.put("t", Double.valueOf(d12));
    }

    public static void applyXYToScope(Map<String, Object> map, double d12, double d13, rh.h.a aVar) {
        ((sh.c) aVar).getClass();
        map.put("x", Double.valueOf(d12));
        map.put("y", Double.valueOf(d13));
        map.put("internal_x", Double.valueOf(d12));
        map.put("internal_y", Double.valueOf(d13));
    }

    public static Object asArray() {
        return new o();
    }

    public static Object asin() {
        return new r();
    }

    public static Object atan() {
        return new t();
    }

    public static Object atan2() {
        return new u();
    }

    public static Object cbrt() {
        return new b();
    }

    public static Object ceil() {
        return new f();
    }

    public static Object cos() {
        return new p();
    }

    public static Object evaluateColor() {
        return new n();
    }

    public static Object exp() {
        return new w();
    }

    public static Object floor() {
        return new g();
    }

    public static Object log() {
        return new c();
    }

    public static Object max() {
        return new i();
    }

    public static Object min() {
        return new j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int parseColor(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Unknown color");
        }
        if (str.startsWith("'") || str.startsWith("\"")) {
            str = anet.channel.session.h.b(1, 1, str);
        }
        int color = Color.parseColor(str);
        return Color.argb(CommonSearchBar.STROKE_ALPHA_OPAQUE, Color.red(color), Color.green(color), Color.blue(color));
    }

    public static Object pow() {
        return new v();
    }

    public static Object rgb() {
        return new l();
    }

    public static Object rgba() {
        return new m();
    }

    public static Object round() {
        return new h();
    }

    public static Object sign() {
        return new e();
    }

    public static Object sin() {
        return new k();
    }

    public static Object sqrt() {
        return new a();
    }

    public static Object tan() {
        return new q();
    }
}
