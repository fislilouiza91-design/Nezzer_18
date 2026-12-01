package com.taobao.android.launcher.statistics.common.processes;

import androidx.room.j;
import aq0.a0;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class Thread extends ProcFile {
    public final String name;
    public final int tid;

    private Thread(int i12, String str) throws IOException {
        super(str);
        this.tid = i12;
        this.name = this.content.trim();
    }

    public static Thread get(int i12, int i13) throws IOException {
        Locale locale = Locale.ENGLISH;
        return new Thread(i13, j.d(i12, "/proc/", i13, "/task/", "/comm"));
    }

    @Override // java.io.File
    public String toString() {
        StringBuilder sb2 = new StringBuilder("[tid:");
        sb2.append(this.tid);
        sb2.append(", name:\"");
        return a0.b(sb2, this.name, "\"]");
    }
}
