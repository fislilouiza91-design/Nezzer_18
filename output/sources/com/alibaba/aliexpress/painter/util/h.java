package com.alibaba.aliexpress.painter.util;

import android.text.TextUtils;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.etao.feimagesearch.config.bean.ImageRule;
import com.taobao.ju.track.impl.TrackImpl;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f10097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.collection.f<String, a> f10098b;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10099a;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10100a;

        public b(int i12) {
            this.f10100a = i12;
        }
    }

    static {
        HashMap map = new HashMap();
        f10097a = map;
        f10098b = new androidx.collection.f<>(100);
        ImageResizeEnum imageResizeEnum = ImageResizeEnum._50_50;
        String value = imageResizeEnum.getValue();
        imageResizeEnum.getValue();
        map.put(value, new b(50));
        ImageResizeEnum imageResizeEnum2 = ImageResizeEnum._80_80;
        String value2 = imageResizeEnum2.getValue();
        imageResizeEnum2.getValue();
        map.put(value2, new b(80));
        ImageResizeEnum imageResizeEnum3 = ImageResizeEnum._100_100;
        String value3 = imageResizeEnum3.getValue();
        imageResizeEnum3.getValue();
        map.put(value3, new b(100));
        ImageResizeEnum imageResizeEnum4 = ImageResizeEnum._120_120;
        String value4 = imageResizeEnum4.getValue();
        imageResizeEnum4.getValue();
        map.put(value4, new b(ThreadSwitcher.WHAT_FPS));
        ImageResizeEnum imageResizeEnum5 = ImageResizeEnum._140_140;
        String value5 = imageResizeEnum5.getValue();
        imageResizeEnum5.getValue();
        map.put(value5, new b(140));
        ImageResizeEnum imageResizeEnum6 = ImageResizeEnum._200_200;
        String value6 = imageResizeEnum6.getValue();
        imageResizeEnum6.getValue();
        map.put(value6, new b(200));
        ImageResizeEnum imageResizeEnum7 = ImageResizeEnum._220_220;
        String value7 = imageResizeEnum7.getValue();
        imageResizeEnum7.getValue();
        map.put(value7, new b(PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST));
        ImageResizeEnum imageResizeEnum8 = ImageResizeEnum._250_250;
        String value8 = imageResizeEnum8.getValue();
        imageResizeEnum8.getValue();
        map.put(value8, new b(250));
        ImageResizeEnum imageResizeEnum9 = ImageResizeEnum._350_350;
        String value9 = imageResizeEnum9.getValue();
        imageResizeEnum9.getValue();
        map.put(value9, new b(350));
        ImageResizeEnum imageResizeEnum10 = ImageResizeEnum._640_640;
        String value10 = imageResizeEnum10.getValue();
        imageResizeEnum10.getValue();
        map.put(value10, new b(ImageRule.DEFAULT_MAX_SIZE));
        ImageResizeEnum imageResizeEnum11 = ImageResizeEnum._960_960;
        String value11 = imageResizeEnum11.getValue();
        imageResizeEnum11.getValue();
        map.put(value11, new b(960));
    }

    public static a a(String str) {
        a aVar;
        String strSubstring;
        int iIndexOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "881837188")) {
            return (a) iSurgeon.surgeon$dispatch("881837188", new Object[]{str});
        }
        androidx.collection.f<String, a> fVar = f10098b;
        a aVar2 = fVar.get(str);
        if (aVar2 != null) {
            return aVar2;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1228421276")) {
            aVar = (a) iSurgeon2.surgeon$dispatch("-1228421276", new Object[]{str});
        } else {
            a aVar3 = new a();
            if (str.endsWith("_.webp")) {
                aVar3.f10099a = true;
            }
            String strReplace = aVar3.f10099a ? str.replace("_.webp", "") : str;
            int iLastIndexOf = strReplace.lastIndexOf(95);
            if (iLastIndexOf > 0 && (iIndexOf = (strSubstring = strReplace.substring(iLastIndexOf)).indexOf(TrackImpl.PARAM_INTERNAL_SPM_SPLIT)) > 0) {
                strSubstring.substring(1 + iIndexOf);
                String strSubstring2 = strSubstring.substring(0, iIndexOf);
                if (!TextUtils.isEmpty(strSubstring2)) {
                    HashMap map = f10097a;
                    if (map.containsKey(strSubstring2)) {
                        try {
                            int i12 = ((b) map.get(strSubstring2)).f10100a;
                        } catch (NumberFormatException e12) {
                            e12.printStackTrace();
                        }
                        strReplace.substring(0, iLastIndexOf);
                    }
                }
            }
            aVar = aVar3;
        }
        fVar.put(str, aVar);
        return aVar;
    }
}
