package com.taobao.monitor.procedure;

import android.app.Activity;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PageManagerProxy implements IPageManager {
    public static PageManagerProxy PROXY = new PageManagerProxy();
    private static IPageManager real;

    @Override // com.taobao.monitor.procedure.IPageManager
    @NonNull
    public IPage getActivityPage(Activity activity) {
        IPageManager iPageManager = real;
        return iPageManager == null ? IPage.DEFAULT_PAGE : iPageManager.getActivityPage(activity);
    }

    @Override // com.taobao.monitor.procedure.IPageManager
    @NonNull
    public IPage getFragmentPage(Fragment fragment) {
        IPageManager iPageManager = real;
        return iPageManager == null ? IPage.DEFAULT_PAGE : iPageManager.getFragmentPage(fragment);
    }

    @Override // com.taobao.monitor.procedure.IPageManager
    @NonNull
    public IPage getPage(View view) {
        IPageManager iPageManager = real;
        return iPageManager == null ? IPage.DEFAULT_PAGE : iPageManager.getPage(view);
    }

    @Override // com.taobao.monitor.procedure.IPageManager
    @NonNull
    public IPage getPageGroup(View view) {
        IPageManager iPageManager = real;
        return iPageManager == null ? IPage.DEFAULT_PAGE : iPageManager.getPageGroup(view);
    }

    public void setReal(IPageManager iPageManager) {
        real = iPageManager;
    }
}
