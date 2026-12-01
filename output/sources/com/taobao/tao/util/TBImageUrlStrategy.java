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
        public static final Area search = new Area("search");
        public static final Area detail = new Area("detail");
        public static final Area shop = new Area("shop");
        public static final Area weitao = new Area(ImageStrategyConfig.WEITAO);
        public static final Area weapp = new Area(ImageStrategyConfig.WEAPP);
        public static final Area weappsharpen = new Area(ImageStrategyConfig.WEAPPSHARPEN);
        public static final Area bala = new Area(ImageStrategyConfig.BALA);
        public static final Area home = new Area("home");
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
    public String decideLowNetUrl(String str, int i12, Area area, CutType cutType) {
        return decideUrl(str, i12, area, 0L, -1, -1, cutType, true, true, true);
    }

    public String decideUrl(String str, int i12) {
        return decideUrl(str, i12, Area.non, 0L, -1, -1, CutType.non);
    }

    public String decideUrl10000Height(String str, int i12, Area area, long j12) {
        return decideUrl(str, i12, area, j12, 0, 10000, CutType.non);
    }

    public String decideUrl10000Width(String str, int i12, Area area, long j12) {
        return decideUrl(str, i12, area, j12, 10000, 0, CutType.non);
    }

    public void setQuality(int i12) {
    }

    private TBImageUrlStrategy() {
    }

    @Deprecated
    public String decideLowNetUrl(String str, int i12, Area area, CutType cutType, String str2, String str3) {
        return decideUrl(str, i12, area, 0L, -1, -1, cutType, true, true, true);
    }

    public String decideUrl(String str, int i12, CutType cutType) {
        return decideUrl(str, i12, Area.non, 0L, -1, -1, cutType);
    }

    @Deprecated
    public String decideLowNetUrl(String str, int i12, Area area, CutType cutType, long j12, int i13, int i14, String str2, String str3, boolean z12) {
        return decideUrl(str, i12, area, j12, i13, i14, cutType, z12, true, true);
    }

    public String decideUrl(String str, int i12, Area area) {
        return decideUrl(str, i12, area, 0L, -1, -1, CutType.non);
    }

    public String decideUrl(String str, int i12, Area area, long j12) {
        return decideUrl(str, i12, area, j12, -1, -1, CutType.non);
    }

    public String decideUrl(String str, int i12, Area area, long j12, int i13, int i14, CutType cutType) {
        return decideUrl(str, i12, area, j12, i13, i14, cutType, true, true, true);
    }

    public String decideUrl(String str, int i12, Area area, long j12, boolean z12, boolean z13, boolean z14) {
        return decideUrl(str, i12, area, j12, -1, -1, CutType.non, z12, z13, z14);
    }

    private String decideUrl(String str, int i12, Area area, long j12, int i13, int i14, CutType cutType, boolean z12, boolean z13, boolean z14) {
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
        return a0.b(new StringBuilder(), TaobaoImageUrlStrategy.getInstance().decideUrl(str, i12, area.getArea(), cutType2, i13, i14, z12, z13, z14), END_IMAGE_URL);
    }
}
