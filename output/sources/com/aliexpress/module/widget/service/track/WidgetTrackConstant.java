package com.aliexpress.module.widget.service.track;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/module/widget/service/track/WidgetTrackConstant;", "", "()V", "PAGE_NAME", "", "SINGLE_OS_EVENT_PARAMS", "WIDGET_CLICK_EVENT", "WIDGET_COIN_USER_TOKEN_RETRY_EXHAUSTED_EVENT", "WIDGET_COIN_USER_TOKEN_RETRY_FAIL_EVENT", "WIDGET_COIN_USER_TOKEN_RETRY_START_EVENT", "WIDGET_COIN_USER_TOKEN_RETRY_SUCCESS_EVENT", "WIDGET_DELETE_USER_TOKEN_EVENT", "WIDGET_DESKTOP_INSTALL_SUCCESS_EVENT", "WIDGET_ERROR_EVENT", "WIDGET_GET_USER_TOKEN_FAILED_EVENT", "WIDGET_GET_USER_TOKEN_SUCCESS_EVENT", "WIDGET_INSTALL_EVENT", "WIDGET_INSTALL_LIST_EVENT", "WIDGET_INSTALL_SUCCESS_EVENT", "WIDGET_REFRESH_BY_NEXT_REFRESH_TIME_EVENT", "WIDGET_REPORT_EVENT", "WIDGET_SERVICE_JSBRIDGE_IS_INSTALL_SUPPORT_WITH_AB_EVENT", "WIDGET_UNINSTALL_EVENT", "widget-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class WidgetTrackConstant {

    @NotNull
    public static final WidgetTrackConstant INSTANCE = new WidgetTrackConstant();

    @NotNull
    public static final String PAGE_NAME = "Page_Widget";

    @NotNull
    public static final String SINGLE_OS_EVENT_PARAMS = "userGrowthSingleOS";

    @NotNull
    public static final String WIDGET_CLICK_EVENT = "AE_Widget_Click";

    @NotNull
    public static final String WIDGET_COIN_USER_TOKEN_RETRY_EXHAUSTED_EVENT = "ae_widget_coin_userAuth_retry_exhausted";

    @NotNull
    public static final String WIDGET_COIN_USER_TOKEN_RETRY_FAIL_EVENT = "ae_widget_coin_userAuth_retry_fail";

    @NotNull
    public static final String WIDGET_COIN_USER_TOKEN_RETRY_START_EVENT = "ae_widget_coin_userAuth_retry_start";

    @NotNull
    public static final String WIDGET_COIN_USER_TOKEN_RETRY_SUCCESS_EVENT = "ae_widget_coin_userAuth_retry_success";

    @NotNull
    public static final String WIDGET_DELETE_USER_TOKEN_EVENT = "ae_widget_delete_usertoken";

    @NotNull
    public static final String WIDGET_DESKTOP_INSTALL_SUCCESS_EVENT = "AE_Widget_Desktop_Install_Success";

    @NotNull
    public static final String WIDGET_ERROR_EVENT = "AE_Widget_Error";

    @NotNull
    public static final String WIDGET_GET_USER_TOKEN_FAILED_EVENT = "ae_widget_userAuth_fail";

    @NotNull
    public static final String WIDGET_GET_USER_TOKEN_SUCCESS_EVENT = "ae_widget_userAuth_success";

    @NotNull
    public static final String WIDGET_INSTALL_EVENT = "AE_Widget_Install";

    @NotNull
    public static final String WIDGET_INSTALL_LIST_EVENT = "ae_widget_install_list";

    @NotNull
    public static final String WIDGET_INSTALL_SUCCESS_EVENT = "AE_Widget_Install_Success";

    @NotNull
    public static final String WIDGET_REFRESH_BY_NEXT_REFRESH_TIME_EVENT = "AE_Widget_Refresh_By_NextRefreshTimeMillis";

    @NotNull
    public static final String WIDGET_REPORT_EVENT = "widget_report";

    @NotNull
    public static final String WIDGET_SERVICE_JSBRIDGE_IS_INSTALL_SUPPORT_WITH_AB_EVENT = "AE_WidgetServiceJSBridge_isInstallSupportWithAB";

    @NotNull
    public static final String WIDGET_UNINSTALL_EVENT = "AE_Widget_Uninstall";

    private WidgetTrackConstant() {
    }
}
