package com.lazada.msg.ui.view.refresh;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public enum SwipyRefreshLayoutDirection {
    TOP(0),
    BOTTOM(1),
    BOTH(2);

    private int mValue;

    SwipyRefreshLayoutDirection(int i12) {
        this.mValue = i12;
    }

    public static SwipyRefreshLayoutDirection getFromInt(int i12) {
        for (SwipyRefreshLayoutDirection swipyRefreshLayoutDirection : values()) {
            if (swipyRefreshLayoutDirection.mValue == i12) {
                return swipyRefreshLayoutDirection;
            }
        }
        return BOTH;
    }
}
