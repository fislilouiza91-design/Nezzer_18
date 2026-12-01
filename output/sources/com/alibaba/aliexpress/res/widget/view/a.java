package com.alibaba.aliexpress.res.widget.view;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f10227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f10228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f10229c;

    static {
        int[] iArr = new int[PlaceOrderStepsView.Step.values().length];
        f10227a = iArr;
        PlaceOrderStepsView.Step step = PlaceOrderStepsView.Step.STEP_ADD_ADDRESS;
        iArr[step.ordinal()] = 1;
        PlaceOrderStepsView.Step step2 = PlaceOrderStepsView.Step.STEP_CONFIRM_ORDER;
        iArr[step2.ordinal()] = 2;
        iArr[PlaceOrderStepsView.Step.STEP_PAY.ordinal()] = 3;
        int[] iArr2 = new int[PlaceOrderStepsView.Step.values().length];
        f10228b = iArr2;
        iArr2[step.ordinal()] = 1;
        iArr2[step2.ordinal()] = 2;
        int[] iArr3 = new int[PlaceOrderStepsView.StepMode.values().length];
        f10229c = iArr3;
        iArr3[PlaceOrderStepsView.StepMode.STEP_MODE_THREE.ordinal()] = 1;
        iArr3[PlaceOrderStepsView.StepMode.STEP_MODE_TWO.ordinal()] = 2;
    }
}
