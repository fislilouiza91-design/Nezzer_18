package com.aliexpress.module.smart.sku.ui.view;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f38487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f38488b;

    static {
        int[] iArr = new int[FoldableTextView.State.values().length];
        f38487a = iArr;
        FoldableTextView.State state = FoldableTextView.State.EXPANDED;
        iArr[state.ordinal()] = 1;
        FoldableTextView.State state2 = FoldableTextView.State.COLLAPSED;
        iArr[state2.ordinal()] = 2;
        int[] iArr2 = new int[FoldableTextView.State.values().length];
        f38488b = iArr2;
        iArr2[state2.ordinal()] = 1;
        iArr2[state.ordinal()] = 2;
    }
}
