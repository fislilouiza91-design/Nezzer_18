package com.aliexpress.module.addon.service.floor;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import ke.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface ICardFloorContainer {
    void bindCloseAction(Runnable runnable);

    @Nullable
    View getDXView(@Nullable JSONObject jSONObject);

    void setSpmPageTrack(@NonNull f fVar);
}
