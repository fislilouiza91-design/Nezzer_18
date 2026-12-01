package androidx.credentials.provider;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.slice.Slice;
import android.app.slice.SliceItem;
import android.app.slice.SliceSpec;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(26)
@SourceDebugExtension({"SMAP\nPublicKeyCredentialEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublicKeyCredentialEntry.kt\nandroidx/credentials/provider/PublicKeyCredentialEntry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,440:1\n1#2:441\n*E\n"})
public final class a1 extends i0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final CharSequence f2167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final CharSequence f2168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final CharSequence f2169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final PendingIntent f2170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Icon f2171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final Instant f2172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2173i;

    @RequiresApi(28)
    @SourceDebugExtension({"SMAP\nPublicKeyCredentialEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublicKeyCredentialEntry.kt\nandroidx/credentials/provider/PublicKeyCredentialEntry$Api28Impl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,440:1\n1855#2,2:441\n*S KotlinDebug\n*F\n+ 1 PublicKeyCredentialEntry.kt\nandroidx/credentials/provider/PublicKeyCredentialEntry$Api28Impl\n*L\n250#1:441,2\n*E\n"})
    public static final class a {
        @JvmStatic
        @SuppressLint({"WrongConstant"})
        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static final a1 a(@NotNull Slice slice) {
            List<SliceItem> items = slice.getItems();
            kotlin.jvm.internal.i.e(items, "slice.items");
            CharSequence text = null;
            CharSequence text2 = null;
            CharSequence text3 = null;
            CharSequence text4 = null;
            PendingIntent action = null;
            Icon icon = null;
            Instant instantOfEpochMilli = null;
            boolean z10 = false;
            for (SliceItem sliceItem : items) {
                if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_TYPE_DISPLAY_NAME")) {
                    text4 = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_USER_NAME")) {
                    text2 = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_CREDENTIAL_TYPE_DISPLAY_NAME")) {
                    text3 = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_PROFILE_ICON")) {
                    icon = sliceItem.getIcon();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_PENDING_INTENT")) {
                    action = sliceItem.getAction();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_OPTION_ID")) {
                    text = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_LAST_USED_TIME_MILLIS")) {
                    instantOfEpochMilli = Instant.ofEpochMilli(sliceItem.getLong());
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_ALLOWED")) {
                    if (kotlin.jvm.internal.i.a(sliceItem.getText(), "true")) {
                        z10 = true;
                    }
                } else if (!sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_SELECT_FROM_OPTION")) {
                    sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_DEFAULT_ICON_RES_ID");
                }
            }
            try {
                kotlin.jvm.internal.i.c(text2);
                kotlin.jvm.internal.i.c(text4);
                kotlin.jvm.internal.i.c(action);
                kotlin.jvm.internal.i.c(icon);
                Bundle bundle = new Bundle();
                kotlin.jvm.internal.i.c(text);
                String string = text.toString();
                kotlin.jvm.internal.i.f(string, "id");
                return new a1(text2, text3, text4, action, icon, instantOfEpochMilli, z10, new e0(bundle, string, "{\"dummy_key\":\"dummy_value\"}"));
            } catch (Exception e10) {
                e10.getMessage();
                return null;
            }
        }

        @JvmStatic
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        @NotNull
        public static final Slice b(@NotNull a1 a1Var) {
            Instant instant = a1Var.f2172h;
            Icon icon = a1Var.f2171g;
            Slice.Builder builderAddText = new Slice.Builder(Uri.EMPTY, new SliceSpec(a1Var.f2184a, 1)).addText(a1Var.f2169e, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_TYPE_DISPLAY_NAME")).addText(a1Var.f2167c, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_USER_NAME")).addText(a1Var.f2168d, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_CREDENTIAL_TYPE_DISPLAY_NAME")).addText(a1Var.f2173i ? "true" : "false", null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_ALLOWED"));
            z zVar = a1Var.f2185b;
            Slice.Builder builderAddIcon = builderAddText.addText(zVar.f2207a, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_OPTION_ID")).addIcon(icon, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_PROFILE_ICON"));
            try {
                if (icon.getResId() == 2131232413) {
                    builderAddIcon.addInt(1, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_DEFAULT_ICON_RES_ID"));
                }
            } catch (IllegalStateException unused) {
            }
            if (zVar.f2209c.getBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED")) {
                builderAddIcon.addInt(1, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_SELECT_FROM_OPTION"));
            }
            if (instant != null) {
                builderAddIcon.addLong(instant.toEpochMilli(), null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_LAST_USED_TIME_MILLIS"));
            }
            builderAddIcon.addAction(a1Var.f2170f, new Slice.Builder(builderAddIcon).addHints(Collections.singletonList("androidx.credentials.provider.credentialEntry.SLICE_HINT_PENDING_INTENT")).build(), null);
            Slice sliceBuild = builderAddIcon.build();
            kotlin.jvm.internal.i.e(sliceBuild, "sliceBuilder.build()");
            return sliceBuild;
        }
    }

    public a1(@NotNull CharSequence charSequence, @Nullable CharSequence charSequence2, @NotNull CharSequence charSequence3, @NotNull PendingIntent pendingIntent, @NotNull Icon icon, @Nullable Instant instant, boolean z10, @NotNull e0 e0Var) {
        super("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", e0Var);
        this.f2167c = charSequence;
        this.f2168d = charSequence2;
        this.f2169e = charSequence3;
        this.f2170f = pendingIntent;
        this.f2171g = icon;
        this.f2172h = instant;
        this.f2173i = z10;
        if (charSequence.length() <= 0) {
            throw new IllegalArgumentException("username must not be empty");
        }
        if (charSequence3.length() <= 0) {
            throw new IllegalArgumentException("typeDisplayName must not be empty");
        }
    }
}
