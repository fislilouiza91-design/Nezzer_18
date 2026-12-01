package ht;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final String a(@NotNull GalaxyTemplate galaxyTemplate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1689566573")) {
            return (String) iSurgeon.surgeon$dispatch("1689566573", new Object[]{galaxyTemplate});
        }
        i.f(galaxyTemplate, "<this>");
        boolean zA = gt.c.a.a();
        String str = InitSecurityBridge.BLANK_STRING;
        if (zA) {
            String str2 = galaxyTemplate.compName;
            if (str2 != null) {
                return str2;
            }
            String str3 = ((DynamicTemplate) galaxyTemplate).name;
            return str3 == null ? InitSecurityBridge.BLANK_STRING : str3;
        }
        if (TextUtils.isEmpty(galaxyTemplate.compName)) {
            String str4 = galaxyTemplate.compName;
            return str4 == null ? InitSecurityBridge.BLANK_STRING : str4;
        }
        String str5 = galaxyTemplate.compName;
        if (str5 != null) {
            str = str5;
        }
        String strRemoveCompPrefix = GalaxyTemplate.removeCompPrefix(str);
        i.e(strRemoveCompPrefix, "{\n            GalaxyTemp…compName ?: \"\")\n        }");
        return strRemoveCompPrefix;
    }

    @NotNull
    public static final String b(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1828753881")) {
            return (String) iSurgeon.surgeon$dispatch("-1828753881", new Object[]{iGalaxyComponent});
        }
        i.f(iGalaxyComponent, "<this>");
        if (!gt.c.a.a()) {
            String strF = gt.a.f(iGalaxyComponent);
            if (strF == null) {
                strF = i.a(iGalaxyComponent.getCompName(), "biz") ? iGalaxyComponent.getTag() : iGalaxyComponent.getCompName();
            }
            return strF == null ? InitSecurityBridge.BLANK_STRING : strF;
        }
        String tag = i.a(iGalaxyComponent.getCompName(), "biz") ? iGalaxyComponent.getTag() : iGalaxyComponent.getCompName();
        if (tag != null) {
            return tag;
        }
        String strF2 = gt.a.f(iGalaxyComponent);
        return strF2 == null ? InitSecurityBridge.BLANK_STRING : strF2;
    }

    @NotNull
    public static final String c(@NotNull GalaxyComponent galaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1129196493")) {
            return (String) iSurgeon.surgeon$dispatch("-1129196493", new Object[]{galaxyComponent});
        }
        i.f(galaxyComponent, "<this>");
        if (!gt.c.a.a()) {
            String strF = gt.a.f(galaxyComponent);
            if (strF == null) {
                strF = i.a(galaxyComponent.getCompName(), "biz") ? galaxyComponent.getTag() : galaxyComponent.getCompName();
            }
            return strF == null ? InitSecurityBridge.BLANK_STRING : strF;
        }
        String tag = i.a(galaxyComponent.getCompName(), "biz") ? galaxyComponent.getTag() : galaxyComponent.getCompName();
        if (tag != null) {
            return tag;
        }
        String strF2 = gt.a.f(galaxyComponent);
        return strF2 == null ? InitSecurityBridge.BLANK_STRING : strF2;
    }
}
