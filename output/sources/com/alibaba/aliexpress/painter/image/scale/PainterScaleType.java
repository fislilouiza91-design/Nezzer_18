package com.alibaba.aliexpress.painter.image.scale;

import android.widget.ImageView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum PainterScaleType {
    NONE(-1),
    MATRIX(0),
    FIT_XY(1),
    FIT_START(2),
    FIT_CENTER(3),
    FIT_END(4),
    CENTER(5),
    CENTER_CROP(6),
    CENTER_INSIDE(7),
    TOP_CROP(8);

    final int nativeInt;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f10056b;

        static {
            int[] iArr = new int[PainterScaleType.values().length];
            f10056b = iArr;
            try {
                iArr[PainterScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10056b[PainterScaleType.FIT_XY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10056b[PainterScaleType.FIT_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10056b[PainterScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10056b[PainterScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10056b[PainterScaleType.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10056b[PainterScaleType.CENTER_CROP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10056b[PainterScaleType.CENTER_INSIDE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f10055a = iArr2;
            try {
                iArr2[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10055a[ImageView.ScaleType.FIT_XY.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10055a[ImageView.ScaleType.FIT_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10055a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f10055a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f10055a[ImageView.ScaleType.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f10055a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f10055a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    PainterScaleType(int i12) {
        this.nativeInt = i12;
    }

    public static PainterScaleType covert(ImageView.ScaleType scaleType) {
        PainterScaleType painterScaleType = NONE;
        switch (a.f10055a[scaleType.ordinal()]) {
            case 2:
                return FIT_XY;
            case 3:
                return FIT_START;
            case 4:
                return FIT_CENTER;
            case 5:
                return FIT_END;
            case 6:
                return CENTER;
            case 7:
                return CENTER_CROP;
            case 8:
                return CENTER_INSIDE;
            default:
                return painterScaleType;
        }
    }

    public static ImageView.ScaleType covertScaleType(PainterScaleType painterScaleType) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
        switch (a.f10056b[painterScaleType.ordinal()]) {
            case 2:
                return ImageView.ScaleType.FIT_XY;
            case 3:
                return ImageView.ScaleType.FIT_START;
            case 4:
                return ImageView.ScaleType.FIT_CENTER;
            case 5:
                return ImageView.ScaleType.FIT_END;
            case 6:
                return ImageView.ScaleType.CENTER;
            case 7:
                return ImageView.ScaleType.CENTER_CROP;
            case 8:
                return ImageView.ScaleType.CENTER_INSIDE;
            default:
                return scaleType;
        }
    }
}
