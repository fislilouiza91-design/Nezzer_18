package com.taobao.monitor.impl.common;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum PageVisibleAlgorithm {
    CANVAS(0),
    SPECIFIC_VIEW_AREA(1),
    SHADOW(2);

    private final int value;

    PageVisibleAlgorithm(int i12) {
        this.value = i12;
    }

    public int getValue() {
        return this.value;
    }

    public static PageVisibleAlgorithm valueOf(int i12) {
        for (PageVisibleAlgorithm pageVisibleAlgorithm : values()) {
            if (pageVisibleAlgorithm.getValue() == i12) {
                return pageVisibleAlgorithm;
            }
        }
        return CANVAS;
    }
}
