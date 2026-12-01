package com.alibaba.global.payment.ui.pojo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.preview.MultiImagePreviewActivity;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SelectInputFieldData implements Serializable {

    @Nullable
    @JSONField(name = "commitKey")
    public String commitKey;

    @Nullable
    @JSONField(name = "description")
    public String description;

    @Nullable
    @JSONField(name = "emptyMsg")
    public String emptyMsg;

    @Nullable
    @JSONField(name = "format")
    public String format;

    @Nullable
    @JSONField(name = "hint")
    public String hint;

    @Nullable
    @JSONField(name = "selectId")
    public String selectId;

    @Nullable
    @JSONField(name = "selectLabel")
    public String selectLabel;

    @Nullable
    @JSONField(name = MultiImagePreviewActivity.INTENT_KEY_SELECT_LIST)
    public List<SelectItem> selectList;

    @Nullable
    @JSONField(name = "title")
    public String title;

    public static class SelectItem implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        @JSONField(name = "icon")
        public String icon;

        @Nullable
        @JSONField(name = "id")
        public String id;

        @Nullable
        @JSONField(name = "subTitle")
        public String subTitle;

        @Nullable
        @JSONField(name = "title")
        public String title;

        @Nullable
        @JSONField(name = "value")
        public String value;

        @NonNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-584193951") ? (String) iSurgeon.surgeon$dispatch("-584193951", new Object[]{this}) : this.title;
        }
    }
}
