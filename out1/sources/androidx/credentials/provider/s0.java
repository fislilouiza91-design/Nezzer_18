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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(26)
@SourceDebugExtension({"SMAP\nPasswordCredentialEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordCredentialEntry.kt\nandroidx/credentials/provider/PasswordCredentialEntry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,450:1\n1#2:451\n*E\n"})
public final class s0 extends i0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final CharSequence f2197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final CharSequence f2198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final CharSequence f2199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final PendingIntent f2200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final Instant f2201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Icon f2202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2203i;

    @RequiresApi(28)
    @SourceDebugExtension({"SMAP\nPasswordCredentialEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordCredentialEntry.kt\nandroidx/credentials/provider/PasswordCredentialEntry$Api28Impl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,450:1\n1855#2,2:451\n*S KotlinDebug\n*F\n+ 1 PasswordCredentialEntry.kt\nandroidx/credentials/provider/PasswordCredentialEntry$Api28Impl\n*L\n249#1:451,2\n*E\n"})
    public static final class a {
        @JvmStatic
        @SuppressLint({"WrongConstant"})
        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static final s0 a(@NotNull Slice slice) {
            Set setM0;
            List<SliceItem> items = slice.getItems();
            kotlin.jvm.internal.i.e(items, "slice.items");
            CharSequence text = null;
            CharSequence text2 = null;
            CharSequence text3 = null;
            CharSequence text4 = null;
            PendingIntent action = null;
            Instant instantOfEpochMilli = null;
            Icon icon = null;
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
                ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.credentials.BUNDLE_KEY_ALLOWED_USER_IDS");
                if (stringArrayList == null || (setM0 = kotlin.collections.y.m0(stringArrayList)) == null) {
                    setM0 = EmptySet.INSTANCE;
                }
                kotlin.jvm.internal.i.f(setM0, "allowedUserIds");
                return new s0(text2, text3, text4, action, instantOfEpochMilli, icon, z10, new d0(bundle, string, "android.credentials.TYPE_PASSWORD_CREDENTIAL"));
            } catch (Exception e10) {
                e10.getMessage();
                return null;
            }
        }

        @JvmStatic
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        @NotNull
        public static final Slice b(@NotNull s0 s0Var) {
            Instant instant = s0Var.f2201g;
            Icon icon = s0Var.f2202h;
            Slice.Builder builderAddText = new Slice.Builder(Uri.EMPTY, new SliceSpec(s0Var.f2184a, 1)).addText(s0Var.f2199e, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_TYPE_DISPLAY_NAME")).addText(s0Var.f2197c, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_USER_NAME")).addText(s0Var.f2198d, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_CREDENTIAL_TYPE_DISPLAY_NAME")).addText(s0Var.f2203i ? "true" : "false", null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_ALLOWED"));
            z zVar = s0Var.f2185b;
            Slice.Builder builderAddIcon = builderAddText.addText(zVar.f2207a, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_OPTION_ID")).addIcon(icon, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_PROFILE_ICON"));
            try {
                if (icon.getResId() == 2131232414) {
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
            builderAddIcon.addAction(s0Var.f2200f, new Slice.Builder(builderAddIcon).addHints(Collections.singletonList("androidx.credentials.provider.credentialEntry.SLICE_HINT_PENDING_INTENT")).build(), null);
            Slice sliceBuild = builderAddIcon.build();
            kotlin.jvm.internal.i.e(sliceBuild, "sliceBuilder.build()");
            return sliceBuild;
        }
    }

    public s0(@NotNull CharSequence charSequence, @Nullable CharSequence charSequence2, @NotNull CharSequence charSequence3, @NotNull PendingIntent pendingIntent, @Nullable Instant instant, @NotNull Icon icon, boolean z10, @NotNull d0 d0Var) {
        super("android.credentials.TYPE_PASSWORD_CREDENTIAL", d0Var);
        this.f2197c = charSequence;
        this.f2198d = charSequence2;
        this.f2199e = charSequence3;
        this.f2200f = pendingIntent;
        this.f2201g = instant;
        this.f2202h = icon;
        this.f2203i = z10;
        if (charSequence.length() <= 0) {
            throw new IllegalArgumentException("username must not be empty");
        }
    }
}
