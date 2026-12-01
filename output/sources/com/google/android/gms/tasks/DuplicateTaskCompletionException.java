package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.abilitykit.AKBaseAbility;
import xi1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, @Nullable Throwable th2) {
        super(str, th2);
    }

    @NonNull
    public static IllegalStateException of(@NonNull g<?> gVar) {
        String strConcat;
        if (!gVar.n()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excJ = gVar.j();
        if (excJ != null) {
            strConcat = AKBaseAbility.CALLBACK_FAILURE;
        } else if (gVar.o()) {
            strConcat = "result ".concat(String.valueOf(gVar.k()));
        } else {
            strConcat = gVar.m() ? "cancellation" : "unknown issue";
        }
        return new DuplicateTaskCompletionException("Complete with: ".concat(strConcat), excJ);
    }
}
