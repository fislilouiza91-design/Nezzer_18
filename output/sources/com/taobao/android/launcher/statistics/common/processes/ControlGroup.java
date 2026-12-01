package com.taobao.android.launcher.statistics.common.processes;

import com.taobao.analysis.v3.Constants;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ControlGroup {
    public final String group;
    public final int id;
    public final String subsystems;

    public ControlGroup(String str) throws IndexOutOfBoundsException, NumberFormatException {
        String[] strArrSplit = str.split(Constants.Symbol.COLON);
        this.id = Integer.parseInt(strArrSplit[0]);
        this.subsystems = strArrSplit[1];
        this.group = strArrSplit[2];
    }

    public String toString() {
        Locale locale = Locale.ENGLISH;
        return this.id + Constants.Symbol.COLON + this.subsystems + Constants.Symbol.COLON + this.group;
    }
}
