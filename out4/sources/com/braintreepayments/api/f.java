package com.braintreepayments.api;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.facebook.AuthenticationTokenClaims;
import com.taobao.accs.connection.ConnectionServiceManager;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Entity(tableName = "analytics_event")
public final class f {

    @NotNull
    public final String a;

    @ColumnInfo(name = "paypal_context_id")
    @Nullable
    public final String b;

    @ColumnInfo(name = "link_type")
    @Nullable
    public final String c;
    public final long d;

    @ColumnInfo(defaultValue = ConnectionServiceManager.TYPE_NONE, name = "venmo_installed")
    public final boolean e;

    @ColumnInfo(defaultValue = ConnectionServiceManager.TYPE_NONE, name = "is_vault")
    public final boolean f;

    @PrimaryKey(autoGenerate = true)
    @JvmField
    @ColumnInfo(name = "_id")
    public long g;

    public f(@NotNull String str, @Nullable String str2, @Nullable String str3, long j, boolean z, boolean z2) {
        kotlin.jvm.internal.i.f(str, AuthenticationTokenClaims.JSON_KEY_NAME);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = z;
        this.f = z2;
    }
}
