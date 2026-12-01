package com.taobao.tao.remotebusiness;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface InteractOption {
    public static final String ACTION_RETRY = "retry";
    public static final String ANTI_ATTACK = "anti_attack";
    public static final String INTERACT_FINISH = "interact_finish";
    public static final String LOGIN = "login";

    @Retention(RetentionPolicy.SOURCE)
    public @interface Definition {
    }
}
