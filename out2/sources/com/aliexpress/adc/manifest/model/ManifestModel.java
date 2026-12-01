package com.aliexpress.adc.manifest.model;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.component.floorV1.base.widget.MarqueeLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ManifestModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "ManifestModel";

    @JSONField(name = "assetsVersion")
    public String assetsVersion;

    @JSONField(name = "background_color")
    public String backgroundColor;

    @JSONField(name = "cache_query_params")
    public JSONArray cacheQueryParams;

    @JSONField(name = "custom_data_source")
    public JSONArray customDataSource;

    @JSONField(name = "data_prefetch")
    public JSON dataPrefetch;
    public String document;

    @JSONField(name = "enable_poplayer")
    public boolean enablePopLayer;

    @RestrictTo({RestrictTo.Scope.SUBCLASSES})
    @JSONField(name = "enable_pull_refresh")
    public Boolean enablePullRefresh;

    @JSONField(name = "expires")
    public String expires;
    public JSONObject external;

    @Nullable
    public ManifestProperty manifestProperty;

    @JSONField(name = "max_age")
    public Long maxAge;

    @JSONField(name = "package_resources")
    public JSONObject packageResources;

    @JSONField(name = "name")
    public String pageName;

    @JSONField(name = "start_url")
    public String pageUrl;

    @RestrictTo({RestrictTo.Scope.SUBCLASSES})
    @JSONField(name = "pull_refresh")
    public Boolean pullRefresh;

    @JSONField(name = "pull_refresh_background_color")
    public String pullRefreshBackgroundColor;

    @JSONField(name = "pull_refresh_color_scheme")
    public String pullRefreshColorScheme;

    @JSONField(name = "query_params_pass_keys")
    public ArrayList<String> queryPass;

    @JSONField(name = "query_params_pass_ignore_keys")
    public ArrayList<String> queryPassIgnore;

    @JSONField(name = "request_headers")
    public JSONObject requestHeaders;

    @JSONField(name = "sandbox_resources_config")
    public SandboxResourceConfigModel sandboxResourceConfigModel;
    public String spm;

    @JSONField(name = "title")
    public String title;
    public int version;

    @JSONField(name = "app_worker")
    public AppWorkerModel worker;

    @JSONField(name = "swiper_threshold")
    public float swiperThreshold = 1.0f;

    @JSONField(name = "enable_listen_capture")
    public boolean enableListenCapture = false;

    @JSONField(name = "enable_url_abtest")
    public boolean enableUrlABTest = false;

    @JSONField(name = "enable_expired_manifest")
    public boolean enableExpiredManifest = false;
    public ArrayList<SplashViewIconModel> icons = new ArrayList<>();

    @JSONField(name = "splash_view_timeout")
    public int splashViewTimeout = MarqueeLayout.AUTOSWITCH_MSG;

    @JSONField(name = "splash_view_auto_close")
    public boolean splashViewClose = true;

    @JSONField(name = "splash_view_url")
    public String splashViewUrl = null;

    @JSONField(name = "splash_view_html")
    public String splashViewHtml = null;

    @JSONField(name = "tab_bar")
    public TabBarModel tabBar = new TabBarModel();

    @JSONField(name = "offline_resources")
    public ArrayList<String> offlineResources = new ArrayList<>();

    @JSONField(name = "built_in_library")
    public ArrayList<String> builtInLibrary = new ArrayList<>();
    public ArrayList<String> metas = new ArrayList<>();
    public ArrayList<String> links = new ArrayList<>();
    public ArrayList<String> scripts = new ArrayList<>();

    @NonNull
    @JSONField(name = "pages")
    public ArrayList<PageModel> pages = new ArrayList<>();

    private static boolean buildTemplate(ManifestModel manifestModel, @NonNull PageModel pageModel, String str) {
        ArrayList<String> arrayList;
        ArrayList<String> arrayList2;
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782440255")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1782440255", new Object[]{manifestModel, pageModel, str})).booleanValue();
        }
        if (!TextUtils.isEmpty(pageModel.html)) {
            return true;
        }
        String str3 = pageModel.document;
        if (TextUtils.isEmpty(str3) && manifestModel != null) {
            str3 = manifestModel.document;
        }
        if (!TextUtils.isEmpty(str3)) {
            pageModel.html = str3;
            return true;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(pageModel.script)) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        String str4 = pageModel.title;
        if (manifestModel != null) {
            arrayList = manifestModel.builtInLibrary;
            arrayList2 = manifestModel.scripts;
            arrayList3 = manifestModel.metas;
            arrayList4 = manifestModel.links;
            str2 = manifestModel.spm;
            if (TextUtils.isEmpty(str4)) {
                str4 = manifestModel.title;
            }
        } else {
            arrayList = null;
            arrayList2 = null;
            arrayList3 = null;
            arrayList4 = null;
            str2 = null;
        }
        if (!TextUtils.isEmpty(str4)) {
            str = str.replace("<title></title>", "<title>" + str4 + "</title>");
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append("<meta name=\"data-spm\" content=\"" + str2 + "\">");
        }
        if (arrayList3 != null && arrayList3.size() > 0) {
            Iterator<String> it = arrayList3.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
            }
        }
        if (arrayList4 != null && arrayList4.size() > 0) {
            Iterator<String> it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                sb.append(it2.next());
            }
        }
        if (!TextUtils.isEmpty(pageModel.stylesheet)) {
            sb.append("<link rel=\"stylesheet\" type=\"text/css\" href=\"");
            sb.append(pageModel.stylesheet);
            sb.append("\"/>");
        }
        String string = sb.toString();
        if (!TextUtils.isEmpty(string)) {
            str = str.replace("</head>", string + "</head>");
        }
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(pageModel.spm)) {
            sb2.append(" data-spm=\"");
            sb2.append(pageModel.spm);
            sb2.append("\"");
        }
        sb2.append(">");
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<String> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                sb2.append("<script src=\"" + it3.next() + "\" crossorigin=\"anonymous\"> </script>");
            }
        }
        String string2 = sb2.toString();
        if (!TextUtils.isEmpty(string2)) {
            str = str.replace("<body>", "<body" + string2);
        }
        StringBuilder sb3 = new StringBuilder();
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator<String> it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                sb3.append(it4.next());
            }
        }
        sb3.append("<script src=\"" + pageModel.script + "\" crossorigin=\"anonymous\"> </script>");
        pageModel.html = str.replace("</body>", sb3.toString() + "</body>");
        return true;
    }

    public static void processPagesLayout(@NonNull ManifestModel manifestModel, @NonNull Uri uri) {
        PageModel pageModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-220186486")) {
            iSurgeon.surgeon$dispatch("-220186486", new Object[]{manifestModel, uri});
            return;
        }
        if (manifestModel.pages.isEmpty()) {
            return;
        }
        for (PageModel pageModel2 : manifestModel.pages) {
            setUpLayoutIndex(manifestModel, pageModel2, uri);
            updateEnablePullRefreshLayout(pageModel2);
        }
        TabBarModel tabBarModel = manifestModel.tabBar;
        if (tabBarModel != null) {
            setUpHtmlTemplate(manifestModel, tabBarModel, uri);
        }
        TabBarModel tabBarModel2 = manifestModel.tabBar;
        int i = tabBarModel2 != null ? tabBarModel2.selectedIndex : 0;
        if (i < 0 || i >= manifestModel.pages.size() || (pageModel = manifestModel.pages.get(i)) == null || pageModel.getPageHeader() == null) {
            return;
        }
        pageModel.getPageHeader().firstPage = true;
    }

    @SuppressLint({"RestrictedApi"})
    private static void setUpFrameProperties(PageModel pageModel, PageModel pageModel2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1418363406")) {
            iSurgeon.surgeon$dispatch("1418363406", new Object[]{pageModel, pageModel2});
            return;
        }
        if (pageModel == null || pageModel2 == null) {
            return;
        }
        if (pageModel2.pullRefreshColorScheme == null) {
            pageModel2.pullRefreshColorScheme = pageModel.pullRefreshColorScheme;
        }
        if (pageModel2.pullRefreshBackgroundColor == null) {
            pageModel2.pullRefreshBackgroundColor = pageModel.pullRefreshBackgroundColor;
        }
        if (pageModel2.enablePullRefresh == null) {
            pageModel2.enablePullRefresh = pageModel.enablePullRefresh;
        }
        if (pageModel2.pullRefresh == null) {
            pageModel2.pullRefresh = pageModel.pullRefresh;
        }
        if (pageModel2.requestHeaders == null) {
            pageModel2.requestHeaders = pageModel.requestHeaders;
        }
        if (pageModel2.document == null) {
            pageModel2.document = pageModel.document;
        }
        if (pageModel2.queryPass == null) {
            pageModel2.queryPass = pageModel.queryPass;
        }
        if (pageModel2.queryPassIgnore == null) {
            pageModel2.queryPassIgnore = pageModel.queryPassIgnore;
        }
        if (pageModel2.backgroundColor == null) {
            pageModel2.backgroundColor = pageModel.backgroundColor;
        }
        if (pageModel2.getPageHeader() == null) {
            TabHeaderModel pageHeader = pageModel.getPageHeader();
            pageModel2.tabHeader = pageHeader;
            pageModel2.pageHeader = pageHeader;
        }
    }

    public static void setUpHtmlTemplate(@NonNull ManifestModel manifestModel, @NonNull PageModel pageModel, @NonNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1297073840")) {
            iSurgeon.surgeon$dispatch("1297073840", new Object[]{manifestModel, pageModel, uri});
        } else {
            buildTemplate(manifestModel, pageModel, "<!DOCTYPE html><html><head><meta charset=\"utf-8\" /><meta name=\"viewport\" content=\"width=device-width,initial-scale=1,maximum-scale=1,minimum-scale=1,user-scalable=no,viewport-fit=cover\" /><title></title></head><body><div id=\"root\"></div></body></html>");
        }
    }

    public static void setUpLayoutIndex(ManifestModel manifestModel, PageModel pageModel, Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-529832479")) {
            iSurgeon.surgeon$dispatch("-529832479", new Object[]{manifestModel, pageModel, uri});
            return;
        }
        if (pageModel == null || manifestModel == null) {
            return;
        }
        setUpPageProperties(manifestModel, pageModel);
        ArrayList<String> arrayList = manifestModel.offlineResources;
        if (arrayList != null) {
            pageModel.offlineResources = arrayList;
        }
        setUpHtmlTemplate(manifestModel, pageModel, uri);
        if (!pageModel.frames.isEmpty()) {
            for (int i = 0; i < pageModel.frames.size(); i++) {
                PageModel pageModel2 = pageModel.frames.get(i);
                if (pageModel2 != null) {
                    pageModel2.pageIndex = i;
                    setUpFrameProperties(pageModel, pageModel2);
                    setUpLayoutIndex(manifestModel, pageModel2, uri);
                }
            }
        }
        if (pageModel.getPageHeader() != null) {
            setUpHtmlTemplate(manifestModel, pageModel.getPageHeader(), uri);
        }
    }

    @SuppressLint({"RestrictedApi"})
    private static void setUpPageProperties(ManifestModel manifestModel, PageModel pageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1097936250")) {
            iSurgeon.surgeon$dispatch("1097936250", new Object[]{manifestModel, pageModel});
            return;
        }
        if (manifestModel == null || pageModel == null) {
            return;
        }
        if (pageModel.pullRefreshColorScheme == null) {
            pageModel.pullRefreshColorScheme = manifestModel.pullRefreshColorScheme;
        }
        if (pageModel.pullRefreshBackgroundColor == null) {
            pageModel.pullRefreshBackgroundColor = manifestModel.pullRefreshBackgroundColor;
        }
        if (pageModel.enablePullRefresh == null) {
            pageModel.enablePullRefresh = manifestModel.enablePullRefresh;
        }
        if (pageModel.pullRefresh == null) {
            pageModel.pullRefresh = manifestModel.pullRefresh;
        }
        if (pageModel.requestHeaders == null) {
            pageModel.requestHeaders = manifestModel.requestHeaders;
        }
        if (pageModel.document == null) {
            pageModel.document = manifestModel.document;
        }
        if (pageModel.queryPass == null) {
            pageModel.queryPass = manifestModel.queryPass;
        }
        if (pageModel.queryPassIgnore == null) {
            pageModel.queryPassIgnore = manifestModel.queryPassIgnore;
        }
        if (pageModel.backgroundColor == null) {
            pageModel.backgroundColor = manifestModel.backgroundColor;
        }
    }

    public static void updateEnablePullRefreshLayout(PageModel pageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-145942166")) {
            iSurgeon.surgeon$dispatch("-145942166", new Object[]{pageModel});
            return;
        }
        if (pageModel == null) {
            return;
        }
        try {
            String queryParameter = Uri.parse(pageModel.getUrl()).getQueryParameter("enable_pull_refresh");
            if (TextUtils.isEmpty(queryParameter)) {
                return;
            }
            if ("true".equals(queryParameter)) {
                pageModel.setEnableSoftPullRefresh(Boolean.TRUE);
            } else if ("false".equals(queryParameter)) {
                pageModel.setEnableSoftPullRefresh(Boolean.FALSE);
            }
        } catch (Throwable unused) {
        }
    }

    public PageModel getFirstPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "847971079")) {
            return (PageModel) iSurgeon.surgeon$dispatch("847971079", new Object[]{this});
        }
        if (this.pages.isEmpty()) {
            return null;
        }
        return this.pages.get(0);
    }

    @Nullable
    public String getPageModelHtml() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-291914242")) {
            return (String) iSurgeon.surgeon$dispatch("-291914242", new Object[]{this});
        }
        ArrayList<PageModel> arrayList = this.pages;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        return this.pages.get(0).html;
    }
}
