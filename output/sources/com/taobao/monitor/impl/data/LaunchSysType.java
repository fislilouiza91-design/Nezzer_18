package com.taobao.monitor.impl.data;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Documented
@Retention(RetentionPolicy.SOURCE)
public @interface LaunchSysType {
    public static final String DEFAULT = "launchSysTypeDefault";
    public static final String ICON = "launchSysTypeIcon";
    public static final String LINK = "launchSysTypeLink";
    public static final String PUSH = "launchSysTypePush";
    public static final String SHARE = "launchSysTypeShare";
    public static final String SHORTCUTS = "launchSysTypeShortcuts";
}
