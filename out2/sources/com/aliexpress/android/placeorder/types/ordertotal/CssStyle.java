package com.aliexpress.android.placeorder.types.ordertotal;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CssStyle implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int DEFAULT_FONT_SIZE = 14;
    public static final String DEFAULT_TEXT_COLOR = "#222222";

    @Nullable
    public String bgColor;

    @Nullable
    public Integer height;

    @Nullable
    public Integer width;

    @Nullable
    public String color = DEFAULT_TEXT_COLOR;
    public boolean bold = false;
    public int fontSize = 14;
    public boolean strikeThru = false;
    public boolean strikethrough = false;

    public boolean isStrikethrough() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443534375")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1443534375", new Object[]{this})).booleanValue();
        }
        return this.strikeThru || this.strikethrough;
    }
}
