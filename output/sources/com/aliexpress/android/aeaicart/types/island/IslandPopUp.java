package com.aliexpress.android.aeaicart.types.island;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class IslandPopUp implements Serializable {

    @Nullable
    public String bgEndColor;

    @Nullable
    public String bgStartColor;

    @Nullable
    public IslandAtmos.CountDownBean countDown;

    @Nullable
    public String followText;

    @Nullable
    public String gif;

    @Nullable
    public String icon;

    @Nullable
    public String popUpId;

    @Nullable
    public JSONArray progressAtmosList;

    @Nullable
    public ArrayList<String> subText;

    @Nullable
    public String text;
}
