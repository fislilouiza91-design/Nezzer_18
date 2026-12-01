package com.taobao.android.abilitykit.ability.pop.model;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.utils.JsonUtil;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/taobao/android/abilitykit/ability/pop/model/AKNativeParams;", "Lcom/taobao/android/abilitykit/ability/pop/model/AKPopParams;", "params", "Lcom/alibaba/fastjson/JSONObject;", "(Lcom/alibaba/fastjson/JSONObject;)V", "fragmentClass", "", "getFragmentClass", "()Ljava/lang/String;", "setFragmentClass", "(Ljava/lang/String;)V", "ability_kit_release"}, k = 1, mv = {1, 1, 9})
public final class AKNativeParams extends AKPopParams {

    @Nullable
    private String fragmentClass;

    public AKNativeParams(@Nullable JSONObject jSONObject) {
        super(jSONObject);
        JSONObject jSONObject2 = this.extConfig;
        if (jSONObject2 != null) {
            this.fragmentClass = JsonUtil.getString(jSONObject2, "fragmentClass", null);
        }
        if (this.content == null) {
            this.content = new JSONObject(0);
        }
    }

    @Nullable
    public final String getFragmentClass() {
        return this.fragmentClass;
    }

    public final void setFragmentClass(@Nullable String str) {
        this.fragmentClass = str;
    }
}
