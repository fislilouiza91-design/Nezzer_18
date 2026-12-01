package fu0;

import com.alibaba.arch.Status;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f53065a;

    static {
        int[] iArr = new int[Status.values().length];
        f53065a = iArr;
        iArr[Status.SUCCESS.ordinal()] = 1;
        iArr[Status.RUNNING.ordinal()] = 2;
        iArr[Status.ERROR.ordinal()] = 3;
    }
}
