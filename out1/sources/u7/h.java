package u7;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import com.alibaba.aliexpress.aeui.iconfont.AEFontType;
import com.alibaba.aliexpress.aeui.iconfont.AEUSCustomFontName;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.aliexpress.app.AEApp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16449f = "tt_norms_pro_trial_normal.ttf";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f16450g = "tt_norms_pro_trial_medium.ttf";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f16451h = "tt_norms_pro_trial_demibold.ttf";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f16452i = "tt_norms_pro_trial_bold.ttf";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f16453j = "https://assets.aliexpress-media.com/g/nativejs-lab/nativejs-resources/0.1.10/ttfFont.zip";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f16454k = "kr";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Boolean f16455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Boolean f16456m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashSet<String> f16457n;

    public h() {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("en");
        hashSet.add("es");
        hashSet.add("fr");
        hashSet.add("pt");
        hashSet.add("in");
        s6.a.b(hashSet, "tr", "it", "de", "pl");
        s6.a.b(hashSet, "nl", "vi", "uk", "ru");
        this.f16457n = hashSet;
        new LinkedHashMap();
        new LinkedHashMap();
    }

    @Override // u7.b
    public final void b(@NotNull ArrayList arrayList) {
        i.g(arrayList, VerifyEntryActivity.SCENE_LIST);
        arrayList.add(this.f16449f);
        arrayList.add(this.f16450g);
        arrayList.add(this.f16451h);
        arrayList.add(this.f16452i);
    }

    @Override // u7.b
    public final void c(@Nullable Context context) {
        l lVar;
        if (this.f16456m == null) {
            try {
                String strK = k("tt_pre_download_control");
                if (strK != null) {
                    if ("true".equals(strK)) {
                        this.f16456m = Boolean.TRUE;
                    }
                    lVar = l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
        if (this.f16456m == null) {
            this.f16456m = Boolean.FALSE;
        }
        Boolean bool = this.f16456m;
        if (bool == null) {
            i.m();
            throw null;
        }
        if (bool.booleanValue()) {
            super.c(context);
        }
    }

    @Override // u7.b
    public final boolean e() {
        if (this.f16455l == null) {
            AEApp aEApp = com.aidc.immortal.a.f6247a;
            SharedPreferences sharedPreferences = aEApp != null ? aEApp.getSharedPreferences("CustomFontSPConfig", 0) : null;
            this.f16455l = Boolean.valueOf(sharedPreferences != null ? sharedPreferences.getBoolean("tt_downloadStatus", false) : false);
        }
        if (this.f16455l == null) {
            this.f16455l = Boolean.FALSE;
        }
        Boolean bool = this.f16455l;
        if (bool != null) {
            return bool.booleanValue();
        }
        i.m();
        throw null;
    }

    @Override // u7.b
    @NotNull
    public final String f() {
        return this.f16453j;
    }

    @Override // u7.b
    @NotNull
    public final String g() {
        return "ttf";
    }

    @Override // u7.b
    @NotNull
    public final String i() {
        return "TT Norms Pro";
    }

    @Override // u7.b
    @NotNull
    public final String j() {
        return this.f16449f;
    }

    @Override // u7.b
    @NotNull
    public final String m() {
        return "tt_allow_remote";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // u7.b
    @Nullable
    public final Typeface o(@Nullable Context context, int i10, @NotNull String str) {
        i.g(str, "type");
        switch (str.hashCode()) {
            case -1078030475:
                if (str.equals("medium")) {
                    return x(context, i10, AEUSCustomFontName.US_CUSTOM_FONT_MEDIUM);
                }
                return null;
            case 3029637:
                if (!str.equals(AEFontType.FONT_FAMILY_BOLD)) {
                    return null;
                }
                return x(context, i10, AEUSCustomFontName.US_CUSTOM_FONT_BOLD);
            case 3559065:
                if (!str.equals(AEFontType.FONT_FAMILY_THIN)) {
                    return null;
                }
                return x(context, i10, AEUSCustomFontName.US_CUSTOM_FONT_NORMAL);
            case 93818879:
                if (!str.equals(AEFontType.FONT_FAMILY_BLACK)) {
                    return null;
                }
                return x(context, i10, AEUSCustomFontName.US_CUSTOM_FONT_BOLD);
            case 102970646:
                if (!str.equals(AEFontType.FONT_FAMILY_LIGHT)) {
                    return null;
                }
                return x(context, i10, AEUSCustomFontName.US_CUSTOM_FONT_NORMAL);
            case 1086463900:
                if (!str.equals(AEFontType.FONT_FAMILY_REGULAR)) {
                    return null;
                }
                return x(context, i10, AEUSCustomFontName.US_CUSTOM_FONT_NORMAL);
            case 1223860979:
                if (str.equals(AEFontType.FONT_FAMILY_SEMI_BOlD)) {
                    return x(context, i10, AEUSCustomFontName.US_CUSTOM_FONT_DEMI_BOLD);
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
            String country = localeC.getCountry();
            if (country != null) {
                i.b(locale, "Locale.ROOT");
                String lowerCase2 = country.toLowerCase(locale);
                i.e(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                if (!this.f16454k.equals(lowerCase2) && this.f16457n.contains(lowerCase)) {
                    return true;
                }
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
        editorEdit.putBoolean("tt_downloadStatus", z10);
        editorEdit.apply();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Typeface x(Context context, int i10, String str) {
        if (context == null) {
            return null;
        }
        int iD = b.d(i10);
        switch (str.hashCode()) {
            case -1951492777:
                if (str.equals(AEUSCustomFontName.US_CUSTOM_FONT_BOLD)) {
                    return p(context, iD, this.f16452i);
                }
                return null;
            case -32267340:
                if (str.equals(AEUSCustomFontName.US_CUSTOM_FONT_DEMI_BOLD)) {
                    return p(context, iD, this.f16451h);
                }
                return null;
            case 1821605319:
                if (str.equals(AEUSCustomFontName.US_CUSTOM_FONT_MEDIUM)) {
                    return p(context, iD, this.f16450g);
                }
                return null;
            case 1859889977:
                if (str.equals(AEUSCustomFontName.US_CUSTOM_FONT_NORMAL)) {
                    return p(context, iD, this.f16449f);
                }
                return null;
            default:
                return null;
        }
    }
}
