package com.alibaba.aliexpresshd.home.splash.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.a;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.service.utils.x;
import com.taobao.tao.powermsg.model.ReportInfo;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import d20.c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SplashScreen implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<SplashScreen> CREATOR = new Parcelable.Creator<SplashScreen>() { // from class: com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SplashScreen createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "733983894") ? (SplashScreen) iSurgeon.surgeon$dispatch("733983894", new Object[]{this, parcel}) : new SplashScreen(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SplashScreen[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "122520503") ? (SplashScreen[]) iSurgeon.surgeon$dispatch("122520503", new Object[]{this, Integer.valueOf(i12)}) : new SplashScreen[i12];
        }
    };
    public GlobalControl globalControl;
    public List<Screen> screens;
    public long updateTime;

    public static class AnimationPojo implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<AnimationPojo> CREATOR = new Parcelable.Creator<AnimationPojo>() { // from class: com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen.AnimationPojo.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AnimationPojo createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2047320462") ? (AnimationPojo) iSurgeon.surgeon$dispatch("2047320462", new Object[]{this, parcel}) : new AnimationPojo(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AnimationPojo[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1182917943") ? (AnimationPojo[]) iSurgeon.surgeon$dispatch("1182917943", new Object[]{this, Integer.valueOf(i12)}) : new AnimationPojo[i12];
            }
        };
        public List<String> animationBizIds;
        public String animationTarget;

        public AnimationPojo() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1481509590")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1481509590", new Object[]{this})).intValue();
            }
            return 0;
        }

        public void readFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-485507046")) {
                iSurgeon.surgeon$dispatch("-485507046", new Object[]{this, parcel});
            } else {
                this.animationBizIds = parcel.createStringArrayList();
                this.animationTarget = parcel.readString();
            }
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-521970896")) {
                return (String) iSurgeon.surgeon$dispatch("-521970896", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("AnimationPojo{animationBizIds=");
            sb2.append(this.animationBizIds);
            sb2.append(", animationTarget='");
            return a0.b(sb2, this.animationTarget, "'}");
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1934756065")) {
                iSurgeon.surgeon$dispatch("1934756065", new Object[]{this, parcel, Integer.valueOf(i12)});
            } else {
                parcel.writeStringList(this.animationBizIds);
                parcel.writeString(this.animationTarget);
            }
        }

        public AnimationPojo(Parcel parcel) {
            this.animationBizIds = parcel.createStringArrayList();
            this.animationTarget = parcel.readString();
        }
    }

    public static class AnimationResource implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<AnimationResource> CREATOR = new Parcelable.Creator<AnimationResource>() { // from class: com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen.AnimationResource.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AnimationResource createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1939169274") ? (AnimationResource) iSurgeon.surgeon$dispatch("1939169274", new Object[]{this, parcel}) : new AnimationResource(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AnimationResource[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "962096119") ? (AnimationResource[]) iSurgeon.surgeon$dispatch("962096119", new Object[]{this, Integer.valueOf(i12)}) : new AnimationResource[i12];
            }
        };
        public String animationLinkImage;
        public String code;
        public String downgradeImage;
        public String url;

        public AnimationResource() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "71165152")) {
                return ((Integer) iSurgeon.surgeon$dispatch("71165152", new Object[]{this})).intValue();
            }
            return 0;
        }

        public void readFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1078562012")) {
                iSurgeon.surgeon$dispatch("-1078562012", new Object[]{this, parcel});
                return;
            }
            this.code = parcel.readString();
            this.downgradeImage = parcel.readString();
            this.animationLinkImage = parcel.readString();
            this.url = parcel.readString();
        }

        @NonNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1383417798")) {
                return (String) iSurgeon.surgeon$dispatch("-1383417798", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("AnimationResource{code='");
            sb2.append(this.code);
            sb2.append("', downgradeImage='");
            sb2.append(this.downgradeImage);
            sb2.append("', animationLinkImage='");
            sb2.append(this.animationLinkImage);
            sb2.append("', url='");
            return a0.b(sb2, this.url, "'}");
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1341701099")) {
                iSurgeon.surgeon$dispatch("1341701099", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeString(this.code);
            parcel.writeString(this.downgradeImage);
            parcel.writeString(this.animationLinkImage);
            parcel.writeString(this.url);
        }

        public AnimationResource(Parcel parcel) {
            this.code = parcel.readString();
            this.downgradeImage = parcel.readString();
            this.animationLinkImage = parcel.readString();
            this.url = parcel.readString();
        }
    }

    public static class GlobalControl implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<GlobalControl> CREATOR = new Parcelable.Creator<GlobalControl>() { // from class: com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen.GlobalControl.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public GlobalControl createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2075277462") ? (GlobalControl) iSurgeon.surgeon$dispatch("-2075277462", new Object[]{this, parcel}) : new GlobalControl(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public GlobalControl[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1210139145") ? (GlobalControl[]) iSurgeon.surgeon$dispatch("-1210139145", new Object[]{this, Integer.valueOf(i12)}) : new GlobalControl[i12];
            }
        };
        public long animationSplashInterval;
        public int maxShowPerDay;
        public long onBoardingInterval;

        public GlobalControl() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-963506856")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-963506856", new Object[]{this})).intValue();
            }
            return 0;
        }

        public void readFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1603881388")) {
                iSurgeon.surgeon$dispatch("1603881388", new Object[]{this, parcel});
                return;
            }
            this.animationSplashInterval = parcel.readLong();
            this.maxShowPerDay = parcel.readInt();
            this.onBoardingInterval = parcel.readLong();
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1171297986")) {
                return (String) iSurgeon.surgeon$dispatch("1171297986", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("GlobalControl{animationSplashInterval=");
            sb2.append(this.animationSplashInterval);
            sb2.append(", maxShowPerDay=");
            sb2.append(this.maxShowPerDay);
            sb2.append(", onBoardingInterval=");
            return a.b(sb2, this.onBoardingInterval, '}');
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-270822797")) {
                iSurgeon.surgeon$dispatch("-270822797", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeLong(this.animationSplashInterval);
            parcel.writeInt(this.maxShowPerDay);
            parcel.writeLong(this.onBoardingInterval);
        }

        public GlobalControl(Parcel parcel) {
            this.animationSplashInterval = parcel.readLong();
            this.maxShowPerDay = parcel.readInt();
            this.onBoardingInterval = parcel.readLong();
        }
    }

    public static class Screen implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<Screen> CREATOR = new Parcelable.Creator<Screen>() { // from class: com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen.Screen.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Screen createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1858636744") ? (Screen) iSurgeon.surgeon$dispatch("-1858636744", new Object[]{this, parcel}) : new Screen(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Screen[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1977690151") ? (Screen[]) iSurgeon.surgeon$dispatch("1977690151", new Object[]{this, Integer.valueOf(i12)}) : new Screen[i12];
            }
        };
        public String abKey;
        public String abValue;
        public AnimationPojo animation;
        public long animationInterval;
        public List<AnimationResource> animationResources;
        public String bizParam;
        public String bottomBackgroundColor;
        public String bottomLogo;
        public String buttonBackgroundColor;
        public String buttonText;
        public String buttonTextColor;
        public String destinationUrl;
        public int duration;
        public long endTime;
        public int frequency;
        public String frequencyType;
        public String houyiTrack;
        public long id;
        public List<String> images;
        public String interactiveType;
        public String screenBackgroundColor;
        public int singleImageDuration;
        public String splashBizCode;
        public String splashType;
        public long startTime;
        public String track;
        public String url;

        public Screen() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1986619302")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1986619302", new Object[]{this})).intValue();
            }
            return 0;
        }

        public void readFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1500244706")) {
                iSurgeon.surgeon$dispatch("-1500244706", new Object[]{this, parcel});
                return;
            }
            this.url = parcel.readString();
            this.startTime = parcel.readLong();
            this.endTime = parcel.readLong();
            this.destinationUrl = parcel.readString();
            this.id = parcel.readLong();
            this.track = parcel.readString();
            this.duration = parcel.readInt();
            this.frequency = parcel.readInt();
            this.frequencyType = parcel.readString();
            this.splashType = parcel.readString();
            this.interactiveType = parcel.readString();
            this.animation = (AnimationPojo) parcel.readParcelable(AnimationPojo.class.getClassLoader());
            this.houyiTrack = parcel.readString();
            this.abKey = parcel.readString();
            this.abValue = parcel.readString();
            this.images = parcel.readArrayList(String.class.getClassLoader());
            this.singleImageDuration = parcel.readInt();
            this.splashBizCode = parcel.readString();
            this.animationInterval = parcel.readLong();
            this.animationResources = parcel.readArrayList(AnimationResource.class.getClassLoader());
            this.screenBackgroundColor = parcel.readString();
            this.bottomBackgroundColor = parcel.readString();
            this.bottomLogo = parcel.readString();
            this.buttonText = parcel.readString();
            this.buttonBackgroundColor = parcel.readString();
            this.buttonTextColor = parcel.readString();
            this.bizParam = parcel.readString();
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1208028108")) {
                return (String) iSurgeon.surgeon$dispatch("-1208028108", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("Screen{url='");
            sb2.append(this.url);
            sb2.append("', startTime=");
            sb2.append(this.startTime);
            sb2.append(", endTime=");
            sb2.append(this.endTime);
            sb2.append(", destinationUrl='");
            sb2.append(this.destinationUrl);
            sb2.append("', id=");
            sb2.append(this.id);
            sb2.append(", track='");
            sb2.append(this.track);
            sb2.append("', duration='");
            sb2.append(this.duration);
            sb2.append("', frequency=");
            sb2.append(this.frequency);
            sb2.append(", frequencyType='");
            sb2.append(this.frequencyType);
            sb2.append("', splashType='");
            sb2.append(this.splashType);
            sb2.append("', interactiveType='");
            sb2.append(this.interactiveType);
            sb2.append("', animation='");
            sb2.append(this.animation);
            sb2.append("', houyiTrack='");
            sb2.append(this.houyiTrack);
            sb2.append("', houyiTrack='");
            sb2.append(this.abKey);
            sb2.append("', houyiTrack='");
            sb2.append(this.abValue);
            sb2.append("', images='");
            sb2.append(this.images);
            sb2.append("', singleImageDuration='");
            sb2.append(this.singleImageDuration);
            sb2.append("', splashBizCode='");
            sb2.append(this.splashBizCode);
            sb2.append("', animationInterval='");
            sb2.append(this.animationInterval);
            sb2.append("', animationResources='");
            sb2.append(this.animationResources);
            sb2.append("', screenBackgroundColor='");
            sb2.append(this.screenBackgroundColor);
            sb2.append("', bottomBackgroundColor='");
            sb2.append(this.bottomBackgroundColor);
            sb2.append("', bottomLogo='");
            sb2.append(this.bottomLogo);
            sb2.append("', buttonText='");
            sb2.append(this.buttonText);
            sb2.append("', buttonBackgroundColor='");
            sb2.append(this.buttonBackgroundColor);
            sb2.append("', buttonTextColor='");
            sb2.append(this.buttonTextColor);
            sb2.append("', bizParam='");
            return a0.b(sb2, this.bizParam, "'}");
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "920018405")) {
                iSurgeon.surgeon$dispatch("920018405", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeString(this.url);
            parcel.writeLong(this.startTime);
            parcel.writeLong(this.endTime);
            parcel.writeString(this.destinationUrl);
            parcel.writeLong(this.id);
            parcel.writeString(this.track);
            parcel.writeInt(this.duration);
            parcel.writeInt(this.frequency);
            parcel.writeString(this.frequencyType);
            parcel.writeString(this.splashType);
            parcel.writeString(this.interactiveType);
            parcel.writeParcelable(this.animation, i12);
            parcel.writeString(this.houyiTrack);
            parcel.writeString(this.abKey);
            parcel.writeString(this.abValue);
            parcel.writeList(this.images);
            parcel.writeInt(this.singleImageDuration);
            parcel.writeString(this.splashBizCode);
            parcel.writeLong(this.animationInterval);
            parcel.writeList(this.animationResources);
            parcel.writeString(this.screenBackgroundColor);
            parcel.writeString(this.bottomBackgroundColor);
            parcel.writeString(this.bottomLogo);
            parcel.writeString(this.buttonText);
            parcel.writeString(this.buttonBackgroundColor);
            parcel.writeString(this.buttonTextColor);
            parcel.writeString(this.bizParam);
        }

        public Screen(Parcel parcel) {
            this.url = parcel.readString();
            this.startTime = parcel.readLong();
            this.endTime = parcel.readLong();
            this.destinationUrl = parcel.readString();
            this.id = parcel.readLong();
            this.track = parcel.readString();
            this.duration = parcel.readInt();
            this.frequency = parcel.readInt();
            this.frequencyType = parcel.readString();
            this.splashType = parcel.readString();
            this.interactiveType = parcel.readString();
            this.animation = (AnimationPojo) parcel.readParcelable(AnimationPojo.class.getClassLoader());
            this.houyiTrack = parcel.readString();
            this.abKey = parcel.readString();
            this.abValue = parcel.readString();
            this.images = parcel.readArrayList(String.class.getClassLoader());
            this.singleImageDuration = parcel.readInt();
            this.splashBizCode = parcel.readString();
            this.animationInterval = parcel.readLong();
            this.animationResources = parcel.readArrayList(AnimationResource.class.getClassLoader());
            this.screenBackgroundColor = parcel.readString();
            this.bottomBackgroundColor = parcel.readString();
            this.bottomLogo = parcel.readString();
            this.buttonText = parcel.readString();
            this.buttonBackgroundColor = parcel.readString();
            this.buttonTextColor = parcel.readString();
            this.bizParam = parcel.readString();
        }
    }

    public interface track {
        public static final String AUTO_SKIP = "Event_SplashScreen_Close_Auto_Skip";
        public static final String BOTTOM = "Event_SplashScreen_Bottom_Start";
        public static final String CLICK = "Event_SplashScreen_Click";
        public static final String DISPLAY = "Event_SplashScreen_Exposure";
        public static final String MOTION_DISPLAY = "Event_SplashScreen_Motion_Exposure";
        public static final String SILENT_CACHE = "Event_SplashScreen_Silent_Cache";
        public static final String SKIP = "Event_SplashScreen_Close";
        public static final String SPLASH = "SplashScreen";
        public static final String TECH_ANIMATION_NOT_DISPLAY = "SplashScreenTechAnimationNotDisplay";
        public static final String TECH_ANIMATION_SHOULD_DISPLAY = "SplashScreenTechAnimationShouldDisplay";
        public static final String TECH_INFO_DETAIL = "SplashScreenTechInfo";
        public static final String TECH_NOT_DISPLAY = "SplashScreenTechNotDisplay";
        public static final String TECH_SHOULD_DISPLAY = "SplashScreenTechShouldDisplay";
        public static final String spmC = "splashscreen";
        public static final String spmD = "0";
    }

    public SplashScreen() {
    }

    public static Map<String, String> getTrackParams(Screen screen) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1329837209")) {
            return (Map) iSurgeon.surgeon$dispatch("-1329837209", new Object[]{screen});
        }
        HashMap map = new HashMap();
        if (screen != null) {
            map.put(ReportInfo.COL_TASK, String.valueOf(screen.id));
            if (x.f(screen.url)) {
                map.put("url", screen.url);
            }
            if (x.f(screen.destinationUrl)) {
                map.put("action", screen.destinationUrl);
            }
            if (x.f(screen.track)) {
                map.put(TrackConst.TRACK, screen.track);
            }
            if (x.f(screen.houyiTrack)) {
                map.put(TrackConst.HOUYI_TRACK, screen.houyiTrack);
            }
            if (x.f(screen.abKey)) {
                map.put("abKey", screen.abKey);
            }
            if (x.f(screen.abValue)) {
                map.put("abValue", screen.abValue);
            }
            if (x.f(screen.bizParam)) {
                map.put("bizParam", screen.bizParam);
            }
            if (gg.a.b().h()) {
                map.put("isEnableV3Logic", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            }
        }
        return map;
    }

    public static boolean isAnimationListSplashType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1359458721") ? ((Boolean) iSurgeon.surgeon$dispatch("-1359458721", new Object[]{str})).booleanValue() : "animationList".equals(str);
    }

    public static boolean isOnBoardingSplashType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2142840216") ? ((Boolean) iSurgeon.surgeon$dispatch("-2142840216", new Object[]{str})).booleanValue() : "onBoarding".equals(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "886038286")) {
            return ((Integer) iSurgeon.surgeon$dispatch("886038286", new Object[]{this})).intValue();
        }
        return 0;
    }

    public void readFromParcel(Parcel parcel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1817074358")) {
            iSurgeon.surgeon$dispatch("1817074358", new Object[]{this, parcel});
            return;
        }
        this.updateTime = parcel.readLong();
        this.globalControl = (GlobalControl) parcel.readParcelable(GlobalControl.class.getClassLoader());
        this.screens = parcel.readArrayList(Screen.class.getClassLoader());
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "767840716")) {
            return (String) iSurgeon.surgeon$dispatch("767840716", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SplashScreen{updateTime=");
        sb2.append(this.updateTime);
        sb2.append(", globalControl=");
        sb2.append(this.globalControl);
        sb2.append(", screens=");
        return c.a(sb2, this.screens, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-57629827")) {
            iSurgeon.surgeon$dispatch("-57629827", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeLong(this.updateTime);
        parcel.writeParcelable(this.globalControl, i12);
        parcel.writeList(this.screens);
    }

    public SplashScreen(Parcel parcel) {
        this.updateTime = parcel.readLong();
        this.globalControl = (GlobalControl) parcel.readParcelable(GlobalControl.class.getClassLoader());
        this.screens = parcel.readArrayList(Screen.class.getClassLoader());
    }
}
