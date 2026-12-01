package com.taobao.ju.track.param;

import android.text.TextUtils;
import com.taobao.ju.track.JTrack;
import com.taobao.ju.track.impl.TrackImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class BaseParamBuilder {
    public static final String DIVIDER = "_";
    protected Map<String, String> mParams;
    private static final String DYNAMIC_REPLACE_REGEX = "\\[(\\w)+\\]";
    private static final Pattern DYNAMIC_REGEX_PATTERN = Pattern.compile(DYNAMIC_REPLACE_REGEX);
    protected String mCSVRowName = null;
    protected String mCSVName = null;

    private boolean isParamValueValidate(String str) {
        boolean z12 = (TextUtils.isEmpty(str) || "null".equals(str)) ? false : true;
        if (this.mCSVName != null) {
            return z12 && JTrack.Ctrl.isValidateToUt(str);
        }
        return z12;
    }

    public static <T extends BaseParamBuilder> T makeInternal(TrackImpl trackImpl, T t7, Object obj) {
        t7.mCSVRowName = String.valueOf(obj);
        HashMap map = new HashMap();
        t7.mParams = map;
        map.putAll(trackImpl.getValidParams(t7.mCSVRowName));
        t7.mCSVName = trackImpl.getFileName();
        return t7;
    }

    public abstract BaseParamBuilder add(String str, Object obj);

    public BaseParamBuilder add(Map<String, String> map) {
        if (map != null && map.size() > 0) {
            this.mParams.putAll(map);
        }
        return this;
    }

    public String getCtrlName() {
        String str = this.mCSVRowName;
        return str != null ? str : "null";
    }

    public String[] getKvs() {
        return getKvs(false);
    }

    public String getParamValue(String str) {
        return getParamValue(str, "null");
    }

    public Map<String, String> getParams() {
        return getParams(false);
    }

    public Map<String, String> getParamsByKeys(String... strArr) {
        HashMap map = new HashMap();
        if (strArr != null) {
            for (String str : strArr) {
                map.put(str, getParamValue(str));
            }
        }
        return map;
    }

    public String getParamsValueStr() {
        Map<String, String> map = this.mParams;
        if (map == null || map.size() <= 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = this.mParams.keySet().iterator();
        boolean z12 = false;
        while (it.hasNext()) {
            String paramValue = getParamValue(it.next());
            if (isParamValueValidate(paramValue)) {
                stringBuffer.append(paramValue);
                if (z12) {
                    stringBuffer.append(DIVIDER);
                } else {
                    z12 = true;
                }
            }
        }
        return stringBuffer.toString();
    }

    public String toSortString() {
        String[] kvs = getKvs(false);
        if (kvs == null) {
            return super.toString();
        }
        List listAsList = Arrays.asList(kvs);
        Collections.sort(listAsList);
        ArrayList arrayList = new ArrayList(listAsList);
        arrayList.add("_key=" + getCtrlName());
        return arrayList.toString();
    }

    public String toString() {
        String[] kvs = getKvs(false);
        return kvs != null ? Arrays.asList(kvs).toString() : super.toString();
    }

    private String[] getKvs(boolean z12) {
        Map<String, String> map = this.mParams;
        if (map == null || map.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.mParams.keySet()) {
            if (!TextUtils.isEmpty(str)) {
                String paramValue = getParamValue(str);
                if (z12 || isParamValueValidate(paramValue)) {
                    arrayList.add(str + "=" + paramValue);
                }
            }
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }

    public String getParamValue(String str, String str2) {
        Map<String, String> map;
        if (!TextUtils.isEmpty(str) && (map = this.mParams) != null && map.size() > 0) {
            String str3 = this.mParams.get(str);
            if (!TextUtils.isEmpty(str3)) {
                Matcher matcher = DYNAMIC_REGEX_PATTERN.matcher(str3);
                StringBuffer stringBuffer = new StringBuffer();
                while (matcher.find()) {
                    String strGroup = matcher.group();
                    matcher.appendReplacement(stringBuffer, getParamValue(strGroup.substring(1, strGroup.length() - 1)));
                }
                return stringBuffer.length() > 0 ? stringBuffer.toString() : str3;
            }
        }
        return str2;
    }

    public Map<String, String> getParams(boolean z12) {
        HashMap map = new HashMap();
        Map<String, String> map2 = this.mParams;
        if (map2 != null && map2.size() > 0) {
            for (String str : this.mParams.keySet()) {
                if (!TextUtils.isEmpty(str)) {
                    String paramValue = getParamValue(str);
                    if (z12 || isParamValueValidate(paramValue)) {
                        map.put(str, paramValue);
                    }
                }
            }
        }
        return map;
    }
}
