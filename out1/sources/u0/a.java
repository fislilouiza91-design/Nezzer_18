package u0;

import android.support.v4.media.session.PlaybackStateCompat;
import android.taobao.windvane.config.EnvEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateInfoEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateTypeEnum;
import android.text.TextUtils;
import c1.n;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import r0.e;
import y.f;
import y.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ZipAppTypeEnum f16278a;
    public String errorCode;
    public boolean isInUse;
    public int tempPriority;
    public String name = CodeInputView.EMPTY_TEXT;
    public String installedVersion = "0.0";
    public long installedSeq = 0;
    public int status = -1;
    public boolean isOptional = false;
    public String mappingUrl = CodeInputView.EMPTY_TEXT;
    public ArrayList<String> folders = new ArrayList<>();
    public boolean isPreViewApp = false;
    public boolean isDamage = false;
    public boolean isInstantApp = false;
    public ArrayList<String> localFolders = new ArrayList<>();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f16282v = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f16283z = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f16281t = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f16280s = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f16279f = 5;

    /* JADX INFO: renamed from: u0.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0202a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16284a;

        static {
            int[] iArr = new int[EnvEnum.values().length];
            f16284a = iArr;
            try {
                iArr[EnvEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16284a[EnvEnum.PRE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16284a[EnvEnum.DAILY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public boolean equals(a aVar) {
        String str;
        String str2 = this.f16282v;
        if (str2 == null || aVar == null || (str = aVar.f16282v) == null || str2.equals(str)) {
            return aVar == null || this.f16280s == aVar.f16280s;
        }
        return false;
    }

    public String genMidPath(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.name);
        sb2.append("/");
        sb2.append((z10 || "0.0".equals(this.installedVersion)) ? this.f16282v : this.installedVersion);
        return sb2.toString();
    }

    public ZipAppTypeEnum getAppType() {
        for (ZipAppTypeEnum zipAppTypeEnum : ZipAppTypeEnum.values()) {
            if (zipAppTypeEnum.getValue() == (this.f16279f & 240)) {
                this.f16278a = zipAppTypeEnum;
                if (zipAppTypeEnum == ZipAppTypeEnum.ZIP_APP_TYPE_MINI_APP) {
                    this.isInstantApp = true;
                    this.f16278a = ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP;
                }
                return this.f16278a;
            }
        }
        return ZipAppTypeEnum.ZIP_APP_TYPE_UNKNOWN;
    }

    public ZipUpdateInfoEnum getInfo() {
        for (ZipUpdateInfoEnum zipUpdateInfoEnum : ZipUpdateInfoEnum.values()) {
            if (zipUpdateInfoEnum.getValue() == (this.f16279f & 12288)) {
                return zipUpdateInfoEnum;
            }
        }
        return ZipUpdateInfoEnum.ZIP_APP_TYPE_NORMAL;
    }

    public boolean getIs2GUpdate() {
        return (this.f16279f & PlaybackStateCompat.ACTION_PREPARE) != 0;
    }

    public boolean getIs3GUpdate() {
        return (this.f16279f & PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) != 0;
    }

    public String getNameAndSeq() {
        return this.name + "-" + this.installedSeq;
    }

    public String getNameandVersion() {
        return this.name + "_" + this.f16282v;
    }

    public int getPriority() {
        return (int) (this.f16279f & 15);
    }

    public ZipUpdateTypeEnum getUpdateType() {
        for (ZipUpdateTypeEnum zipUpdateTypeEnum : ZipUpdateTypeEnum.values()) {
            if (zipUpdateTypeEnum.getValue() == (this.f16279f & 3840)) {
                return zipUpdateTypeEnum;
            }
        }
        return ZipUpdateTypeEnum.ZIP_UPDATE_TYPE_PASSIVE;
    }

    public String getZipUrl() {
        if (this.f16283z.contains("wapp")) {
            this.f16283z = CodeInputView.EMPTY_TEXT;
        }
        e.a packageZipPrefixAdapter = e.getPackageZipPrefixAdapter();
        if (packageZipPrefixAdapter != null) {
            String packageZipPrefix = packageZipPrefixAdapter.getPackageZipPrefix(y.a.f16947l, this.isPreViewApp);
            if (!TextUtils.isEmpty(packageZipPrefix)) {
                this.f16283z = packageZipPrefix;
                n.a();
            }
        }
        if (TextUtils.isEmpty(this.f16283z)) {
            if (this.isPreViewApp && (isAppInstalled() || this.isInstantApp)) {
                this.isPreViewApp = false;
            }
            if (this.isPreViewApp) {
                g gVar = f.f16985a;
                if (TextUtils.isEmpty(gVar.f16998l)) {
                    int i10 = C0202a.f16284a[y.a.f16947l.ordinal()];
                    if (i10 == 1) {
                        this.f16283z = "http://wapp.m.taobao.com/";
                    } else if (i10 == 2) {
                        this.f16283z = "http://wapp.wapa.taobao.com/";
                    } else if (i10 != 3) {
                        this.f16283z = "http://wapp.m.taobao.com/";
                    } else {
                        this.f16283z = "http://wapp.waptest.taobao.com/";
                    }
                } else {
                    this.f16283z = gVar.f16998l;
                }
            } else {
                g gVar2 = f.f16985a;
                if (TextUtils.isEmpty(gVar2.f16997k)) {
                    int i11 = C0202a.f16284a[y.a.f16947l.ordinal()];
                    if (i11 == 1) {
                        this.f16283z = "https://ossgw.alicdn.com/awp/h5.m.taobao.com/";
                    } else if (i11 == 2) {
                        this.f16283z = "http://h5.wapa.taobao.com/";
                    } else if (i11 != 3) {
                        this.f16283z = "https://ossgw.alicdn.com/awp/h5.m.taobao.com/";
                    } else {
                        this.f16283z = "http://h5.waptest.taobao.com/";
                    }
                } else {
                    this.f16283z = gVar2.f16997k;
                }
            }
        }
        StringBuilder sb2 = new StringBuilder(this.f16283z);
        if ('/' != sb2.charAt(sb2.length() - 1)) {
            sb2.append("/");
        }
        sb2.append("app/");
        sb2.append(this.name);
        sb2.append("/app-");
        sb2.append(this.f16280s);
        if (!this.isPreViewApp && !y.a.f16947l.equals(EnvEnum.PRE) && this.f16282v.equals(this.installedVersion) && this.f16280s != this.installedSeq) {
            sb2.append("-incr");
        }
        sb2.append(".zip");
        return sb2.toString();
    }

    public boolean isAppInstalled() {
        return (0 == this.installedSeq || this.status == v0.b.ZIP_REMOVED) ? false : true;
    }
}
