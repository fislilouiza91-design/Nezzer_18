package com.taobao.ju.track.spm;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.taobao.ju.track.JTrack;
import com.taobao.ju.track.constants.Constants;
import com.taobao.ju.track.param.JParamBuilder;
import com.taobao.ju.track.util.IntentUtil;
import com.taobao.ju.track.util.ParamUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SpmUtil {
    private static final String PARAM_SPM = "spm";
    private static String sPreSpm = null;
    private static boolean sUsePreSpm = false;

    public static String addSpm(String str, String str2) {
        Uri uri;
        if (str == null || (uri = Uri.parse(str)) == null) {
            return str;
        }
        String queryParameter = uri.getQueryParameter("spm");
        return (queryParameter == null || queryParameter.indexOf(Constants.PARAM_OUTER_SPM_NONE) != -1) ? uri.buildUpon().appendQueryParameter("spm", str2).build().toString() : str;
    }

    public static void clearPreSpm() {
        sPreSpm = null;
    }

    private static String getABOfSpm(String str) {
        int iIndexOf;
        int iIndexOf2;
        if (str == null || (iIndexOf = str.indexOf(46)) == -1 || (iIndexOf2 = str.indexOf(46, iIndexOf)) == -1) {
            return null;
        }
        str.substring(0, iIndexOf2);
        return null;
    }

    public static String getPreSpm() {
        if (sUsePreSpm) {
            sUsePreSpm = false;
            if (!TextUtils.isEmpty(sPreSpm)) {
                return sPreSpm;
            }
        }
        return Constants.PARAM_OUTER_SPM_NONE;
    }

    public static String getSPM(JParamBuilder jParamBuilder) {
        if (jParamBuilder == null) {
            return Constants.PARAM_OUTER_SPM_NONE;
        }
        String paramValue = jParamBuilder.getParamValue(Constants.PARAM_OUTER_SPM_URL);
        return !TextUtils.isEmpty(paramValue) ? paramValue : Constants.PARAM_OUTER_SPM_NONE;
    }

    public static String getSpmFromUrl(String str) {
        if (str == null) {
            return Constants.PARAM_OUTER_SPM_NONE;
        }
        Uri uri = Uri.parse(str);
        return (!uri.toString().contains("spm") || TextUtils.isEmpty(uri.getQueryParameter("spm"))) ? Constants.PARAM_OUTER_SPM_NONE : uri.getQueryParameter("spm");
    }

    public static boolean isSpmValid(String str) {
        return (str == null || str.equals(Constants.PARAM_OUTER_SPM_NONE) || str.equals(Constants.PARAM_OUTER_SPM_AB_OR_CD_NONE)) ? false : true;
    }

    public static void setPreSpm(String str) {
        sPreSpm = str;
    }

    public static void setUsePreSpm() {
        sUsePreSpm = true;
    }

    public static String addSpm(String str, Intent intent) {
        if (ParamUtil.hasExtra(intent, Constants.PARAM_OUTER_SPM_URL)) {
            return addSpm(str, ParamUtil.getStringExtra(intent, Constants.PARAM_OUTER_SPM_URL));
        }
        String preSpm = getPreSpm();
        return isSpmValid(preSpm) ? addSpm(str, preSpm) : str;
    }

    public static Map addSpm(Map map, JParamBuilder jParamBuilder) {
        if (jParamBuilder != null) {
            if (map == null) {
                map = new HashMap();
            }
            String spm = getSPM(jParamBuilder);
            if (isSpmValid(spm)) {
                map.put(Constants.PARAM_OUTER_SPM_URL, spm);
                return map;
            }
            map.put(Constants.PARAM_OUTER_SPM_URL, getPreSpm());
        }
        return map;
    }

    public static Intent addSpm(Intent intent, JParamBuilder jParamBuilder) {
        if (jParamBuilder != null) {
            String spm = jParamBuilder.getSpm();
            if (isSpmValid(spm)) {
                intent.putExtra(Constants.PARAM_OUTER_SPM_URL, spm);
                return intent;
            }
            intent.putExtra(Constants.PARAM_OUTER_SPM_URL, getPreSpm());
        }
        return intent;
    }

    public static Intent addSpm(Intent intent, String str) {
        if (intent != null) {
            String spm = JTrack.Ctrl.getSpm(IntentUtil.getComponentSimpleClassName(intent), str);
            if (isSpmValid(spm)) {
                intent.putExtra(Constants.PARAM_OUTER_SPM_URL, spm);
                return intent;
            }
            if (isSpmValid(str)) {
                intent.putExtra(Constants.PARAM_OUTER_SPM_URL, str);
                return intent;
            }
            intent.putExtra(Constants.PARAM_OUTER_SPM_URL, getPreSpm());
        }
        return intent;
    }
}
