package hc0;

import com.aliexpress.component.countrypickerv2.AreaSearchFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[AreaSearchFragment.Status.values().length];
        a = iArr;
        iArr[AreaSearchFragment.Status.INIT.ordinal()] = 1;
        iArr[AreaSearchFragment.Status.LOADING.ordinal()] = 2;
        iArr[AreaSearchFragment.Status.SUC.ordinal()] = 3;
        iArr[AreaSearchFragment.Status.ERROR.ordinal()] = 4;
    }
}
