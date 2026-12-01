package com.alibaba.global.payment.ui.pojo;

import android.text.TextUtils;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SingleSelectedList implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -7314901359613110312L;

    @JSONField(name = "maxSize")
    public int maxSize;

    @JSONField(name = "rowSize")
    public int rowSize;

    @JSONField(name = "selectItemList")
    public List<Item> selectItemList;

    @JSONField(name = "selectedId")
    public String selectedId;

    @JSONField(name = "tip")
    public String tip;

    @JSONField(name = "title")
    public String title;

    public static class Item implements Serializable {
        private static final long serialVersionUID = -6642429846366221642L;

        @JSONField(name = "disable")
        public boolean disable;

        @JSONField(name = "disableTip")
        public String disableTip;

        @JSONField(name = "icon")
        public String icon;

        @JSONField(name = "id")
        public String id;

        @JSONField(name = "showTitle")
        public boolean showTitle;

        @JSONField(name = "title")
        public String title;
    }

    @JSONField(deserialize = false, serialize = false)
    public String getSelectedTitle() {
        List<Item> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "791986696")) {
            return (String) iSurgeon.surgeon$dispatch("791986696", new Object[]{this});
        }
        if (!TextUtils.isEmpty(this.selectedId) && (list = this.selectItemList) != null && !list.isEmpty()) {
            for (Item item : this.selectItemList) {
                if (item != null && TextUtils.equals(item.id, this.selectedId)) {
                    return item.title;
                }
            }
        }
        return null;
    }
}
