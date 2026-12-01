package com.lazada.msg.ui.component.emojirain;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class EmojiRainConfigInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<Bitmap> bitmaps;
    private List<String> keys;
    private String patternFormat = "^%s$|(\\s)+%s$|(\\s)+%s(\\s)+|^%s(\\s)+";
    private Map<String, Pattern> patternMaps;
    private List<String> urls;

    public EmojiRainConfigInfo(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray != null && jSONArray.length() > 0) {
            this.keys = new ArrayList();
            this.patternMaps = new HashMap();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    Pattern patternCompile = Pattern.compile(String.format(this.patternFormat, strOptString.toLowerCase(), strOptString.toLowerCase(), strOptString.toLowerCase(), strOptString.toLowerCase()));
                    this.keys.add(strOptString);
                    this.patternMaps.put(strOptString, patternCompile);
                }
            }
        }
        if (jSONArray2 == null || jSONArray2.length() <= 0) {
            return;
        }
        this.urls = new ArrayList();
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            String strOptString2 = jSONArray2.optString(i2);
            if (!TextUtils.isEmpty(strOptString2)) {
                this.urls.add(strOptString2);
            }
        }
    }

    public List<Bitmap> getBitmaps() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-573053615") ? (List) iSurgeon.surgeon$dispatch("-573053615", new Object[]{this}) : this.bitmaps;
    }

    public List<String> getKeys() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-291979765") ? (List) iSurgeon.surgeon$dispatch("-291979765", new Object[]{this}) : this.keys;
    }

    public Map<String, Pattern> getPatternMaps() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2101199704") ? (Map) iSurgeon.surgeon$dispatch("-2101199704", new Object[]{this}) : this.patternMaps;
    }

    public List<String> getUrls() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "274636027") ? (List) iSurgeon.surgeon$dispatch("274636027", new Object[]{this}) : this.urls;
    }

    public void setBitmaps(List<Bitmap> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1482845901")) {
            iSurgeon.surgeon$dispatch("-1482845901", new Object[]{this, list});
        } else {
            this.bitmaps = list;
        }
    }

    public void setKeys(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714539231")) {
            iSurgeon.surgeon$dispatch("-714539231", new Object[]{this, list});
        } else {
            this.keys = list;
        }
    }

    public void setPatternMaps(Map<String, Pattern> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "797572582")) {
            iSurgeon.surgeon$dispatch("797572582", new Object[]{this, map});
        } else {
            this.patternMaps = map;
        }
    }

    public void setUrls(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-329318863")) {
            iSurgeon.surgeon$dispatch("-329318863", new Object[]{this, list});
        } else {
            this.urls = list;
        }
    }
}
