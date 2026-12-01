package com.etao.feimagesearch.config.bean;

import am1.d;
import android.app.Application;
import android.text.TextUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HelpConfigBean implements Serializable {
    private static final String KEY = "plt_help_btn_red_dot_id";
    public String helpUrl = "";
    public String dotId = null;

    public void dotShown() {
        Application applicationA = d.b.a();
        applicationA.getSharedPreferences("IMAGE_SEARCH_APP", 0).edit().putString("COMMON_".concat(KEY), this.dotId).commit();
    }

    public boolean hasUrl() {
        return !TextUtils.isEmpty(this.helpUrl);
    }

    public boolean needShowDot() {
        if (TextUtils.isEmpty(this.dotId)) {
            return false;
        }
        return !TextUtils.equals(this.dotId, d.b.a().getSharedPreferences("IMAGE_SEARCH_APP", 0).getString("COMMON_".concat(KEY), ""));
    }
}
