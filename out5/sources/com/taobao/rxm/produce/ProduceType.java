package com.taobao.rxm.produce;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProduceType {
    public static final int ALL_IN = 2;
    public static final int PART_IN = 1;
    public static final int SKIP = 0;

    public static String toString(int i) {
        if (i == 1) {
            return "PART_IN";
        }
        return i == 2 ? "ALL_IN" : "SKIP";
    }
}
