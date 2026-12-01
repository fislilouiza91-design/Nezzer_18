package com.taobao.message.opensdk.expression.datas;

import com.taobao.message.opensdk.expression.beans.ExpressionTab;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IGetExpressionData {

    public interface OnExpressionResult {
        void onDataResult(List<ExpressionTab> list);
    }

    void getExpressionDatas(OnExpressionResult onExpressionResult);
}
