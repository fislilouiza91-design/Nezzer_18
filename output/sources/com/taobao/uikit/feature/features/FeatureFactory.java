package com.taobao.uikit.feature.features;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import com.alibaba.global.payment.ui.utils.UltronCreditCardValidationUtil;
import com.taobao.uikit.utils.UIKITLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FeatureFactory {
    public static final int PRIORITY_ABOVE_NORMAL = 750;
    public static final int PRIORITY_BELOW_NORMAL = 250;
    public static final int PRIORITY_HIGHEST = 1000;
    public static final int PRIORITY_LOWEST = 0;
    public static final int PRIORITY_NORMAL = 500;
    private static final HashMap<String, AttachInfo> featureMap;
    private static FeatureFactory mSelf;

    public static class AttachInfo {
        int id;
        int priority;

        public AttachInfo(int i12, int i13) {
            this.id = i12;
            this.priority = i13;
        }
    }

    static {
        HashMap<String, AttachInfo> map = new HashMap<>();
        featureMap = map;
        mSelf = new FeatureFactory();
        map.put("com.taobao.uikit.feature.features.ClickDrawableMaskFeature", new AttachInfo(4, PRIORITY_ABOVE_NORMAL));
        map.put("com.taobao.uikit.feature.features.RatioFeature", new AttachInfo(13, 500));
        map.put("com.taobao.uikit.feature.features.RoundRectFeature", new AttachInfo(17, 500));
        map.put("com.taobao.uikit.feature.features.RoundFeature", new AttachInfo(16, 500));
        map.put("com.taobao.uikit.feature.features.ClickViewMaskFeature", new AttachInfo(5, 250));
        map.put("com.taobao.uikit.feature.features.BinaryPageFeature", new AttachInfo(1, 500));
        map.put("com.taobao.uikit.feature.features.PinnedHeaderFeature", new AttachInfo(11, 500));
        map.put("com.taobao.uikit.feature.features.PullToRefreshFeature", new AttachInfo(12, 500));
        map.put("com.taobao.uikit.feature.features.StickyScrollFeature", new AttachInfo(20, 500));
        map.put("com.taobao.uikit.feature.features.ParallaxScrollFeature", new AttachInfo(9, 500));
        map.put("com.taobao.uikit.feature.features.BounceScrollFeature", new AttachInfo(2, 500));
        map.put("com.taobao.uikit.feature.features.PencilShapeFeature", new AttachInfo(10, 500));
        map.put("com.taobao.uikit.feature.features.AutoScaleFeature", new AttachInfo(0, 500));
        map.put("com.taobao.uikit.feature.features.RotateFeature", new AttachInfo(15, 500));
        map.put("com.taobao.uikit.feature.features.ImageSaveFeature", new AttachInfo(8, 500));
        map.put("com.taobao.uikit.feature.features.CellAnimatorFeature", new AttachInfo(3, 500));
        map.put("com.taobao.uikit.feature.features.RecyclerCellAnimatorFeature", new AttachInfo(14, 500));
        map.put("com.taobao.uikit.feature.features.DragToRefreshFeature", new AttachInfo(6, 500));
        map.put("com.taobao.uikit.feature.features.ImageShapeFeature", new AttachInfo(7, 500));
        map.put("com.taobao.uikit.extend.feature.features.SmoothScrollFeature", new AttachInfo(19, 500));
        map.put("com.taobao.uikit.extend.feature.features.SmoothRecyclerScrollFeature", new AttachInfo(18, 500));
    }

    public static void addFeature(String str, int i12, int i13) {
        HashMap<String, AttachInfo> map = featureMap;
        if (map.containsKey(str)) {
            return;
        }
        map.put(str, new AttachInfo(i12, i13));
    }

    public static <T extends View> ArrayList<AbsFeature<? super T>> creator(Context context, TypedArray typedArray) {
        UltronCreditCardValidationUtil.AnonymousClass2 anonymousClass2 = (ArrayList<AbsFeature<? super T>>) new ArrayList();
        for (Map.Entry<String, AttachInfo> entry : featureMap.entrySet()) {
            String key = entry.getKey();
            int i12 = entry.getValue().id;
            if (i12 >= 0 && typedArray.getBoolean(i12, false)) {
                try {
                    anonymousClass2.add(Class.forName(key).newInstance());
                } catch (ClassNotFoundException e12) {
                    UIKITLog.e("Android UiKit", "can't find feature by id", new Object[0]);
                    e12.printStackTrace();
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
        }
        return anonymousClass2;
    }

    public static int getFeaturePriority(String str) {
        HashMap<String, AttachInfo> map = featureMap;
        if (map.containsKey(str)) {
            return map.get(str).priority;
        }
        return 0;
    }
}
