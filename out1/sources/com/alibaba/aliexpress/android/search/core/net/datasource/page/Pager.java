package com.alibaba.aliexpress.android.search.core.net.datasource.page;

import androidx.appcompat.widget.ActivityChooserView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Pager implements IPager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int DEFAULT_PAGE_SIZE = 10;
    private int totalNum = 0;
    private int currentPage = 0;
    private boolean finished = false;
    private int pageSize = 10;

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public int getCurrentIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1460001889")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1460001889", new Object[]{this})).intValue();
        }
        return -1;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public int getCurrentPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "763886094") ? ((Integer) iSurgeon.surgeon$dispatch("763886094", new Object[]{this})).intValue() : this.currentPage;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public int getNextPageNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1323105230") ? ((Integer) iSurgeon.surgeon$dispatch("-1323105230", new Object[]{this})).intValue() : this.currentPage + 1;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public int getNextStartIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1474470505")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1474470505", new Object[]{this})).intValue();
        }
        return -1;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public int getPageNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189024223")) {
            return ((Integer) iSurgeon.surgeon$dispatch("189024223", new Object[]{this})).intValue();
        }
        int i10 = this.totalNum;
        if (i10 <= 0) {
            return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }
        int i11 = this.pageSize;
        return i10 % i11 > 0 ? (i10 / i11) + 1 : i10 / i11;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public int getPageSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1377606058") ? ((Integer) iSurgeon.surgeon$dispatch("1377606058", new Object[]{this})).intValue() : this.pageSize;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public int getTotalNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-439442952") ? ((Integer) iSurgeon.surgeon$dispatch("-439442952", new Object[]{this})).intValue() : this.totalNum;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public boolean hasNextPage() {
        int pageNum;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1525730757")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1525730757", new Object[]{this})).booleanValue();
        }
        return !this.finished && (pageNum = getPageNum()) > 0 && this.currentPage < pageNum;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public void increasePage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1935564348")) {
            iSurgeon.surgeon$dispatch("1935564348", new Object[]{this});
        } else {
            this.currentPage++;
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1074201198")) {
            iSurgeon.surgeon$dispatch("1074201198", new Object[]{this});
            return;
        }
        this.currentPage = 0;
        this.totalNum = 0;
        this.finished = false;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public void setCurrentIndex(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "766687585")) {
            iSurgeon.surgeon$dispatch("766687585", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public void setFinished() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "19694761")) {
            iSurgeon.surgeon$dispatch("19694761", new Object[]{this});
        } else {
            this.finished = true;
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public void setNotFinished() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "751874122")) {
            iSurgeon.surgeon$dispatch("751874122", new Object[]{this});
        } else {
            this.finished = false;
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public void setPageSize(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "666897208")) {
            iSurgeon.surgeon$dispatch("666897208", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.pageSize = i10;
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.datasource.page.IPager
    public void setTotalNum(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "172952746")) {
            iSurgeon.surgeon$dispatch("172952746", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.totalNum = i10;
        }
    }
}
