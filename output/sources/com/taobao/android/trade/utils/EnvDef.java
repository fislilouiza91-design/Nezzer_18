package com.taobao.android.trade.utils;

import androidx.annotation.IntDef;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class EnvDef {
    public static final int DAILY = 2;
    public static final int ONLINE = 0;
    public static final int PRE = 1;

    @IntDef({0, 1, 2})
    @Retention(RetentionPolicy.SOURCE)
    public @interface EnvType {
    }
}
