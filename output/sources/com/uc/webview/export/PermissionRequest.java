package com.uc.webview.export;

import android.net.Uri;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.export.extension.Sdk2CoreHost;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public abstract class PermissionRequest {
    public static final String RESOURCE_AUDIO_CAPTURE = "android.webkit.resource.AUDIO_CAPTURE";
    public static final String RESOURCE_MIDI_SYSEX = "android.webkit.resource.MIDI_SYSEX";
    public static final String RESOURCE_PROTECTED_MEDIA_ID = "android.webkit.resource.PROTECTED_MEDIA_ID";
    public static final String RESOURCE_VIDEO_CAPTURE = "android.webkit.resource.VIDEO_CAPTURE";

    public abstract void deny();

    public void deny(boolean z12) {
        Sdk2CoreHost.impl().invoke(94782996, new Object[]{this, Boolean.valueOf(z12)});
    }

    public abstract Uri getOrigin();

    public abstract String[] getResources();

    public abstract void grant(String[] strArr);

    public void handleDefault() {
        Sdk2CoreHost.impl().invoke(9693985, new Object[]{this});
    }
}
