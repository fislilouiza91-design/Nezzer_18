package com.facebook.appevents.internal;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.p;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {

    @Nullable
    public final Long a;

    @Nullable
    public Long b;

    @NotNull
    public UUID c;
    public int d;

    @Nullable
    public Long e;

    @Nullable
    public m f;

    public k(Long l, Long l2) {
        UUID uuidRandomUUID = UUID.randomUUID();
        kotlin.jvm.internal.i.e(uuidRandomUUID, "randomUUID()");
        this.a = l;
        this.b = l2;
        this.c = uuidRandomUUID;
    }

    public final void a() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(p.a()).edit();
        Long l = this.a;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", l == null ? 0L : l.longValue());
        Long l2 = this.b;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l2 != null ? l2.longValue() : 0L);
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.d);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", this.c.toString());
        editorEdit.apply();
        m mVar = this.f;
        if (mVar == null || mVar == null) {
            return;
        }
        SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(p.a()).edit();
        editorEdit2.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", mVar.a);
        editorEdit2.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", mVar.b);
        editorEdit2.apply();
    }
}
