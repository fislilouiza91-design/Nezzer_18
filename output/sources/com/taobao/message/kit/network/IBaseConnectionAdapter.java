package com.taobao.message.kit.network;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.message.kit.result.Result;
import com.taobao.tao.remotebusiness.IRemoteListener;
import java.lang.reflect.Type;
import java.util.Map;
import mtopsdk.mtop.domain.MtopRequest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface IBaseConnectionAdapter {
    @Nullable
    Cancelable asyncRequest(@NonNull Request request, @Nullable IResponseListener<Object> iResponseListener);

    @Nullable
    <T> Cancelable asyncRequest(@NonNull Request request, @NonNull JsonObjectConvert<T> jsonObjectConvert, @Nullable IResponseListener<T> iResponseListener);

    @Nullable
    <T> Cancelable asyncRequest(@NonNull Request request, @NonNull Class<T> cls, @Nullable IResponseListener<T> iResponseListener);

    @Nullable
    <T> Cancelable asyncRequest(@NonNull Request request, @NonNull Type type, @Nullable IResponseListener<T> iResponseListener);

    @Deprecated
    void asyncRequest(Map<String, Object> map, IResultListener iResultListener);

    @Deprecated
    void asyncRequest(MtopRequest mtopRequest, Class<?> cls, IRemoteListener iRemoteListener);

    void onReceive(String str, Map<String, Object> map);

    @Deprecated
    void onResponse(int i12, Map<String, Object> map);

    <T> void onResponse(@NonNull Result<T> result, @Nullable IResponseListener<T> iResponseListener);

    @NonNull
    Result<Object> syncRequest(@NonNull Request request);

    @NonNull
    <T> Result<T> syncRequest(@NonNull Request request, @NonNull JsonObjectConvert<T> jsonObjectConvert);

    @NonNull
    <T> Result<T> syncRequest(@NonNull Request request, @NonNull Class<T> cls);

    @NonNull
    <T> Result<T> syncRequest(@NonNull Request request, @NonNull Type type);

    @Deprecated
    <T> Result<T> syncRequest(MtopRequest mtopRequest, Class<?> cls, JsonObjectConvert<T> jsonObjectConvert, boolean z12);

    @Deprecated
    Map<String, Object> syncRequest(Map<String, Object> map);
}
