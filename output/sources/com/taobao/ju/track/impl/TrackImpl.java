package com.taobao.ju.track.impl;

import android.annotation.TargetApi;
import android.content.Context;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import com.taobao.ju.track.constants.Constants;
import com.taobao.ju.track.csv.AsyncUtCsvLoader;
import com.taobao.ju.track.impl.interfaces.ITrack;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TrackImpl implements ITrack {
    protected static final String PARAM_INTERNAL_AUTOSEND = "_autosend";
    protected static final String PARAM_INTERNAL_MARK = "_";
    protected static final String PARAM_INTERNAL_PARAM_DYNAMIC_LEFT = "{";
    protected static final String PARAM_INTERNAL_PARAM_DYNAMIC_RIGHT = "}";
    protected static final String PARAM_INTERNAL_PARAM_REFER_LEFT = "[";
    protected static final String PARAM_INTERNAL_PARAM_REFER_RIGHT = "]";
    protected static final String PARAM_INTERNAL_SPMA = "_spma";
    protected static final String PARAM_INTERNAL_SPMB = "_spmb";
    protected static final String PARAM_INTERNAL_SPMC = "_spmc";
    protected static final String PARAM_INTERNAL_SPMD = "_spmd";
    protected static final String PARAM_INTERNAL_SPM_NONE = "0";
    public static final String PARAM_INTERNAL_SPM_SPLIT = ".";
    protected static final String PARAM_OUTER_AUTOSEND = "autosend";
    private static final String TAG = "TrackImpl";
    protected Context mContext;
    protected String mFileName;
    protected Map<String, Map<String, String>> mParams = new HashMap();

    public TrackImpl(Context context, String str) {
        this.mFileName = str;
        this.mContext = context;
        loadParams(context, str);
    }

    @TargetApi(3)
    private void loadParams(Context context, String str) {
        new AsyncUtCsvLoader(this.mParams).execute(context, str);
    }

    @Override // com.taobao.ju.track.impl.interfaces.ITrack
    public Map<String, String> getDynamic(String str) {
        HashMap map = new HashMap();
        Map<String, String> paramMap = getParamMap(str);
        if (paramMap != null) {
            for (Map.Entry<String, String> entry : paramMap.entrySet()) {
                if (!isInternal(entry.getKey()) && isDynamic(entry.getValue())) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return map;
    }

    public String getFileName() {
        return this.mFileName;
    }

    public String[] getParamKvs(String str) {
        Map<String, String> paramMap = getParamMap(str);
        int i12 = 0;
        if (paramMap == null || paramMap.size() <= 0) {
            return new String[0];
        }
        String[] strArr = new String[paramMap.size()];
        for (String str2 : paramMap.keySet()) {
            StringBuilder sbB = v.b(str2, "=");
            sbB.append(paramMap.get(str2));
            strArr[i12] = sbB.toString();
            i12++;
        }
        return strArr;
    }

    @Override // com.taobao.ju.track.impl.interfaces.ITrack
    public Map<String, String> getParamMap(String str) {
        Map<String, Map<String, String>> map = this.mParams;
        if (map != null && map.containsKey(str)) {
            return this.mParams.get(str);
        }
        Map<String, Map<String, String>> map2 = this.mParams;
        if (map2 == null) {
            return null;
        }
        for (String str2 : map2.keySet()) {
            if (str != null && str2 != null && str2.contains("|") && str.matches(str2)) {
                return this.mParams.get(str2);
            }
        }
        return null;
    }

    public Properties getParamProp(String str) {
        Map<String, String> paramMap = getParamMap(str);
        Properties properties = new Properties();
        if (paramMap != null && paramMap.size() > 0) {
            properties.putAll(paramMap);
        }
        return properties;
    }

    @Override // com.taobao.ju.track.impl.interfaces.ITrack
    public String getParamValue(String str, String str2) {
        return getParamValue(str, str2, (String) null);
    }

    @Override // com.taobao.ju.track.impl.interfaces.ITrack
    public Map<String, String> getRefer(String str) {
        HashMap map = new HashMap();
        Map<String, String> paramMap = getParamMap(str);
        if (paramMap != null) {
            for (Map.Entry<String, String> entry : paramMap.entrySet()) {
                if (!isInternal(entry.getKey()) && isRefer(entry.getValue())) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return map;
    }

    public String getSpm(String str) {
        return getSpm(getParamMap(str));
    }

    public String getSpmAB(Map<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        if (map != null) {
            stringBuffer.append(getParamValue(map, PARAM_INTERNAL_SPMA, "0"));
            stringBuffer.append(PARAM_INTERNAL_SPM_SPLIT);
            stringBuffer.append(getParamValue(map, PARAM_INTERNAL_SPMB, "0"));
        }
        return stringBuffer.length() > 0 ? stringBuffer.toString() : Constants.PARAM_OUTER_SPM_AB_OR_CD_NONE;
    }

    public String getSpmCD(Map<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        if (map != null) {
            stringBuffer.append(getParamValue(map, PARAM_INTERNAL_SPMC, "0"));
            stringBuffer.append(PARAM_INTERNAL_SPM_SPLIT);
            stringBuffer.append(getParamValue(map, PARAM_INTERNAL_SPMD, "0"));
        }
        return stringBuffer.length() > 0 ? stringBuffer.toString() : Constants.PARAM_OUTER_SPM_AB_OR_CD_NONE;
    }

    @Override // com.taobao.ju.track.impl.interfaces.ITrack
    public Map<String, String> getStatic(String str) {
        HashMap map = new HashMap();
        Map<String, String> paramMap = getParamMap(str);
        if (paramMap != null) {
            for (Map.Entry<String, String> entry : paramMap.entrySet()) {
                if (!isInternal(entry.getKey()) && isStatic(entry.getValue())) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return map;
    }

    public Map<String, String> getValidParams(String str) {
        HashMap map = new HashMap();
        Map<String, String> paramMap = getParamMap(str);
        if (paramMap != null) {
            for (Map.Entry<String, String> entry : paramMap.entrySet()) {
                if (!isInternal(entry.getKey()) && (isStatic(entry.getValue()) || isRefer(entry.getValue()) || isDynamic(entry.getValue()))) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return map;
    }

    @Override // com.taobao.ju.track.impl.interfaces.ITrack
    public boolean hasParam(String str, String str2) {
        return !TextUtils.isEmpty(getParamValue(str, str2));
    }

    @Override // com.taobao.ju.track.impl.interfaces.ITrack
    public boolean hasPoint(String str) {
        Map<String, Map<String, String>> map = this.mParams;
        return map != null && map.containsKey(str);
    }

    @Override // com.taobao.ju.track.impl.interfaces.ITrack
    public boolean isDynamic(String str, String str2) {
        return !isInternal(str, str2) && isDynamic(getParamValue(str, str2));
    }

    @Override // com.taobao.ju.track.impl.interfaces.ITrack
    public boolean isInternal(String str, String str2) {
        return isInternal(str2);
    }

    @Override // com.taobao.ju.track.impl.interfaces.ITrack
    public boolean isRefer(String str, String str2) {
        return !isInternal(str, str2) && isRefer(getParamValue(str, str2));
    }

    @Override // com.taobao.ju.track.impl.interfaces.ITrack
    public boolean isStatic(String str, String str2) {
        return !isInternal(str, str2) && isStatic(getParamValue(str, str2));
    }

    public boolean isValidateToUT(String str) {
        return isStatic(str);
    }

    @Override // com.taobao.ju.track.impl.interfaces.ITrack
    public String getParamValue(String str, String str2, String str3) {
        Map<String, String> paramMap = getParamMap(str);
        return (paramMap == null || !paramMap.containsKey(str2)) ? str3 : paramMap.get(str2);
    }

    public String getSpm(Map<String, String> map) {
        return getSpmAB(map) + PARAM_INTERNAL_SPM_SPLIT + getSpmCD(map);
    }

    public boolean isDynamic(String str) {
        return str != null && str.startsWith(PARAM_INTERNAL_PARAM_DYNAMIC_LEFT) && str.endsWith(PARAM_INTERNAL_PARAM_DYNAMIC_RIGHT);
    }

    public boolean isInternal(String str) {
        return str != null && str.startsWith("_");
    }

    public boolean isRefer(String str) {
        return str != null && str.indexOf(PARAM_INTERNAL_PARAM_REFER_LEFT) < str.lastIndexOf(PARAM_INTERNAL_PARAM_REFER_RIGHT);
    }

    public boolean isStatic(String str) {
        return (str == null || str.length() <= 0 || isRefer(str) || isDynamic(str)) ? false : true;
    }

    public String getParamValue(Map<String, String> map, String str, String str2) {
        return (map == null || !map.containsKey(str)) ? str2 : map.get(str);
    }
}
