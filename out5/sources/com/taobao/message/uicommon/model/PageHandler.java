package com.taobao.message.uicommon.model;

import an1.b;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface PageHandler {
    void close(String str);

    void open(PageInfo pageInfo, String str);

    void showDialog(@NonNull DialogInfo dialogInfo, @NonNull b bVar, @Nullable Map<String, Object> map, @NonNull oo1.b bVar2, @Nullable String str);
}
