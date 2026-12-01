package com.taobao.message.uicommon.model;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class MessageDescVO implements Serializable {
    public static final int TYPE_CONTENT = 0;
    public static final int TYPE_STATE = 1;
    public List<ActiveContent> activeContent;
    public int command;
    public String content;
    public int type;
}
