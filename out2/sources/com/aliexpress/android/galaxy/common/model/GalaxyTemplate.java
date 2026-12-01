package com.aliexpress.android.galaxy.common.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import aq0.a0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.DynamicTemplate;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class GalaxyTemplate extends DynamicTemplate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String compName;

    @Nullable
    public String engineType;

    @Nullable
    public JSONObject extension;

    @Nullable
    public String url;

    @Nullable
    public String version;

    public GalaxyTemplate() {
    }

    public static GalaxyTemplate convertDynamicTemplate(DynamicTemplate dynamicTemplate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2141314113")) {
            return (GalaxyTemplate) iSurgeon.surgeon$dispatch("2141314113", new Object[]{dynamicTemplate});
        }
        GalaxyTemplate galaxyTemplate = new GalaxyTemplate();
        galaxyTemplate.engineType = dynamicTemplate.containerType;
        try {
            galaxyTemplate.compName = dynamicTemplate.type.get(0).toString();
        } catch (Exception unused) {
            galaxyTemplate.compName = dynamicTemplate.name;
        }
        galaxyTemplate.url = dynamicTemplate.url;
        galaxyTemplate.version = dynamicTemplate.version;
        ((DynamicTemplate) galaxyTemplate).containerType = dynamicTemplate.containerType;
        ((DynamicTemplate) galaxyTemplate).type = dynamicTemplate.type;
        ((DynamicTemplate) galaxyTemplate).name = dynamicTemplate.name;
        return galaxyTemplate;
    }

    @NonNull
    public static String removeCompPrefix(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747202521")) {
            return (String) iSurgeon.surgeon$dispatch("1747202521", new Object[]{str});
        }
        try {
            return TextUtils.isEmpty(str) ? InitSecurityBridge.BLANK_STRING : str.replace("ahe$", InitSecurityBridge.BLANK_STRING).replace("native$", InitSecurityBridge.BLANK_STRING);
        } catch (Exception unused) {
            return str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-665055510")) {
            return (String) iSurgeon.surgeon$dispatch("-665055510", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("GalaxyTemplate{engineType='");
        sb.append(this.engineType);
        sb.append("', compName='");
        sb.append(this.compName);
        sb.append("', url='");
        sb.append(this.url);
        sb.append("', version='");
        return a0.b(sb, this.version, "'}");
    }

    public GalaxyTemplate(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.engineType = jSONObject.getString("engineType");
            this.compName = jSONObject.getString("compName");
            this.url = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
            this.version = jSONObject.getString("version");
            try {
                this.extension = jSONObject.containsKey("extension") ? jSONObject.getJSONObject("extension") : null;
            } catch (Throwable unused) {
            }
            JSONArray jSONArray = new JSONArray();
            ((DynamicTemplate) this).type = jSONArray;
            jSONArray.add(this.compName);
            ((DynamicTemplate) this).name = removeCompPrefix(this.compName);
            ((DynamicTemplate) this).containerType = this.engineType;
            ((DynamicTemplate) this).url = this.url;
            ((DynamicTemplate) this).version = this.version;
        }
    }
}
