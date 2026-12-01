package xp1;

import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface b {
    boolean addFeature(Object obj);

    void asyncSetImageUrl(String str);

    boolean removeFeature(Class cls);

    void setAutoRelease(boolean z12);

    void setErrorImageResId(int i12);

    void setImageDrawable(Drawable drawable);

    void setImageResource(@DrawableRes int i12);

    void setImageUrl(String str);

    void setPlaceHoldForeground(Drawable drawable);

    void setPlaceHoldImageResId(int i12);

    void setSkipAutoSize(boolean z12);
}
