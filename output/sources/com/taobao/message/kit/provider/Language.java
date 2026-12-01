package com.taobao.message.kit.provider;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Language {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String code;
    public static final Language TH = new Language("th");
    public static final Language EN = new Language("en");
    public static final Language ID = new Language("id");
    public static final Language VI = new Language("vi");
    public static final Language TW = new Language("zh-TW");

    public Language(String str) {
        this.code = str;
    }

    public static Language valueOfCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1349858821")) {
            return (Language) iSurgeon.surgeon$dispatch("1349858821", new Object[]{str});
        }
        Language[] languageArr = {TH, EN, ID, VI, TW};
        for (int i12 = 0; i12 < 5; i12++) {
            Language language = languageArr[i12];
            if (TextUtils.equals(language.getCode(), str)) {
                return language;
            }
        }
        return null;
    }

    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-533184358") ? (String) iSurgeon.surgeon$dispatch("-533184358", new Object[]{this}) : this.code;
    }
}
