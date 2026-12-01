package com.uc.webview.export.devtools;

import android.util.SparseArray;
import com.taobao.monitor.impl.data.fps.ScrollFrameCollector;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {
    public static final SparseArray a;

    static {
        SparseArray sparseArray = new SparseArray(10);
        a = sparseArray;
        sparseArray.append(123, "&#x7B;");
        sparseArray.append(ScrollFrameCollector.MOVIE_BIG_JANK_FRAME_TIME, "&#x7D;");
        sparseArray.append(38, "&amp;");
        sparseArray.append(39, "&#x27;");
        sparseArray.append(34, "&quot;");
        sparseArray.append(92, "&#x5C;");
    }
}
