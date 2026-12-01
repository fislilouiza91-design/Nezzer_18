package com.taobao.message.ripple.network.fetchstoresaleinfo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.ripple.constant.ChannelConstants;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import com.taobao.tao.remotebusiness.IRemoteListener;
import java.util.HashMap;
import java.util.List;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.ReflectUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchStoreSaleInfoUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "FetchStoreSaleInfoUtils";

    public static void fetchStoreInfo(List<Long> list, String str, final IResultListener iResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2030058605")) {
            iSurgeon.surgeon$dispatch("2030058605", new Object[]{list, str, iResultListener});
        } else {
            ConnectionAdapterManager.instance().getConnection(1).asyncRequest(ReflectUtil.a(new FetchStoreSaleInfoRequest(list, str)), FetchStoreSaleInfoResponse.class, new IRemoteListener() { // from class: com.taobao.message.ripple.network.fetchstoresaleinfo.FetchStoreSaleInfoUtils.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onError(int i, MtopResponse mtopResponse, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1080121299")) {
                        iSurgeon2.surgeon$dispatch("1080121299", new Object[]{this, Integer.valueOf(i), mtopResponse, obj});
                        return;
                    }
                    MessageLog.d(FetchStoreSaleInfoUtils.TAG, "Error | " + mtopResponse.toString());
                }

                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                    JSONObject dataJsonObject;
                    JSONArray jSONArray;
                    JSONObject jSONObject;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-472229692")) {
                        iSurgeon2.surgeon$dispatch("-472229692", new Object[]{this, Integer.valueOf(i), mtopResponse, baseOutDo, obj});
                        return;
                    }
                    MessageLog.d(FetchStoreSaleInfoUtils.TAG, mtopResponse.toString());
                    if (mtopResponse.getDataJsonObject() == null || (dataJsonObject = mtopResponse.getDataJsonObject()) == null) {
                        return;
                    }
                    try {
                        jSONArray = dataJsonObject.getJSONArray(MtopConnection.KEY_RESULT);
                    } catch (JSONException e) {
                        e.printStackTrace();
                        jSONArray = null;
                    }
                    if (jSONArray == null || jSONArray.length() == 0) {
                        return;
                    }
                    HashMap map = new HashMap();
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        try {
                            jSONObject = jSONArray.getJSONObject(i2);
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                            jSONObject = null;
                        }
                        if (jSONObject.has(ChannelConstants.SELLER_ID)) {
                            map.put(jSONObject.optString(ChannelConstants.SELLER_ID), jSONObject);
                        }
                    }
                    iResultListener.onResult(i, map);
                }
            });
        }
    }
}
