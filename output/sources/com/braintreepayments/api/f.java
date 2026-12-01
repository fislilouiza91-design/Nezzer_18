package com.braintreepayments.api;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Entity(tableName = "analytics_event")
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f41119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ColumnInfo(name = "paypal_context_id")
    @Nullable
    public final String f41120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ColumnInfo(name = "link_type")
    @Nullable
    public final String f41121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f41122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @ColumnInfo(defaultValue = "0", name = "venmo_installed")
    public final boolean f41123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @ColumnInfo(defaultValue = "0", name = "is_vault")
    public final boolean f41124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @PrimaryKey(autoGenerate = true)
    @JvmField
    @ColumnInfo(name = "_id")
    public long f41125g;

    public f(@NotNull String name, @Nullable String str, @Nullable String str2, long j12, boolean z12, boolean z13) {
        kotlin.jvm.internal.i.f(name, "name");
        this.f41119a = name;
        this.f41120b = str;
        this.f41121c = str2;
        this.f41122d = j12;
        this.f41123e = z12;
        this.f41124f = z13;
    }
}
