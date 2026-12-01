package cn1;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.lazada.msg.ui.component.messageflow.cmd.content.MetaData;
import com.lazada.msg.ui.component.messageflow.cmd.content.action.RedirectInfo;
import com.lazada.msg.ui.fragment.MessageListFragment;
import com.lazada.msg.ui.util.v;
import com.taobao.message.uicommon.model.MessageVO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends c<Object, RedirectInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final MessageListFragment a;

    public d(@NonNull MessageListFragment messageListFragment) {
        this.a = messageListFragment;
    }

    @Override // cn1.c
    public final void b(@NonNull MessageVO messageVO, @NonNull String str, @Nullable Object obj, @Nullable RedirectInfo redirectInfo, @Nullable MetaData metaData) {
        Context context;
        RedirectInfo redirectInfo2 = redirectInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-577850356")) {
            iSurgeon.surgeon$dispatch("-577850356", new Object[]{this, messageVO, str, obj, redirectInfo2, metaData});
            return;
        }
        if (redirectInfo2 == null || (context = this.a.getContext()) == null) {
            return;
        }
        String str2 = redirectInfo2.url;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Nav.d(context).z(v.a(Uri.parse(str2), messageVO.code).toString());
    }
}
