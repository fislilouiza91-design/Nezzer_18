package com.taobao.android.launcher.statistics.common.processes;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.os.l;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class Statm extends ProcFile {
    public final String[] fields;

    private Statm(String str) throws IOException {
        super(str);
        this.fields = this.content.split("\\s+");
    }

    public static Statm get(int i12) throws IOException {
        Locale locale = Locale.ENGLISH;
        return new Statm(l.c(i12, "/proc/", "/statm"));
    }

    public long getResidentSetSize() {
        return Long.parseLong(this.fields[1]) * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
    }

    public long getSize() {
        return Long.parseLong(this.fields[0]) * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
    }
}
