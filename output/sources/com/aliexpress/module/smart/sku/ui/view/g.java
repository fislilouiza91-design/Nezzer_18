package com.aliexpress.module.smart.sku.ui.view;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f38490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f38491b;

    static {
        int[] iArr = new int[FoldableTextViewUS.State.values().length];
        f38490a = iArr;
        FoldableTextViewUS.State state = FoldableTextViewUS.State.EXPANDED;
        iArr[state.ordinal()] = 1;
        FoldableTextViewUS.State state2 = FoldableTextViewUS.State.COLLAPSED;
        iArr[state2.ordinal()] = 2;
        int[] iArr2 = new int[FoldableTextViewUS.State.values().length];
        f38491b = iArr2;
        iArr2[state2.ordinal()] = 1;
        iArr2[state.ordinal()] = 2;
    }
}
