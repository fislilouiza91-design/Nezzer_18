package t2;

import android.animation.TypeEvaluator;
import androidx.annotation.RestrictTo;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class f implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f68759a = new f();

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f12, Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        float f13 = ((iIntValue >> 24) & CommonSearchBar.STROKE_ALPHA_OPAQUE) / 255.0f;
        float f14 = ((iIntValue >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE) / 255.0f;
        float f15 = ((iIntValue >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE) / 255.0f;
        float f16 = (iIntValue & CommonSearchBar.STROKE_ALPHA_OPAQUE) / 255.0f;
        int iIntValue2 = ((Integer) obj2).intValue();
        float f17 = ((iIntValue2 >> 24) & CommonSearchBar.STROKE_ALPHA_OPAQUE) / 255.0f;
        float f18 = ((iIntValue2 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE) / 255.0f;
        float f19 = ((iIntValue2 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE) / 255.0f;
        float f22 = (iIntValue2 & CommonSearchBar.STROKE_ALPHA_OPAQUE) / 255.0f;
        float fPow = (float) Math.pow(f14, 2.2d);
        float fPow2 = (float) Math.pow(f15, 2.2d);
        float fPow3 = (float) Math.pow(f16, 2.2d);
        float fPow4 = (float) Math.pow(f18, 2.2d);
        float fPow5 = (float) Math.pow(f19, 2.2d);
        float fPow6 = (float) Math.pow(f22, 2.2d);
        float fA = androidx.appcompat.graphics.drawable.a.a(f17, f13, f12, f13);
        float fA2 = androidx.appcompat.graphics.drawable.a.a(fPow4, fPow, f12, fPow);
        float fA3 = androidx.appcompat.graphics.drawable.a.a(fPow5, fPow2, f12, fPow2);
        float fA4 = androidx.appcompat.graphics.drawable.a.a(fPow6, fPow3, f12, fPow3);
        float fPow7 = ((float) Math.pow(fA2, 0.45454545454545453d)) * 255.0f;
        float fPow8 = ((float) Math.pow(fA3, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf(Math.round(((float) Math.pow(fA4, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(fA * 255.0f) << 24) | (Math.round(fPow8) << 8));
    }
}
