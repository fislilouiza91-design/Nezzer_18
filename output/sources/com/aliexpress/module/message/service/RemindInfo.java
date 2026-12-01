package com.aliexpress.module.message.service;

import androidx.annotation.NonNull;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class RemindInfo implements Serializable {
    private static final long serialVersionUID = -8982017313327391175L;

    @NonNull
    public String tipTxt = "";

    @NonNull
    public RemindType remindType = RemindType.NUMBER;
    public int unreadNumber = 0;

    public enum RemindType {
        RED_DOT,
        NUMBER
    }
}
