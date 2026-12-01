package com.aliexpress.android.moduleaidetail.legacy.smartsku.data.model;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/smartsku/data/model/AddToMyPicksInfo;", "Ljava/io/Serializable;", "()V", "bannerColor", InitSecurityBridge.BLANK_STRING, "bannerText", "countDown", InitSecurityBridge.BLANK_STRING, "countdownLabel", "endColor", "noticeText", "points", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaidetail/legacy/smartsku/data/model/AddToMyPickPoint;", "progress", InitSecurityBridge.BLANK_STRING, "startColor", "type", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AddToMyPicksInfo implements Serializable {

    @JvmField
    @Nullable
    public String bannerColor;

    @JvmField
    @Nullable
    public String bannerText;

    @JvmField
    public long countDown = -1;

    @JvmField
    @Nullable
    public String countdownLabel;

    @JvmField
    @Nullable
    public String endColor;

    @JvmField
    @Nullable
    public String noticeText;

    @JvmField
    @Nullable
    public List<AddToMyPickPoint> points;

    @JvmField
    public float progress;

    @JvmField
    @Nullable
    public String startColor;

    @JvmField
    @Nullable
    public String type;
}
