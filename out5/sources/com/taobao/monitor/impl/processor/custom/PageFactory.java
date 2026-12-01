package com.taobao.monitor.impl.processor.custom;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.procedure.IPage;
import com.taobao.monitor.procedure.IPageFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PageFactory implements IPageFactory {
    @Override // com.taobao.monitor.procedure.IPageFactory
    @NonNull
    public IPage createPage(@NonNull View view, boolean z) {
        return new PageBuilder().setSupportCustomPage(DynamicConstants.needCustomPage).setPageRootView(view).setNeedPageLoadCalculate(z).create();
    }

    @Override // com.taobao.monitor.procedure.IPageFactory
    @NonNull
    public IPage createStartedPage(@NonNull Fragment fragment, String str, String str2, @NonNull View view, boolean z) {
        return new PageBuilder().setPageOnCreateFrom(fragment).setPageName(str).setPageUrl(str2).setSupportCustomPage(DynamicConstants.needCustomPage).setPageRootView(view).setNeedPageLoadCalculate(z).create();
    }
}
