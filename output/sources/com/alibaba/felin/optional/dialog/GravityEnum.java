package com.alibaba.felin.optional.dialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum GravityEnum {
    START,
    CENTER,
    END;

    private static final boolean HAS_RTL = true;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12563a;

        static {
            int[] iArr = new int[GravityEnum.values().length];
            f12563a = iArr;
            try {
                iArr[GravityEnum.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12563a[GravityEnum.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12563a[GravityEnum.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public int getGravityInt() {
        int i12 = a.f12563a[ordinal()];
        if (i12 == 1) {
            return HAS_RTL ? 8388611 : 3;
        }
        if (i12 == 2) {
            return 1;
        }
        if (i12 == 3) {
            return HAS_RTL ? 8388613 : 5;
        }
        throw new IllegalStateException("Invalid gravity constant");
    }

    public int getTextAlignment() {
        int i12 = a.f12563a[ordinal()];
        if (i12 != 2) {
            return i12 != 3 ? 5 : 6;
        }
        return 4;
    }
}
