package bu1;

import androidx.credentials.e;
import anet.channel.util.ALog;
import com.alibaba.ut.abtest.UTABTest;
import com.alibaba.ut.abtest.Variation;
import com.alibaba.ut.abtest.VariationSet;
import com.facebook.m;
import w2.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements w2.b {
    public static float f(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float g(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int h(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float f3 = ((i2 >> 24) & 255) / 255.0f;
        float f4 = f(((i >> 16) & 255) / 255.0f);
        float f5 = f(((i >> 8) & 255) / 255.0f);
        float f6 = f((i & 255) / 255.0f);
        float f7 = f(((i2 >> 16) & 255) / 255.0f);
        float f8 = f(((i2 >> 8) & 255) / 255.0f);
        float f9 = f((i2 & 255) / 255.0f);
        float fA = androidx.appcompat.graphics.drawable.a.a(f3, f2, f, f2);
        float fA2 = androidx.appcompat.graphics.drawable.a.a(f7, f4, f, f4);
        float fA3 = androidx.appcompat.graphics.drawable.a.a(f8, f5, f, f5);
        float fA4 = androidx.appcompat.graphics.drawable.a.a(f9, f6, f, f6);
        float fG = g(fA2) * 255.0f;
        float fG2 = g(fA3) * 255.0f;
        return Math.round(g(fA4) * 255.0f) | (Math.round(fG) << 16) | (Math.round(fA * 255.0f) << 24) | (Math.round(fG2) << 8);
    }

    public static String i(int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i);
        stringBuffer.append("-");
        stringBuffer.append(i2);
        return stringBuffer.toString();
    }

    public Boolean a(String str, String str2, String str3) {
        Variation variation;
        VariationSet variationSetActivate = UTABTest.activate(str, str2);
        Boolean boolValueOf = (variationSetActivate == null || (variation = variationSetActivate.getVariation(str3)) == null) ? null : Boolean.valueOf(variation.getValueAsBoolean(false));
        ALog.e("awcn.NormalABTest", "network AB, " + str3 + ": " + boolValueOf, (String) null, new Object[0]);
        return boolValueOf;
    }

    public void b(String str, String str2) {
        UTABTest.addDataListener(str, str2, new c());
    }

    public long c(String str, String str2) {
        VariationSet variationSetActivate = UTABTest.activate(str, str2);
        if (variationSetActivate == null) {
            return 0L;
        }
        long experimentId = variationSetActivate.getExperimentId();
        ALog.f("awcn.NormalABTest", e.b(experimentId, "network AB, experimentId :"), (String) null, new Object[0]);
        return experimentId;
    }

    public String d(String str, String str2, String str3) {
        Variation variation;
        VariationSet variationSetActivate = UTABTest.activate(str, str2);
        String valueAsString = (variationSetActivate == null || (variation = variationSetActivate.getVariation(str3)) == null) ? null : variation.getValueAsString("");
        ALog.f("awcn.NormalABTest", m.c("network AB, ", str3, ": ", valueAsString), (String) null, new Object[0]);
        return valueAsString;
    }

    public long e(String str, String str2) {
        VariationSet variationSetActivate = UTABTest.activate(str, str2);
        if (variationSetActivate == null) {
            return 0L;
        }
        long experimentBucketId = variationSetActivate.getExperimentBucketId();
        ALog.f("awcn.NormalABTest", e.b(experimentBucketId, "network AB, bucketId :"), (String) null, new Object[0]);
        return experimentBucketId;
    }
}
