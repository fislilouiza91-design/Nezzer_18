package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(26)
public final class w {
    @DoNotInline
    public static int a(MenuItem menuItem) {
        return menuItem.getAlphabeticModifiers();
    }

    @DoNotInline
    public static CharSequence b(MenuItem menuItem) {
        return menuItem.getContentDescription();
    }

    @DoNotInline
    public static ColorStateList c(MenuItem menuItem) {
        return menuItem.getIconTintList();
    }

    @DoNotInline
    public static PorterDuff.Mode d(MenuItem menuItem) {
        return menuItem.getIconTintMode();
    }

    @DoNotInline
    public static int e(MenuItem menuItem) {
        return menuItem.getNumericModifiers();
    }

    @DoNotInline
    public static CharSequence f(MenuItem menuItem) {
        return menuItem.getTooltipText();
    }

    @DoNotInline
    public static MenuItem g(MenuItem menuItem, char c12, int i12) {
        return menuItem.setAlphabeticShortcut(c12, i12);
    }

    @DoNotInline
    public static MenuItem h(MenuItem menuItem, CharSequence charSequence) {
        return menuItem.setContentDescription(charSequence);
    }

    @DoNotInline
    public static MenuItem i(MenuItem menuItem, ColorStateList colorStateList) {
        return menuItem.setIconTintList(colorStateList);
    }

    @DoNotInline
    public static MenuItem j(MenuItem menuItem, PorterDuff.Mode mode) {
        return menuItem.setIconTintMode(mode);
    }

    @DoNotInline
    public static MenuItem k(MenuItem menuItem, char c12, int i12) {
        return menuItem.setNumericShortcut(c12, i12);
    }

    @DoNotInline
    public static MenuItem l(MenuItem menuItem, char c12, char c13, int i12, int i13) {
        return menuItem.setShortcut(c12, c13, i12, i13);
    }

    @DoNotInline
    public static MenuItem m(MenuItem menuItem, CharSequence charSequence) {
        return menuItem.setTooltipText(charSequence);
    }
}
