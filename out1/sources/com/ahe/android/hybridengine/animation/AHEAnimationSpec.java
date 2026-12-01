package com.ahe.android.hybridengine.animation;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEAnimationSpec implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private AnimOption animOption;
    private JSONArray animations;
    private JSONObject config;

    @NonNull
    private String name;
    private String scrollId;

    @NonNull
    private String widgetNodeID;

    public AHEAnimationSpec(@NonNull String str, @NonNull String str2, JSONObject jSONObject, AnimOption animOption) {
        this.name = str;
        this.config = jSONObject;
        this.animOption = animOption;
        this.widgetNodeID = str2;
    }

    public AnimOption getAnimOption() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "991052343") ? (AnimOption) iSurgeon.surgeon$dispatch("991052343", new Object[]{this}) : this.animOption;
    }

    public JSONArray getAnimations() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "688670398") ? (JSONArray) iSurgeon.surgeon$dispatch("688670398", new Object[]{this}) : this.animations;
    }

    public JSONObject getConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "63059181") ? (JSONObject) iSurgeon.surgeon$dispatch("63059181", new Object[]{this}) : this.config;
    }

    @NonNull
    public String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-124025668") ? (String) iSurgeon.surgeon$dispatch("-124025668", new Object[]{this}) : this.name;
    }

    public String getScrollId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1168545657") ? (String) iSurgeon.surgeon$dispatch("1168545657", new Object[]{this}) : this.scrollId;
    }

    @NonNull
    public String getWidgetNodeID() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2135502642") ? (String) iSurgeon.surgeon$dispatch("2135502642", new Object[]{this}) : this.widgetNodeID;
    }

    public AHEAnimationSpec(@NonNull String str, @NonNull String str2, String str3, @NonNull JSONArray jSONArray, AnimOption animOption) {
        this.name = str;
        this.scrollId = str3;
        this.animations = jSONArray;
        this.widgetNodeID = str2;
        this.animOption = animOption;
    }
}
