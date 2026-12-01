package com.alibaba.aliexpress.android.search.core.searchbox.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class SuggestQueryBean extends ActivateTypedBean {
    public String inputKeyword = CodeInputView.EMPTY_TEXT;
    public String keywords;
    public String searchAction;
    public JSONObject trace;
}
