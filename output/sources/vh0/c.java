package vh0;

import com.aliexpress.localprice.api.Template;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f71528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f71529b;

    static {
        int[] iArr = new int[Template.values().length];
        f71528a = iArr;
        iArr[Template.DEFAULT.ordinal()] = 1;
        iArr[Template.INTEGER_STRESS.ordinal()] = 2;
        int[] iArr2 = new int[Template.values().length];
        f71529b = iArr2;
        iArr2[Template.SMALL_ONLY_CURRENCY.ordinal()] = 1;
    }
}
