package com.taobao.ju.track.param;

import android.app.Activity;
import android.text.TextUtils;
import com.taobao.ju.track.JTrack;
import com.taobao.ju.track.constants.Constants;
import com.taobao.ju.track.impl.CtrlTrackImpl;
import com.taobao.ju.track.spm.SpmUtil;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class JParamBuilder extends BaseParamBuilder {
    private static final String TAG = "JParamBuilder";

    private JParamBuilder() {
    }

    public static JParamBuilder make(Object obj) {
        return make(JTrack.Ctrl.getTrack(), String.valueOf(obj));
    }

    public JParamBuilder forceAdd(String str, Object obj) {
        Map<String, String> map = this.mParams;
        if (map != null) {
            map.put(str, String.valueOf(obj));
        }
        return this;
    }

    public String getSpm() {
        return getParamValue(Constants.PARAM_OUTER_SPM_URL, Constants.PARAM_OUTER_SPM_NONE);
    }

    public JParamBuilder setAsPreSpm() {
        SpmUtil.setPreSpm(getSpm());
        return this;
    }

    public static JParamBuilder make(Activity activity, Object obj) {
        return make(JTrack.Ctrl.getTrack(), activity, String.valueOf(obj));
    }

    @Override // com.taobao.ju.track.param.BaseParamBuilder
    public /* bridge */ /* synthetic */ BaseParamBuilder add(Map map) {
        return add((Map<String, String>) map);
    }

    public static JParamBuilder make(String str, Object obj) {
        return make(JTrack.Ctrl.getTrack(), str, String.valueOf(obj));
    }

    @Override // com.taobao.ju.track.param.BaseParamBuilder
    public JParamBuilder add(String str, Object obj) {
        Map<String, String> map = this.mParams;
        if (map != null && map.containsKey(str)) {
            String strValueOf = String.valueOf(obj);
            if (!TextUtils.isEmpty(strValueOf)) {
                if ((obj instanceof Number) && Constants.isPosStartFromOne() && (Constants.PARAM_POS.equals(str) || Constants.PARAM_PAGER_POS.equals(str))) {
                    this.mParams.put(str, String.valueOf(((Number) obj).longValue() + 1));
                    return this;
                }
                this.mParams.put(str, strValueOf);
            }
        }
        return this;
    }

    public static JParamBuilder make(CtrlTrackImpl ctrlTrackImpl, Object obj) {
        JParamBuilder jParamBuilder = (JParamBuilder) BaseParamBuilder.makeInternal(ctrlTrackImpl, new JParamBuilder(), obj);
        jParamBuilder.mParams.putAll(ctrlTrackImpl.getParamSpm(jParamBuilder.mCSVRowName));
        return jParamBuilder;
    }

    public static JParamBuilder make(CtrlTrackImpl ctrlTrackImpl, Activity activity, Object obj) {
        JParamBuilder jParamBuilder = (JParamBuilder) BaseParamBuilder.makeInternal(ctrlTrackImpl, new JParamBuilder(), obj);
        jParamBuilder.mParams.putAll(ctrlTrackImpl.getParamSpm(activity, jParamBuilder.mCSVRowName));
        return jParamBuilder;
    }

    public static JParamBuilder make(CtrlTrackImpl ctrlTrackImpl, String str, Object obj) {
        JParamBuilder jParamBuilder = (JParamBuilder) BaseParamBuilder.makeInternal(ctrlTrackImpl, new JParamBuilder(), obj);
        jParamBuilder.mParams.putAll(ctrlTrackImpl.getParamSpm(str, jParamBuilder.mCSVRowName));
        return jParamBuilder;
    }

    @Override // com.taobao.ju.track.param.BaseParamBuilder
    public JParamBuilder add(Map<String, String> map) {
        if (map != null && map.size() > 0) {
            this.mParams.putAll(map);
        }
        return this;
    }
}
