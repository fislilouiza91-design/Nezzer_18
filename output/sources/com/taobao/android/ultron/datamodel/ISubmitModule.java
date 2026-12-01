package com.taobao.android.ultron.datamodel;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface ISubmitModule {
    JSONObject asyncRequestData(DMContext dMContext, IDMComponent iDMComponent);

    JSONObject submitRequestData(DMContext dMContext);
}
