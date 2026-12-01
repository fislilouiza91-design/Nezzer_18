package cn1;

import android.content.DialogInterface;
import android.text.TextUtils;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.cmd.content.MetaData;
import com.lazada.msg.ui.component.messageflow.cmd.content.commanddata.OtherEnterCommandData;
import com.lazada.msg.ui.fragment.MessageListFragment;
import com.taobao.message.kit.util.Env;
import com.taobao.message.uicommon.model.MessageVO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends c<OtherEnterCommandData, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final MessageListFragment a;
    public final String b = ne.a.c(com.aidc.immortal.a.a);
    public AlertDialog c;

    public g(@NonNull MessageListFragment messageListFragment) {
        this.a = messageListFragment;
    }

    @Override // cn1.c
    public final void b(@NonNull MessageVO messageVO, @NonNull String str, @Nullable OtherEnterCommandData otherEnterCommandData, @Nullable Object obj, @Nullable MetaData metaData) {
        final FragmentActivity activity;
        OtherEnterCommandData otherEnterCommandData2 = otherEnterCommandData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "56224225")) {
            iSurgeon.surgeon$dispatch("56224225", new Object[]{this, messageVO, str, otherEnterCommandData2, obj, metaData});
            return;
        }
        if (otherEnterCommandData2 != null) {
            String str2 = this.b;
            if ((str2 != null && str2.equals(otherEnterCommandData2.loginDeviceId)) || (activity = this.a.getActivity()) == null || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            AlertDialog alertDialog = this.c;
            if (alertDialog == null || !alertDialog.isShowing()) {
                this.c = new gj1.b(activity, 0).setCancelable(Env.isDebug()).setTitle(otherEnterCommandData2.logoutTitle).setMessage(otherEnterCommandData2.logoutMsg).setPositiveButton(otherEnterCommandData2.logoutButton, new DialogInterface.OnClickListener() { // from class: cn1.f
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        activity.finishAfterTransition();
                        dialogInterface.dismiss();
                    }
                }).show();
                return;
            }
            this.c.setTitle(otherEnterCommandData2.logoutTitle);
            this.c.setMessage(otherEnterCommandData2.logoutMsg);
            String str3 = otherEnterCommandData2.logoutButton;
            Button button = this.c.getButton(-1);
            if (TextUtils.isEmpty(str3)) {
                if (button != null) {
                    button.setVisibility(8);
                }
                this.c.setButton(-1, (CharSequence) null, (DialogInterface.OnClickListener) null);
            } else {
                if (button != null) {
                    button.setText(str3);
                    button.setVisibility(0);
                }
                this.c.setButton(-1, otherEnterCommandData2.logoutButton, new DialogInterface.OnClickListener() { // from class: cn1.e
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        activity.finishAfterTransition();
                        dialogInterface.dismiss();
                    }
                });
            }
        }
    }
}
