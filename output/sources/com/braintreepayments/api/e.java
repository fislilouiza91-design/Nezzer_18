package com.braintreepayments.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends m2.b {
    @Override // m2.b
    public final void migrate(@NonNull o2.b bVar) {
        bVar.b("ALTER TABLE `analytics_event` ADD COLUMN `is_vault` INTEGER NOT NULL DEFAULT 0");
    }
}
