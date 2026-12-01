package com.lazada.msg.ui.util;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.media.image.ImageInfo;
import com.taobao.message.opensdk.util.DisplayUtil;
import com.taobao.tao.image.ImageStrategyConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    static {
        ImageStrategyConfig.newBuilderWithName("default", 72).build();
    }

    @NonNull
    public static void a(@NonNull View view, int i, int i2, @Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-602090463")) {
            iSurgeon.surgeon$dispatch("-602090463", new Object[]{view, Integer.valueOf(i), Integer.valueOf(i2), str, str2});
            return;
        }
        if (i <= 0) {
            i = DisplayUtil.dip2px(200.0f);
        }
        if (i2 <= 0) {
            i2 = DisplayUtil.dip2px(220.0f);
        }
        int iDip2px = DisplayUtil.dip2px(220.0f);
        int iDip2px2 = DisplayUtil.dip2px(60.0f);
        float f = i2 / i;
        if (f < 2.5f) {
            if (f <= 0.4f) {
                int i3 = iDip2px2;
                iDip2px2 = iDip2px;
                iDip2px = i3;
            } else if (f > 1.0f) {
                int i4 = (int) (iDip2px / f);
                if (i4 >= iDip2px2) {
                    iDip2px2 = i4;
                }
            } else {
                int i5 = (int) (f * iDip2px);
                if (i5 >= iDip2px2) {
                    iDip2px2 = i5;
                }
                int i6 = iDip2px2;
                iDip2px2 = iDip2px;
                iDip2px = i6;
            }
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iDip2px;
        layoutParams.width = iDip2px2;
        view.setLayoutParams(layoutParams);
        MessageLog.d("ImageTool", "image##" + str + " orginWidth: " + i + " orginHeight: " + i2 + " >> actualHeight: " + iDip2px + " actualWidth: " + iDip2px2);
    }

    @NonNull
    public static void b(@NonNull View view, @NonNull ImageInfo imageInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1319127828")) {
            iSurgeon.surgeon$dispatch("-1319127828", new Object[]{view, imageInfo});
        } else {
            a(view, imageInfo.origWidth, imageInfo.origHeight, imageInfo.origPath, imageInfo.other);
        }
    }
}
