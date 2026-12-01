package com.taobao.orange.candidate;

import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class HashCompare extends DefCandidateCompare {
    private static final String TAG = "HashCompare";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Pattern f48979p = Pattern.compile("\\d+");

    @Override // com.taobao.orange.candidate.DefCandidateCompare, com.taobao.orange.ICandidateCompare
    public boolean equals(String str, String str2) {
        Matcher matcher = f48979p.matcher(str2);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            arrayList.add(Integer.valueOf(Integer.parseInt(matcher.group())));
        }
        if (arrayList.size() != 3) {
            throw new IllegalArgumentException("did_hash candidate format is illegal");
        }
        long jHash = OrangeUtils.hash(str) % ((long) ((Integer) arrayList.get(0)).intValue());
        if (OLog.isPrintLog(0)) {
            OLog.v(TAG, "equals", "mod", Long.valueOf(jHash));
        }
        return jHash >= ((long) ((Integer) arrayList.get(1)).intValue()) && jHash <= ((long) ((Integer) arrayList.get(2)).intValue());
    }
}
