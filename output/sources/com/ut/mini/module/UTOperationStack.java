package com.ut.mini.module;

import android.text.TextUtils;
import java.util.List;
import java.util.Vector;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class UTOperationStack {
    private static final String DEFAULT_SEPARATOR = ",";
    private static final int MAX_HISTORY_AMOUNT = 1000;
    private static UTOperationStack s_instance = new UTOperationStack();
    private List<String> mActionHistory = new Vector();
    private int mHistoryAmount = 1000;

    private UTOperationStack() {
    }

    public static UTOperationStack getInstance() {
        return s_instance;
    }

    public void addAction(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mActionHistory.size() >= this.mHistoryAmount) {
            this.mActionHistory.remove(0);
        }
        this.mActionHistory.add(str);
    }

    public void clear() {
        List<String> list = this.mActionHistory;
        if (list != null) {
            list.clear();
        }
    }

    public String getOperationHistory(int i12, String str) {
        StringBuffer stringBuffer = new StringBuffer(500);
        if (TextUtils.isEmpty(str)) {
            str = ",";
        }
        if (i12 <= 0) {
            return null;
        }
        boolean z12 = true;
        if (i12 >= this.mActionHistory.size()) {
            for (String str2 : this.mActionHistory) {
                if (!z12) {
                    stringBuffer.append(str);
                }
                stringBuffer.append(str2);
                z12 = false;
            }
        } else {
            int size = (this.mActionHistory.size() - i12) - 1;
            int i13 = size;
            while (size < this.mActionHistory.size()) {
                String str3 = this.mActionHistory.get(i13);
                if (!TextUtils.isEmpty(str3)) {
                    if (!z12) {
                        stringBuffer.append(str);
                    }
                    stringBuffer.append(str3);
                    z12 = false;
                }
                i13++;
            }
        }
        return stringBuffer.toString();
    }
}
