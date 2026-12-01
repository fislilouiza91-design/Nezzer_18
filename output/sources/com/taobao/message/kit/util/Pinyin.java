package com.taobao.message.kit.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Pinyin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String getSimplePinyin(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-385296322") ? (String) iSurgeon.surgeon$dispatch("-385296322", new Object[]{str}) : ConfigManager.getInstance().getPinYinAdapter().getSimplePinyin(str);
    }

    public static boolean isChiness(char c12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "39165865") ? ((Boolean) iSurgeon.surgeon$dispatch("39165865", new Object[]{Character.valueOf(c12)})).booleanValue() : String.valueOf(c12).matches("[一-龥]");
    }

    public static boolean isLetter(char c12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-947131376") ? ((Boolean) iSurgeon.surgeon$dispatch("-947131376", new Object[]{Character.valueOf(c12)})).booleanValue() : String.valueOf(c12).matches("[a-zA-Z]");
    }

    public static boolean isNumeric(char c12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "399132859") ? ((Boolean) iSurgeon.surgeon$dispatch("399132859", new Object[]{Character.valueOf(c12)})).booleanValue() : Character.isDigit(c12);
    }
}
