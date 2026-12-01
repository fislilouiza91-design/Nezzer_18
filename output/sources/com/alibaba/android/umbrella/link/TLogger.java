package com.alibaba.android.umbrella.link;

import androidx.annotation.NonNull;
import com.taobao.android.AliLogInterface;
import java.io.Serializable;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class TLogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Random f11337a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile AliLogInterface f11338b;

    public static final class LinkLogTLogDO implements Serializable {
        String umb1;
        String umb10;
        String umb11;
        String umb12;
        public String umb13;
        public String umb14;
        public String umb15;
        public String umb16;
        public String umb17;
        public String umb18;
        public String umb19;
        String umb2;
        Object umb20;
        String umb21;
        String umb22;
        String umb23;
        String umb24;
        String umb25;
        String umb26;
        String umb27;
        String umb28;
        String umb29;
        String umb3;
        String umb30;
        String umb31;
        String umb32;
        String umb33;
        String umb34;
        String umb35;
        String umb4;
        String umb5;
        String umb6;
        String umb7;
        String umb8;
        String umb9;

        public static void main(String[] strArr) {
            LinkLogTLogDO linkLogTLogDO = new LinkLogTLogDO();
            linkLogTLogDO.umb1 = "main";
            linkLogTLogDO.umb2 = "child";
        }
    }

    public static void a(@NonNull AliLogInterface aliLogInterface, c cVar, String str, int i12, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cVar.f11344a);
        sb2.append("↕︎");
        sb2.append(cVar.f11345b);
        sb2.append("↕︎");
        sb2.append(cVar.f11350g);
        sb2.append("↕︎");
        sb2.append(i12);
        sb2.append("↕︎");
        aliLogInterface.loge("umbrella", "umbrella", b.b.a(str2, "↕︎", str, sb2));
    }
}
