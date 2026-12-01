package com.alibaba.global.message.ripple.push;

import androidx.annotation.Keep;
import com.taobao.message.kit.provider.NotificationTrackProvider;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class AccsMessage implements Serializable {
    private static final long serialVersionUID = 9214768389148173529L;
    public String channelId;
    public String content;
    public String imageUrl;
    public String messageId;
    public NotificationTrackProvider.NoticeEvent noticeEvent;
    public Serializable originMessage;
    public String receiverUserId;
    public String title;
    public String trace;
}
