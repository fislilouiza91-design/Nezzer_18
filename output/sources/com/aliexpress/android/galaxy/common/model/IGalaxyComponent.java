package com.aliexpress.android.galaxy.common.model;

import androidx.annotation.NonNull;
import androidx.collection.a;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.ValidateResult;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.model.LinkageType;
import com.taobao.android.ultron.message.MessageChannel;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface IGalaxyComponent extends IDMComponent, Serializable {
    @NonNull
    AsyncType getAsyncType();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    String getCardGroup();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @NonNull
    List<IDMComponent> getChildren();

    String getCompName();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    JSONObject getContainerInfo();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    String getContainerType();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    JSONObject getData();

    JSONObject getEngineInfo();

    String getEngineType();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    Map<String, List<IDMEvent>> getEventMap();

    Map<String, List<IGalaxyEvent>> getEventMapGalaxy();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    JSONObject getEvents();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @NonNull
    a<String, Object> getExtMap();

    JSONObject getExtension();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    JSONObject getFields();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    JSONObject getHidden();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @NonNull
    String getId();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @NonNull
    String getKey();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    JSONObject getLayout();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    JSONObject getLayoutStyle();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    String getLayoutType();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    LinkageType getLinkageType();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    MessageChannel getMessageChannel();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    int getModifiedCount();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    IGalaxyComponent getParent();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    /* bridge */ /* synthetic */ IDMComponent getParent();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @NonNull
    String getPosition();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    JSONObject getStashData();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    int getStatus();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @NonNull
    String getTag();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    String getType();

    void onReload(JSONObject jSONObject);

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    void record();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    void rollBack();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    void setCustomValidate(IDMComponent.CustomValidate customValidate);

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    void setMessageChannel(MessageChannel messageChannel);

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    void updateModifiedCount();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @NonNull
    /* bridge */ /* synthetic */ ValidateResult validate();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @NonNull
    o20.a validate();

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    void writeBackData(JSONObject jSONObject, boolean z12);

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    @Deprecated
    void writeBackFields(JSONObject jSONObject, boolean z12);

    @Override // com.taobao.android.ultron.common.model.IDMComponent
    void writeFields(String str, Object obj);
}
