package com.aliexpress.android.aeflash.reach;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Entity(tableName = "trrule_consume")
public class TRRuleConsumedTime {

    @NonNull
    @PrimaryKey
    String activityId;
    public int consumedFreq;
    public long consumedTime;

    public TRRuleConsumedTime(String str, int i12, long j12) {
        this.activityId = str;
        this.consumedFreq = i12;
        this.consumedTime = j12;
    }
}
