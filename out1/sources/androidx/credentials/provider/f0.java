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
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(26)
@SourceDebugExtension({"SMAP\nCreateEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateEntry.kt\nandroidx/credentials/provider/CreateEntry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,487:1\n1#2:488\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CharSequence f2177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final PendingIntent f2178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Icon f2179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final CharSequence f2180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Instant f2181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Map<String, Integer> f2182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2183g;

    @RequiresApi(28)
    @SourceDebugExtension({"SMAP\nCreateEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateEntry.kt\nandroidx/credentials/provider/CreateEntry$Api28Impl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,487:1\n1855#2,2:488\n1855#2,2:490\n215#3,2:492\n*S KotlinDebug\n*F\n+ 1 CreateEntry.kt\nandroidx/credentials/provider/CreateEntry$Api28Impl\n*L\n347#1:488,2\n388#1:490,2\n404#1:492,2\n*E\n"})
    public static final class a {
        @JvmStatic
        @Nullable
        public static final Bundle a(@NotNull Map<String, Integer> map) {
            kotlin.jvm.internal.i.f(map, "credentialCountInformationMap");
            Bundle bundle = new Bundle();
            boolean z10 = false;
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    String key = entry.getKey();
                    Integer value = entry.getValue();
                    kotlin.jvm.internal.i.c(value);
                    bundle.putInt(key, value.intValue());
                    z10 = true;
                }
            }
            if (z10) {
                return bundle;
            }
            return null;
        }

        @JvmStatic
        @SuppressLint({"WrongConstant"})
        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static final f0 b(@NotNull Slice slice) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<SliceItem> items = slice.getItems();
            kotlin.jvm.internal.i.e(items, "slice.items");
            Map mapC = linkedHashMap;
            CharSequence text = null;
            PendingIntent action = null;
            Icon icon = null;
            CharSequence text2 = null;
            Instant instantOfEpochMilli = null;
            boolean z10 = false;
            for (SliceItem sliceItem : items) {
                if (sliceItem.hasHint("androidx.credentials.provider.createEntry.SLICE_HINT_USER_PROVIDER_ACCOUNT_NAME")) {
                    text = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.createEntry.SLICE_HINT_PROFILE_ICON")) {
                    icon = sliceItem.getIcon();
                } else if (sliceItem.hasHint("androidx.credentials.provider.createEntry.SLICE_HINT_PENDING_INTENT")) {
                    action = sliceItem.getAction();
                } else if (sliceItem.hasHint("androidx.credentials.provider.createEntry.SLICE_HINT_CREDENTIAL_COUNT_INFORMATION")) {
                    Bundle bundle = sliceItem.getBundle();
                    HashMap map = new HashMap();
                    if (bundle != null) {
                        Set<String> setKeySet = bundle.keySet();
                        kotlin.jvm.internal.i.e(setKeySet, "bundle.keySet()");
                        for (String str : setKeySet) {
                            try {
                                kotlin.jvm.internal.i.e(str, "it");
                                map.put(str, Integer.valueOf(bundle.getInt(str)));
                            } catch (Exception e10) {
                                e10.getMessage();
                            }
                        }
                    }
                    mapC = kotlin.jvm.internal.p.c(map);
                } else if (sliceItem.hasHint("androidx.credentials.provider.createEntry.SLICE_HINT_LAST_USED_TIME_MILLIS")) {
                    instantOfEpochMilli = Instant.ofEpochMilli(sliceItem.getLong());
                } else if (sliceItem.hasHint("androidx.credentials.provider.createEntry.SLICE_HINT_NOTE")) {
                    text2 = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.createEntry.SLICE_HINT_LAST_USED_TIME_MILLIS")) {
                    instantOfEpochMilli = Instant.ofEpochMilli(sliceItem.getLong());
                } else if (sliceItem.hasHint("androidx.credentials.provider.createEntry.SLICE_HINT_AUTO_SELECT_ALLOWED") && kotlin.jvm.internal.i.a(sliceItem.getText(), "true")) {
                    z10 = true;
                }
            }
            try {
                kotlin.jvm.internal.i.c(text);
                kotlin.jvm.internal.i.c(action);
                return new f0(text, action, icon, text2, instantOfEpochMilli, mapC, z10);
            } catch (Exception e11) {
                e11.getMessage();
                return null;
            }
        }

        @JvmStatic
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        @NotNull
        public static final Slice c(@NotNull f0 f0Var) {
            Icon icon = f0Var.f2179c;
            Instant instant = f0Var.f2181e;
            Slice.Builder builder = new Slice.Builder(Uri.EMPTY, new SliceSpec("CreateEntry", 1));
            String str = f0Var.f2183g ? "true" : "false";
            builder.addText(f0Var.f2177a, null, kotlin.collections.q.b("androidx.credentials.provider.createEntry.SLICE_HINT_USER_PROVIDER_ACCOUNT_NAME"));
            if (instant != null) {
                builder.addLong(instant.toEpochMilli(), null, kotlin.collections.q.b("androidx.credentials.provider.createEntry.SLICE_HINT_LAST_USED_TIME_MILLIS"));
            }
            CharSequence charSequence = f0Var.f2180d;
            if (charSequence != null) {
                builder.addText(charSequence, null, kotlin.collections.q.b("androidx.credentials.provider.createEntry.SLICE_HINT_NOTE"));
            }
            if (icon != null) {
                builder.addIcon(icon, null, kotlin.collections.q.b("androidx.credentials.provider.createEntry.SLICE_HINT_PROFILE_ICON"));
            }
            Map<String, Integer> map = f0Var.f2182f;
            if (a(map) != null) {
                builder.addBundle(a(map), null, kotlin.collections.q.b("androidx.credentials.provider.createEntry.SLICE_HINT_CREDENTIAL_COUNT_INFORMATION"));
            }
            builder.addAction(f0Var.f2178b, new Slice.Builder(builder).addHints(Collections.singletonList("androidx.credentials.provider.createEntry.SLICE_HINT_PENDING_INTENT")).build(), null).addText(str, null, kotlin.collections.q.b("androidx.credentials.provider.createEntry.SLICE_HINT_AUTO_SELECT_ALLOWED"));
            Slice sliceBuild = builder.build();
            kotlin.jvm.internal.i.e(sliceBuild, "sliceBuilder.build()");
            return sliceBuild;
        }
    }

    public f0(@NotNull CharSequence charSequence, @NotNull PendingIntent pendingIntent, @Nullable Icon icon, @Nullable CharSequence charSequence2, @Nullable Instant instant, @NotNull Map<String, Integer> map, boolean z10) {
        kotlin.jvm.internal.i.f(map, "credentialCountInformationMap");
        this.f2177a = charSequence;
        this.f2178b = pendingIntent;
        this.f2179c = icon;
        this.f2180d = charSequence2;
        this.f2181e = instant;
        this.f2182f = map;
        this.f2183g = z10;
        if (charSequence.length() <= 0) {
            throw new IllegalArgumentException("accountName must not be empty");
        }
        if (charSequence2 != null && charSequence2.length() > 300) {
            throw new IllegalArgumentException("Description must follow a limit of 300 characters.");
        }
    }
}
