package com.taobao.message.uicommon.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NoticeInfo<T> {
    public static final int HORIZONTAL_CARD = 2;
    public static final int VERTICAL_CARD = 1;
    public T content;
    public int priority = 5;
    public int type;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }
}
