package zf;

import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageBody;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends androidx.room.e<AgooPushMessage> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.room.e
    public final void bind(o2.f fVar, AgooPushMessage agooPushMessage) {
        AgooPushMessage agooPushMessage2 = agooPushMessage;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1749159395")) {
            iSurgeon.surgeon$dispatch("-1749159395", new Object[]{this, fVar, agooPushMessage2});
            return;
        }
        if (agooPushMessage2.getMessageId() == null) {
            fVar.b0(1);
        } else {
            fVar.M(1, agooPushMessage2.getMessageId());
        }
        if (agooPushMessage2.getNotifyContentTargetUrl() == null) {
            fVar.b0(2);
        } else {
            fVar.M(2, agooPushMessage2.getNotifyContentTargetUrl());
        }
        if (agooPushMessage2.getCommand() == null) {
            fVar.b0(3);
        } else {
            fVar.M(3, agooPushMessage2.getCommand());
        }
        if (agooPushMessage2.getMessageType() == null) {
            fVar.b0(4);
        } else {
            fVar.M(4, agooPushMessage2.getMessageType());
        }
        if (agooPushMessage2.getMessageSource() == null) {
            fVar.b0(5);
        } else {
            fVar.M(5, agooPushMessage2.getMessageSource());
        }
        AgooPushMessageBody body = agooPushMessage2.getBody();
        if (body != null) {
            fVar.T(6, body.getViewType());
            if (body.getTemplateType() == null) {
                fVar.b0(7);
            } else {
                fVar.M(7, body.getTemplateType());
            }
            if (body.getTitle() == null) {
                fVar.b0(8);
            } else {
                fVar.M(8, body.getTitle());
            }
            if (body.getText() == null) {
                fVar.b0(9);
            } else {
                fVar.M(9, body.getText());
            }
            if (body.getSound() == null) {
                fVar.b0(10);
            } else {
                fVar.M(10, body.getSound());
            }
            if (body.getUrl() == null) {
                fVar.b0(11);
            } else {
                fVar.M(11, body.getUrl());
            }
            if (body.getImg() == null) {
                fVar.b0(12);
            } else {
                fVar.M(12, body.getImg());
            }
            String strD = l.d(body.getExts());
            if (strD == null) {
                fVar.b0(13);
            } else {
                fVar.M(13, strD);
            }
            String strC = l.c(body.getContent());
            if (strC == null) {
                fVar.b0(14);
            } else {
                fVar.M(14, strC);
            }
        } else {
            fVar.b0(6);
            fVar.b0(7);
            fVar.b0(8);
            fVar.b0(9);
            fVar.b0(10);
            fVar.b0(11);
            fVar.b0(12);
            fVar.b0(13);
            fVar.b0(14);
        }
        AgooPushMessageRecallInfo recallInfo = agooPushMessage2.getRecallInfo();
        if (recallInfo != null) {
            fVar.T(15, recallInfo.getStatus());
            fVar.T(16, recallInfo.getDisplayCount());
            fVar.T(17, recallInfo.getDisplayTime());
            fVar.T(18, recallInfo.getReceiveTime());
            fVar.T(19, recallInfo.getPriority());
            fVar.T(20, recallInfo.getNotifyId());
        } else {
            fVar.b0(15);
            fVar.b0(16);
            fVar.b0(17);
            fVar.b0(18);
            fVar.b0(19);
            fVar.b0(20);
        }
        if (agooPushMessage2.getMessageId() == null) {
            fVar.b0(21);
        } else {
            fVar.M(21, agooPushMessage2.getMessageId());
        }
    }

    @Override // androidx.room.e, androidx.room.o
    public final String createQuery() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1643679888") ? (String) iSurgeon.surgeon$dispatch("1643679888", new Object[]{this}) : "UPDATE OR REPLACE `agoo_push_message_table` SET `message_id` = ?,`notify_content_target_url` = ?,`command` = ?,`message_type` = ?,`message_source` = ?,`view_type` = ?,`template_type` = ?,`title` = ?,`text` = ?,`sound` = ?,`url` = ?,`img` = ?,`exts` = ?,`content` = ?,`recall_status` = ?,`recall_display_count` = ?,`recall_display_time` = ?,`recall_receive_time` = ?,`recall_priority` = ?,`recall_notify_id` = ? WHERE `message_id` = ?";
    }
}
