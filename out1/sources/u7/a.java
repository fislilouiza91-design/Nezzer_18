package u7;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import com.alibaba.aliexpress.aeui.iconfont.AEFontType;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.app.AEApp;
import com.etao.feimagesearch.result.n;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16417f = "cairo_downloadStatus";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f16418g = "cairo_downloadUrl";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f16419h = "cairo_allow_remote";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f16420i = "Cairo_Display_Regular.ttf";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f16421j = "Cairo_Display_SemiBold.ttf";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f16422k = "Cairo_Display_Bold.ttf";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f16423l = "Cairo_Display_ExtraBold.ttf";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f16424m = "https://assets.aliexpress-media.com/g/nativejs-lab/nativejs-resources/0.1.11/cairodisplay.zip";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f16425n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Boolean f16426o;

    @Override // u7.b
    public final void b(@NotNull ArrayList arrayList) {
        i.g(arrayList, VerifyEntryActivity.SCENE_LIST);
        arrayList.add(this.f16420i);
        arrayList.add(this.f16421j);
        arrayList.add(this.f16422k);
        arrayList.add(this.f16423l);
    }

    @Override // u7.b
    public final boolean e() {
        if (this.f16426o == null) {
            AEApp aEApp = com.aidc.immortal.a.f6247a;
            SharedPreferences sharedPreferences = aEApp != null ? aEApp.getSharedPreferences("CustomFontSPConfig", 0) : null;
            this.f16426o = Boolean.valueOf(sharedPreferences != null ? sharedPreferences.getBoolean(this.f16417f, false) : false);
        }
        if (this.f16426o == null) {
            this.f16426o = Boolean.FALSE;
        }
        Boolean bool = this.f16426o;
        if (bool != null) {
            return bool.booleanValue();
        }
        i.m();
        throw null;
    }

    @Override // u7.b
    @NotNull
    public final String f() {
        String strN;
        if (this.f16425n == null) {
            String str = this.f16418g;
            i.g(str, "key");
            AEApp aEApp = com.aidc.immortal.a.f6247a;
            if (aEApp != null) {
                zg0.a.c("custom_font_config", new n(this, str, aEApp));
                strN = b.n(aEApp, str);
            } else {
                strN = null;
            }
            if (strN == null) {
                strN = this.f16424m;
            }
            this.f16425n = strN;
        }
        String str2 = this.f16425n;
        if (str2 != null) {
            return str2;
        }
        i.m();
        throw null;
    }

    @Override // u7.b
    @NotNull
    public final String g() {
        return "cairo";
    }

    @Override // u7.b
    @NotNull
    public final String i() {
        return o(com.aidc.immortal.a.f6247a, 0, AEFontType.FONT_FAMILY_REGULAR) != null ? "Cairo Display" : CodeInputView.EMPTY_TEXT;
    }

    @Override // u7.b
    @NotNull
    public final String j() {
        return this.f16420i;
    }

    @Override // u7.b
    @NotNull
    public final String m() {
        return this.f16419h;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // u7.b
    @Nullable
    public final Typeface o(@Nullable Context context, int i10, @NotNull String str) {
        i.g(str, "type");
        if (!l() || !e() || context == null) {
            return null;
        }
        int iD = b.d(i10);
        switch (str.hashCode()) {
            case -1078030475:
                if (str.equals("medium")) {
                    return p(context, iD, this.f16421j);
                }
                return null;
            case 3029637:
                if (!str.equals(AEFontType.FONT_FAMILY_BOLD)) {
                    return null;
                }
                return p(context, iD, this.f16423l);
            case 3559065:
                if (!str.equals(AEFontType.FONT_FAMILY_THIN)) {
                    return null;
                }
                return p(context, iD, this.f16420i);
            case 93818879:
                if (!str.equals(AEFontType.FONT_FAMILY_BLACK)) {
                    return null;
                }
                return p(context, iD, this.f16423l);
            case 102970646:
                if (!str.equals(AEFontType.FONT_FAMILY_LIGHT)) {
                    return null;
                }
                return p(context, iD, this.f16420i);
            case 1086463900:
                if (!str.equals(AEFontType.FONT_FAMILY_REGULAR)) {
                    return null;
                }
                return p(context, iD, this.f16420i);
            case 1223860979:
                if (str.equals(AEFontType.FONT_FAMILY_SEMI_BOlD)) {
                    return p(context, iD, this.f16422k);
                }
                return null;
            default:
                return null;
        }
    }

    @Override // u7.b
    public final boolean r() {
        String language;
        tg0.i iVarE = tg0.i.e();
        i.b(iVarE, "LanguageManager.getInstance()");
        Locale localeC = iVarE.c();
        if (localeC != null && (language = localeC.getLanguage()) != null) {
            Locale locale = Locale.ROOT;
            i.b(locale, "Locale.ROOT");
            String lowerCase = language.toLowerCase(locale);
            i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            if ("ar".equals(lowerCase)) {
                return true;
            }
        }
        return false;
    }

    @Override // u7.b
    public final void t(@Nullable Context context, boolean z10) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        if (context == null || (sharedPreferences = context.getSharedPreferences("CustomFontSPConfig", 0)) == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putBoolean(this.f16417f, z10);
        editorEdit.apply();
    }
}
