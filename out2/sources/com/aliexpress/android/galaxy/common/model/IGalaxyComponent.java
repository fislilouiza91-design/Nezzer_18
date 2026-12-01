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

    @Deprecated
    String getCardGroup();

    @NonNull
    List<IDMComponent> getChildren();

    String getCompName();

    @Deprecated
    JSONObject getContainerInfo();

    @Deprecated
    String getContainerType();

    JSONObject getData();

    JSONObject getEngineInfo();

    String getEngineType();

    Map<String, List<IDMEvent>> getEventMap();

    Map<String, List<IGalaxyEvent>> getEventMapGalaxy();

    JSONObject getEvents();

    @NonNull
    a<String, Object> getExtMap();

    JSONObject getExtension();

    JSONObject getFields();

    @Deprecated
    JSONObject getHidden();

    @NonNull
    String getId();

    @NonNull
    String getKey();

    @Deprecated
    JSONObject getLayout();

    @Deprecated
    JSONObject getLayoutStyle();

    @Deprecated
    String getLayoutType();

    @Deprecated
    LinkageType getLinkageType();

    @Deprecated
    MessageChannel getMessageChannel();

    int getModifiedCount();

    IGalaxyComponent getParent();

    /* JADX INFO: renamed from: getParent, reason: collision with other method in class */
    /* bridge */ /* synthetic */ IDMComponent mo604getParent();

    @NonNull
    String getPosition();

    JSONObject getStashData();

    int getStatus();

    @NonNull
    String getTag();

    @Deprecated
    String getType();

    void onReload(JSONObject jSONObject);

    void record();

    void rollBack();

    @Deprecated
    void setCustomValidate(IDMComponent.CustomValidate customValidate);

    @Deprecated
    void setMessageChannel(MessageChannel messageChannel);

    void updateModifiedCount();

    @NonNull
    /* bridge */ /* synthetic */ ValidateResult validate();

    @NonNull
    /* JADX INFO: renamed from: validate, reason: collision with other method in class */
    o20.a mo605validate();

    @Deprecated
    void writeBackData(JSONObject jSONObject, boolean z);

    @Deprecated
    void writeBackFields(JSONObject jSONObject, boolean z);

    void writeFields(String str, Object obj);
}
