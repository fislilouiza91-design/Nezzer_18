package com.alibaba.aliexpress.masonry.track.pojo;

import com.alibaba.fastjson.serializer.b;
import com.aliexpress.service.utils.l;
import java.io.Serializable;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TrackStatItem implements Serializable {
    public static final int DENOMINATOR = 10000;
    private static final String TAG = "TrackStatItem";
    public String eventName;
    public int percent;

    public String getEventName() {
        return this.eventName;
    }

    public int getPercent() {
        return this.percent;
    }

    public boolean isStat() {
        int i10 = this.percent;
        if (i10 == 0) {
            StringBuilder sb2 = new StringBuilder("isStat eventName:");
            sb2.append(this.eventName);
            sb2.append("stat percent:");
            l.e(TAG, b.c(this.percent, " false", sb2), new Object[0]);
            return false;
        }
        if (i10 == 10000) {
            StringBuilder sb3 = new StringBuilder("isStat eventName:");
            sb3.append(this.eventName);
            sb3.append("stat percent:");
            l.e(TAG, b.c(this.percent, " true", sb3), new Object[0]);
            return true;
        }
        boolean z10 = new Random().nextInt(10000) <= this.percent;
        l.e(TAG, "isStat eventName:" + this.eventName + "stat percent:" + this.percent + " " + z10, new Object[0]);
        return z10;
    }
}
