package com.uc.webview.base.cyclone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Cyclone {
    static final String TAG = "ucbs.cyclone";
    public static final int sLibLoadResult;

    static {
        int i12;
        try {
            System.loadLibrary("cycloneuc");
            e = null;
            i12 = -1000;
        } catch (NullPointerException e12) {
            e = e12;
            i12 = Errno.LoadLibrary_NullPointerException;
        } catch (SecurityException e13) {
            e = e13;
            i12 = -1002;
        } catch (UnsatisfiedLinkError e14) {
            e = e14;
            i12 = Errno.LoadLibrary_UnsatisfiedLinkError;
        } catch (Throwable th2) {
            e = th2;
            i12 = -1001;
        }
        if (e != null) {
            e.toString();
        }
        sLibLoadResult = i12;
    }
}
