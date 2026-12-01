package com.alibaba.aliexpress.android.search.activate.bean;

import androidx.annotation.Keep;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.ActivateTypedBean;
import com.alibaba.fastjson.annotation.JSONField;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class ActivateRankListBean extends ActivateTypedBean {

    @JSONField(name = "card_content")
    public List<ActivateRankListItemBean> cartContent;
    public String modName;
    public String tItemType;
    public String tppTrace;
}
