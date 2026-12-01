package com.aliexpress.adc.manifest.model;

import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class TabHeaderModel extends PageModel implements Serializable {
    public static final String POSITION_ABSOLUTE = "absolute";
    public static final String POSITION_STATIC = "static";

    @JSONField(name = "background_color")
    public String backgroundColor;

    @JSONField(name = "enable_scroll_listener")
    public boolean enableScrollListener;

    @JSONField(name = "enable_swiper_listener")
    public boolean enableSwiperListener;
    public int height;
    public String name;
    public String position;

    @RestrictTo({RestrictTo.Scope.SUBCLASSES})
    @JSONField(name = "selected_index")
    public int selectedIndex = -1;

    @JSONField(name = "included_safe_area")
    public boolean includedSafeArea = true;

    @JSONField(name = "height_unit")
    public String heightUnit = "rpx";

    @JSONField(name = "penetrate")
    public boolean penetrate = false;
    public boolean firstPage = false;
}
