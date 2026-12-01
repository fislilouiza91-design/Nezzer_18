package com.taobao.tao.util;

import aq0.a0;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.tao.image.Logger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class TBImageUrlStrategy {
    public static final String END_IMAGE_URL = "END_IMAGE_URL";

    /* JADX INFO: renamed from: com.taobao.tao.util.TBImageUrlStrategy$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$tao$util$TBImageUrlStrategy$CutType;

        static {
            int[] iArr = new int[CutType.values().length];
            $SwitchMap$com$taobao$tao$util$TBImageUrlStrategy$CutType = iArr;
            try {
                iArr[CutType.xz.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static class Area {
        String mArea;
        public static final Area search = new Area(ImageStrategyConfig.SEARCH);
        public static final Area detail = new Area(ImageStrategyConfig.DETAIL);
        public static final Area shop = new Area(ImageStrategyConfig.SHOP);
        public static final Area weitao = new Area(ImageStrategyConfig.WEITAO);
        public static final Area weapp = new Area(ImageStrategyConfig.WEAPP);
        public static final Area weappsharpen = new Area(ImageStrategyConfig.WEAPPSHARPEN);
        public static final Area bala = new Area(ImageStrategyConfig.BALA);
        public static final Area home = new Area(ImageStrategyConfig.HOME);
        public static final Area tbchannel = new Area(ImageStrategyConfig.TBCHANNEL);
        public static final Area non = new Area("default");

        private Area(String str) {
            this.mArea = str;
        }

        public String getArea() {
            return this.mArea;
        }
    }

    public enum CutType {
        xz("xz"),
        non("");

        String mCutType;

        CutType(String str) {
            this.mCutType = str;
        }

        public String getCutType() {
            return this.mCutType;
        }
    }

    public enum ImageQuality {
        q90("q90"),
        q75("q75"),
        q60("q60"),
        q50("q50"),
        q30("q30"),
        non("");

        String mImageQuality;

        ImageQuality(String str) {
            this.mImageQuality = str;
        }

        public String getImageQuality() {
            return this.mImageQuality;
        }
    }

    public enum ImageSharpen {
        s100("s100"),
        s110("s110"),
        s120("s120"),
        s130("s130"),
        s140("s140"),
        s150("s150"),
        non("");

        String mImageSharpen;

        ImageSharpen(String str) {
            this.mImageSharpen = str;
        }

        public String getImageSharpen() {
            return this.mImageSharpen;
        }
    }

    public static class TBImageUrlStrategyHolder {
        public static final TBImageUrlStrategy instance = new TBImageUrlStrategy(null);

        private TBImageUrlStrategyHolder() {
        }
    }

    public /* synthetic */ TBImageUrlStrategy(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static TBImageUrlStrategy getInstance() {
        return TBImageUrlStrategyHolder.instance;
    }

    public String convergenceUrl(String str) {
        return TaobaoImageUrlStrategy.getInstance().convergenceUrl(str);
    }

    @Deprecated
    public String decideLowNetUrl(String str, int i, Area area, CutType cutType) {
        return decideUrl(str, i, area, 0L, -1, -1, cutType, true, true, true);
    }

    public String decideUrl(String str, int i) {
        return decideUrl(str, i, Area.non, 0L, -1, -1, CutType.non);
    }

    public String decideUrl10000Height(String str, int i, Area area, long j) {
        return decideUrl(str, i, area, j, 0, 10000, CutType.non);
    }

    public String decideUrl10000Width(String str, int i, Area area, long j) {
        return decideUrl(str, i, area, j, 10000, 0, CutType.non);
    }

    public void setQuality(int i) {
    }

    private TBImageUrlStrategy() {
    }

    @Deprecated
    public String decideLowNetUrl(String str, int i, Area area, CutType cutType, String str2, String str3) {
        return decideUrl(str, i, area, 0L, -1, -1, cutType, true, true, true);
    }

    public String decideUrl(String str, int i, CutType cutType) {
        return decideUrl(str, i, Area.non, 0L, -1, -1, cutType);
    }

    @Deprecated
    public String decideLowNetUrl(String str, int i, Area area, CutType cutType, long j, int i2, int i3, String str2, String str3, boolean z) {
        return decideUrl(str, i, area, j, i2, i3, cutType, z, true, true);
    }

    public String decideUrl(String str, int i, Area area) {
        return decideUrl(str, i, area, 0L, -1, -1, CutType.non);
    }

    public String decideUrl(String str, int i, Area area, long j) {
        return decideUrl(str, i, area, j, -1, -1, CutType.non);
    }

    public String decideUrl(String str, int i, Area area, long j, int i2, int i3, CutType cutType) {
        return decideUrl(str, i, area, j, i2, i3, cutType, true, true, true);
    }

    public String decideUrl(String str, int i, Area area, long j, boolean z, boolean z2, boolean z3) {
        return decideUrl(str, i, area, j, -1, -1, CutType.non, z, z2, z3);
    }

    private String decideUrl(String str, int i, Area area, long j, int i2, int i3, CutType cutType, boolean z, boolean z2, boolean z3) {
        TaobaoImageUrlStrategy.CutType cutType2;
        if (!TaobaoImageUrlStrategy.getInstance().isCdnImage(str)) {
            Logger.w(Logger.COMMON_TAG, "origin not cdn url:%s", str);
            return str;
        }
        if (AnonymousClass1.$SwitchMap$com$taobao$tao$util$TBImageUrlStrategy$CutType[cutType.ordinal()] != 1) {
            cutType2 = TaobaoImageUrlStrategy.CutType.non;
        } else {
            cutType2 = TaobaoImageUrlStrategy.CutType.xz;
        }
        return a0.b(new StringBuilder(), TaobaoImageUrlStrategy.getInstance().decideUrl(str, i, area.getArea(), cutType2, i2, i3, z, z2, z3), END_IMAGE_URL);
    }
}
