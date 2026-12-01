package com.alibaba.aliexpress.android.category.service;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.page.CategoryFragment;
import com.aliexpress.android.aesearch.category.usecase.m0;
import com.aliexpress.module.searchcategory.service.ISearchCategoryService;
import ry0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SearchCategoryServiceImpl extends ISearchCategoryService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void categoryPreRequest(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1044235777")) {
            iSurgeon.surgeon$dispatch("1044235777", new Object[]{this, fragmentActivity});
        } else {
            m0.a(fragmentActivity);
        }
    }

    public void clearRecentViewedCategoryData(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1987698164")) {
            iSurgeon.surgeon$dispatch("1987698164", new Object[]{this, context});
        } else {
            a.a(context);
        }
    }

    public Fragment createUSHorizontalFragment() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-997779654") ? (Fragment) iSurgeon.surgeon$dispatch("-997779654", new Object[]{this}) : new CategoryFragment();
    }

    public void init(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456078477")) {
            iSurgeon.surgeon$dispatch("1456078477", new Object[]{this, application});
        }
    }
}
