package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.global.payment.sdk.front.ChosenChannel;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class IconTextData implements Serializable {

    @JSONField(name = "alignment")
    public String alignment;

    @JSONField(name = "bgColor")
    public String bgColor;
    public String buttonText;
    public String buttonUrl;
    public ChosenChannel.DetailData detailData;

    @JSONField(deserialize = false, serialize = false)
    public int iconHeight;

    @JSONField(name = "iconUrl")
    public String iconUrl;

    @JSONField(deserialize = false, serialize = false)
    public int iconWidth;

    @JSONField(name = "isBold")
    public boolean isBold;
    public int maxLines;

    @JSONField(name = "rightIconUrl")
    public String rightIconUrl;

    @JSONField(name = "supportHtml")
    public boolean supportHtml;

    @JSONField(name = "text")
    public String text;

    @JSONField(name = "textColor")
    public String textColor;

    @JSONField(name = "textSize")
    public double textSize = 14.0d;
}
