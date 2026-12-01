package bn1;

import android.content.DialogInterface;
import android.text.TextUtils;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import com.lazada.msg.ui.component.messageflow.cmd.content.CMDMessageContent;
import com.lazada.msg.ui.component.messageflow.cmd.content.MetaData;
import com.lazada.msg.ui.fragment.MessageListFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final MessageListFragment a;
    public final androidx.collection.a b;
    public AlertDialog c;

    public f(@NonNull MessageListFragment messageListFragment) {
        this.a = messageListFragment;
        androidx.collection.a aVar = new androidx.collection.a();
        this.b = aVar;
        aVar.put(CMDMessageContent.CMD_TYPE_BURN_UPDATE, 1L);
        aVar.put(CMDMessageContent.CMD_TYPE_OTHER_ENTER, 1L);
        aVar.put(CMDMessageContent.CMD_TYPE_OPEN_URL, 1L);
        aVar.put(CMDMessageContent.CMD_TYPE_REFRESH_PLUS_ACTION, 1L);
        aVar.put(CMDMessageContent.CMD_TYPE_REFRESH_QUICK_REPLY, 1L);
        aVar.put(CMDMessageContent.CMD_TYPE_REFRESH_TOP_BAR, 1L);
        aVar.put(CMDMessageContent.CMD_TYPE_REFRESH_TOP_FLOAT, 1L);
    }

    public final boolean a(String str, String str2, @NonNull MetaData metaData) {
        MetaData.Tip tip;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "767147541")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("767147541", new Object[]{this, str, str2, metaData})).booleanValue();
        }
        Long l = (Long) this.b.get(str);
        if (l != null && metaData.version <= l.longValue()) {
            return true;
        }
        if (!CMDMessageContent.CMD_LEVEL_LOW.equals(str2) && (tip = metaData.unsupportedTip) != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-141488484")) {
                iSurgeon2.surgeon$dispatch("-141488484", new Object[]{this, str2, tip});
                return false;
            }
            FragmentActivity activity = this.a.getActivity();
            if (activity != null) {
                if (CMDMessageContent.CMD_LEVEL_HIGH.equals(str2)) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-615520161")) {
                        iSurgeon3.surgeon$dispatch("-615520161", new Object[]{this, activity, tip});
                        return false;
                    }
                    AlertDialog alertDialog = this.c;
                    if (alertDialog == null || !alertDialog.isShowing()) {
                        gj1.b message = new gj1.b(activity, 0).setTitle(tip.title).setMessage(tip.content);
                        String str3 = tip.cancel;
                        if (!TextUtils.isEmpty(str3)) {
                            message.setNegativeButton(str3, new c());
                        }
                        String str4 = tip.confirm;
                        if (!TextUtils.isEmpty(str4)) {
                            message.setPositiveButton(str4, new d());
                        }
                        AlertDialog alertDialogCreate = message.create();
                        this.c = alertDialogCreate;
                        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: bn1.e
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                this.a.c = null;
                            }
                        });
                        this.c.show();
                        return false;
                    }
                    this.c.setTitle(tip.title);
                    this.c.setMessage(tip.content);
                    String str5 = tip.cancel;
                    Button button = this.c.getButton(-2);
                    if (TextUtils.isEmpty(str5)) {
                        if (button != null) {
                            button.setVisibility(8);
                        }
                        this.c.setButton(-2, (CharSequence) null, (DialogInterface.OnClickListener) null);
                    } else {
                        if (button != null) {
                            button.setText(str5);
                            button.setVisibility(0);
                        }
                        this.c.setButton(-2, str5, new a());
                    }
                    String str6 = tip.confirm;
                    Button button2 = this.c.getButton(-1);
                    if (TextUtils.isEmpty(str6)) {
                        if (button2 != null) {
                            button2.setVisibility(8);
                        }
                        this.c.setButton(-1, (CharSequence) null, (DialogInterface.OnClickListener) null);
                        return false;
                    }
                    if (button2 != null) {
                        button2.setText(str6);
                        button2.setVisibility(0);
                    }
                    this.c.setButton(-1, str6, new b());
                    return false;
                }
                ToastUtil.b(activity, 0, tip.content);
            }
        }
        return false;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122311704")) {
            iSurgeon.surgeon$dispatch("-1122311704", new Object[]{this});
            return;
        }
        AlertDialog alertDialog = this.c;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.c = null;
        }
    }
}
