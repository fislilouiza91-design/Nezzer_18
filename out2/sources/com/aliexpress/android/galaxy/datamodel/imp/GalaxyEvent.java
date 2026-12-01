package com.aliexpress.android.galaxy.datamodel.imp;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyEvent;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class GalaxyEvent implements IGalaxyEvent, Cloneable, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private JSONObject mFields;
    private JSONObject mStashFields;
    private String mType;

    public GalaxyEvent(String str, JSONObject jSONObject) {
        this.mType = str;
        this.mFields = jSONObject;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyEvent
    public final /* synthetic */ List getComponents() {
        return p20.b.a(this);
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyEvent
    public JSONObject getFields() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1128310688") ? (JSONObject) iSurgeon.surgeon$dispatch("1128310688", new Object[]{this}) : this.mFields;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyEvent
    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "263202081") ? (String) iSurgeon.surgeon$dispatch("263202081", new Object[]{this}) : this.mType;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyEvent
    public void record() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310921386")) {
            iSurgeon.surgeon$dispatch("1310921386", new Object[]{this});
            return;
        }
        JSONObject jSONObject = this.mFields;
        if (jSONObject != null) {
            this.mStashFields = JSON.parseObject(jSONObject.toJSONString());
        }
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyEvent
    public void rollBack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-295765609")) {
            iSurgeon.surgeon$dispatch("-295765609", new Object[]{this});
            return;
        }
        JSONObject jSONObject = this.mStashFields;
        if (jSONObject != null) {
            this.mFields = jSONObject;
            this.mStashFields = null;
        }
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyEvent
    public void writeFields(String str, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "325917501")) {
            iSurgeon.surgeon$dispatch("325917501", new Object[]{this, str, obj});
        } else {
            if (this.mFields == null || TextUtils.isEmpty(str) || obj == null) {
                return;
            }
            this.mFields.put(str, obj);
        }
    }
}
