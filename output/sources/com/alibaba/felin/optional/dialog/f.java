package com.alibaba.felin.optional.dialog;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import androidx.annotation.AttrRes;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12653a;

        static {
            int[] iArr = new int[GravityEnum.values().length];
            f12653a = iArr;
            try {
                iArr[GravityEnum.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12653a[GravityEnum.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static boolean a(int i12) {
        return 1.0d - (((((double) Color.blue(i12)) * 0.114d) + ((((double) Color.green(i12)) * 0.587d) + (((double) Color.red(i12)) * 0.299d))) / 255.0d) >= 0.5d;
    }

    public static boolean b(Context context, @AttrRes int i12, boolean z12) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i12});
        try {
            return typedArrayObtainStyledAttributes.getBoolean(0, z12);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int c(Context context, @AttrRes int i12, int i13) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i12});
        try {
            return typedArrayObtainStyledAttributes.getColor(0, i13);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static Drawable d(@AttrRes int i12, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i12});
        try {
            return typedArrayObtainStyledAttributes.getDrawable(0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static GravityEnum e(Context context, @AttrRes int i12, GravityEnum gravityEnum) {
        int i13;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i12});
        try {
            int i14 = a.f12653a[gravityEnum.ordinal()];
            if (i14 != 1) {
                i13 = i14 != 2 ? 0 : 2;
            } else {
                i13 = 1;
            }
            int i15 = typedArrayObtainStyledAttributes.getInt(0, i13);
            if (i15 != 1) {
                return i15 != 2 ? GravityEnum.START : GravityEnum.END;
            }
            return GravityEnum.CENTER;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
