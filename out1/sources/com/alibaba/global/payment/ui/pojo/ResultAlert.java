package com.alibaba.global.payment.ui.pojo;

import androidx.annotation.Nullable;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ResultAlert implements Serializable {

    @Nullable
    public List<ResultAlertAction> actions;

    @Nullable
    public String message;

    @Nullable
    public String title;

    public static class ResultAlertAction implements Serializable {

        @Nullable
        public String actionUrl;

        @Nullable
        public String style;

        @Nullable
        public String title;
    }
}
