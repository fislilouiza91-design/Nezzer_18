package com.twitter.sdk.android.core.models;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class User implements Serializable {
    public static final long INVALID_ID = -1;
    private static final long serialVersionUID = 4663450696842173958L;

    @SerializedName("contributors_enabled")
    public final boolean contributorsEnabled;

    @SerializedName("created_at")
    public final String createdAt;

    @SerializedName("default_profile")
    public final boolean defaultProfile;

    @SerializedName("default_profile_image")
    public final boolean defaultProfileImage;

    @SerializedName("description")
    public final String description;

    @SerializedName("email")
    public final String email;

    @SerializedName("entities")
    public final g entities;

    @SerializedName("favourites_count")
    public final int favouritesCount;

    @SerializedName("follow_request_sent")
    public final boolean followRequestSent;

    @SerializedName("followers_count")
    public final int followersCount;

    @SerializedName("friends_count")
    public final int friendsCount;

    @SerializedName("geo_enabled")
    public final boolean geoEnabled;

    @SerializedName("id")
    public final long id;

    @SerializedName("id_str")
    public final String idStr;

    @SerializedName("is_translator")
    public final boolean isTranslator;

    @SerializedName(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL)
    public final String lang;

    @SerializedName("listed_count")
    public final int listedCount;

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    public final String location;

    @SerializedName("name")
    public final String name;

    @SerializedName("profile_background_color")
    public final String profileBackgroundColor;

    @SerializedName("profile_background_image_url")
    public final String profileBackgroundImageUrl;

    @SerializedName("profile_background_image_url_https")
    public final String profileBackgroundImageUrlHttps;

    @SerializedName("profile_background_tile")
    public final boolean profileBackgroundTile;

    @SerializedName("profile_banner_url")
    public final String profileBannerUrl;

    @SerializedName("profile_image_url")
    public final String profileImageUrl;

    @SerializedName("profile_image_url_https")
    public final String profileImageUrlHttps;

    @SerializedName("profile_link_color")
    public final String profileLinkColor;

    @SerializedName("profile_sidebar_border_color")
    public final String profileSidebarBorderColor;

    @SerializedName("profile_sidebar_fill_color")
    public final String profileSidebarFillColor;

    @SerializedName("profile_text_color")
    public final String profileTextColor;

    @SerializedName("profile_use_background_image")
    public final boolean profileUseBackgroundImage;

    @SerializedName("protected")
    public final boolean protectedUser;

    @SerializedName(FirebaseAnalytics.Param.SCREEN_NAME)
    public final String screenName;

    @SerializedName("show_all_inline_media")
    public final boolean showAllInlineMedia;

    @SerializedName("status")
    public final f status;

    @SerializedName("statuses_count")
    public final int statusesCount;

    @SerializedName("time_zone")
    public final String timeZone;

    @SerializedName("url")
    public final String url;

    @SerializedName("utc_offset")
    public final int utcOffset;

    @SerializedName("verified")
    public final boolean verified;

    @SerializedName("withheld_in_countries")
    public final List<String> withheldInCountries;

    @SerializedName("withheld_scope")
    public final String withheldScope;

    public User(boolean z12, String str, boolean z13, boolean z14, String str2, String str3, g gVar, int i12, boolean z15, int i13, int i14, boolean z16, long j12, String str4, boolean z17, String str5, int i15, String str6, String str7, String str8, String str9, String str10, boolean z18, String str11, String str12, String str13, String str14, String str15, String str16, String str17, boolean z19, boolean z22, String str18, boolean z23, f fVar, int i16, String str19, String str20, int i17, boolean z24, List<String> list, String str21) {
        this.contributorsEnabled = z12;
        this.createdAt = str;
        this.defaultProfile = z13;
        this.defaultProfileImage = z14;
        this.description = str2;
        this.email = str3;
        this.favouritesCount = i12;
        this.followRequestSent = z15;
        this.followersCount = i13;
        this.friendsCount = i14;
        this.geoEnabled = z16;
        this.id = j12;
        this.idStr = str4;
        this.isTranslator = z17;
        this.lang = str5;
        this.listedCount = i15;
        this.location = str6;
        this.name = str7;
        this.profileBackgroundColor = str8;
        this.profileBackgroundImageUrl = str9;
        this.profileBackgroundImageUrlHttps = str10;
        this.profileBackgroundTile = z18;
        this.profileBannerUrl = str11;
        this.profileImageUrl = str12;
        this.profileImageUrlHttps = str13;
        this.profileLinkColor = str14;
        this.profileSidebarBorderColor = str15;
        this.profileSidebarFillColor = str16;
        this.profileTextColor = str17;
        this.profileUseBackgroundImage = z19;
        this.protectedUser = z22;
        this.screenName = str18;
        this.showAllInlineMedia = z23;
        this.statusesCount = i16;
        this.timeZone = str19;
        this.url = str20;
        this.utcOffset = i17;
        this.verified = z24;
        this.withheldInCountries = list;
        this.withheldScope = str21;
    }

    public long getId() {
        return this.id;
    }
}
