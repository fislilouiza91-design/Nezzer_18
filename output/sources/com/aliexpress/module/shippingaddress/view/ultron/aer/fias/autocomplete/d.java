package com.aliexpress.module.shippingaddress.view.ultron.aer.fias.autocomplete;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f36927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f36928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f36929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f36930d;

    static {
        int[] iArr = new int[SelectionType.values().length];
        f36927a = iArr;
        SelectionType selectionType = SelectionType.STREET;
        iArr[selectionType.ordinal()] = 1;
        int[] iArr2 = new int[SelectionType.values().length];
        f36928b = iArr2;
        SelectionType selectionType2 = SelectionType.REGION;
        iArr2[selectionType2.ordinal()] = 1;
        SelectionType selectionType3 = SelectionType.SETTLEMENT;
        iArr2[selectionType3.ordinal()] = 2;
        iArr2[selectionType.ordinal()] = 3;
        int[] iArr3 = new int[SelectionType.values().length];
        f36929c = iArr3;
        iArr3[selectionType2.ordinal()] = 1;
        iArr3[selectionType3.ordinal()] = 2;
        iArr3[selectionType.ordinal()] = 3;
        int[] iArr4 = new int[SelectionType.values().length];
        f36930d = iArr4;
        iArr4[selectionType2.ordinal()] = 1;
        iArr4[selectionType3.ordinal()] = 2;
        iArr4[selectionType.ordinal()] = 3;
    }
}
