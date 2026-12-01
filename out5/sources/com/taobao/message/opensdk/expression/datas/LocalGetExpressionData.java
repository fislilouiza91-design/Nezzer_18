package com.taobao.message.opensdk.expression.datas;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.expression.beans.ExpressionTab;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LocalGetExpressionData implements IGetExpressionData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String localConfig;

    public LocalGetExpressionData(String str) {
        this.localConfig = str;
    }

    private void parseLocalConfig(IGetExpressionData.OnExpressionResult onExpressionResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "897898401")) {
            iSurgeon.surgeon$dispatch("897898401", new Object[]{this, onExpressionResult});
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            if (TextUtils.isEmpty(this.localConfig)) {
                if (onExpressionResult != null) {
                    onExpressionResult.onDataResult(arrayList);
                    return;
                }
                return;
            }
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(this.localConfig).optJSONArray(MtopConnection.KEY_RESULT);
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
        } finally {
            if (onExpressionResult != null) {
                onExpressionResult.onDataResult(arrayList);
            }
        }
    }

    @Override // com.taobao.message.opensdk.expression.datas.IGetExpressionData
    public void getExpressionDatas(IGetExpressionData.OnExpressionResult onExpressionResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-428994846")) {
            iSurgeon.surgeon$dispatch("-428994846", new Object[]{this, onExpressionResult});
        } else {
            parseLocalConfig(onExpressionResult);
        }
    }
}
