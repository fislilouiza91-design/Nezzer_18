package com.uc.webview.base.cyclone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Cyclone {
    static final String TAG = "ucbs.cyclone";
    public static final int sLibLoadResult;

    static {
        int i;
        try {
            System.loadLibrary("cycloneuc");
            e = null;
            i = Errno.LoadLibrary_OK;
        } catch (NullPointerException e) {
            e = e;
            i = Errno.LoadLibrary_NullPointerException;
        } catch (SecurityException e2) {
            e = e2;
            i = -1002;
        } catch (UnsatisfiedLinkError e3) {
            e = e3;
            i = Errno.LoadLibrary_UnsatisfiedLinkError;
        } catch (Throwable th) {
            e = th;
            i = -1001;
        }
        if (e != null) {
            e.toString();
        }
        sLibLoadResult = i;
    }
}
