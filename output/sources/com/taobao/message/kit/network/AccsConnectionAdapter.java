package com.taobao.message.kit.network;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.exception.NotSupportedException;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.tao.remotebusiness.IRemoteListener;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.mtop.domain.MtopRequest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class AccsConnectionAdapter implements IBaseConnectionAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final Map<String, IConnectionReceiver> receiverMap = new HashMap();

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    @Nullable
    public Cancelable asyncRequest(@NonNull Request request, @Nullable IResponseListener<Object> iResponseListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-963589913")) {
            return (Cancelable) iSurgeon.surgeon$dispatch("-963589913", new Object[]{this, request, iResponseListener});
        }
        return null;
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    public synchronized void onReceive(String str, Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "108912748")) {
            iSurgeon.surgeon$dispatch("108912748", new Object[]{this, str, map});
            return;
        }
        IConnectionReceiver iConnectionReceiver = this.receiverMap.get(str);
        MessageLog.d("AccsConnectionAdapter", "onReceive: receiverMap: " + this.receiverMap.hashCode());
        if (iConnectionReceiver != null) {
            iConnectionReceiver.onReceive(str, map);
        }
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    @Deprecated
    public void onResponse(int i12, Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-778925287")) {
            iSurgeon.surgeon$dispatch("-778925287", new Object[]{this, Integer.valueOf(i12), map});
        }
    }

    public synchronized void registerReceiver(String str, IConnectionReceiver iConnectionReceiver) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1169083901")) {
            iSurgeon.surgeon$dispatch("1169083901", new Object[]{this, str, iConnectionReceiver});
            return;
        }
        if (iConnectionReceiver != null) {
            MessageLog.d("AccsConnectionAdapter", "registerReceiver: receiverMap: " + this.receiverMap.hashCode());
            this.receiverMap.put(str, iConnectionReceiver);
        }
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    public <T> Result<T> syncRequest(MtopRequest mtopRequest, Class<?> cls, JsonObjectConvert<T> jsonObjectConvert, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1467839695")) {
            return (Result) iSurgeon.surgeon$dispatch("1467839695", new Object[]{this, mtopRequest, cls, jsonObjectConvert, Boolean.valueOf(z12)});
        }
        return null;
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    @Nullable
    public <T> Cancelable asyncRequest(@NonNull Request request, @NonNull JsonObjectConvert<T> jsonObjectConvert, @Nullable IResponseListener<T> iResponseListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371150625")) {
            return (Cancelable) iSurgeon.surgeon$dispatch("-371150625", new Object[]{this, request, jsonObjectConvert, iResponseListener});
        }
        return null;
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    public <T> void onResponse(@NonNull Result<T> result, @Nullable IResponseListener<T> iResponseListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480436785")) {
            iSurgeon.surgeon$dispatch("480436785", new Object[]{this, result, iResponseListener});
        }
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    @Deprecated
    public Map<String, Object> syncRequest(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1704852571")) {
            return (Map) iSurgeon.surgeon$dispatch("1704852571", new Object[]{this, map});
        }
        return null;
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    @Nullable
    public <T> Cancelable asyncRequest(@NonNull Request request, @NonNull Class<T> cls, @Nullable IResponseListener<T> iResponseListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-702232686")) {
            return (Cancelable) iSurgeon.surgeon$dispatch("-702232686", new Object[]{this, request, cls, iResponseListener});
        }
        return null;
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    @NonNull
    public Result<Object> syncRequest(@NonNull Request request) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "932203670") ? (Result) iSurgeon.surgeon$dispatch("932203670", new Object[]{this, request}) : Result.error(new NotSupportedException("not support syncRequest"));
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    @Nullable
    public <T> Cancelable asyncRequest(@NonNull Request request, @NonNull Type type, @Nullable IResponseListener<T> iResponseListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "535690198")) {
            return (Cancelable) iSurgeon.surgeon$dispatch("535690198", new Object[]{this, request, type, iResponseListener});
        }
        return null;
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    @NonNull
    public <T> Result<T> syncRequest(@NonNull Request request, @NonNull Type type) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1234157447") ? (Result) iSurgeon.surgeon$dispatch("1234157447", new Object[]{this, request, type}) : Result.error(new NotSupportedException("not support syncRequest"));
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    @Deprecated
    public void asyncRequest(Map<String, Object> map, IResultListener iResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1630447051")) {
            iSurgeon.surgeon$dispatch("1630447051", new Object[]{this, map, iResultListener});
        }
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    @NonNull
    public <T> Result<T> syncRequest(@NonNull Request request, @NonNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1522314655") ? (Result) iSurgeon.surgeon$dispatch("-1522314655", new Object[]{this, request, cls}) : Result.error(new NotSupportedException("not support syncRequest"));
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    public void asyncRequest(MtopRequest mtopRequest, Class<?> cls, IRemoteListener iRemoteListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-77508863")) {
            iSurgeon.surgeon$dispatch("-77508863", new Object[]{this, mtopRequest, cls, iRemoteListener});
        }
    }

    @Override // com.taobao.message.kit.network.IBaseConnectionAdapter
    @NonNull
    public <T> Result<T> syncRequest(@NonNull Request request, @NonNull JsonObjectConvert<T> jsonObjectConvert) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1657380770") ? (Result) iSurgeon.surgeon$dispatch("-1657380770", new Object[]{this, request, jsonObjectConvert}) : Result.error(new NotSupportedException("not support syncRequest"));
    }
}
