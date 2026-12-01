package ey1;

import mtopsdk.mtop.domain.EnvModeEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public tx1.a f52480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EnvModeEnum f52481b;

    /* JADX INFO: renamed from: ey1.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0521a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f52482a;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            f52482a = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52482a[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f52482a[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f52482a[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public final int a() {
        EnvModeEnum envModeEnum = this.f52481b;
        if (envModeEnum == null) {
            return 0;
        }
        int i12 = C0521a.f52482a[envModeEnum.ordinal()];
        if (i12 != 2) {
            return (i12 == 3 || i12 == 4) ? 2 : 0;
        }
        return 1;
    }

    public final String b() {
        tx1.a aVar = this.f52480a;
        return aVar != null ? aVar.f70068a : "";
    }
}
