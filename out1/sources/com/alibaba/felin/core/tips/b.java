package com.alibaba.felin.core.tips;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f10295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f10296b;

    static {
        int[] iArr = new int[ViewTooltip$ALIGN.values().length];
        f10296b = iArr;
        try {
            iArr[ViewTooltip$ALIGN.START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f10296b[ViewTooltip$ALIGN.CENTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[ViewTooltip$Position.values().length];
        f10295a = iArr2;
        try {
            iArr2[ViewTooltip$Position.TOP.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f10295a[ViewTooltip$Position.BOTTOM.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f10295a[ViewTooltip$Position.LEFT.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f10295a[ViewTooltip$Position.RIGHT.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
