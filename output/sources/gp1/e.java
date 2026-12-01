package gp1;

import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface e {
    void onAddMessageEnable(boolean z12);

    void onDeleteSuccess(String str);

    void showEmptyView(boolean z12);

    void showQuickList(List<SellerQuickReplyInfo> list);
}
