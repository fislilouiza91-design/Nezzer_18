package h20;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.countryregion.sdk.CountryRegionSwitch;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.service.config.IAppConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f54318a;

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
        if (!CountryRegionSwitch.f20277e.b()) {
            return false;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-785852080")) {
            return ((Boolean) iSurgeon3.surgeon$dispatch("-785852080", new Object[]{this})).booleanValue();
        }
        Boolean bool = this.f54318a;
        if (bool != null) {
            return bool.booleanValue();
        }
        this.f54318a = Boolean.FALSE;
        try {
            String strA = AEGlobalExperimentSDK.f20324a.A("gop_scene");
            if (strA != null) {
                this.f54318a = Boolean.valueOf(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(String.valueOf(JSON.parseObject(strA).get(b()))));
            }
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
        Boolean bool2 = this.f54318a;
        boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-2090719024")) {
            iSurgeon4.surgeon$dispatch("-2090719024", new Object[]{this, Boolean.valueOf(zBooleanValue)});
        } else {
            HashMap map = new HashMap();
            map.put(b(), String.valueOf(zBooleanValue));
            ke.i.u(a(), map);
        }
        Boolean bool3 = this.f54318a;
        i.c(bool3);
        return bool3.booleanValue();
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1617804692")) {
            iSurgeon.surgeon$dispatch("1617804692", new Object[]{this});
        } else {
            this.f54318a = null;
        }
    }
}
