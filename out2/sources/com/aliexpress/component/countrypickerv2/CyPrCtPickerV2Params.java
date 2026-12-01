package com.aliexpress.component.countrypickerv2;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b-\u0018\u0000 a2\u00020\u0001:\u0002bcB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u00048F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\nR\"\u0010\u0016\u001a\u00020\u00158F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00048F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\b\"\u0004\b\u001e\u0010\nR$\u0010 \u001a\u0004\u0018\u00010\u001f8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010&\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010\nRB\u0010+\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010)j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`*8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100RB\u00101\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010)j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`*8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100RB\u00104\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010)j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`*8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010,\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R$\u00108\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010>\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0017\u001a\u0004\b>\u0010\u0019\"\u0004\b?\u0010\u001bR\"\u0010@\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010\u0017\u001a\u0004\bA\u0010\u0019\"\u0004\bB\u0010\u001bR$\u0010C\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\b\"\u0004\bE\u0010\nR\"\u0010F\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0017\u001a\u0004\bG\u0010\u0019\"\u0004\bH\u0010\u001bR\"\u0010I\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010\r\u001a\u0004\bJ\u0010\u000f\"\u0004\bK\u0010\u0011R$\u0010L\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010\u0006\u001a\u0004\bM\u0010\b\"\u0004\bN\u0010\nR$\u0010O\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010\u0006\u001a\u0004\bP\u0010\b\"\u0004\bQ\u0010\nR$\u0010R\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010\u0006\u001a\u0004\bS\u0010\b\"\u0004\bT\u0010\nR$\u0010U\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010\u0006\u001a\u0004\bV\u0010\b\"\u0004\bW\u0010\nR\"\u0010X\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010\u0017\u001a\u0004\bY\u0010\u0019\"\u0004\bZ\u0010\u001bR\"\u0010[\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\u0017\u001a\u0004\b\\\u0010\u0019\"\u0004\b]\u0010\u001bRB\u0010^\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010)j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`*8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010,\u001a\u0004\b_\u0010.\"\u0004\b`\u00100¨\u0006d"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/CyPrCtPickerV2Params;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "navIndex", "I", "getNavIndex", "()I", "setNavIndex", "(I)V", "targetLanguage", "getTargetLanguage", "setTargetLanguage", InitSecurityBridge.BLANK_STRING, "useLocalAddress", "Z", "getUseLocalAddress", "()Z", "setUseLocalAddress", "(Z)V", "echo", "getEcho", "setEcho", "Lcom/aliexpress/component/countrypickerv2/SelectedAddress;", "selectedAddress", "Lcom/aliexpress/component/countrypickerv2/SelectedAddress;", "getSelectedAddress", "()Lcom/aliexpress/component/countrypickerv2/SelectedAddress;", "setSelectedAddress", "(Lcom/aliexpress/component/countrypickerv2/SelectedAddress;)V", "reqSource", "getReqSource", "setReqSource", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "pageExtraStatisParams", "Ljava/util/HashMap;", "getPageExtraStatisParams", "()Ljava/util/HashMap;", "setPageExtraStatisParams", "(Ljava/util/HashMap;)V", "clickExtraStatisParams", "getClickExtraStatisParams", "setClickExtraStatisParams", "customEventExtraStatisParams", "getCustomEventExtraStatisParams", "setCustomEventExtraStatisParams", "Lcom/alibaba/fastjson/JSONObject;", "extraParams", "Lcom/alibaba/fastjson/JSONObject;", "getExtraParams", "()Lcom/alibaba/fastjson/JSONObject;", "setExtraParams", "(Lcom/alibaba/fastjson/JSONObject;)V", "isFullScreen", "setFullScreen", "showSkip", "getShowSkip", "setShowSkip", "skipText", "getSkipText", "setSkipText", "showSearch", "getShowSearch", "setShowSearch", "autoFinishLevel", "getAutoFinishLevel", "setAutoFinishLevel", "shipToCountryCode", "getShipToCountryCode", "setShipToCountryCode", "shipToCountryName", "getShipToCountryName", "setShipToCountryName", "subtitle", "getSubtitle", "setSubtitle", "description", "getDescription", "setDescription", "autoSave", "getAutoSave", "setAutoSave", "showKeyboardFooter", "getShowKeyboardFooter", "setShowKeyboardFooter", "extTrackParams", "getExtTrackParams", "setExtTrackParams", "Companion", "a", "b", "library_release"}, k = 1, mv = {1, 4, 0})
public final class CyPrCtPickerV2Params implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int INDEX_1ST_LEVEL = 1;
    public static final int INDEX_2ND_LEVEL = 2;
    public static final int INDEX_3RD_LEVEL = 3;
    public static final int INDEX_4TH_LEVEL = 4;
    private int autoFinishLevel;
    private boolean autoSave;

    @Nullable
    private HashMap<String, String> clickExtraStatisParams;

    @Nullable
    private HashMap<String, String> customEventExtraStatisParams;

    @Nullable
    private String description;

    @Nullable
    private String echo;

    @Nullable
    private HashMap<String, String> extTrackParams;

    @Nullable
    private JSONObject extraParams;
    private boolean isFullScreen;

    @Nullable
    private HashMap<String, String> pageExtraStatisParams;

    @Nullable
    private String reqSource;

    @Nullable
    private SelectedAddress selectedAddress;

    @Nullable
    private String shipToCountryCode;

    @Nullable
    private String shipToCountryName;
    private boolean showKeyboardFooter;
    private boolean showSkip;

    @Nullable
    private String skipText;

    @Nullable
    private String subtitle;

    @Nullable
    private String targetLanguage;

    @Nullable
    private String title;
    private boolean useLocalAddress;
    private int navIndex = 1;
    private boolean showSearch = true;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final CyPrCtPickerV2Params a = new CyPrCtPickerV2Params();

        @NotNull
        public final CyPrCtPickerV2Params a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1913964738") ? (CyPrCtPickerV2Params) iSurgeon.surgeon$dispatch("-1913964738", new Object[]{this}) : this.a;
        }

        @NotNull
        public final a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1249577618")) {
                return (a) iSurgeon.surgeon$dispatch("-1249577618", new Object[]{this, 2});
            }
            this.a.setAutoFinishLevel(2);
            return this;
        }

        @NotNull
        public final a c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "594297167")) {
                return (a) iSurgeon.surgeon$dispatch("594297167", new Object[]{this, Boolean.TRUE});
            }
            this.a.setAutoSave(true);
            return this;
        }

        @NotNull
        public final void d(@Nullable HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-122728818")) {
            } else {
                this.a.setClickExtraStatisParams(map);
            }
        }

        @NotNull
        public final void e(@Nullable HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1495629261")) {
            } else {
                this.a.setCustomEventExtraStatisParams(map);
            }
        }

        @NotNull
        public final a f(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-63697017")) {
                return (a) iSurgeon.surgeon$dispatch("-63697017", new Object[]{this, str});
            }
            this.a.setDescription(str);
            return this;
        }

        @NotNull
        public final void g(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "363416184")) {
            } else {
                this.a.setEcho(str);
            }
        }

        @NotNull
        public final a h(@Nullable HashMap<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-199570382")) {
                return (a) iSurgeon.surgeon$dispatch("-199570382", new Object[]{this, map});
            }
            this.a.setExtTrackParams(map);
            return this;
        }

        @NotNull
        public final void i(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1932670641")) {
            } else {
                this.a.setExtraParams(jSONObject);
            }
        }

        @NotNull
        public final a j(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1748327902")) {
                return (a) iSurgeon.surgeon$dispatch("1748327902", new Object[]{this, Boolean.valueOf(z)});
            }
            this.a.setFullScreen(z);
            return this;
        }

        @NotNull
        public final void k(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1538963539")) {
            } else {
                this.a.setNavIndex(i);
            }
        }

        @NotNull
        public final void l(@Nullable HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "663482081")) {
            } else {
                this.a.setPageExtraStatisParams(map);
            }
        }

        @NotNull
        public final void m(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "423576522")) {
            } else {
                this.a.setReqSource(str);
            }
        }

        @NotNull
        public final void n(@Nullable SelectedAddress selectedAddress) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "34391924")) {
            } else {
                this.a.setSelectedAddress(selectedAddress);
            }
        }

        @NotNull
        public final a o(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1900727561")) {
                return (a) iSurgeon.surgeon$dispatch("-1900727561", new Object[]{this, str});
            }
            this.a.setShipToCountryCode(str);
            return this;
        }

        @NotNull
        public final a p() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2118272318")) {
                return (a) iSurgeon.surgeon$dispatch("-2118272318", new Object[]{this, Boolean.TRUE});
            }
            this.a.setShowKeyboardFooter(true);
            return this;
        }

        @NotNull
        public final a q(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1973580936")) {
                return (a) iSurgeon.surgeon$dispatch("1973580936", new Object[]{this, Boolean.valueOf(z)});
            }
            this.a.setShowSearch(z);
            return this;
        }

        @NotNull
        public final a r(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-828250209")) {
                return (a) iSurgeon.surgeon$dispatch("-828250209", new Object[]{this, Boolean.valueOf(z)});
            }
            this.a.setShowSkip(z);
            return this;
        }

        @NotNull
        public final a s(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "580408945")) {
                return (a) iSurgeon.surgeon$dispatch("580408945", new Object[]{this, str});
            }
            this.a.setSkipText(str);
            return this;
        }

        @NotNull
        public final a t(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-516845019")) {
                return (a) iSurgeon.surgeon$dispatch("-516845019", new Object[]{this, str});
            }
            this.a.setSubtitle(str);
            return this;
        }

        @NotNull
        public final a u(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2018586156")) {
                return (a) iSurgeon.surgeon$dispatch("-2018586156", new Object[]{this, str});
            }
            this.a.setTargetLanguage(str);
            return this;
        }

        @NotNull
        public final a v(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "965489131")) {
                return (a) iSurgeon.surgeon$dispatch("965489131", new Object[]{this, str});
            }
            this.a.setTitle(str);
            return this;
        }

        @NotNull
        public final void w() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-928964947")) {
            } else {
                this.a.setUseLocalAddress(true);
            }
        }
    }

    public final int getAutoFinishLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-375785436") ? ((Integer) iSurgeon.surgeon$dispatch("-375785436", new Object[]{this})).intValue() : this.autoFinishLevel;
    }

    public final boolean getAutoSave() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-190887825") ? ((Boolean) iSurgeon.surgeon$dispatch("-190887825", new Object[]{this})).booleanValue() : this.autoSave;
    }

    @Nullable
    public final HashMap<String, String> getClickExtraStatisParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1307151314") ? (HashMap) iSurgeon.surgeon$dispatch("-1307151314", new Object[]{this}) : this.clickExtraStatisParams;
    }

    @Nullable
    public final HashMap<String, String> getCustomEventExtraStatisParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1910093297") ? (HashMap) iSurgeon.surgeon$dispatch("-1910093297", new Object[]{this}) : this.customEventExtraStatisParams;
    }

    @Nullable
    public final String getDescription() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1691189001") ? (String) iSurgeon.surgeon$dispatch("1691189001", new Object[]{this}) : this.description;
    }

    @Nullable
    public final String getEcho() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1937899118") ? (String) iSurgeon.surgeon$dispatch("1937899118", new Object[]{this}) : this.echo;
    }

    @Nullable
    public final HashMap<String, String> getExtTrackParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2017111050") ? (HashMap) iSurgeon.surgeon$dispatch("2017111050", new Object[]{this}) : this.extTrackParams;
    }

    @Nullable
    public final JSONObject getExtraParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1659269731") ? (JSONObject) iSurgeon.surgeon$dispatch("-1659269731", new Object[]{this}) : this.extraParams;
    }

    public final int getNavIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1004824613") ? ((Integer) iSurgeon.surgeon$dispatch("-1004824613", new Object[]{this})).intValue() : this.navIndex;
    }

    @Nullable
    public final HashMap<String, String> getPageExtraStatisParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1502696655") ? (HashMap) iSurgeon.surgeon$dispatch("-1502696655", new Object[]{this}) : this.pageExtraStatisParams;
    }

    @Nullable
    public final String getReqSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1849118362") ? (String) iSurgeon.surgeon$dispatch("-1849118362", new Object[]{this}) : this.reqSource;
    }

    @Nullable
    public final SelectedAddress getSelectedAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "91528994") ? (SelectedAddress) iSurgeon.surgeon$dispatch("91528994", new Object[]{this}) : this.selectedAddress;
    }

    @Nullable
    public final String getShipToCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1451188775") ? (String) iSurgeon.surgeon$dispatch("-1451188775", new Object[]{this}) : this.shipToCountryCode;
    }

    @Nullable
    public final String getShipToCountryName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "697233271") ? (String) iSurgeon.surgeon$dispatch("697233271", new Object[]{this}) : this.shipToCountryName;
    }

    public final boolean getShowKeyboardFooter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "205194268") ? ((Boolean) iSurgeon.surgeon$dispatch("205194268", new Object[]{this})).booleanValue() : this.showKeyboardFooter;
    }

    public final boolean getShowSearch() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-954191338") ? ((Boolean) iSurgeon.surgeon$dispatch("-954191338", new Object[]{this})).booleanValue() : this.showSearch;
    }

    public final boolean getShowSkip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1862966303") ? ((Boolean) iSurgeon.surgeon$dispatch("1862966303", new Object[]{this})).booleanValue() : this.showSkip;
    }

    @Nullable
    public final String getSkipText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2026335467") ? (String) iSurgeon.surgeon$dispatch("-2026335467", new Object[]{this}) : this.skipText;
    }

    @Nullable
    public final String getSubtitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1040139807") ? (String) iSurgeon.surgeon$dispatch("-1040139807", new Object[]{this}) : this.subtitle;
    }

    @Nullable
    public final String getTargetLanguage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1908661458") ? (String) iSurgeon.surgeon$dispatch("1908661458", new Object[]{this}) : this.targetLanguage;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-260935451") ? (String) iSurgeon.surgeon$dispatch("-260935451", new Object[]{this}) : this.title;
    }

    public final boolean getUseLocalAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1550167495") ? ((Boolean) iSurgeon.surgeon$dispatch("1550167495", new Object[]{this})).booleanValue() : this.useLocalAddress;
    }

    public final boolean isFullScreen() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "810826300") ? ((Boolean) iSurgeon.surgeon$dispatch("810826300", new Object[]{this})).booleanValue() : this.isFullScreen;
    }

    public final void setAutoFinishLevel(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746255770")) {
            iSurgeon.surgeon$dispatch("-1746255770", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.autoFinishLevel = i;
        }
    }

    public final void setAutoSave(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-711757099")) {
            iSurgeon.surgeon$dispatch("-711757099", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.autoSave = z;
        }
    }

    public final void setClickExtraStatisParams(@Nullable HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1724839764")) {
            iSurgeon.surgeon$dispatch("1724839764", new Object[]{this, map});
        } else {
            this.clickExtraStatisParams = map;
        }
    }

    public final void setCustomEventExtraStatisParams(@Nullable HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "700474515")) {
            iSurgeon.surgeon$dispatch("700474515", new Object[]{this, map});
        } else {
            this.customEventExtraStatisParams = map;
        }
    }

    public final void setDescription(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412699763")) {
            iSurgeon.surgeon$dispatch("-1412699763", new Object[]{this, str});
        } else {
            this.description = str;
        }
    }

    public final void setEcho(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-347426256")) {
            iSurgeon.surgeon$dispatch("-347426256", new Object[]{this, str});
        } else {
            this.echo = str;
        }
    }

    public final void setExtTrackParams(@Nullable HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1334019832")) {
            iSurgeon.surgeon$dispatch("1334019832", new Object[]{this, map});
        } else {
            this.extTrackParams = map;
        }
    }

    public final void setExtraParams(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188859513")) {
            iSurgeon.surgeon$dispatch("-1188859513", new Object[]{this, jSONObject});
        } else {
            this.extraParams = jSONObject;
        }
    }

    public final void setFullScreen(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "500235492")) {
            iSurgeon.surgeon$dispatch("500235492", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isFullScreen = z;
        }
    }

    public final void setNavIndex(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-174009561")) {
            iSurgeon.surgeon$dispatch("-174009561", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.navIndex = i;
        }
    }

    public final void setPageExtraStatisParams(@Nullable HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761166105")) {
            iSurgeon.surgeon$dispatch("761166105", new Object[]{this, map});
        } else {
            this.pageExtraStatisParams = map;
        }
    }

    public final void setReqSource(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "841668048")) {
            iSurgeon.surgeon$dispatch("841668048", new Object[]{this, str});
        } else {
            this.reqSource = str;
        }
    }

    public final void setSelectedAddress(@Nullable SelectedAddress selectedAddress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593911948")) {
            iSurgeon.surgeon$dispatch("593911948", new Object[]{this, selectedAddress});
        } else {
            this.selectedAddress = selectedAddress;
        }
    }

    public final void setShipToCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026184259")) {
            iSurgeon.surgeon$dispatch("-1026184259", new Object[]{this, str});
        } else {
            this.shipToCountryCode = str;
        }
    }

    public final void setShipToCountryName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1150389727")) {
            iSurgeon.surgeon$dispatch("1150389727", new Object[]{this, str});
        } else {
            this.shipToCountryName = str;
        }
    }

    public final void setShowKeyboardFooter(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1385574968")) {
            iSurgeon.surgeon$dispatch("-1385574968", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.showKeyboardFooter = z;
        }
    }

    public final void setShowSearch(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-455267570")) {
            iSurgeon.surgeon$dispatch("-455267570", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.showSearch = z;
        }
    }

    public final void setShowSkip(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1466788571")) {
            iSurgeon.surgeon$dispatch("-1466788571", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.showSkip = z;
        }
    }

    public final void setSkipText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1725782121")) {
            iSurgeon.surgeon$dispatch("1725782121", new Object[]{this, str});
        } else {
            this.skipText = str;
        }
    }

    public final void setSubtitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2061890787")) {
            iSurgeon.surgeon$dispatch("-2061890787", new Object[]{this, str});
        } else {
            this.subtitle = str;
        }
    }

    public final void setTargetLanguage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-78143668")) {
            iSurgeon.surgeon$dispatch("-78143668", new Object[]{this, str});
        } else {
            this.targetLanguage = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1302664143")) {
            iSurgeon.surgeon$dispatch("-1302664143", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setUseLocalAddress(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2123726053")) {
            iSurgeon.surgeon$dispatch("2123726053", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.useLocalAddress = z;
        }
    }
}
