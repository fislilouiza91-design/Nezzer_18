package com.taobao.message.opensdk.expression.datas;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.kit.util.Env;
import com.taobao.message.opensdk.expression.beans.ExpressionTab;
import com.taobao.message.opensdk.expression.mtop.RemoteExpressionRequest;
import com.taobao.message.opensdk.expression.utils.ExpressionManagerUtil;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemoteGetExpressionData implements IGetExpressionData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String localConfig;

    public RemoteGetExpressionData(String str) {
        this.localConfig = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<ExpressionTab> parseConfig(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1803544035")) {
            return (List) iSurgeon.surgeon$dispatch("-1803544035", new Object[]{this, str});
        }
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray(MtopConnection.KEY_RESULT);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    ExpressionTab expressionTab = (ExpressionTab) JSON.parseObject(jSONArrayOptJSONArray.optJSONObject(i).toString(), ExpressionTab.class);
                    if (expressionTab != null) {
                        arrayList.add(expressionTab);
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    private List<ExpressionTab> parseLocalConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-837027028")) {
            return (List) iSurgeon.surgeon$dispatch("-837027028", new Object[]{this});
        }
        String remoteExpressionConfig = ExpressionManagerUtil.getRemoteExpressionConfig();
        return !TextUtils.isEmpty(remoteExpressionConfig) ? parseConfig(remoteExpressionConfig) : parseConfig(this.localConfig);
    }

    private void remoteGetExpressionDatas(final IGetExpressionData.OnExpressionResult onExpressionResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1824815783")) {
            iSurgeon.surgeon$dispatch("1824815783", new Object[]{this, onExpressionResult});
            return;
        }
        if (onExpressionResult != null) {
            onExpressionResult.onDataResult(parseLocalConfig());
        }
        if (ExpressionManagerUtil.isCurLocalConfigAvailable()) {
            return;
        }
        try {
            RemoteExpressionRequest remoteExpressionRequest = new RemoteExpressionRequest();
            remoteExpressionRequest.setAccessKey(Env.getMtopAccessKey());
            remoteExpressionRequest.setAccessToken(Env.getMtopAccessToken());
            remoteExpressionRequest.setAPI_NAME((String) ConfigManager.getInstance().getEnvParamsProvider().getRemoteApis().get("get_expression_list_api_key"));
            ConnectionAdapterManager.instance().getConnection(1).asyncRequest(remoteExpressionRequest.toRequestMap(), new IResultListener() { // from class: com.taobao.message.opensdk.expression.datas.RemoteGetExpressionData.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onResult(int i, Map<String, Object> map) {
                    IGetExpressionData.OnExpressionResult onExpressionResult2;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1610661870")) {
                        iSurgeon2.surgeon$dispatch("1610661870", new Object[]{this, Integer.valueOf(i), map});
                        return;
                    }
                    if (200 != i || map == null) {
                        return;
                    }
                    String str = (String) map.get("responseData");
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    ExpressionManagerUtil.saveRemoteExpressionConfig(str);
                    ExpressionManagerUtil.saveRequestTime();
                    List<ExpressionTab> config = RemoteGetExpressionData.this.parseConfig(str);
                    if (config == null || (onExpressionResult2 = onExpressionResult) == null) {
                        return;
                    }
                    onExpressionResult2.onDataResult(config);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.taobao.message.opensdk.expression.datas.IGetExpressionData
    public void getExpressionDatas(IGetExpressionData.OnExpressionResult onExpressionResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-162741183")) {
            iSurgeon.surgeon$dispatch("-162741183", new Object[]{this, onExpressionResult});
        } else {
            remoteGetExpressionDatas(onExpressionResult);
        }
    }
}
