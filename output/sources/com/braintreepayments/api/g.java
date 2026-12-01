package com.braintreepayments.api;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Dao
public interface g {
    @Insert
    void a(@NotNull f fVar);

    @Query("SELECT * FROM analytics_event")
    @NotNull
    ArrayList b();

    @Delete
    void c(@NotNull List<? extends f> list);
}
