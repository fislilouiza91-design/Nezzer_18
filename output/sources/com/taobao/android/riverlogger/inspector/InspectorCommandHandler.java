package com.taobao.android.riverlogger.inspector;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface InspectorCommandHandler {
    void handle(@NonNull JSONObject jSONObject, @NonNull InspectorCommandContext inspectorCommandContext);
}
