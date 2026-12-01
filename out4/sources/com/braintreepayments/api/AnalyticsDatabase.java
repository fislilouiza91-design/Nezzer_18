package com.braintreepayments.api;

import androidx.room.AutoMigration;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Database(autoMigrations = {@AutoMigration(from = 1, to = 2), @AutoMigration(from = 2, to = 3), @AutoMigration(from = 3, to = 4), @AutoMigration(from = 4, to = 5)}, entities = {f.class}, version = 5)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/braintreepayments/api/AnalyticsDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "a", "BraintreeCore_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class AnalyticsDatabase extends RoomDatabase {

    @NotNull
    public static final a a = new a();

    @Nullable
    public static volatile AnalyticsDatabase b;

    public static final class a {
    }

    @NotNull
    public abstract g a();
}
