package com.taobao.android.abilitykit;

import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface AKIContainer {
    Object getCurrentModel();

    boolean refresh(AKAbilityRuntimeContext aKAbilityRuntimeContext, JSONObject jSONObject);
}
