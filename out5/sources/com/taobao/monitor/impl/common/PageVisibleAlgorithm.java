package com.taobao.monitor.impl.common;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum PageVisibleAlgorithm {
    CANVAS(0),
    SPECIFIC_VIEW_AREA(1),
    SHADOW(2);

    private final int value;

    PageVisibleAlgorithm(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }

    public static PageVisibleAlgorithm valueOf(int i) {
        for (PageVisibleAlgorithm pageVisibleAlgorithm : values()) {
            if (pageVisibleAlgorithm.getValue() == i) {
                return pageVisibleAlgorithm;
            }
        }
        return CANVAS;
    }
}
