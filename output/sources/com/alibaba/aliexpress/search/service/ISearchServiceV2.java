package com.alibaba.aliexpress.search.service;

import android.app.Application;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import uq.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class ISearchServiceV2 extends c {
    public abstract a getAdcSearchBox();

    public abstract JSONObject getBottomComplianceParams();

    @Override // com.alibaba.droid.ripper.c
    public void init(Application application) {
    }

    public abstract void initWeexComponent();

    public abstract boolean isNewSearchBox();

    public abstract void updateBottomComplianceParams(JSONObject jSONObject);
}
