package com.taobao.message.opensdk.aus.downloadtoken;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.graphics.drawable.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.util.Env;
import com.taobao.tao.remotebusiness.IRemoteListener;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.ReflectUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class GetDownloadToken {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void getDownloadToken(@NonNull String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @NonNull final GetResultListener<String, Object> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "553461776")) {
            iSurgeon.surgeon$dispatch("553461776", new Object[]{this, str, num, num2, num3, getResultListener});
            return;
        }
        String str2 = (String) a.b("get_download_token_api_key");
        if (TextUtils.isEmpty(str2)) {
            if (Env.isDebug()) {
                throw new IllegalStateException("Remote api not registered");
            }
            getResultListener.onError((String) null, "Remote api not registered", (Object) null);
            return;
        }
        GetDownloadTokenRequest getDownloadTokenRequest = new GetDownloadTokenRequest();
        getDownloadTokenRequest.setAPI_NAME(str2);
        getDownloadTokenRequest.setObjectKey(str);
        if (num != null) {
            getDownloadTokenRequest.setWidth(num);
        }
        if (num2 != null) {
            getDownloadTokenRequest.setHeigth(num2);
        }
        if (num3 != null) {
            getDownloadTokenRequest.setRotation(num3.intValue());
        }
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(ReflectUtil.a(getDownloadTokenRequest), GetDownloadTokenResponse.class, new IRemoteListener() { // from class: com.taobao.message.opensdk.aus.downloadtoken.GetDownloadToken.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onError(int i, MtopResponse mtopResponse, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1318872229")) {
                    iSurgeon2.surgeon$dispatch("-1318872229", new Object[]{this, Integer.valueOf(i), mtopResponse, obj});
                } else {
                    getResultListener.onError(mtopResponse.getRetCode(), mtopResponse.getRetMsg(), (Object) null);
                }
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-464738756")) {
                    iSurgeon2.surgeon$dispatch("-464738756", new Object[]{this, Integer.valueOf(i), mtopResponse, baseOutDo, obj});
                    return;
                }
                if (baseOutDo != null && (baseOutDo instanceof GetDownloadTokenResponse)) {
                    GetDownloadTokenResponse getDownloadTokenResponse = (GetDownloadTokenResponse) baseOutDo;
                    if (getDownloadTokenResponse.getData() != null) {
                        getResultListener.onSuccess(getDownloadTokenResponse.getData().downloadUrl, (Object) null);
                        return;
                    }
                }
                getResultListener.onError((String) null, (String) null, (Object) null);
            }
        });
    }
}
