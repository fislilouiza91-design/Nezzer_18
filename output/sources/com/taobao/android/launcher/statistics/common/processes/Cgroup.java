package com.taobao.android.launcher.statistics.common.processes;

import androidx.core.os.l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class Cgroup extends ProcFile {
    public final ArrayList<ControlGroup> groups;

    private Cgroup(String str) throws IOException {
        super(str);
        String[] strArrSplit = this.content.split("\n");
        this.groups = new ArrayList<>();
        for (String str2 : strArrSplit) {
            try {
                this.groups.add(new ControlGroup(str2));
            } catch (Exception unused) {
            }
        }
    }

    public static Cgroup get(int i12) throws IOException {
        Locale locale = Locale.ENGLISH;
        return new Cgroup(l.c(i12, "/proc/", "/cgroup"));
    }

    public ControlGroup getGroup(String str) {
        for (ControlGroup controlGroup : this.groups) {
            for (String str2 : controlGroup.subsystems.split(",")) {
                if (str2.equals(str)) {
                    return controlGroup;
                }
            }
        }
        return null;
    }
}
