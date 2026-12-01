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
@SourceDebugExtension({"SMAP\nCustomCredentialEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomCredentialEntry.kt\nandroidx/credentials/provider/CustomCredentialEntry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,458:1\n1#2:459\n*E\n"})
public final class r0 extends i0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f2189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final CharSequence f2190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final PendingIntent f2191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final CharSequence f2193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final CharSequence f2194h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Icon f2195i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final Instant f2196j;

    @RequiresApi(28)
    @SourceDebugExtension({"SMAP\nCustomCredentialEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomCredentialEntry.kt\nandroidx/credentials/provider/CustomCredentialEntry$Api28Impl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,458:1\n1855#2,2:459\n*S KotlinDebug\n*F\n+ 1 CustomCredentialEntry.kt\nandroidx/credentials/provider/CustomCredentialEntry$Api28Impl\n*L\n243#1:459,2\n*E\n"})
    public static final class a {
        @JvmStatic
        @SuppressLint({"WrongConstant"})
        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static final r0 a(@NotNull Slice slice) {
            SliceSpec spec = slice.getSpec();
            kotlin.jvm.internal.i.c(spec);
            String type = spec.getType();
            kotlin.jvm.internal.i.e(type, "slice.spec!!.type");
            List<SliceItem> items = slice.getItems();
            kotlin.jvm.internal.i.e(items, "slice.items");
            CharSequence text = null;
            CharSequence text2 = null;
            PendingIntent action = null;
            CharSequence text3 = null;
            CharSequence text4 = null;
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
                kotlin.jvm.internal.i.c(action);
                kotlin.jvm.internal.i.c(icon);
                kotlin.jvm.internal.i.c(text);
                return new r0(type, text2, action, z10, text3, text4, icon, instantOfEpochMilli, new c0(new Bundle(), text.toString(), type));
            } catch (Exception e10) {
                e10.getMessage();
                return null;
            }
        }

        @JvmStatic
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        @NotNull
        public static final Slice b(@NotNull r0 r0Var) {
            Instant instant = r0Var.f2196j;
            Icon icon = r0Var.f2195i;
            Slice.Builder builderAddText = new Slice.Builder(Uri.EMPTY, new SliceSpec(r0Var.f2189c, 1)).addText(r0Var.f2194h, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_TYPE_DISPLAY_NAME")).addText(r0Var.f2190d, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_USER_NAME")).addText(r0Var.f2193g, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_CREDENTIAL_TYPE_DISPLAY_NAME")).addText(r0Var.f2192f ? "true" : "false", null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_ALLOWED"));
            z zVar = r0Var.f2185b;
            Slice.Builder builderAddIcon = builderAddText.addText(zVar.f2207a, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_OPTION_ID")).addIcon(icon, null, kotlin.collections.q.b("androidx.credentials.provider.credentialEntry.SLICE_HINT_PROFILE_ICON"));
            try {
                if (icon.getResId() == 2131232408) {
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
            builderAddIcon.addAction(r0Var.f2191e, new Slice.Builder(builderAddIcon).addHints(Collections.singletonList("androidx.credentials.provider.credentialEntry.SLICE_HINT_PENDING_INTENT")).build(), null);
            Slice sliceBuild = builderAddIcon.build();
            kotlin.jvm.internal.i.e(sliceBuild, "sliceBuilder.build()");
            return sliceBuild;
        }
    }

    public r0(@NotNull String str, @NotNull CharSequence charSequence, @NotNull PendingIntent pendingIntent, boolean z10, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3, @NotNull Icon icon, @Nullable Instant instant, @NotNull c0 c0Var) {
        super(str, c0Var);
        this.f2189c = str;
        this.f2190d = charSequence;
        this.f2191e = pendingIntent;
        this.f2192f = z10;
        this.f2193g = charSequence2;
        this.f2194h = charSequence3;
        this.f2195i = icon;
        this.f2196j = instant;
        if (str.length() <= 0) {
            throw new IllegalArgumentException("type must not be empty");
        }
        if (charSequence.length() <= 0) {
            throw new IllegalArgumentException("title must not be empty");
        }
    }

    @Override // androidx.credentials.provider.i0
    @NotNull
    public final String a() {
        return this.f2189c;
    }
}
