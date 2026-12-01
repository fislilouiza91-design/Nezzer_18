package nt;

import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a implements x4.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AHERootView a;

    @Nullable
    public final JSONObject b;

    public a(@NotNull AHERootView aHERootView, @Nullable JSONObject jSONObject) {
        i.f(aHERootView, "aheRootView");
        this.a = aHERootView;
        this.b = jSONObject;
    }

    @NotNull
    public final String a() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "29668913")) {
            return (String) iSurgeon.surgeon$dispatch("29668913", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder();
        AHETemplateItem aHETemplateItem = this.a.getAHETemplateItem();
        sb.append((Object) ((aHETemplateItem == null || (str = aHETemplateItem.name) == null) ? null : str.toString()));
        sb.append('_');
        JSONObject jSONObject = this.b;
        sb.append((Object) (jSONObject != null ? jSONObject.getString("id") : null));
        return sb.toString();
    }

    public void d(@Nullable JSONObject jSONObject, boolean z) {
        String string;
        String str;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1652867431")) {
            iSurgeon.surgeon$dispatch("-1652867431", new Object[]{this, jSONObject, Boolean.valueOf(z)});
            return;
        }
        if (jSONObject != null) {
            JSONObject jSONObject2 = this.b;
            String str2 = InitSecurityBridge.BLANK_STRING;
            if (jSONObject2 == null || (string = jSONObject2.getString("id")) == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            jSONObject.put("id", string);
            if (jSONObject2 != null && (string2 = jSONObject2.getString("floor_version")) != null) {
                str2 = string2;
            }
            jSONObject.put("floor_version", str2);
            AHETemplateItem aHETemplateItem = this.a.getAHETemplateItem();
            String string3 = null;
            if (aHETemplateItem != null && (str = aHETemplateItem.name) != null) {
                string3 = str.toString();
            }
            jSONObject.put("floorName", string3);
            jSONObject.put("isAHESP", Boolean.TRUE);
        }
        if (jSONObject == null || !z) {
            return;
        }
        e(jSONObject);
    }

    public abstract void e(@NotNull JSONObject jSONObject);
}
