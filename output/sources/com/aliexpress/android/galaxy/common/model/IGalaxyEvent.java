package com.aliexpress.android.galaxy.common.model;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface IGalaxyEvent extends IDMEvent {
    @Override // com.taobao.android.ultron.common.model.IDMEvent
    @Deprecated
    List<IDMComponent> getComponents();

    @Override // com.taobao.android.ultron.common.model.IDMEvent
    JSONObject getFields();

    @Override // com.taobao.android.ultron.common.model.IDMEvent
    String getType();

    @Override // com.taobao.android.ultron.common.model.IDMEvent
    void record();

    @Override // com.taobao.android.ultron.common.model.IDMEvent
    void rollBack();

    @Override // com.taobao.android.ultron.common.model.IDMEvent
    void writeFields(String str, Object obj);
}
