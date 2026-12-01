package com.alibaba.aliexpress.android.search.widget;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.search.service.callback.ISearchHintGetCallback;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements ISearchHintGetCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HomeSearchBar f7609a;

    public i(HomeSearchBar homeSearchBar) {
        this.f7609a = homeSearchBar;
    }

    public final void onHintGet(String str, Map<String, String> map, Map<String, String> map2, String str2, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1665802967")) {
            iSurgeon.surgeon$dispatch("-1665802967", new Object[]{this, str, map, map2, str2, jSONObject});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HomeSearchBar homeSearchBar = this.f7609a;
        homeSearchBar.f7586b.setSearchHintText(str);
        homeSearchBar.f7586b.setTag(2131366715, str);
        homeSearchBar.f7586b.setTag(2131366716, map2);
        homeSearchBar.f7586b.setTag(2131366714, str2);
        oa.d.b(jSONObject, str, map);
    }

    public final void onHintGetError() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1645672369")) {
            iSurgeon.surgeon$dispatch("-1645672369", new Object[]{this});
        }
    }
}
