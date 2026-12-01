package com.ta.audid.store;

import com.ta.audid.utils.UtdidLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UtdidContentSqliteStore {
    public static final int MAX_LOG_COUNT = 4;
    private static UtdidContentSqliteStore mInstance;
    private List<UtdidContent> mUtdidContents = new ArrayList();

    private UtdidContentSqliteStore() {
    }

    public static synchronized UtdidContentSqliteStore getInstance() {
        try {
            if (mInstance == null) {
                mInstance = new UtdidContentSqliteStore();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mInstance;
    }

    public synchronized int delete(List<UtdidContent> list) {
        this.mUtdidContents.clear();
        return 1;
    }

    public synchronized List<UtdidContent> get(int i12) {
        return this.mUtdidContents;
    }

    public synchronized void insertStringList(List<String> list) {
        UtdidLogger.d();
        if (list != null && list.size() >= 1) {
            UtdidLogger.d("", "logs", Integer.valueOf(list.size()));
            this.mUtdidContents.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.mUtdidContents.add(new UtdidContent(it.next()));
            }
            return;
        }
        UtdidLogger.d("", "logs is empty");
    }
}
