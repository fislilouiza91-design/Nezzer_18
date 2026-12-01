package com.alibaba.aliexpress.android.search.core.net.datasource.page;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface IPager extends Serializable {
    int getCurrentIndex();

    int getCurrentPage();

    int getNextPageNum();

    int getNextStartIndex();

    int getPageNum();

    int getPageSize();

    int getTotalNum();

    boolean hasNextPage();

    void increasePage();

    void reset();

    void setCurrentIndex(int i10);

    void setFinished();

    void setNotFinished();

    void setPageSize(int i10);

    void setTotalNum(int i10);
}
