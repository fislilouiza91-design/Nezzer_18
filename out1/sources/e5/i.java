package e5;

import android.view.ViewGroup;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface i {
    ViewGroup.LayoutParams generateLayoutParams(AHEWidgetNode aHEWidgetNode);

    g getFlattenHolder();

    void setWidgetNode(AHEWidgetNode aHEWidgetNode);

    boolean updateLayoutParams(ViewGroup.LayoutParams layoutParams, AHEWidgetNode aHEWidgetNode);
}
