package lt;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final String a(@NotNull DynamicTemplate dynamicTemplate) {
        Object objJ;
        String string;
        Object objJ2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2060173596")) {
            return (String) iSurgeon.surgeon$dispatch("2060173596", new Object[]{dynamicTemplate});
        }
        if (dynamicTemplate instanceof GalaxyTemplate) {
            return ht.d.a((GalaxyTemplate) dynamicTemplate);
        }
        if (gt.c.a.a()) {
            JSONArray jSONArray = dynamicTemplate.type;
            String string2 = null;
            if (jSONArray != null && (objJ2 = y.J(0, jSONArray)) != null) {
                string2 = objJ2.toString();
            }
            if (string2 == null) {
                string2 = dynamicTemplate.name;
            }
            if (string2 != null) {
                return string2;
            }
        } else {
            String str = dynamicTemplate.name;
            if (str != null) {
                return str;
            }
            JSONArray jSONArray2 = dynamicTemplate.type;
            if (jSONArray2 != null && (objJ = y.J(0, jSONArray2)) != null && (string = objJ.toString()) != null) {
                return string;
            }
        }
        return InitSecurityBridge.BLANK_STRING;
    }

    @NotNull
    public static final String b(@NotNull IDMComponent iDMComponent) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707477832")) {
            return (String) iSurgeon.surgeon$dispatch("-707477832", new Object[]{iDMComponent});
        }
        i.f(iDMComponent, "<this>");
        if (iDMComponent instanceof GalaxyComponent) {
            return ht.d.c((GalaxyComponent) iDMComponent);
        }
        if (iDMComponent instanceof IGalaxyComponent) {
            return ht.d.b((IGalaxyComponent) iDMComponent);
        }
        if (gt.c.a.a()) {
            String tag = i.a(iDMComponent.getType(), "biz") ? iDMComponent.getTag() : iDMComponent.getType();
            if (tag != null) {
                return tag;
            }
            JSONObject containerInfo = iDMComponent.getContainerInfo();
            return (containerInfo == null || (string = containerInfo.getString("name")) == null) ? InitSecurityBridge.BLANK_STRING : string;
        }
        JSONObject containerInfo2 = iDMComponent.getContainerInfo();
        String string2 = containerInfo2 == null ? null : containerInfo2.getString("name");
        if (string2 == null) {
            string2 = i.a(iDMComponent.getType(), "biz") ? iDMComponent.getTag() : iDMComponent.getType();
        }
        return string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
    }
}
