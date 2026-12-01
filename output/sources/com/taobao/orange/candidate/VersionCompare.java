package com.taobao.orange.candidate;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class VersionCompare extends DefCandidateCompare {
    private static int compareVersion(String str, String str2) {
        if (str.equals(str2)) {
            return 0;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        int i12 = 0;
        int i13 = 0;
        while (i12 < iMin) {
            i13 = Integer.parseInt(strArrSplit[i12]) - Integer.parseInt(strArrSplit2[i12]);
            if (i13 != 0) {
                break;
            }
            i12++;
        }
        if (i13 != 0) {
            return i13 > 0 ? 1 : -1;
        }
        for (int i14 = i12; i14 < strArrSplit.length; i14++) {
            if (Integer.parseInt(strArrSplit[i14]) > 0) {
                return 1;
            }
        }
        while (i12 < strArrSplit2.length) {
            if (Integer.parseInt(strArrSplit2[i12]) > 0) {
                return -1;
            }
            i12++;
        }
        return 0;
    }

    @Override // com.taobao.orange.candidate.DefCandidateCompare, com.taobao.orange.ICandidateCompare
    public boolean equals(String str, String str2) {
        return str.equals(str2);
    }

    @Override // com.taobao.orange.candidate.DefCandidateCompare, com.taobao.orange.ICandidateCompare
    public boolean equalsNot(String str, String str2) {
        return !str.equals(str2);
    }

    @Override // com.taobao.orange.candidate.DefCandidateCompare, com.taobao.orange.ICandidateCompare
    public boolean fuzzy(String str, String str2) {
        return str.startsWith(str2);
    }

    @Override // com.taobao.orange.candidate.DefCandidateCompare, com.taobao.orange.ICandidateCompare
    public boolean fuzzyNot(String str, String str2) {
        return !str.startsWith(str2);
    }

    @Override // com.taobao.orange.candidate.DefCandidateCompare, com.taobao.orange.ICandidateCompare
    public boolean greater(String str, String str2) {
        return compareVersion(str, str2) == 1;
    }

    @Override // com.taobao.orange.candidate.DefCandidateCompare, com.taobao.orange.ICandidateCompare
    public boolean greaterEquals(String str, String str2) {
        return compareVersion(str, str2) != -1;
    }

    @Override // com.taobao.orange.candidate.DefCandidateCompare, com.taobao.orange.ICandidateCompare
    public boolean less(String str, String str2) {
        return compareVersion(str, str2) == -1;
    }

    @Override // com.taobao.orange.candidate.DefCandidateCompare, com.taobao.orange.ICandidateCompare
    public boolean lessEquals(String str, String str2) {
        return compareVersion(str, str2) != 1;
    }
}
