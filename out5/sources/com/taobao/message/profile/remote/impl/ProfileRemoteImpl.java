package com.taobao.message.profile.remote.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.appcompat.graphics.drawable.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.kit.util.Env;
import com.taobao.message.profile.datasource.dataobject.Account;
import com.taobao.message.profile.datasource.dataobject.AccountQueryDTO;
import com.taobao.message.profile.remote.ProfileRemoteInterface;
import com.taobao.message.profile.remote.QueryAccountData;
import com.taobao.message.profile.utils.AccountUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProfileRemoteImpl implements ProfileRemoteInterface {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String identifier;

    public ProfileRemoteImpl(String str) {
        this.identifier = str;
    }

    @Override // com.taobao.message.profile.remote.ProfileRemoteInterface
    public void queryAccounts(@NonNull List<AccountQueryDTO> list, boolean z, @NonNull final GetResultListener<List<Account>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1013151646")) {
            iSurgeon.surgeon$dispatch("1013151646", new Object[]{this, list, Boolean.valueOf(z), getResultListener, callContext});
            return;
        }
        String str = z ? (String) a.b("official_get_account_api_key") : (String) a.b("get_account_api_key");
        if (TextUtils.isEmpty(str)) {
            if (Env.isDebug()) {
                throw new IllegalStateException("getAccount api not registered");
            }
            getResultListener.onError("-1", "getAccount api not registered", callContext);
        }
        QueryAccountRequest queryAccountRequest = new QueryAccountRequest();
        queryAccountRequest.setAPI_NAME(str);
        queryAccountRequest.setUserAccountQueryJSONString(JSON.toJSONString(list));
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(queryAccountRequest.toRequestMap(), new IResultListener() { // from class: com.taobao.message.profile.remote.impl.ProfileRemoteImpl.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onResult(int i, Map<String, Object> map) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "427290771")) {
                    iSurgeon2.surgeon$dispatch("427290771", new Object[]{this, Integer.valueOf(i), map});
                    return;
                }
                if (200 != i) {
                    getResultListener.onError(String.valueOf(i), "network return failed", callContext);
                    return;
                }
                if (map != null && !map.isEmpty()) {
                    String str2 = (String) map.get("responseData");
                    if (!TextUtils.isEmpty(str2)) {
                        List<Account> result = null;
                        try {
                            result = ((QueryAccountData) JSON.parseObject(str2, QueryAccountData.class)).getResult();
                            if (result != null && !result.isEmpty()) {
                                Iterator<Account> it = result.iterator();
                                while (it.hasNext()) {
                                    AccountUtils.updateAccountInfo(it.next());
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        getResultListener.onSuccess(result, callContext);
                        return;
                    }
                }
                getResultListener.onError("-1", "resultInfo is empty or dataJson is empty", callContext);
            }
        });
    }
}
