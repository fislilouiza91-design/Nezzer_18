package com.aliexpress.android.aeaicart.types.manage;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CapacityLimitDialogData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String actionUrl;

    @Nullable
    public String buttonColor;

    @Nullable
    public String buttonText;

    @Nullable
    public JSONObject commentaryPopupDTO;

    @Nullable
    public String contentText;

    @Nullable
    public String dxTemplateName;

    @Nullable
    public String dxTemplateType;

    @Nullable
    public String dxTemplateUrl;
    public long dxTemplateVersion;

    @Nullable
    public String reasonType;

    @Nullable
    public String title;

    public boolean isShowErrorDialogV2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "965180856")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("965180856", new Object[]{this})).booleanValue();
        }
        return (!"CAPACITY_LIMIT_V2".equals(this.reasonType) || this.dxTemplateUrl == null || this.dxTemplateName == null) ? false : true;
    }
}
