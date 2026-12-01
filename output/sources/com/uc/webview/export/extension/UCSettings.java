package com.uc.webview.export.extension;

import com.uc.webview.base.Log;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.internal.interfaces.IWebSettingsExtension;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class UCSettings {
    public static final int FORCE_USER_SCALABLE_DEFAULT = 0;
    public static final int FORCE_USER_SCALABLE_DISABLE = 2;
    public static final int FORCE_USER_SCALABLE_ENABLE = 1;
    private IWebSettingsExtension mImpl;

    public UCSettings(IWebSettingsExtension iWebSettingsExtension) {
        this.mImpl = iWebSettingsExtension;
    }

    @Deprecated
    public static void setGlobalBoolValue(String str, boolean z12) {
    }

    @Deprecated
    public static void setGlobalStringValue(String str, String str2) {
    }

    @Deprecated
    public static void updateBussinessInfo(int i12, int i13, String str, Object obj) {
        if ("crwp_hybrid_render_embed_view_enable_list".equals(str)) {
            str = SettingKeys.EmbedViewHybridRenderEnableList;
        } else if ("crwp_embed_surface_embed_view_enable_list".equals(str)) {
            str = SettingKeys.EmbedViewEmbedSurfaceEnableList;
        }
        if (obj instanceof String[]) {
            GlobalSettings.setValue(str, (String[]) obj);
        } else if (obj instanceof String) {
            GlobalSettings.setValue(str, (String) obj);
        }
    }

    public boolean getDisableHistoryCorsLimit() {
        Object objInvoke = this.mImpl.invoke(9588655, null);
        if (objInvoke instanceof Boolean) {
            return ((Boolean) objInvoke).booleanValue();
        }
        return false;
    }

    public boolean getKeywordHyperlinkEnabled() {
        return this.mImpl.getKeywordHyperlinkEnabled();
    }

    public void setBlockNavigationPattern(int i12, String str) {
        this.mImpl.setBlockNavigationPattern(i12, str);
    }

    @Deprecated
    public void setBusinessMode(int i12) {
    }

    @Deprecated
    public void setDisableBlinkFeatureStopInBackground(boolean z12) {
        setDisablePageFrozenAndThrottled(z12);
    }

    public void setDisableHistoryCorsLimit(boolean z12) {
        this.mImpl.invoke(1037774376, new Boolean[]{Boolean.valueOf(z12)});
    }

    public void setDisablePageFrozenAndThrottled(boolean z12) {
        this.mImpl.setDisableBlinkFeatureStopInBackground(z12);
    }

    public void setEnableBizInspector(boolean z12) {
        try {
            this.mImpl.invoke(-1561496404, new Object[]{Boolean.valueOf(z12)});
        } catch (Exception unused) {
        }
    }

    @Deprecated
    public void setEnableFastScroller(boolean z12) {
    }

    public void setExportWebViewHashCode(int i12) {
        this.mImpl.setExportWebViewHashCode(i12);
    }

    public void setExposeMainFrameCallingStack(boolean z12) {
        this.mImpl.setExposeMainFrameCallingStack(z12);
    }

    public void setForceUserSelect(boolean z12) {
        this.mImpl.setForceUserSelect(z12);
    }

    public void setKeywordHyperlinkEnabled(boolean z12) {
        this.mImpl.setKeywordHyperlinkEnabled(z12);
    }

    public void setRenderProcStrategy(int i12) {
        this.mImpl.invoke(1, new Integer[]{Integer.valueOf(i12)});
    }

    public void setSoftInputAdjustPanMode(int i12) {
        try {
            this.mImpl.invoke(79988142, new Object[]{Integer.valueOf(i12)});
        } catch (Exception unused) {
        }
    }

    public void setTracingInfo(Map<String, String> map) {
        try {
            this.mImpl.invoke(1104114440, new Object[]{map});
        } catch (Exception e12) {
            Log.e("UCSettings", "setTracingInfo", e12);
        }
    }

    public void setVideoPlayerForceChromeMode(boolean z12) {
        this.mImpl.invoke(34050146, new Boolean[]{Boolean.valueOf(z12)});
    }

    public void setVideoPlayerForceMseEnabled(boolean z12) {
        this.mImpl.invoke(51908736, new Boolean[]{Boolean.valueOf(z12)});
    }

    public void setVideoPlayerForceStandardMode(boolean z12) {
        this.mImpl.invoke(12118183, new Boolean[]{Boolean.valueOf(z12)});
    }

    public void setWebCompassInfo(boolean z12, String str) {
        this.mImpl.setWebCompassInfo(z12, str);
    }
}
