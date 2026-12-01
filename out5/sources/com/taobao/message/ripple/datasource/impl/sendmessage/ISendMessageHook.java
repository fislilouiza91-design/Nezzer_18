package com.taobao.message.ripple.datasource.impl.sendmessage;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ISendMessageHook<PARAM, CONTEXT> {
    PARAM hookBeforeSaveToLocalDB(@NonNull PARAM param, @NonNull CONTEXT context, Map<String, Object> map);

    PARAM hookBeforeSendRemote(@NonNull PARAM param, @NonNull CONTEXT context, Map<String, Object> map);

    PARAM hookBeforeUpdateRemoteData(@NonNull PARAM param, @NonNull CONTEXT context, Map<String, Object> map);
}
