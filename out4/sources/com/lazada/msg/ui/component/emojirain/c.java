package com.lazada.msg.ui.component.emojirain;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.g0;
import com.taobao.phenix.intf.Phenix;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static c b;
    public ArrayList a;

    public static c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635558866")) {
            return (c) iSurgeon.surgeon$dispatch("-635558866", new Object[0]);
        }
        if (b == null) {
            synchronized (c.class) {
                b = new c();
            }
        }
        return b;
    }

    public final List<Bitmap> a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1826046255")) {
            return (List) iSurgeon.surgeon$dispatch("1826046255", new Object[]{this, str});
        }
        if (this.a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (int i = 0; i < this.a.size(); i++) {
            EmojiRainConfigInfo emojiRainConfigInfo = (EmojiRainConfigInfo) this.a.get(i);
            List<String> keys = emojiRainConfigInfo.getKeys();
            if (keys != null && !keys.isEmpty()) {
                for (int i2 = 0; i2 < keys.size(); i2++) {
                    String str2 = keys.get(i2);
                    if (str.toLowerCase().contains(str2.toLowerCase()) && emojiRainConfigInfo.getPatternMaps() != null && emojiRainConfigInfo.getPatternMaps().get(str2).matcher(str.toLowerCase()).find() && emojiRainConfigInfo.getBitmaps() != null) {
                        arrayList.addAll(emojiRainConfigInfo.getBitmaps());
                        z = true;
                        break;
                    }
                }
                if (z) {
                    break;
                }
            }
        }
        return arrayList;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1704654071")) {
            iSurgeon.surgeon$dispatch("1704654071", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1817448300")) {
            iSurgeon2.surgeon$dispatch("1817448300", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.a;
        if (arrayList == null || arrayList.isEmpty()) {
            String strA = g0.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(strA).optJSONArray("config");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    this.a = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                        if (jSONObject != null) {
                            this.a.add(new EmojiRainConfigInfo(jSONObject.optJSONArray("key"), jSONObject.optJSONArray("url")));
                        }
                    }
                }
                ArrayList arrayList2 = this.a;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    return;
                }
                for (int i2 = 0; i2 < this.a.size(); i2++) {
                    List<String> urls = ((EmojiRainConfigInfo) this.a.get(i2)).getUrls();
                    if (urls != null && !urls.isEmpty()) {
                        for (int i3 = 0; i3 < urls.size(); i3++) {
                            Phenix.instance().load(urls.get(i3)).releasableDrawable(true).failListener(new b()).succListener(new a(this, i2)).fetch();
                        }
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}
