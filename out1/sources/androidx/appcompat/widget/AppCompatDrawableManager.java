package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.content.res.AppCompatResources;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class AppCompatDrawableManager {
    private static final boolean DEBUG = false;
    private static final PorterDuff.Mode DEFAULT_MODE = PorterDuff.Mode.SRC_IN;
    private static AppCompatDrawableManager INSTANCE = null;
    private static final String TAG = "AppCompatDrawableManag";
    private ResourceManagerInternal mResourceManager;

    public static synchronized AppCompatDrawableManager get() {
        try {
            if (INSTANCE == null) {
                preload();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return INSTANCE;
    }

    public static synchronized PorterDuffColorFilter getPorterDuffColorFilter(int i10, PorterDuff.Mode mode) {
        return ResourceManagerInternal.getPorterDuffColorFilter(i10, mode);
    }

    public static synchronized void preload() {
        if (INSTANCE == null) {
            AppCompatDrawableManager appCompatDrawableManager = new AppCompatDrawableManager();
            INSTANCE = appCompatDrawableManager;
            appCompatDrawableManager.mResourceManager = ResourceManagerInternal.get();
            INSTANCE.mResourceManager.setHooks(new ResourceManagerInternal.ResourceManagerHooks() { // from class: androidx.appcompat.widget.AppCompatDrawableManager.1
                private final int[] COLORFILTER_TINT_COLOR_CONTROL_NORMAL = {2131230807, 2131230805, 2131230728};
                private final int[] TINT_COLOR_CONTROL_NORMAL = {2131230755, 2131230790, 2131230762, 2131230757, 2131230758, 2131230761, 2131230760};
                private final int[] COLORFILTER_COLOR_CONTROL_ACTIVATED = {2131230804, 2131230806, 2131230748, 2131230800, 2131230801, 2131230802, 2131230803};
                private final int[] COLORFILTER_COLOR_BACKGROUND_MULTIPLY = {2131230780, 2131230746, 2131230779};
                private final int[] TINT_COLOR_CONTROL_STATE_LIST = {2131230798, 2131230808};
                private final int[] TINT_CHECKABLE_BUTTON_LIST = {2131230731, 2131230738, 2131230732, 2131230739};

                private boolean arrayContains(int[] iArr, int i10) {
                    for (int i11 : iArr) {
                        if (i11 == i10) {
                            return true;
                        }
                    }
                    return false;
                }

                private ColorStateList createBorderlessButtonColorStateList(@NonNull Context context) {
                    return createButtonColorStateList(context, 0);
                }

                private ColorStateList createButtonColorStateList(@NonNull Context context, @ColorInt int i10) {
                    int themeAttrColor = ThemeUtils.getThemeAttrColor(context, 2130968946);
                    return new ColorStateList(new int[][]{ThemeUtils.DISABLED_STATE_SET, ThemeUtils.PRESSED_STATE_SET, ThemeUtils.FOCUSED_STATE_SET, ThemeUtils.EMPTY_STATE_SET}, new int[]{ThemeUtils.getDisabledThemeAttrColor(context, 2130968944), o1.a.c(themeAttrColor, i10), o1.a.c(themeAttrColor, i10), i10});
                }

                private ColorStateList createColoredButtonColorStateList(@NonNull Context context) {
                    return createButtonColorStateList(context, ThemeUtils.getThemeAttrColor(context, 2130968941));
                }

                private ColorStateList createDefaultButtonColorStateList(@NonNull Context context) {
                    return createButtonColorStateList(context, ThemeUtils.getThemeAttrColor(context, 2130968944));
                }

                private ColorStateList createSwitchThumbColorStateList(Context context) {
                    int[][] iArr = new int[3][];
                    int[] iArr2 = new int[3];
                    ColorStateList themeAttrColorStateList = ThemeUtils.getThemeAttrColorStateList(context, 2130968963);
                    if (themeAttrColorStateList == null || !themeAttrColorStateList.isStateful()) {
                        iArr[0] = ThemeUtils.DISABLED_STATE_SET;
                        iArr2[0] = ThemeUtils.getDisabledThemeAttrColor(context, 2130968963);
                        iArr[1] = ThemeUtils.CHECKED_STATE_SET;
                        iArr2[1] = ThemeUtils.getThemeAttrColor(context, 2130968945);
                        iArr[2] = ThemeUtils.EMPTY_STATE_SET;
                        iArr2[2] = ThemeUtils.getThemeAttrColor(context, 2130968963);
                    } else {
                        int[] iArr3 = ThemeUtils.DISABLED_STATE_SET;
                        iArr[0] = iArr3;
                        iArr2[0] = themeAttrColorStateList.getColorForState(iArr3, 0);
                        iArr[1] = ThemeUtils.CHECKED_STATE_SET;
                        iArr2[1] = ThemeUtils.getThemeAttrColor(context, 2130968945);
                        iArr[2] = ThemeUtils.EMPTY_STATE_SET;
                        iArr2[2] = themeAttrColorStateList.getDefaultColor();
                    }
                    return new ColorStateList(iArr, iArr2);
                }

                private LayerDrawable getRatingBarLayerDrawable(@NonNull ResourceManagerInternal resourceManagerInternal, @NonNull Context context, @DimenRes int i10) {
                    BitmapDrawable bitmapDrawable;
                    BitmapDrawable bitmapDrawable2;
                    BitmapDrawable bitmapDrawable3;
                    int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
                    Drawable drawable = resourceManagerInternal.getDrawable(context, 2131230794);
                    Drawable drawable2 = resourceManagerInternal.getDrawable(context, 2131230795);
                    if ((drawable instanceof BitmapDrawable) && drawable.getIntrinsicWidth() == dimensionPixelSize && drawable.getIntrinsicHeight() == dimensionPixelSize) {
                        bitmapDrawable = (BitmapDrawable) drawable;
                        bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
                    } else {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                        drawable.draw(canvas);
                        bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                        bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
                    }
                    bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
                    if ((drawable2 instanceof BitmapDrawable) && drawable2.getIntrinsicWidth() == dimensionPixelSize && drawable2.getIntrinsicHeight() == dimensionPixelSize) {
                        bitmapDrawable3 = (BitmapDrawable) drawable2;
                    } else {
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                        drawable2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                        drawable2.draw(canvas2);
                        bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
                    }
                    LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
                    layerDrawable.setId(0, R.id.background);
                    layerDrawable.setId(1, R.id.secondaryProgress);
                    layerDrawable.setId(2, R.id.progress);
                    return layerDrawable;
                }

                private void setPorterDuffColorFilter(Drawable drawable, int i10, PorterDuff.Mode mode) {
                    if (DrawableUtils.canSafelyMutateDrawable(drawable)) {
                        drawable = drawable.mutate();
                    }
                    if (mode == null) {
                        mode = AppCompatDrawableManager.DEFAULT_MODE;
                    }
                    drawable.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(i10, mode));
                }

                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                public Drawable createDrawableFor(@NonNull ResourceManagerInternal resourceManagerInternal, @NonNull Context context, int i10) {
                    if (i10 == 2131230747) {
                        return new LayerDrawable(new Drawable[]{resourceManagerInternal.getDrawable(context, 2131230746), resourceManagerInternal.getDrawable(context, 2131230748)});
                    }
                    if (i10 == 2131230782) {
                        return getRatingBarLayerDrawable(resourceManagerInternal, context, 2131165252);
                    }
                    if (i10 == 2131230781) {
                        return getRatingBarLayerDrawable(resourceManagerInternal, context, 2131165253);
                    }
                    if (i10 == 2131230783) {
                        return getRatingBarLayerDrawable(resourceManagerInternal, context, 2131165254);
                    }
                    return null;
                }

                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                public ColorStateList getTintListForDrawableRes(@NonNull Context context, int i10) {
                    if (i10 == 2131230751) {
                        return AppCompatResources.getColorStateList(context, 2131099741);
                    }
                    if (i10 == 2131230797) {
                        return AppCompatResources.getColorStateList(context, 2131099744);
                    }
                    if (i10 == 2131230796) {
                        return createSwitchThumbColorStateList(context);
                    }
                    if (i10 == 2131230736) {
                        return createDefaultButtonColorStateList(context);
                    }
                    if (i10 == 2131230730) {
                        return createBorderlessButtonColorStateList(context);
                    }
                    if (i10 == 2131230735) {
                        return createColoredButtonColorStateList(context);
                    }
                    if (i10 == 2131230792 || i10 == 2131230793) {
                        return AppCompatResources.getColorStateList(context, 2131099743);
                    }
                    if (arrayContains(this.TINT_COLOR_CONTROL_NORMAL, i10)) {
                        return ThemeUtils.getThemeAttrColorStateList(context, 2130968947);
                    }
                    if (arrayContains(this.TINT_COLOR_CONTROL_STATE_LIST, i10)) {
                        return AppCompatResources.getColorStateList(context, 2131099740);
                    }
                    if (arrayContains(this.TINT_CHECKABLE_BUTTON_LIST, i10)) {
                        return AppCompatResources.getColorStateList(context, 2131099739);
                    }
                    if (i10 == 2131230789) {
                        return AppCompatResources.getColorStateList(context, 2131099742);
                    }
                    return null;
                }

                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                public PorterDuff.Mode getTintModeForDrawableRes(int i10) {
                    if (i10 == 2131230796) {
                        return PorterDuff.Mode.MULTIPLY;
                    }
                    return null;
                }

                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                public boolean tintDrawable(@NonNull Context context, int i10, @NonNull Drawable drawable) {
                    if (i10 == 2131230791) {
                        LayerDrawable layerDrawable = (LayerDrawable) drawable;
                        setPorterDuffColorFilter(layerDrawable.findDrawableByLayerId(R.id.background), ThemeUtils.getThemeAttrColor(context, 2130968947), AppCompatDrawableManager.DEFAULT_MODE);
                        setPorterDuffColorFilter(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), ThemeUtils.getThemeAttrColor(context, 2130968947), AppCompatDrawableManager.DEFAULT_MODE);
                        setPorterDuffColorFilter(layerDrawable.findDrawableByLayerId(R.id.progress), ThemeUtils.getThemeAttrColor(context, 2130968945), AppCompatDrawableManager.DEFAULT_MODE);
                        return true;
                    }
                    if (i10 != 2131230782 && i10 != 2131230781 && i10 != 2131230783) {
                        return false;
                    }
                    LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                    setPorterDuffColorFilter(layerDrawable2.findDrawableByLayerId(R.id.background), ThemeUtils.getDisabledThemeAttrColor(context, 2130968947), AppCompatDrawableManager.DEFAULT_MODE);
                    setPorterDuffColorFilter(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), ThemeUtils.getThemeAttrColor(context, 2130968945), AppCompatDrawableManager.DEFAULT_MODE);
                    setPorterDuffColorFilter(layerDrawable2.findDrawableByLayerId(R.id.progress), ThemeUtils.getThemeAttrColor(context, 2130968945), AppCompatDrawableManager.DEFAULT_MODE);
                    return true;
                }

                /* JADX WARN: Code duplicated, block: B:22:0x0056  */
                /* JADX WARN: Code duplicated, block: B:24:0x005c  */
                /* JADX WARN: Code duplicated, block: B:27:0x006d  */
                /* JADX WARN: Code duplicated, block: B:29:0x0071 A[RETURN] */
                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                public boolean tintDrawableUsingColorFilter(@NonNull Context context, int i10, @NonNull Drawable drawable) {
                    PorterDuff.Mode mode;
                    int i11;
                    int iRound;
                    boolean z10;
                    PorterDuff.Mode mode2 = AppCompatDrawableManager.DEFAULT_MODE;
                    if (!arrayContains(this.COLORFILTER_TINT_COLOR_CONTROL_NORMAL, i10)) {
                        if (arrayContains(this.COLORFILTER_COLOR_CONTROL_ACTIVATED, i10)) {
                            i11 = 2130968945;
                        } else {
                            if (arrayContains(this.COLORFILTER_COLOR_BACKGROUND_MULTIPLY, i10)) {
                                mode2 = PorterDuff.Mode.MULTIPLY;
                            } else if (i10 == 2131230768) {
                                mode = mode2;
                                z10 = true;
                                iRound = Math.round(40.8f);
                                i11 = R.attr.colorForeground;
                            } else if (i10 != 2131230750) {
                                mode = mode2;
                                i11 = 0;
                                iRound = -1;
                                z10 = false;
                            }
                            mode = mode2;
                            i11 = R.attr.colorBackground;
                            iRound = -1;
                            z10 = true;
                        }
                        if (z10) {
                            return false;
                        }
                        if (DrawableUtils.canSafelyMutateDrawable(drawable)) {
                            drawable = drawable.mutate();
                        }
                        drawable.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(ThemeUtils.getThemeAttrColor(context, i11), mode));
                        if (iRound != -1) {
                            drawable.setAlpha(iRound);
                        }
                        return true;
                    }
                    i11 = 2130968947;
                    mode = mode2;
                    iRound = -1;
                    z10 = true;
                    if (z10) {
                        return false;
                    }
                    if (DrawableUtils.canSafelyMutateDrawable(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(ThemeUtils.getThemeAttrColor(context, i11), mode));
                    if (iRound != -1) {
                        drawable.setAlpha(iRound);
                    }
                    return true;
                }
            });
        }
    }

    public static void tintDrawable(Drawable drawable, TintInfo tintInfo, int[] iArr) {
        ResourceManagerInternal.tintDrawable(drawable, tintInfo, iArr);
    }

    public synchronized Drawable getDrawable(@NonNull Context context, @DrawableRes int i10) {
        return this.mResourceManager.getDrawable(context, i10);
    }

    public synchronized ColorStateList getTintList(@NonNull Context context, @DrawableRes int i10) {
        return this.mResourceManager.getTintList(context, i10);
    }

    public synchronized void onConfigurationChanged(@NonNull Context context) {
        this.mResourceManager.onConfigurationChanged(context);
    }

    public synchronized Drawable onDrawableLoadedFromResources(@NonNull Context context, @NonNull VectorEnabledTintResources vectorEnabledTintResources, @DrawableRes int i10) {
        return this.mResourceManager.onDrawableLoadedFromResources(context, vectorEnabledTintResources, i10);
    }

    public boolean tintDrawableUsingColorFilter(@NonNull Context context, @DrawableRes int i10, @NonNull Drawable drawable) {
        return this.mResourceManager.tintDrawableUsingColorFilter(context, i10, drawable);
    }

    public synchronized Drawable getDrawable(@NonNull Context context, @DrawableRes int i10, boolean z10) {
        return this.mResourceManager.getDrawable(context, i10, z10);
    }
}
