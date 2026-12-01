package com.taobao.android.launcher.statistics.common.processes;

import androidx.room.j;
import aq0.a0;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class Thread extends ProcFile {
    public final String name;
    public final int tid;

    private Thread(int i, String str) throws IOException {
        super(str);
        this.tid = i;
        this.name = this.content.trim();
    }

    public static Thread get(int i, int i2) throws IOException {
        Locale locale = Locale.ENGLISH;
        return new Thread(i2, j.d(i, "/proc/", i2, "/task/", "/comm"));
    }

    @Override // java.io.File
    public String toString() {
        StringBuilder sb = new StringBuilder("[tid:");
        sb.append(this.tid);
        sb.append(", name:\"");
        return a0.b(sb, this.name, "\"]");
    }
}
