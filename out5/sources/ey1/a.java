package ey1;

import mtopsdk.mtop.domain.EnvModeEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {
    public tx1.a a;
    public EnvModeEnum b;

    /* JADX INFO: renamed from: ey1.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0068a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            a = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public final int a() {
        EnvModeEnum envModeEnum = this.b;
        if (envModeEnum == null) {
            return 0;
        }
        int i = C0068a.a[envModeEnum.ordinal()];
        if (i != 2) {
            return (i == 3 || i == 4) ? 2 : 0;
        }
        return 1;
    }

    public final String b() {
        tx1.a aVar = this.a;
        return aVar != null ? aVar.a : "";
    }
}
