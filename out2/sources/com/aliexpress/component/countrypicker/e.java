package com.aliexpress.component.countrypicker;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(@NonNull AEBasicActivity aEBasicActivity) {
        ViewGroup viewGroup;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-320534663")) {
            iSurgeon.surgeon$dispatch("-320534663", new Object[]{aEBasicActivity});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1346610518")) {
            iSurgeon2.surgeon$dispatch("-1346610518", new Object[]{aEBasicActivity, -1});
            return;
        }
        if (Build.VERSION.SDK_INT >= 35 && (viewGroup = (ViewGroup) aEBasicActivity.findViewById(R.id.content)) != null && viewGroup.getChildCount() > 0) {
            View childAt = viewGroup.getChildAt(0);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1965418986")) {
                iSurgeon3.surgeon$dispatch("1965418986", new Object[]{childAt});
            } else {
                d dVar = new d();
                WeakHashMap weakHashMap = ViewCompat.a;
                ViewCompat.i.u(childAt, dVar);
                ViewCompat.h.c(childAt);
            }
            if (childAt instanceof ViewGroup) {
                ViewGroup viewGroup2 = (ViewGroup) childAt;
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1734682653")) {
                    viewGroup2 = (ViewGroup) iSurgeon4.surgeon$dispatch("-1734682653", new Object[]{viewGroup2});
                } else if (viewGroup2.getChildCount() != 0) {
                    if (viewGroup2 instanceof FrameLayout) {
                        for (int i = 0; i < viewGroup2.getChildCount(); i++) {
                            View childAt2 = viewGroup2.getChildAt(i);
                            if (childAt2 instanceof ViewGroup) {
                                viewGroup2 = (ViewGroup) childAt2;
                                break;
                            }
                        }
                    } else if (viewGroup2 instanceof LinearLayout) {
                        for (int childCount = viewGroup2.getChildCount() - 1; childCount >= 0; childCount--) {
                            View childAt3 = viewGroup2.getChildAt(childCount);
                            if (childAt3 instanceof ViewGroup) {
                                viewGroup2 = (ViewGroup) childAt3;
                                break;
                            }
                        }
                    }
                }
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "332419043")) {
                    iSurgeon5.surgeon$dispatch("332419043", new Object[]{viewGroup2});
                    return;
                }
                com.aliexpress.android.aeaicart.ui.a aVar = new com.aliexpress.android.aeaicart.ui.a(1);
                WeakHashMap weakHashMap2 = ViewCompat.a;
                ViewCompat.i.u(viewGroup2, aVar);
                ViewCompat.h.c(viewGroup2);
            }
        }
    }
}
