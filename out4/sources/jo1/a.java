package jo1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.lazada.msg.ui.component.messageflow.message.voucher.VoucherContent;
import com.lazada.msg.ui.util.c0;
import com.lazada.msg.ui.util.r0;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.message.common.constant.EventConstants;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.uicommon.model.MessageVO;
import gn1.c;
import gn1.h;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends c<VoucherContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: jo1.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0092a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ MessageVO a;
        public final /* synthetic */ TextView b;

        public ViewOnClickListenerC0092a(MessageVO messageVO, TextView textView) {
            this.a = messageVO;
            this.b = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "557371857")) {
                iSurgeon.surgeon$dispatch("557371857", new Object[]{this, view});
                return;
            }
            HashMap map = new HashMap();
            MessageVO messageVO = this.a;
            map.put(EventConstants.EVENT_KEY_MESSAGE_CODE, messageVO.code.getId());
            map.put("cardType", messageVO.type);
            map.put("objectId", ((VoucherContent) messageVO.content).voucherId);
            Object obj = messageVO.tag;
            if (obj instanceof MessageDO) {
                MessageDO messageDO = (MessageDO) obj;
                Map<String, Object> map2 = messageDO.bodyExt;
                if (map2 != null && map2.containsKey("fromAppKey")) {
                    map.put("fromAppKey", messageDO.bodyExt.get("fromAppKey").toString());
                }
                map.put("conversationId", messageDO.conversationCode.getId());
                map.put("senderId", messageVO.senderId);
                map.put("receiverId", messageDO.receiverId);
                map.put(RemoteMessageConst.SEND_TIME, "" + messageDO.sendTime);
                map.put("currentTime", "" + System.currentTimeMillis());
                map.put("readStatus", "" + messageDO.readStatus);
                map.put("tempId", String.valueOf(messageDO.messageDataType));
            }
            ConfigManager.getInstance().getMessageUTTrackProvider().onIMMonitorReport("Collect_Coupon_Click", map);
            r0.g(map);
            String string = this.b.getContext().getResources().getString(2131888042);
            VoucherContent voucherContent = (VoucherContent) messageVO.content;
            c0.a(voucherContent.actionCode, voucherContent.sellerMasterUserId, string, map, true);
        }
    }

    @Override // gn1.c
    public final void a(h hVar, MessageVO<VoucherContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1187970763")) {
            iSurgeon.surgeon$dispatch("-1187970763", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        TextView textView = (TextView) hVar.h.findViewById(2131363982);
        TextView textView2 = (TextView) hVar.h.findViewById(2131363981);
        TextView textView3 = (TextView) hVar.h.findViewById(2131364054);
        String str = ((VoucherContent) messageVO.content).currency;
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            str = ((VoucherContent) messageVO.content).discountUnit;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
        }
        StringBuilder sbA = m0.b.a(str);
        sbA.append(((VoucherContent) messageVO.content).discount);
        textView.setText(sbA.toString());
        String str3 = ((VoucherContent) messageVO.content).minOrderAmount;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1776199359")) {
            str2 = (String) iSurgeon2.surgeon$dispatch("-1776199359", new Object[]{this, textView2, str3});
        } else if (!TextUtils.isEmpty(str3)) {
            try {
                str2 = MessageFormat.format(textView2.getResources().getString(2131888043), str3);
            } catch (Exception unused) {
                str2 = str3;
            }
        }
        textView2.setText(str2);
        if (TextUtils.isEmpty(((VoucherContent) messageVO.content).minOrderAmount)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
        }
        if (!TextUtils.isEmpty(((VoucherContent) messageVO.content).actionCode) && !km1.a.b().h()) {
            textView3.setOnClickListener(new ViewOnClickListenerC0092a(messageVO, textView3));
        }
        if (km1.a.b().h()) {
            textView3.setText(textView3.getResources().getString(2131888738));
        } else {
            textView3.setText(textView3.getResources().getString(2131888131));
        }
    }

    @Override // gn1.c
    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "883686392")) {
            return ((Integer) iSurgeon.surgeon$dispatch("883686392", new Object[]{this})).intValue();
        }
        return 2131558898;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "687675478") ? (VoucherContent) iSurgeon.surgeon$dispatch("687675478", new Object[]{this, map, map2}) : new VoucherContent().fromMap((Map<String, Object>) map);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142930014")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1142930014", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(AKAbilityErrorCode.ABILITY_ERROR_CODE_TOAST_ERROR));
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1474501461") ? (h) iSurgeon.surgeon$dispatch("1474501461", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.a.c(viewGroup, i, this);
    }
}
