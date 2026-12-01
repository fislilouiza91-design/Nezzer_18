package w2;

import androidx.credentials.e;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.android.abtest.UTABTest;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import com.facebook.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements b {
    @Override // w2.b
    public final Boolean a(String str, String str2, String str3) {
        Variation variation;
        VariationSet variationSetB = vf0.c.d().b(str, str2);
        Boolean boolValueOf = (variationSetB == null || (variation = variationSetB.getVariation(str3)) == null) ? null : Boolean.valueOf(variation.getValueAsBoolean(false));
        ALog.e("awcn.AEABTest", "network AB, " + str3 + ": " + boolValueOf, null, new Object[0]);
        return boolValueOf;
    }

    @Override // w2.b
    public final void b(String str, String str2) {
        UTABTest.addDataListener(str, str2, new bt1.a());
    }

    @Override // w2.b
    public final long c(String str, String str2) {
        VariationSet variationSetB = vf0.c.d().b(str, str2);
        if (variationSetB == null) {
            return 0L;
        }
        long experimentId = variationSetB.getExperimentId();
        ALog.f("awcn.AEABTest", e.b(experimentId, "network AB, experimentId :"), null, new Object[0]);
        return experimentId;
    }

    @Override // w2.b
    public final String d(String str, String str2, String str3) {
        Variation variation;
        VariationSet variationSetB = vf0.c.d().b(str, str2);
        String valueAsString = (variationSetB == null || (variation = variationSetB.getVariation(str3)) == null) ? null : variation.getValueAsString(CodeInputView.EMPTY_TEXT);
        ALog.f("awcn.AEABTest", m.c("network AB, ", str3, ": ", valueAsString), null, new Object[0]);
        return valueAsString;
    }

    @Override // w2.b
    public final long e(String str, String str2) {
        VariationSet variationSetB = vf0.c.d().b(str, str2);
        if (variationSetB == null) {
            return 0L;
        }
        long experimentBucketId = variationSetB.getExperimentBucketId();
        ALog.f("awcn.AEABTest", e.b(experimentBucketId, "network AB, bucketId :"), null, new Object[0]);
        return experimentBucketId;
    }
}
