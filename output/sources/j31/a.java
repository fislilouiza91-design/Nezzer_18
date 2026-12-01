package j31;

import com.aliexpress.module.task.common.widget.float_icon.enums.SidePattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f56918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f56919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f56920c;

    static {
        int[] iArr = new int[SidePattern.values().length];
        f56918a = iArr;
        iArr[SidePattern.LEFT.ordinal()] = 1;
        iArr[SidePattern.RIGHT.ordinal()] = 2;
        iArr[SidePattern.TOP.ordinal()] = 3;
        iArr[SidePattern.BOTTOM.ordinal()] = 4;
        iArr[SidePattern.AUTO_HORIZONTAL.ordinal()] = 5;
        iArr[SidePattern.AUTO_VERTICAL.ordinal()] = 6;
        iArr[SidePattern.AUTO_SIDE.ordinal()] = 7;
        int[] iArr2 = new int[SidePattern.values().length];
        f56919b = iArr2;
        SidePattern sidePattern = SidePattern.RESULT_LEFT;
        iArr2[sidePattern.ordinal()] = 1;
        SidePattern sidePattern2 = SidePattern.RESULT_RIGHT;
        iArr2[sidePattern2.ordinal()] = 2;
        SidePattern sidePattern3 = SidePattern.RESULT_TOP;
        iArr2[sidePattern3.ordinal()] = 3;
        SidePattern sidePattern4 = SidePattern.RESULT_BOTTOM;
        iArr2[sidePattern4.ordinal()] = 4;
        SidePattern sidePattern5 = SidePattern.RESULT_HORIZONTAL;
        iArr2[sidePattern5.ordinal()] = 5;
        SidePattern sidePattern6 = SidePattern.RESULT_VERTICAL;
        iArr2[sidePattern6.ordinal()] = 6;
        SidePattern sidePattern7 = SidePattern.RESULT_SIDE;
        iArr2[sidePattern7.ordinal()] = 7;
        int[] iArr3 = new int[SidePattern.values().length];
        f56920c = iArr3;
        iArr3[sidePattern.ordinal()] = 1;
        iArr3[sidePattern2.ordinal()] = 2;
        iArr3[sidePattern5.ordinal()] = 3;
        iArr3[sidePattern3.ordinal()] = 4;
        iArr3[sidePattern4.ordinal()] = 5;
        iArr3[sidePattern6.ordinal()] = 6;
        iArr3[sidePattern7.ordinal()] = 7;
    }
}
