package com.taobao.monitor.impl.processor.custom;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.taobao.windvane.extra.uc.i;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.data.lifecycle.CustomPageLifecycle;
import com.taobao.monitor.impl.data.lifecycle.FragmentLifecycle;
import com.taobao.monitor.impl.processor.launcher.PageList;
import com.taobao.monitor.impl.trace.standard.CustomPageRenderStandard;
import com.taobao.monitor.impl.util.PageUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.procedure.DefaultPage;
import com.taobao.monitor.procedure.IPage;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PageBuilder {
    private static final String TAG = "CustomPageBuilder";
    Activity activity;
    Fragment fragment;
    private String groupRelatedId;
    private String lastJumpSchemaUrl;
    private Fragment pageCreateEventFragment;
    private String pageName;
    private View pageRootView;
    private String pageUrl;
    private IPage parentPage;
    private Window window;
    private boolean supportCustomPage = true;
    private boolean needPageLoadCalculate = true;
    private boolean needProcessor = true;

    private Activity getActivityByView(View view) {
        if (view == null) {
            return null;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    private String getFullPageName() {
        Activity activity = this.activity;
        if (activity != null) {
            return PageUtils.getPageName(activity);
        }
        Fragment fragment = this.fragment;
        return fragment != null ? PageUtils.getPageName(fragment) : this.pageName;
    }

    @NonNull
    public IPage create() {
        if (!this.supportCustomPage) {
            return new DefaultPage();
        }
        if (this.pageRootView == null && this.window == null) {
            DataLoggerUtils.log(TAG, "create error: page root view is null");
            return new DefaultPage();
        }
        String fullPageName = getFullPageName();
        if (DynamicConstants.calculatePerformanceOpt && PageList.inBlackList(fullPageName)) {
            DataLoggerUtils.log(TAG, i.b("create error: ", fullPageName, " in black list."));
            return new DefaultPage();
        }
        if (this.parentPage == null) {
            this.parentPage = ProcedureGlobal.PROCEDURE_MANAGER.getActivityPage(getActivityByView(this.pageRootView));
        }
        Page page = new Page();
        page.setPageRootView(this.pageRootView);
        page.setPageWindow(this.window);
        page.setGroupRelatedId(this.groupRelatedId);
        page.setParentPage(this.parentPage);
        page.setLastJumpUrl(this.lastJumpSchemaUrl);
        Activity activity = this.activity;
        if (activity != null) {
            page.setActivity(activity);
        } else {
            Fragment fragment = this.fragment;
            if (fragment != null) {
                page.setFragment(fragment);
            }
        }
        page.setFullPageName(fullPageName);
        BasePageProcessor pageProcessor = this.needProcessor ? new PageProcessor(page) : new EmptyPageProcessor(page);
        page.setNeedPageLoadCalculate(this.needPageLoadCalculate);
        CustomPageLifecycle customPageLifecycle = new CustomPageLifecycle(page);
        page.setProcessor(pageProcessor);
        page.setLifecycle(customPageLifecycle);
        if (DynamicConstants.needDispatchStandard) {
            page.setPageRenderStandard(new CustomPageRenderStandard(page));
        } else {
            page.setPageRenderStandard(new DefaultPage.DefaultPageRenderStandard());
        }
        Fragment fragment2 = this.pageCreateEventFragment;
        if (fragment2 != null) {
            page.setOnCreateTime(FragmentLifecycle.findPreAttachedTime(fragment2));
            page.getPageLifecycleCallback().onPageCreate(this.pageName, this.pageUrl, new HashMap());
        }
        return page;
    }

    public PageBuilder setContext(Activity activity) {
        this.activity = activity;
        return this;
    }

    public PageBuilder setGroupRelatedId(String str) {
        this.groupRelatedId = str;
        return this;
    }

    public PageBuilder setLastJumpUrl(String str) {
        this.lastJumpSchemaUrl = str;
        return this;
    }

    public PageBuilder setNeedPageLoadCalculate(boolean z) {
        this.needPageLoadCalculate = z;
        return this;
    }

    public PageBuilder setNeedProcessor(boolean z) {
        this.needProcessor = z;
        return this;
    }

    public PageBuilder setPageName(String str) {
        this.pageName = str;
        return this;
    }

    public PageBuilder setPageOnCreateFrom(Fragment fragment) {
        this.pageCreateEventFragment = fragment;
        return this;
    }

    public PageBuilder setPageRootView(View view) {
        this.pageRootView = view;
        return this;
    }

    public PageBuilder setPageUrl(String str) {
        this.pageUrl = str;
        return this;
    }

    public PageBuilder setPageWindow(Window window) {
        this.window = window;
        return this;
    }

    public PageBuilder setParentPage(IPage iPage) {
        this.parentPage = iPage;
        return this;
    }

    public PageBuilder setSupportCustomPage(boolean z) {
        this.supportCustomPage = z;
        return this;
    }

    public PageBuilder setContext(Fragment fragment) {
        this.fragment = fragment;
        return this;
    }
}
