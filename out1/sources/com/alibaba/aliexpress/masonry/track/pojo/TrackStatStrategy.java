package com.alibaba.aliexpress.masonry.track.pojo;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.aliexpress.service.utils.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TrackStatStrategy implements Serializable {
    private static final String TAG = "TrackStatStrategy";
    public List<TrackStatItem> statStrategy;

    private TrackStatStrategy(String str) {
        try {
            this.statStrategy = new ArrayList();
            this.statStrategy = JSON.parseArray(JSON.parseObject(str).getString("statStrategy"), TrackStatItem.class);
        } catch (Exception e10) {
            l.c(TAG, e10.getMessage(), new Object[0]);
        }
    }

    public static TrackStatStrategy getInstance(String str) {
        if (str != null) {
            try {
                return new TrackStatStrategy(str);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public TrackStatItem get(String str) {
        TrackStatItem trackStatItem;
        List<TrackStatItem> list;
        int size;
        if (!TextUtils.isEmpty(str) && (size = (list = this.statStrategy).size()) > 0) {
            int i10 = 0;
            while (true) {
                if (i10 < size) {
                    trackStatItem = list.get(i10);
                    if (trackStatItem != null && str.equals(trackStatItem.getEventName())) {
                        break;
                    }
                    i10++;
                } else {
                    trackStatItem = null;
                    break;
                }
            }
        } else {
            trackStatItem = null;
            break;
        }
        if (trackStatItem != null) {
            l.a(TAG, trackStatItem.toString(), new Object[0]);
        }
        return trackStatItem;
    }

    public boolean isStat(String str) {
        TrackStatItem trackStatItem = get(str);
        boolean zIsStat = trackStatItem != null ? trackStatItem.isStat() : true;
        l.e(TAG, "isStat eventName:" + str + zIsStat, new Object[0]);
        return zIsStat;
    }
}
