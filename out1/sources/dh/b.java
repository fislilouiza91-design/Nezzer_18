package dh;

import android.text.TextUtils;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.jvm.JvmStatic;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f12922a = new b();

    @JvmStatic
    public static final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-830609952")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-830609952", new Object[0])).booleanValue();
        }
        if (g.c()) {
            String strE = xf.b.e("renew", CodeInputView.EMPTY_TEXT);
            if (!TextUtils.isEmpty(strE)) {
                kotlin.jvm.internal.i.e(strE, "bucketId");
                if (w.u(strE, "renew", false) || w.u(strE, "doubleExposure", false)) {
                    return true;
                }
            }
        }
        return false;
    }

    @JvmStatic
    @NotNull
    public static final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113586281")) {
            return (String) iSurgeon.surgeon$dispatch("1113586281", new Object[0]);
        }
        String strE = xf.b.e("renew", CodeInputView.EMPTY_TEXT);
        kotlin.jvm.internal.i.e(strE, "getStringValue(RENEW, \"\")");
        return strE;
    }

    public final void c() {
        Object obj;
        Variation variation;
        String valueAsString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "236382490")) {
            iSurgeon.surgeon$dispatch("236382490", new Object[]{this});
            return;
        }
        try {
            VariationSet variationSetB = vf0.c.d().b("push@53", "1768391070346");
            if (variationSetB == null || (variation = variationSetB.getVariation("renew")) == null || (valueAsString = variation.getValueAsString("renew")) == null) {
                valueAsString = CodeInputView.EMPTY_TEXT;
            } else {
                if (TextUtils.isEmpty(valueAsString)) {
                    valueAsString = null;
                }
                if (valueAsString == null) {
                    valueAsString = CodeInputView.EMPTY_TEXT;
                }
            }
            xf.b.i("renew", valueAsString);
            sf.a.a("AppGlobalPushManager", kotlin.jvm.internal.i.l(valueAsString, "AppGlobalPushManager initialize renew:"));
            aj1.j.d("Page_Push", "AppGlobalPushManager_Gab", h0.b(new Pair("renew", valueAsString)));
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            xf.b.i("renew", CodeInputView.EMPTY_TEXT);
            sf.a.b("AppGlobalPushManager", "AppGlobalPushManager_Gab_Error");
            aj1.j.f("Page_Push", "AppGlobalPushManager_Gab_Error", h0.b(new Pair(AHESnapshotModel.KEY_ERROR_MSG, th3.getMessage())));
        }
    }
}
