package com.ahe.android.hybridengine.animation;

import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AnimOption implements Serializable {
    public long duration;
    public long delay = 0;
    public String easing = "linear";
    public int iterations = 1;
    public String direction = AHETabItemWidgetNode.TYPE_NORMAL;
    public boolean resetOnFinish = true;
    public boolean resetOnStop = true;
    public boolean updateFlattenOnlyOnFinish = false;
    public boolean updateFlattenOnlyOnStop = false;
}
