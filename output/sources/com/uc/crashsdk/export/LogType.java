package com.uc.crashsdk.export;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LogType {
    public static final int ANR = 1048576;
    public static final String ANR_TYPE = "anr";
    public static final int JAVA = 16;
    public static final String JAVA_TYPE = "java";
    public static final int NATIVE = 1;
    public static final String NATIVE_TYPE = "jni";
    public static final int UNEXP = 256;
    public static final int UNEXP_ALL = 267386624;
    public static final int UNEXP_ANR = 1280;
    public static final int UNEXP_CRASH_JAVA = 33024;
    public static final int UNEXP_CRASH_NATIVE = 65792;
    public static final int UNEXP_DEPENDENCY_DIED = 131328;
    public static final int UNEXP_EXCESSIVE_RESOURCE_USAGE = 262400;
    public static final int UNEXP_EXIT = 8448;
    public static final int UNEXP_FREEZER = 524544;
    public static final int UNEXP_INITIALIZATION_FAILURE = 2097408;
    public static final int UNEXP_KILL_PROCESS = 4352;
    public static final int UNEXP_KNOWN_REASON = 267386112;
    public static final int UNEXP_LOW_MEMORY = 2304;
    public static final int UNEXP_OTHER = 768;
    public static final int UNEXP_OTHER_KILLED_BY_SYSTEM = 4194560;
    public static final int UNEXP_PACKAGE_STATE_CHANGE = 8388864;
    public static final int UNEXP_PACKAGE_UPDATED = 16777472;
    public static final int UNEXP_PERMISSION_CHANGE = 33554688;
    public static final int UNEXP_RESTART = 16640;
    public static final String UNEXP_TYPE = "unexp";
    public static final int UNEXP_USER_REQUESTED = 67109120;
    public static final int UNEXP_USER_STOPPED = 134217984;

    public static int addType(int i12, int i13) {
        return (i12 | i13) & 1048849;
    }

    public static boolean isForANR(int i12) {
        return (i12 & 1048576) != 0;
    }

    public static boolean isForJava(int i12) {
        return (i12 & 16) != 0;
    }

    public static boolean isForNative(int i12) {
        return (i12 & 1) != 0;
    }

    public static boolean isForUnexp(int i12) {
        return (i12 & 256) != 0;
    }

    public static int removeType(int i12, int i13) {
        return i12 & (~(i13 & 1048849));
    }
}
