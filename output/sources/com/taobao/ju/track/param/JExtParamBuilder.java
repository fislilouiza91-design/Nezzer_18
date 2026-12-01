package com.taobao.ju.track.param;

import android.text.TextUtils;
import com.taobao.ju.track.JTrack;
import com.taobao.ju.track.constants.Constants;
import com.taobao.ju.track.impl.TrackImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class JExtParamBuilder extends BaseParamBuilder {
    private static final String TAG = "JExtParamBuilder";

    private JExtParamBuilder() {
    }

    public static JExtParamBuilder make(Object obj) {
        return make(JTrack.Ext.getTrack(), String.valueOf(obj));
    }

    public static JExtParamBuilder make(TrackImpl trackImpl, Object obj) {
        return (JExtParamBuilder) BaseParamBuilder.makeInternal(trackImpl, new JExtParamBuilder(), obj);
    }

    @Override // com.taobao.ju.track.param.BaseParamBuilder
    public JExtParamBuilder add(String str, Object obj) {
        if (this.mParams != null) {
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
}
