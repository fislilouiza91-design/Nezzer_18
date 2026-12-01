package h20;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.countryregion.sdk.CountryRegionSwitch;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.service.config.IAppConfig;
import java.util.HashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Boolean a;

    @NotNull
    public abstract String a();

    @NotNull
    public abstract String b();

    @NotNull
    public abstract String c();

    public final boolean d() {
        boolean zIsDebug;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1351625923")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1351625923", new Object[]{this})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1416094174")) {
            zIsDebug = ((Boolean) iSurgeon2.surgeon$dispatch("1416094174", new Object[]{this})).booleanValue();
        } else {
            y51.c cVarB = y51.c.b();
            i.e(cVarB, "ConfigHelper.getInstance()");
            IAppConfig iAppConfigA = cVarB.a();
            zIsDebug = iAppConfigA != null ? iAppConfigA.isDebug() : false;
        }
        if (zIsDebug && ib0.a.c().a(c(), false)) {
            return true;
        }
        if (!CountryRegionSwitch.e.b()) {
            return false;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-785852080")) {
            return ((Boolean) iSurgeon3.surgeon$dispatch("-785852080", new Object[]{this})).booleanValue();
        }
        Boolean bool = this.a;
        if (bool != null) {
            return bool.booleanValue();
        }
        this.a = Boolean.FALSE;
        try {
            String strA = AEGlobalExperimentSDK.a.A("gop_scene");
            if (strA != null) {
                this.a = Boolean.valueOf("true".equals(String.valueOf(JSON.parseObject(strA).get(b()))));
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        Boolean bool2 = this.a;
        boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-2090719024")) {
            iSurgeon4.surgeon$dispatch("-2090719024", new Object[]{this, Boolean.valueOf(zBooleanValue)});
        } else {
            HashMap map = new HashMap();
            map.put(b(), String.valueOf(zBooleanValue));
            ke.i.u(a(), map);
        }
        Boolean bool3 = this.a;
        i.c(bool3);
        return bool3.booleanValue();
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1617804692")) {
            iSurgeon.surgeon$dispatch("1617804692", new Object[]{this});
        } else {
            this.a = null;
        }
    }
}
