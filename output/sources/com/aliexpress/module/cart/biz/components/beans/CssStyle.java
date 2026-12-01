package com.aliexpress.module.cart.biz.components.beans;

import com.alibaba.aliexpress.aeui.iconfont.AEFontType;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.preview.DXTemplatePreviewActivity;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CssStyle implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "bgColor")
    @Nullable
    public String bgColor;

    @JSONField(name = AEFontType.FONT_FAMILY_BOLD)
    public boolean bold;

    @JSONField(name = "borderColor")
    @Nullable
    public String borderColor;

    @JSONField(name = "color")
    @Nullable
    public String color;

    @JSONField(name = DXTemplatePreviewActivity.FONTSIZE_FLAG)
    public int fontSize;

    @JSONField(name = "height")
    public int height;

    @JSONField(name = "strikethrough")
    public boolean strikethrough;

    @JSONField(name = "width")
    public int width;

    public static CssStyle parseCssStyle(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1078848185")) {
            return (CssStyle) iSurgeon.surgeon$dispatch("1078848185", new Object[]{jSONObject});
        }
        if (jSONObject == null) {
            return null;
        }
        CssStyle cssStyle = new CssStyle();
        cssStyle.color = jSONObject.getString("color");
        cssStyle.bold = jSONObject.getBooleanValue(AEFontType.FONT_FAMILY_BOLD);
        cssStyle.bgColor = jSONObject.getString("bgColor");
        cssStyle.borderColor = jSONObject.getString("borderColor");
        cssStyle.height = jSONObject.getIntValue("height");
        cssStyle.width = jSONObject.getIntValue("width");
        cssStyle.fontSize = jSONObject.getIntValue(DXTemplatePreviewActivity.FONTSIZE_FLAG);
        cssStyle.strikethrough = jSONObject.getBooleanValue("strikethrough");
        return cssStyle;
    }
}
