package com.taobao.android.launcher.statistics.common.processes;

import androidx.core.os.l;
import com.taobao.analysis.v3.Constants;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class Status extends ProcFile {
    private Status(String str) throws IOException {
        super(str);
    }

    public static Status get(int i12) throws IOException {
        Locale locale = Locale.ENGLISH;
        return new Status(l.c(i12, "/proc/", "/status"));
    }

    public int getGid() {
        try {
            return Integer.parseInt(getValue("Gid").split("\\s+")[0]);
        } catch (Exception unused) {
            return -1;
        }
    }

    public int getUid() {
        try {
            return Integer.parseInt(getValue("Uid").split("\\s+")[0]);
        } catch (Exception unused) {
            return -1;
        }
    }

    public String getValue(String str) {
        for (String str2 : this.content.split("\n")) {
            if (str2.startsWith(str + Constants.Symbol.COLON)) {
                return str2.split(str + Constants.Symbol.COLON)[1].trim();
            }
        }
        return null;
    }
}
